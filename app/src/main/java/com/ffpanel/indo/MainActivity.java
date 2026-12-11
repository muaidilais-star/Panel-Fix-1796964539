package com.ffpanel.indo;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import rikka.shizuku.Shizuku;
import rikka.shizuku.Shell;

public class MainActivity extends Activity {
    private static final int SHIZUKU_PERMISSION_REQUEST_CODE = 123;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.parseColor("#121212"));
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(50, 50, 50, 50);

        TextView title = new TextView(this);
        title.setText("PANEL FF INDO");
        title.setTextColor(Color.parseColor("#00FF88"));
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 80);
        layout.addView(title);

        Button btnInject = new Button(this);
        btnInject.setText("INJEKSI FILE (SHIZUKU)");
        styleButton(btnInject, "#FF5555");
        btnInject.setOnClickListener(v -> injectWithShizuku());
        
        Button btnFloat = new Button(this);
        btnFloat.setText("BUKA PANEL MELAYANG");
        styleButton(btnFloat, "#5555FF");
        btnFloat.setOnClickListener(v -> checkOverlay());

        layout.addView(btnInject);
        layout.addView(btnFloat);
        setContentView(layout);
    }

    private void styleButton(Button btn, String colorHex) {
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(30);
        shape.setColor(Color.parseColor(colorHex));
        btn.setBackground(shape);
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(16);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 20, 0, 20);
        btn.setLayoutParams(params);
        btn.setPadding(0, 30, 0, 30);
    }

    private void injectWithShizuku() {
        if (Shizuku.isPreV11() || Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
            executeShellCommand();
        } else if (Shizuku.shouldShowRequestPermissionRationale()) {
            Toast.makeText(this, "Butuh izin Shizuku!", Toast.LENGTH_SHORT).show();
        } else {
            Shizuku.requestPermission(SHIZUKU_PERMISSION_REQUEST_CODE);
        }
    }
    
    private final Shizuku.OnRequestPermissionResultListener mRequestPermissionResultListener = (requestCode, grantResult) -> {
        if (requestCode == SHIZUKU_PERMISSION_REQUEST_CODE) {
            if (grantResult == PackageManager.PERMISSION_GRANTED) {
                executeShellCommand();
            } else {
                Toast.makeText(this, "Izin Shizuku ditolak!", Toast.LENGTH_SHORT).show();
            }
        }
    };

    private void executeShellCommand() {
        try {
            String cmd = "mkdir -p /sdcard/Android/data/com.dts.freefireth/files && echo '{\"aimbot\":true, \"esp\":true}' > /sdcard/Android/data/com.dts.freefireth/files/proxyConfig.json";
            Shell.Result result = Shell.cmd(cmd).exec();
            if (result.isSuccessful()) {
                Toast.makeText(this, "Berhasil Injeksi File pakai Shizuku!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Gagal Injeksi (Shell Error)", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void checkOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
        } else {
            startService(new Intent(this, FloatingService.class));
            Toast.makeText(this, "Panel Melayang Aktif! (Geser Judulnya)", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Shizuku.addRequestPermissionResultListener(mRequestPermissionResultListener);
    }

    @Override
    protected void onPause() {
        super.onPause();
        Shizuku.removeRequestPermissionResultListener(mRequestPermissionResultListener);
    }
}
