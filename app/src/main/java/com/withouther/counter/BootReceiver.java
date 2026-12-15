package com.withouther.counter;
import android.content.*;import android.provider.Settings;
public class BootReceiver extends BroadcastReceiver {public void onReceive(Context c,Intent i){SharedPreferences p=c.getSharedPreferences("counter",0);if(Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())&&p.getBoolean("boot",true)&&p.getBoolean("enabled",false)&&Settings.canDrawOverlays(c)){try{c.startForegroundService(new Intent(c,CounterService.class));}catch(Exception ignored){}}}}
