package com.vorax.crash;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView status;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(8,12,20));
        getWindow().setNavigationBarColor(Color.rgb(8,12,20));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(dp(22), dp(36), dp(22), dp(22));
        page.setBackgroundColor(Color.rgb(8,12,20));

        TextView brand = new TextView(this);
        brand.setText("VORAX CRASH");
        brand.setTextColor(Color.WHITE); brand.setTextSize(28); brand.setGravity(Gravity.CENTER);
        brand.setLetterSpacing(.12f);
        page.addView(brand, new LinearLayout.LayoutParams(-1, dp(58)));

        TextView subtitle = new TextView(this);
        subtitle.setText("CRASH ANALYSIS PANEL");
        subtitle.setTextColor(Color.rgb(0,220,150)); subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER); subtitle.setLetterSpacing(.18f);
        page.addView(subtitle, new LinearLayout.LayoutParams(-1, dp(28)));

        TextView panel = new TextView(this);
        panel.setText("مركز التحليل\n\nلا توجد جولة متصلة حالياً\n\nهذا الإصدار تجريبي لواجهة التطبيق. لا يقدم نتائج مضمونة للجولات القادمة.");
        panel.setTextColor(Color.WHITE); panel.setTextSize(16);
        panel.setGravity(Gravity.CENTER); panel.setPadding(dp(16),dp(24),dp(16),dp(24));
        panel.setBackgroundColor(Color.rgb(20,28,40));
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1, dp(210));
        pp.topMargin = dp(34); page.addView(panel, pp);

        status = new TextView(this);
        status.setText("الحالة: جاهز");
        status.setTextColor(Color.rgb(0,220,150)); status.setTextSize(14);
        status.setGravity(Gravity.CENTER);
        page.addView(status, new LinearLayout.LayoutParams(-1, dp(54)));

        Button overlay = new Button(this);
        overlay.setText("تفعيل النافذة العائمة");
        page.addView(overlay, new LinearLayout.LayoutParams(-1, dp(54)));
        overlay.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
                startActivity(i);
            } else {
                startService(new Intent(this, OverlayService.class));
                status.setText("الحالة: النافذة العائمة مفعّلة");
            }
        });

        Button stop = new Button(this);
        stop.setText("إيقاف النافذة العائمة");
        page.addView(stop, new LinearLayout.LayoutParams(-1, dp(54)));
        stop.setOnClickListener(v -> {
            stopService(new Intent(this, OverlayService.class));
            status.setText("الحالة: تم إيقاف النافذة");
        });
        setContentView(page);
    }
    @Override protected void onResume() {
        super.onResume();
        if (status != null && Settings.canDrawOverlays(this)) status.setText("الحالة: جاهز");
    }
}
