package com.galxycardbby;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.text.TextUtils;

public class DeckActivity extends Activity {
	
	private GridLayout gridKartu;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_deck);
		
		// Memuat data dari database kartu sebelum ditampilkan
		KartuDatabase.muatData();
		
		gridKartu = findViewById(R.id.grid_kartu);
		
		findViewById(R.id.btn_filter_all).setOnClickListener(v -> tampilkanKartu("SEMUA"));
		findViewById(R.id.btn_filter_galaxy).setOnClickListener(v -> tampilkanKartu("Pack TECHNO Breaker"));
		findViewById(R.id.btn_filter_villains).setOnClickListener(v -> tampilkanKartu("Pack TECHNO Breakers"));
		
		tampilkanKartu("SEMUA");
	}
	
	private void tampilkanKartu(String filter) {
		// Membersihkan grid sebelum mengisi ulang berdasarkan filter
		gridKartu.removeAllViews();
		
		int screenWidth = getResources().getDisplayMetrics().widthPixels;
		float density = getResources().getDisplayMetrics().density;
		
		// Konfigurasi jarak (Margin)
		int marginPx = (int) (5 * density);
		int paddingLayarPx = (int) (24 * density);
		int totalSpasi = paddingLayarPx + (marginPx * 6);
		
		// Kalkulasi ukuran kartu agar pas 3 kolom
		int lebarKartuFix = (screenWidth - totalSpasi) / 3;
		int tinggiGambarFix = (int) (lebarKartuFix * 1.4);
		
		for (String key : KartuDatabase.masterData.keySet()) {
			Kartu kartuData = KartuDatabase.masterData.get(key);
			
			if (filter.equals("SEMUA") || kartuData.pack.equalsIgnoreCase(filter)) {
				
				// 1. Membuat Container Utama untuk satu item kartu (Gambar + Teks)
				LinearLayout containerItem = new LinearLayout(this);
				containerItem.setOrientation(LinearLayout.VERTICAL);
				containerItem.setGravity(Gravity.CENTER_HORIZONTAL);
				
				// LayoutParams untuk Container di dalam GridLayout
				GridLayout.LayoutParams paramsGrid = new GridLayout.LayoutParams();
				paramsGrid.width = lebarKartuFix;
				paramsGrid.height = GridLayout.LayoutParams.WRAP_CONTENT;
				paramsGrid.setMargins(marginPx, marginPx, marginPx, marginPx);
				containerItem.setLayoutParams(paramsGrid);
				
				// 2. Membuat ImageView untuk Gambar Kartu
				ImageView gambarKartu = new ImageView(this);
				LinearLayout.LayoutParams paramsGambar = new LinearLayout.LayoutParams(
				lebarKartuFix,
				tinggiGambarFix
				);
				gambarKartu.setLayoutParams(paramsGambar);
				
				int resourceId = getResources().getIdentifier(key, "drawable", getPackageName());
				if (resourceId != 0) {
					gambarKartu.setImageResource(resourceId);
					} else {
					// Warna cadangan jika gambar tidak ditemukan
					gambarKartu.setBackgroundColor(Color.parseColor("#444444"));
				}
				gambarKartu.setScaleType(ImageView.ScaleType.FIT_XY);
				
				// 3. Membuat TextView untuk Nama Kartu
				TextView teksNama = new TextView(this);
				LinearLayout.LayoutParams paramsTeks = new LinearLayout.LayoutParams(
				LinearLayout.LayoutParams.MATCH_PARENT,
				LinearLayout.LayoutParams.WRAP_CONTENT
				);
				paramsTeks.topMargin = (int) (4 * density); // Jarak antara gambar dan teks
				
				teksNama.setLayoutParams(paramsTeks);
				teksNama.setText(kartuData.nama);
				teksNama.setTextColor(Color.WHITE);
				teksNama.setTextSize(10); // Ukuran teks dalam SP
				teksNama.setGravity(Gravity.CENTER);
				teksNama.setMaxLines(1); // Agar teks tidak turun ke bawah jika terlalu panjang
				teksNama.setEllipsize(TextUtils.TruncateAt.END); // Beri titik tiga (...) jika nama terlalu panjang
				
				// 4. Menyusun komponen: Gambar dan Teks dimasukkan ke Container
				containerItem.addView(gambarKartu);
				containerItem.addView(teksNama);
				
				// 5. Masukkan Container ke dalam Grid utama
				gridKartu.addView(containerItem);
			}
		}
	}
}