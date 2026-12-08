package ar.edu.itba.houseitba.ui.DispositivosTypes;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;

import ar.edu.itba.houseitba.Classes.Action;
import ar.edu.itba.houseitba.Classes.Devices.Device;
import ar.edu.itba.houseitba.R;
import ar.edu.itba.houseitba.Utils.Util;

public class BlindsConfigFragment extends DeviceConfigFragment {

    private BlindsConfigFragmentViewModel mViewModel;
    private RadioGroup blindsRadioGroup;
    private ProgressBar progressBar;
    private TextView progressTV;

    // Thread that animates the progress while the blinds open or close (only one at a time)
    private Thread progressThread;
    private final Handler uiHandler = new Handler(Looper.getMainLooper());

    public static BlindsConfigFragment newInstance() {
        return new BlindsConfigFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.blinds_config_fragment, container, false);

        this.blindsRadioGroup = (RadioGroup) root.findViewById(R.id.blinds_estados_radio_group);
        this.progressBar = (ProgressBar) root.findViewById(R.id.determinateBar);
        this.progressTV = (TextView) root.findViewById(R.id.progress_status);

        return root;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.mViewModel = ViewModelProviders.of(this).get(BlindsConfigFragmentViewModel.class);
        this.mViewModel.setDeviceId(this.deviceId);

        mViewModel.updateDeviceExternal().observe(getViewLifecycleOwner(), new Observer<Device>() {
            @Override
            public void onChanged(Device device) {
                if (device != null){
                    mViewModel.device = device;
                }
                updateUIToDevice();
            }
        });
    }

    @Override
    public void onDestroyView() {
        stopProgressThread();
        super.onDestroyView();
    }

    private void updateUIToDevice(){
        Device device = this.mViewModel.getDevice();

        // The animation starts from the current level of the device
        this.progressBar.setProgress(device.getState().level);

        if (device.getState().status.equals("opened") || device.getState().status.equals("opening")){
            this.blindsRadioGroup.check(R.id.radio_blinds_open);
            if (device.getState().level > 0){
                startProgressThread(true);
            }
        } else {
            this.blindsRadioGroup.check(R.id.radio_blinds_closed);
            if (device.getState().level < 100){
                startProgressThread(false);
            }
        }

        this.blindsRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                final Device device = mViewModel.getDevice();
                MutableLiveData<Object> actionResult = null;

                // Check which radio button was clicked
                switch(checkedId) {
                    case R.id.radio_blinds_closed:
                        actionResult = mViewModel.doAction(new Action(device.getId(), "close", null));
                        actionResult.observe((LifecycleOwner) getContext(), new Observer<Object>() {
                            @Override
                            public void onChanged(Object aObject) {
                                if(Util.isFailure(aObject))
                                    Toast.makeText(getContext(), getContext().getString(R.string.fail_close), Toast.LENGTH_LONG).show();
                                else
                                    startProgressThread(false);
                            }
                        });
                        break;
                    case R.id.radio_blinds_open:
                        actionResult = mViewModel.doAction(new Action(device.getId(), "open", null));
                        actionResult.observe((LifecycleOwner) getContext(), new Observer<Object>() {
                            @Override
                            public void onChanged(Object aObject) {
                                if(Util.isFailure(aObject))
                                    Toast.makeText(getContext(), getContext().getString(R.string.fail_open) , Toast.LENGTH_LONG).show();
                                else
                                    startProgressThread(true);
                            }
                        });
                        break;
                }
            }
        });
    }

    // Animates the progress bar (opening goes down to 0, closing goes up to 100) and blinks the status label.
    // The thread only sleeps: every UI change is posted to the main thread, and stops once the thread is replaced or the view is destroyed
    private void startProgressThread(final boolean opening){
        if (getView() == null)
            return;

        stopProgressThread();

        progressTV.setText(getString(opening ? R.string.opening : R.string.closing));
        progressTV.setVisibility(View.VISIBLE);

        final int startProgress = progressBar.getProgress();
        progressThread = new Thread(new Runnable() {
            public void run() {
                final Thread self = Thread.currentThread();
                int progressStatus = startProgress;
                try {
                    while (opening ? progressStatus >= 0 : progressStatus <= 100) {
                        progressStatus += opening ? -1 : 1;
                        final int finalProgressStatus = progressStatus;
                        uiHandler.post(new Runnable() {
                            public void run() {
                                if (progressThread != self || getView() == null)
                                    return;
                                progressBar.setProgress(finalProgressStatus);
                                if (progressTV.getVisibility() == View.GONE){
                                    progressTV.setVisibility(View.VISIBLE);
                                } else{
                                    progressTV.setVisibility(View.GONE);
                                }
                            }
                        });
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    // Stopped: another animation started or the view was destroyed
                    return;
                }
                uiHandler.post(new Runnable() {
                    public void run() {
                        if (progressThread == self && getView() != null)
                            progressTV.setVisibility(View.GONE);
                    }
                });
            }
        });
        progressThread.start();
    }

    private void stopProgressThread(){
        if (progressThread != null){
            progressThread.interrupt();
            progressThread = null;
        }
    }

}
