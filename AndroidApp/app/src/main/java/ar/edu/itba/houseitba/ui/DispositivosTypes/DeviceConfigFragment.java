package ar.edu.itba.houseitba.ui.DispositivosTypes;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Abstract class to add methods to the multiple device types supported
 * Simplifies the code for fragment selection
 * Extends from the Fragment because we cant have polymorphism, so each device fragment must extend this class
 */
public abstract class DeviceConfigFragment extends Fragment {
    private static final String ARG_DEVICE_ID = "device_id";

    public String deviceId = null;

    // The id is kept in the arguments so the fragment restored by the system (e.g. after a rotation) still has it
    public void setData(String deviceId){
        this.deviceId = deviceId;
        Bundle args = getArguments() != null ? getArguments() : new Bundle();
        args.putString(ARG_DEVICE_ID, deviceId);
        setArguments(args);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.deviceId == null && getArguments() != null)
            this.deviceId = getArguments().getString(ARG_DEVICE_ID);
    }
}
