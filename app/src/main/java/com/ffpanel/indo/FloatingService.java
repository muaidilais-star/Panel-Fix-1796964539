package com.ffpanel.indo;
import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

public class FloatingService extends Service {
    private WindowManager wm;
    private LinearLayout menu;

    @Override
    public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setBackgroundColor(Color.parseColor("#DD111111"));
        menu.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("PANEL FF INDO");
        title.setTextColor(Color.GREEN);
        title.setTextSize(20);
        menu.addView(title);

        addSwitch("HS Kepala", true);
        addSwitch("ESP Kotak", false);
        addSwitch("ESP Darah", false);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START;
        lp.x = 100; lp.y = 200;
        wm.addView(menu, lp);
    }

    private void addSwitch(String text, boolean defaultState) {
        Switch s = new Switch(this);
        s.setText(text);
        s.setTextColor(Color.WHITE);
        s.setChecked(defaultState);
        menu.addView(s);
    }

    @Override
    public IBinder onBind(Intent intent) { return null; }
}
