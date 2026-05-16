package com.galxycardbby;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.*;

public class BattleActivity extends Activity {
	LinearLayout areaTanganPemain, zonaMenangPemain, zonaKalahPemain, zonaMenangLawan, zonaKalahLawan;
	ImageView imgPemain, imgLawan, imgOsomPemainAktif, imgOsomLawan;
	TextView txtHPPemain, txtATKPemain, txtHPLawan;
	ProgressBar barHPPemain, barHPLawan;
	Button btnTextAir, btnTextApi, btnTextDaun;
	
	Kartu kartuPemain, kartuLawan;
	List<Kartu> dekPemain = new ArrayList<>(), tanganPemain = new ArrayList<>();
	String osomPemain = "", osomLawan = "";
	int hpPemainAktif, hpLawanAktif;
	boolean sudahBuka = false;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_battle);
		
		initViews();
		KartuDatabase.muatData();
		setupGame();
		
		// Listener Tombol Teks di Kanan
		btnTextAir.setOnClickListener(v -> aktifkanKartuOsom("AIR"));
		btnTextApi.setOnClickListener(v -> aktifkanKartuOsom("API"));
		btnTextDaun.setOnClickListener(v -> aktifkanKartuOsom("DAUN"));
		
		findViewById(R.id.btnBukaOsom).setOnClickListener(v -> bukaOsom());
		findViewById(R.id.btnSerang).setOnClickListener(v -> serang());
	}
	
	private void initViews() {
		areaTanganPemain = findViewById(R.id.areaTanganPemain);
		zonaMenangPemain = findViewById(R.id.zonaMenangPemain);
		zonaKalahPemain = findViewById(R.id.zonaKalahPemain);
		zonaMenangLawan = findViewById(R.id.zonaMenangLawan);
		zonaKalahLawan = findViewById(R.id.zonaKalahLawan);
		imgPemain = findViewById(R.id.imgPemain);
		imgLawan = findViewById(R.id.imgLawan);
		imgOsomPemainAktif = findViewById(R.id.imgOsomPemainAktif);
		imgOsomLawan = findViewById(R.id.imgOsomLawan);
		txtHPPemain = findViewById(R.id.txtHPPemain);
		txtATKPemain = findViewById(R.id.txtATKPemain);
		txtHPLawan = findViewById(R.id.txtHPLawan);
		barHPPemain = findViewById(R.id.barHPPemain);
		barHPLawan = findViewById(R.id.barHPLawan);
		btnTextAir = findViewById(R.id.btnTextAir);
		btnTextApi = findViewById(R.id.btnTextApi);
		btnTextDaun = findViewById(R.id.btnTextDaun);
	}
	
	private void aktifkanKartuOsom(String elemen) {
		if (sudahBuka) return;
		osomPemain = elemen;
		// Munculkan kartu osom tertutup di arena tengah
		imgOsomPemainAktif.setVisibility(View.VISIBLE);
		imgOsomPemainAktif.setImageResource(R.drawable.card_back);
		Toast.makeText(this, "Kartu Osom " + elemen + " siap diadu!", Toast.LENGTH_SHORT).show();
	}
	
	private void bukaOsom() {
		if (kartuPemain == null || osomPemain.isEmpty()) {
			Toast.makeText(this, "Pilih Karakter & Tekan Tombol Osom!", Toast.LENGTH_SHORT).show();
			return;
		}
		sudahBuka = true;
		imgPemain.setImageResource(kartuPemain.gambarId);
		imgLawan.setImageResource(kartuLawan.gambarId);
		
		// Buka kartu Osom Pemain sesuai pilihan tombol teks
		int pId = osomPemain.equals("AIR") ? R.drawable.tb_air : osomPemain.equals("API") ? R.drawable.tb_api : R.drawable.tb_daun;
		imgOsomPemainAktif.setImageResource(pId);
		
		// Buka kartu Osom Musuh
		imgOsomLawan.setVisibility(View.VISIBLE);
		int lId = osomLawan.equals("AIR") ? R.drawable.tb_air : osomLawan.equals("API") ? R.drawable.tb_api : R.drawable.tb_daun;
		imgOsomLawan.setImageResource(lId);
		
		int hasil = Kartu.aduOsom(osomPemain, osomLawan);
		if (hasil == 1) Toast.makeText(this, "HASIL: MENANG!", Toast.LENGTH_SHORT).show();
		else if (hasil == -1) Toast.makeText(this, "HASIL: KALAH!", Toast.LENGTH_SHORT).show();
		else Toast.makeText(this, "HASIL: SERI!", Toast.LENGTH_SHORT).show();
	}
	
	private void serang() {
		if (!sudahBuka) return;
		int hasil = Kartu.aduOsom(osomPemain, osomLawan);
		if (hasil == 1) { // Menang
			hpLawanAktif -= kartuPemain.atk;
			if (hpLawanAktif <= 0) {
				pindah(zonaMenangPemain, kartuPemain, true);
				pindah(zonaKalahLawan, kartuLawan, false);
				resetArena();
				setupMusuh();
			}
			} else if (hasil == -1) { // Kalah
			hpPemainAktif -= kartuLawan.atk;
			if (hpPemainAktif <= 0) {
				pindah(zonaKalahPemain, kartuPemain, false);
				pindah(zonaMenangLawan, kartuLawan, true);
				tanganPemain.remove(kartuPemain);
				resetArena();
				isiTangan();
			}
		}
		
		if (hpLawanAktif > 0 && hpPemainAktif > 0) {
			resetPutaranOsom();
		}
		refreshStatus();
	}
	
	private void resetArena() {
		kartuPemain = null;
		imgPemain.setImageResource(0);
		imgLawan.setImageResource(0);
		txtHPPemain.setText(""); txtHPLawan.setText("");
		barHPPemain.setProgress(0); barHPLawan.setProgress(0);
		resetPutaranOsom();
	}
	
	private void resetPutaranOsom() {
		sudahBuka = false;
		osomPemain = "";
		osomLawan = new String[]{"AIR", "API", "DAUN"}[new Random().nextInt(3)];
		imgOsomPemainAktif.setVisibility(View.INVISIBLE);
		imgOsomLawan.setVisibility(View.INVISIBLE);
	}
	
	private void setupGame() {
		dekPemain.clear();
		for (Kartu k : KartuDatabase.masterData.values()) if (k != null && !k.jenis.equals("OSOM")) dekPemain.add(k);
		Collections.shuffle(dekPemain);
		isiTangan();
		setupMusuh();
	}
	
	private void isiTangan() {
		while (tanganPemain.size() < 3 && dekPemain.size() > 0) tanganPemain.add(dekPemain.remove(0));
		areaTanganPemain.removeAllViews();
		for (final Kartu k : tanganPemain) {
			ImageView iv = new ImageView(this);
			iv.setImageResource(k.gambarId);
			iv.setLayoutParams(new LinearLayout.LayoutParams(180, 250));
			iv.setOnClickListener(v -> {
				if (sudahBuka) return;
				kartuPemain = k;
				hpPemainAktif = k.hp;
				imgPemain.setImageResource(R.drawable.card_back);
				refreshStatus();
			});
			areaTanganPemain.addView(iv);
		}
	}
	
	private void setupMusuh() {
		List<Kartu> pool = new ArrayList<>(KartuDatabase.masterData.values());
		kartuLawan = pool.get(new Random().nextInt(pool.size()));
		hpLawanAktif = kartuLawan.hp;
		osomLawan = new String[]{"AIR", "API", "DAUN"}[new Random().nextInt(3)];
		imgLawan.setImageResource(R.drawable.card_back);
		refreshStatus();
	}
	
	private void refreshStatus() {
		if (kartuPemain != null) {
			txtHPPemain.setText("HP " + hpPemainAktif);
			txtATKPemain.setText("ATK " + kartuPemain.atk);
			barHPPemain.setMax(kartuPemain.hp);
			barHPPemain.setProgress(hpPemainAktif);
		}
		if (kartuLawan != null) {
			txtHPLawan.setText("HP " + hpLawanAktif);
			barHPLawan.setMax(kartuLawan.hp);
			barHPLawan.setProgress(hpLawanAktif);
		}
	}
	
	private void pindah(LinearLayout z, Kartu k, boolean b) {
		ImageView iv = new ImageView(this);
		iv.setImageResource(b ? k.gambarId : R.drawable.card_back);
		iv.setLayoutParams(new LinearLayout.LayoutParams(120, 160));
		z.addView(iv);
	}
}