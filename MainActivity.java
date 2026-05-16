package com.galxycardbby;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends Activity {
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		KartuDatabase.muatData();
		
		findViewById(R.id.btn_battle).setOnClickListener(v -> {
			String[] mode = {"VS COM", "Multiplayer Bluetooth"};
			new AlertDialog.Builder(this)
			.setTitle("Pilih Mode Battle")
			.setItems(mode, (dialog, which) -> {
				Intent i = new Intent(this, BattleActivity.class);
				i.putExtra("mode", which == 0 ? "COM" : "BLUETOOTH");
				startActivity(i);
			}).show();
		});
		
		findViewById(R.id.btn_toko).setOnClickListener(v -> startActivity(new Intent(this, TokoActivity.class)));
		findViewById(R.id.btn_deck).setOnClickListener(v -> startActivity(new Intent(this, DeckActivity.class)));
		findViewById(R.id.btn_about).setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
	}
}