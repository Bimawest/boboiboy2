package com.galxycardbby;

import java.util.HashMap;

public class KartuDatabase {
	public static HashMap<String, Kartu> masterData = new HashMap<>();
	
	public static void muatData() {
		if (!masterData.isEmpty()) return;
		
		// Kartu Osom Dasar
		masterData.put("tb_air", new Kartu("3", "BoboiBoy Air", "Osom", 0, 0, "Menang lawan Api", "Pack 1", "OSOM", "AIR", R.drawable.tb_air));
		masterData.put("tb_api", new Kartu("5", "BoboiBoy Api", "Osom", 0, 0, "Menang lawan Daun", "Pack 1", "OSOM", "API", R.drawable.tb_api));
		masterData.put("tb_daun", new Kartu("4", "BoboiBoy Daun", "Osom", 0, 0, "Menang lawan Air", "Pack 1", "OSOM", "DAUN", R.drawable.tb_daun));
		
		// Kartu Bertanding
		masterData.put("tb_adudu1", new Kartu("6", "Adu du", "B", 120, 80, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_adudu1));
		masterData.put("tb_adudu2", new Kartu("7", "Adu du", "B", 140, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_adudu2));
		masterData.put("tb_ahmad_sobri", new Kartu("8", "Ahmad Sobri", "B", 80, 40, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_ahmad_sobri));
		masterData.put("tb_barbaerosak", new Kartu("9", "Barbaerosak", "C", 80, 60, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_barbaerosak));
		masterData.put("tb_boboiboy_ais", new Kartu("10", "BoboiBoy Ais", "B", 120, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_ais));
		masterData.put("tb_boboiboy_blaze", new Kartu("11", "Boboiboy Blaze", "B", 120, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_blaze));
		masterData.put("tb_boboiboy_duri", new Kartu("12", "Boboiboy Duri", "B", 100, 80, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_duri));
		masterData.put("tb_boboiboy_gempa1", new Kartu("13", "Boboiboy Gempa", "B", 140, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_gempa1));
		masterData.put("tb_boboiboy_gempa2", new Kartu("14", "Boboiboy Gempa", "B", 140, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_gempa2));
		masterData.put("tb_boboiboy_gempa3", new Kartu("15", "Boboiboy Gempa", "B", 140, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_gempa3));
		masterData.put("tb_boboiboy_halilintar1", new Kartu("16", "Boboiboy Halilintar", "B", 140, 120, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_halilintar1));
		masterData.put("tb_boboiboy_halilintar2", new Kartu("17", "Boboiboy Halilintar", "B", 140, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_halilintar2));
		masterData.put("tb_boboiboy_halilintar3", new Kartu("18", "Boboiboy Halilintar", "B", 140, 120, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_halilintar3));
		masterData.put("tb_boboiboy_solar", new Kartu("19", "Boboiboy Solar", "A", 140, 120, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_solar));
		masterData.put("tb_boboiboy_taufan", new Kartu("20", "Boboiboy Taufan", "B", 140, 100, "None", "Pack 1", "BIASA", "NONE", R.drawable.tb_boboiboy_taufan));
		
		
		// Kartu Bersyarat
		// gentar1
		Kartu gentar1 = new Kartu("1", "BoBoiBoy Gentar", "A", 240, 40, "ATK +160 setiap kali kalah osom", "Pack 1", "BERSYARAT", "NONE", R.drawable.tb_boboiboy_gentar1);
		gentar1.setSyarat("tb_boboiboy_halilintar1", "tb_boboiboy_gempa1");
		masterData.put("tb_boboiboy_gentar1", gentar1);
		//gentar2
		Kartu gentar2 = new Kartu("2", "BoBoiBoy Gentar", "A", 180, 220, "HP +60 setiap kali kalah ososm", "Pack 1", "BERSYARAT", "NONE", R.drawable.tb_boboiboy_gentar2);
		gentar2.setSyarat("tb_boboiboy_halilintar1", "tb_boboiboy_gempa1");
		masterData.put("tb_boboiboy_gentar2", gentar2);
		//maharaja reramos final form
		Kartu reramos = new Kartu("7", "Maharaja Reramos Final Form", "A", 220, 140, "efek kartu lawan tidak berkesan termasuk efek dari kartu sokong", "Pack 1", "BERSYARAT", "NONE", R.drawable.tb_maharaja_reramos_ff);
		reramos.setSyarat("tb_boboiboy_halilintar2", "tb_boboiboy_gempa2");
		masterData.put("tb_maharaja_reramos_ff", reramos);
	}
}