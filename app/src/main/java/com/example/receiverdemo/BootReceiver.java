package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Static BroadcastReceiver for BOOT_COMPLETED.
 *
 * Static means:
 * - the receiver is declared in AndroidManifest.xml;
 * - Android knows about it even before MainActivity is opened;
 * - Android may start the app process to deliver approved system broadcasts.
 */
public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        /*
         * BOOT_COMPLETED is sent after the device finishes booting.
         *
         * Note for testing:
         * - The app usually needs to be launched at least once after install.
         * - Some phones block auto-start behavior depending on battery settings.
         */
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            Toast.makeText(
                    context,
                    "Telephone demarre - Receiver statique active !",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}
