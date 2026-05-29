package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Dynamic BroadcastReceiver used for ACTION_AIRPLANE_MODE_CHANGED.
 *
 * Dynamic means:
 * - the receiver is created in Java code;
 * - it is registered with registerReceiver();
 * - it is unregistered with unregisterReceiver();
 * - it only listens while the app decides to keep it active.
 */
public class AirplaneModeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        /*
         * onReceive() is the entry point of every BroadcastReceiver.
         *
         * Very important:
         * - Android calls this method on the main thread.
         * - Keep the work short.
         * - Do not download files, query large databases, or block here.
         */

        // Defensive check: a receiver can receive only the actions in its filter,
        // but checking the action makes the code easier to read and safer to reuse.
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {

            // Android includes a boolean extra named "state" for this broadcast.
            // true  = airplane mode is now enabled.
            // false = airplane mode is now disabled.
            boolean isAirplaneOn = intent.getBooleanExtra("state", false);

            // Keep the message simple so the result is visible immediately in the lab.
            String message = isAirplaneOn
                    ? "Mode Avion ACTIVE - Plus de connexion !"
                    : "Mode Avion DESACTIVE - Connexions retablies";

            // Toast is enough for the lab. In a real app, you would often update
            // state in a ViewModel, database, notification, or foreground service.
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        }
    }
}
