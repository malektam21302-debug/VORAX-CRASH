package com.vorax.crash;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {
    private WindowManager wm;
    private android.view.View overlay;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    @Override public void onCreate() {
        super.onCreate();
        wm = (WindowManager)getSystemService(WINDOW_SERVICE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(14),dp(10),dp(14),dp(10));
        box.setBackgroundColor(Color.rgb(16,24,36));
        TextView title = new TextView(this);
        title.setText("VORAX CRASH  •  LIVE PANEL");
        title.setTextColor(Color.rgb(0,220,150)); title.setTextSize(12);
        box.addView(title);
        TextView body = new TextView(this);
        body.setText("بانتظار بيانات الجولة\nلا توجد إشارة موثوقة حالياً");
        body.setTextColor(Color.WHITE); body.setTextSize(14);
        body.setPadding(0,dp(8),0,0); box.addView(body);
        overlay = box;
        int type = android.os.Build.VERSION.SDK_INT >= 26 ?
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY :
            WindowManager.LayoutParams.TYPE_PHONE;
        WindowManager.LayoutParams p = new WindowManager.LayoutParams(
            dp(260), WindowManager.LayoutParams.WRAP_CONTENT, type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT);
        p.gravity = Gravity.TOP | Gravity.END; p.x = dp(12); p.y = dp(100);
        wm.addView(overlay, p);
    }
    @Override public int onStartCommand(Intent i, int f, int id) { return START_STICKY; }
    @Override public void onDestroy() {
        if (wm != null && overlay != null) { try { wm.removeView(overlay); } catch(Exception ignored) {} }
        overlay = null; super.onDestroy();
    }
    @Override public IBinder onBind(Intent i) { return null; }
}
