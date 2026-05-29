package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Receiver used for a broadcast created by our own app.
 *
 * This is useful for learning the broadcast flow:
 * MainActivity sends an Intent -> Android dispatches it -> this receiver handles it.
 */
public class CustomEventReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Always verify the action. It documents exactly what this receiver expects.
        if (MainActivity.ACTION_CUSTOM_EVENT.equals(intent.getAction())) {

            // Read the extra sent by MainActivity. If it is missing, show a friendly fallback.
            String message = intent.getStringExtra(MainActivity.EXTRA_CUSTOM_MESSAGE);
            if (message == null) {
                message = "Aucun message recu";
            }

            Toast.makeText(
                    context,
                    "Custom recu : " + message,
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}
