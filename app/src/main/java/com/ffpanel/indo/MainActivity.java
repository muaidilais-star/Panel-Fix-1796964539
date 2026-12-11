package com.ffpanel.indo;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import java.io.File;
import java.io.FileWriter;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 50, 50, 50);

        Button btnInject = new Button(this);
        btnInject.setText("INJEKSI FILE (PROXY)");
        btnInject.setOnClickListener(v -> injectFiles());
        
        Button btnFloat = new Button(this);
        btnFloat.setText("BUKA PANEL MELAYANG");
        btnFloat.setOnClickListener(v -> checkOverlay());

        layout.addView(btnInject);
        layout.addView(btnFloat);
        setContentView(layout);
    }

    private void injectFiles() {
        try {
            File ffDir = new File(Environment.getExternalStorageDirectory(), "Android/data/com.dts.freefireth/files");
            if (!ffDir.exists()) ffDir.mkdirs();
            File config = new File(ffDir, "proxyConfig.json");
            FileWriter writer = new FileWriter(config);
            writer.write("{\"aimbot\":true, \"esp\":true}");
            writer.close();
            Toast.makeText(this, "Berhasil Injeksi File ke FF!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Gagal: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void checkOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
        } else {
            startService(new Intent(this, FloatingService.class));
            Toast.makeText(this, "Panel Melayang Aktif!", Toast.LENGTH_SHORT).show();
        }
    }
}
