package com.galxycardbby;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DeckManager {
	public List<Kartu> tumpukanDeck = new ArrayList<>();
	public List<Kartu> kartuDiTangan = new ArrayList<>();
	public List<Kartu> zonKalah = new ArrayList<>();
	
	// Menambah kartu ke deck saat persiapan battle
	public void tambahKeDeck(Kartu kartu) {
		tumpukanDeck.add(kartu);
	}
	
	// Mengacak kartu
	public void kocokDeck() {
		Collections.shuffle(tumpukanDeck);
	}
	
	// LOGIKA UTAMA: Ambil kartu ke tangan (Maksimal 3, No Duplikat Berlebih)
	public void isiTanganOtomatis() {
		while (kartuDiTangan.size() < 3 && !tumpukanDeck.isEmpty()) {
			Kartu kartuDiambil = tumpukanDeck.remove(0); // Ambil kartu paling atas
			
			// Cek apakah di tangan sudah ada kartu yang sama
			boolean sudahAda = false;
			for (Kartu k : kartuDiTangan) {
				if (k.nama.equals(kartuDiambil.nama)) {
					sudahAda = true;
					break;
				}
			}
			
			if (sudahAda) {
				// Jika duplikat, masukkan ke zon kalah (sesuai aturan Anda: ambil 1 saja otomatis)
				zonKalah.add(kartuDiambil);
				} else {
				// Jika baru/beda, masukkan ke tangan
				kartuDiTangan.add(kartuDiambil);
			}
		}
	}
}