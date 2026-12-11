package com.ffpanel.indo;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.FileWriter;

public class MainActivity extends Activity {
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
        btnInject.setText("INJEKSI FILE (PROXY)");
        styleButton(btnInject, "#FF5555");
        btnInject.setOnClickListener(v -> injectFiles());
        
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

    private void injectFiles() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                Toast.makeText(this, "Izinkan akses semua file dulu!", Toast.LENGTH_LONG).show();
                return;
            }
        }
        try {
            File ffDir = new File(Environment.getExternalStorageDirectory(), "Android/data/com.dts.freefireth/files");
            if (!ffDir.exists()) ffDir.mkdirs();
            File config = new File(ffDir, "proxyConfig.json");
            FileWriter writer = new FileWriter(config);
            writer.write("{\"aimbot\":true, \"esp\":true}");
            writer.close();
            Toast.makeText(this, "Berhasil Injeksi File ke FF!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Gagal (Android 11+ batasi akses)", Toast.LENGTH_LONG).show();
        }
    }

    private void checkOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
        } else {
            startService(new Intent(this, FloatingService.class));
            Toast.makeText(this, "Panel Melayang Aktif! (Bisa Digeser)", Toast.LENGTH_SHORT).show();
        }
    }
}
