package com.rmx.coloros17;

import android.app.*;
import android.os.*;
import android.provider.Settings;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;

    public void onCreate(Bundle b) {
        super.onCreate(b);

        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(25,35,25,25);
        root.setBackgroundColor(Color.rgb(15,22,40));

        TextView title = new TextView(this);
        title.setText("Control Center");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        root.addView(title);

        addButton("Wi-Fi", Settings.ACTION_WIFI_SETTINGS);
        addButton("Bluetooth", Settings.ACTION_BLUETOOTH_SETTINGS);
        addButton("Mobile Data", Settings.ACTION_NETWORK_OPERATOR_SETTINGS);
        addButton("Display", Settings.ACTION_DISPLAY_SETTINGS);
        addButton("Sound", Settings.ACTION_SOUND_SETTINGS);
        addButton("Airplane Mode", Settings.ACTION_AIRPLANE_MODE_SETTINGS);

        SeekBar brightness = new SeekBar(this);
        brightness.setMax(255);
        root.addView(brightness);

        brightness.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(SeekBar s,int p,boolean u) {
                    if(u && Settings.System.canWrite(MainActivity.this)) {
                        Settings.System.putInt(
                            getContentResolver(),
                            Settings.System.SCREEN_BRIGHTNESS,p);
                    }
                }
                public void onStartTrackingTouch(SeekBar s) {}
                public void onStopTrackingTouch(SeekBar s) {}
            });

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }

    void addButton(String name,String action) {
        Button btn = new Button(this);
        btn.setText(name);
        btn.setTextColor(Color.WHITE);
        btn.setAllCaps(false);
        btn.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(0xff263958));

        btn.setOnClickListener(v -> {
            try {
                startActivity(new Intent(action));
            } catch(Exception e) {}
        });

        root.addView(btn);
    }
}
