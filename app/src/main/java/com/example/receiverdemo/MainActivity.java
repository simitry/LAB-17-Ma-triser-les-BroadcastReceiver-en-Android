package com.example.receiverdemo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Main screen for the BroadcastReceiver lab.
 *
 * I am intentionally writing this Activity in a very explicit style:
 * - more comments than usual;
 * - clear variable names;
 * - small methods for each lab action.
 *
 * That makes it easier to connect each line of code with the lab objective.
 */
public class MainActivity extends Activity {

    // One constant for the custom action avoids copy/paste mistakes between classes.
    public static final String ACTION_CUSTOM_EVENT = "com.example.receiverdemo.CUSTOM_EVENT";

    // Same idea for the name of the extra carried by the custom broadcast.
    public static final String EXTRA_CUSTOM_MESSAGE = "message";

    // The dynamic receiver object. It exists as a Java object before it is registered.
    private AirplaneModeReceiver airplaneReceiver;

    // Tracks whether registerReceiver() has already been called.
    // This prevents unregisterReceiver() from being called too many times.
    private boolean isReceiverRegistered = false;

    // Simple UI references for the lab screen.
    private Button btnToggleAirplane;
    private Button btnSendCustom;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect this Activity to res/layout/activity_main.xml.
        setContentView(R.layout.activity_main);

        // Create the receiver instance. At this moment it is NOT listening yet.
        airplaneReceiver = new AirplaneModeReceiver();

        // Find the views declared in the XML layout.
        tvStatus = findViewById(R.id.tvStatus);
        btnToggleAirplane = findViewById(R.id.btnToggleAirplane);
        btnSendCustom = findViewById(R.id.btnSendCustom);

        // Button 1: register/unregister the dynamic airplane mode receiver.
        btnToggleAirplane.setOnClickListener(view -> toggleAirplaneReceiver());

        // Button 2: send a custom broadcast inside the app.
        btnSendCustom.setOnClickListener(view -> sendCustomBroadcast());
    }

    private void toggleAirplaneReceiver() {
        if (!isReceiverRegistered) {
            /*
             * IntentFilter says: "this receiver only wants broadcasts with this action".
             * Here we listen to the system broadcast for airplane mode changes.
             */
            IntentFilter filter = new IntentFilter();
            filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED);

            /*
             * Android 13 / API 33 added receiver flags for dynamic receivers.
             * RECEIVER_NOT_EXPORTED means other normal apps should not use this receiver.
             *
             * We keep the old two-argument overload for API 24-32 because the lab minimum
             * SDK is API 24 and that old method is the only one available there.
             */
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(airplaneReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
            } else {
                registerReceiver(airplaneReceiver, filter);
            }

            // Update local state and UI after successful registration.
            isReceiverRegistered = true;
            tvStatus.setText("Receiver Mode Avion : ACTIVE (dynamique)");
            btnToggleAirplane.setText("Desactiver Receiver Avion");

            Toast.makeText(this, "Receiver avion active", Toast.LENGTH_SHORT).show();
        } else {
            // Stop listening. After this call, airplane mode changes will not reach our receiver.
            unregisterReceiver(airplaneReceiver);

            // Update local state and UI after successful unregistration.
            isReceiverRegistered = false;
            tvStatus.setText("Receiver Mode Avion : DESACTIVE");
            btnToggleAirplane.setText("Activer Receiver Avion");

            Toast.makeText(this, "Receiver avion desactive", Toast.LENGTH_SHORT).show();
        }
    }

    private void sendCustomBroadcast() {
        /*
         * This Intent is explicit because it targets CustomEventReceiver.class directly.
         *
         * Why explicit?
         * - The receiver is android:exported="false".
         * - Modern Android limits many implicit manifest broadcasts.
         * - Explicit internal broadcasts are clearer and safer for this lab.
         */
        Intent intent = new Intent(this, CustomEventReceiver.class);
        intent.setAction(ACTION_CUSTOM_EVENT);
        intent.putExtra(EXTRA_CUSTOM_MESSAGE, "Bonjour depuis le custom broadcast !");

        // Android dispatches the broadcast, then CustomEventReceiver.onReceive() runs.
        sendBroadcast(intent);

        Toast.makeText(this, "Custom Broadcast envoye !", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        /*
         * Cleanup rule:
         * If a dynamic receiver was registered by this Activity, unregister it before
         * the Activity disappears permanently. This avoids receiver leaks.
         */
        if (isReceiverRegistered) {
            unregisterReceiver(airplaneReceiver);
            isReceiverRegistered = false;
        }

        super.onDestroy();
    }
}
