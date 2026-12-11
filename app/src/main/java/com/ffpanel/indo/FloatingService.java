package com.ffpanel.indo;
import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

public class FloatingService extends Service {
    private WindowManager wm;
    private LinearLayout menu;
    private WindowManager.LayoutParams lp;
    private float initialX, initialY;
    private int initialTouchX, initialTouchY;

    @Override
    public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(20);
        shape.setColor(Color.parseColor("#EE1A1A1A"));
        shape.setStroke(3, Color.parseColor("#00FF88"));
        menu.setBackground(shape);
        menu.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("PANEL FF INDO");
        title.setTextColor(Color.GREEN);
        title.setTextSize(18);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 20);
        
        title.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        initialX = lp.x;
                        initialY = lp.y;
                        initialTouchX = (int) event.getRawX();
                        initialTouchY = (int) event.getRawY();
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        lp.x = (int) (initialX + (event.getRawX() - initialTouchX));
                        lp.y = (int) (initialY + (event.getRawY() - initialTouchY));
                        wm.updateViewLayout(menu, lp);
                        return true;
                }
                return false;
            }
        });

        menu.addView(title);

        addSwitch("HS Kepala", true);
        addSwitch("ESP Kotak", false);
        addSwitch("ESP Darah", false);

        lp = new WindowManager.LayoutParams(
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
        s.setPadding(0, 10, 0, 10);
        menu.addView(s);
    }

    @Override
    public IBinder onBind(Intent intent) { return null; }
}
