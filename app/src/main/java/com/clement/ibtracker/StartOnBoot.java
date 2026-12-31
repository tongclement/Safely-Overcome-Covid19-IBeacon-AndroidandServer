package com.clement.ibtracker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class StartOnBoot extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())){
            Intent i = new Intent(context, beaconservice.class);
            // 2026-12-31 Joy Ziteng https://github.com/joyziteng
            // "Start on boot": https://github.com/tongclement/Safely-Overcome-Covid19-IBeacon-AndroidandServer/issues/22
            // `beaconservice` is a `Service`, but it was started with
            // `startActivity()` + `FLAG_ACTIVITY_NEW_TASK` — an activity flag on a
            // service. On Android 8+ a service started from the background must be
            // started with `startForegroundService()` (the service calls
            // `startForeground()` in `onStartCommand`, so the contract is met),
            // and MIUI — the author's Xiaomi phones — is the strictest about it.
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                context.startForegroundService(i);
            } else {
                context.startService(i);
            }
        }
    }
}
