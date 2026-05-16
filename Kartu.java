package com.galxycardbby;

public class Kartu {
	public String id, nama, tier, efek, pack, jenis, subJenis;
	public int hp, atk, gambarId;
	public String syaratPernahDigunakan = "";
	public String syaratSedangAktif = "";
	
	public Kartu(String id, String nama, String tier, int hp, int atk, String efek, String pack, String jenis, String subJenis, int gambarId) {
		this.id = id;
		this.nama = nama;
		this.tier = tier;
		this.hp = hp;
		this.atk = atk;
		this.efek = efek;
		this.pack = pack;
		this.jenis = jenis;
		this.subJenis = subJenis;
		this.gambarId = gambarId;
	}
	
	public void setSyarat(String pernahPakai, String sedangAktif) {
		this.syaratPernahDigunakan = pernahPakai;
		this.syaratSedangAktif = sedangAktif;
	}
	
	// Logika Adu Osom: 1 = Pemain Menang, -1 = Lawan Menang, 0 = Seri
	public static int aduOsom(String p1, String p2) {
		if (p1.equals(p2)) return 0;
		if ((p1.equals("AIR") && p2.equals("API")) ||
		(p1.equals("API") && p2.equals("DAUN")) ||
		(p1.equals("DAUN") && p2.equals("AIR"))) {
			return 1;
		}
		return -1;
	}
}