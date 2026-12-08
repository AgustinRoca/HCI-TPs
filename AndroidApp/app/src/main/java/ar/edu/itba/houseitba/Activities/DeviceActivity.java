package ar.edu.itba.houseitba.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;

import ar.edu.itba.houseitba.Cache.DeviceCache;
import ar.edu.itba.houseitba.R;
import ar.edu.itba.houseitba.ui.DispositivosTypes.AcConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.AlarmConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.BlindsConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.DeviceConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.DoorConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.LampConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.OvenConfigFragment;
import ar.edu.itba.houseitba.ui.DispositivosTypes.RefrigeratorConfigFragment;

import static ar.edu.itba.houseitba.Utils.Constants.AC;
import static ar.edu.itba.houseitba.Utils.Constants.ALARM;
import static ar.edu.itba.houseitba.Utils.Constants.BLINDS;
import static ar.edu.itba.houseitba.Utils.Constants.DOOR;
import static ar.edu.itba.houseitba.Utils.Constants.LAMP;
import static ar.edu.itba.houseitba.Utils.Constants.OVEN;
import static ar.edu.itba.houseitba.Utils.Constants.REFRIGERATOR;

public class DeviceActivity extends AppCompatActivity {

    private NavController navController;
    private DeviceConfigFragment deviceConfigFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_device);

        // Get the Intent that started this activity and extract the string
        Intent intent = getIntent();
        String deviceId = intent.getStringExtra(MainActivity.DEVICE_ID_EXTRA);
        String deviceName = intent.getStringExtra(MainActivity.DEVICE_NAME_EXTRA);
        String deviceType = intent.getStringExtra(MainActivity.DEVICE_TYPE_EXTRA);

        ActionBar ab = getSupportActionBar();
        if (ab != null)
            ab.setTitle(deviceName);

        // The fragments read the device from the cache, which can be empty
        // (e.g. the process was restarted from a notification, or the cache expired)
        if (DeviceCache.GetDeviceById(deviceId) == null) {
            Toast.makeText(this, getString(R.string.device_not_available), Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        if (savedInstanceState != null) {
            // The fragment was restored by the system (e.g. after a rotation) and keeps the device id in its arguments
            this.deviceConfigFragment = (DeviceConfigFragment) getSupportFragmentManager().findFragmentById(R.id.device_container);
            return;
        }

        // This switch determines the device type fragment to be loaded
        // Generates a new instance of that class
        switch(deviceType){
            case BLINDS:
                this.deviceConfigFragment = BlindsConfigFragment.newInstance();
                break;
            case LAMP:
                this.deviceConfigFragment = LampConfigFragment.newInstance();
                break;
            case OVEN:
                this.deviceConfigFragment = OvenConfigFragment.newInstance();
                break;
            case AC:
                this.deviceConfigFragment = AcConfigFragment.newInstance();
                break;
            case DOOR:
                this.deviceConfigFragment = DoorConfigFragment.newInstance();
                break;
            case ALARM:
                this.deviceConfigFragment = AlarmConfigFragment.newInstance();
                break;
            case REFRIGERATOR:
                this.deviceConfigFragment = RefrigeratorConfigFragment.newInstance();
                break;
            default:
                // Device types without a configuration screen (e.g. vacuum, speaker)
                Toast.makeText(this, getString(R.string.device_not_supported), Toast.LENGTH_LONG).show();
                finish();
                return;
        }

        deviceConfigFragment.setData(deviceId);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.device_container, deviceConfigFragment)
                .commitNow();
    }
}
