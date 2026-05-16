package com.galxycardbby; // Pastikan ini sama dengan manifest

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class TokoActivity extends Activity {
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_toko);
		
		findViewById(R.id.btn_gacha).setOnClickListener(v -> {
			// Pastikan masterData di KartuDatabase tidak kosong
			if (KartuDatabase.masterData.isEmpty()) return;
			
			Object[] keys = KartuDatabase.masterData.keySet().toArray();
			String acak = (String) keys[new Random().nextInt(keys.length)];
			
			// Gunakan nama "GAME_DATA" agar sinkron dengan MainActivity
			SharedPreferences pref = getSharedPreferences("GAME_DATA", MODE_PRIVATE);
			Set<String> inv = new HashSet<>(pref.getStringSet("inventori", new HashSet<>()));
			inv.add(acak);
			pref.edit().putStringSet("inventori", inv).apply();
			
			TextView hasil = findViewById(R.id.txt_hasil_gacha);
			hasil.setText("Berhasil Mendapatkan: " + acak);
		});
	}
}