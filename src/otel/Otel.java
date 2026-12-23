package otel;

// Odaları ve rezervasyonları yöneten sınıf
public class Otel {

	private String ad;
	private Oda[] odalar;

	// odalar[0] odasının rezervasyonu rezervasyonlar[0] içinde tutulur.
	// Oda boşsa dizinin o elemanı null olur.
	private Rezervasyon[] rezervasyonlar;

	public Otel(String ad) {
		this.ad = ad;

		odalar = new Oda[6];
		odalar[0] = new Oda(101, "Tek Kişilik", 1000);
		odalar[1] = new Oda(102, "Tek Kişilik", 1000);
		odalar[2] = new Oda(201, "Çift Kişilik", 1500);
		odalar[3] = new Oda(202, "Çift Kişilik", 1500);
		odalar[4] = new Oda(301, "Aile Odası", 2000);
		odalar[5] = new Oda(302, "Aile Odası", 2000);

		rezervasyonlar = new Rezervasyon[odalar.length];
	}

	public String getAd() {
		return ad;
	}

	public Oda[] getOdalar() {
		return odalar;
	}

	public Rezervasyon getRezervasyon(int odaSirasi) {
		return rezervasyonlar[odaSirasi];
	}

	// Oda boşsa rezervasyon yapar ve true döndürür, doluysa false döndürür
	public boolean rezervasyonYap(int odaSirasi, Musteri musteri, String girisTarihi, int geceSayisi) {
		Oda oda = odalar[odaSirasi];
		if (oda.isDolu()) {
			return false;
		}
		rezervasyonlar[odaSirasi] = new Rezervasyon(musteri, oda, girisTarihi, geceSayisi);
		oda.setDolu(true);
		return true;
	}

	// Oda doluysa rezervasyonu siler ve true döndürür, boşsa false döndürür
	public boolean rezervasyonIptalEt(int odaSirasi) {
		Oda oda = odalar[odaSirasi];
		if (!oda.isDolu()) {
			return false;
		}
		rezervasyonlar[odaSirasi] = null;
		oda.setDolu(false);
		return true;
	}

	// Bütün odaları alt alta yazı olarak döndürür
	public String getOdaListesi() {
		String liste = "";
		for (int i = 0; i < odalar.length; i++) {
			liste += odalar[i].getBilgi() + "\n";
		}
		return liste;
	}

	// Yapılmış rezervasyonları alt alta yazı olarak döndürür
	public String getRezervasyonListesi() {
		String liste = "";
		for (int i = 0; i < rezervasyonlar.length; i++) {
			if (rezervasyonlar[i] != null) {
				liste += rezervasyonlar[i].getBilgi() + "\n";
			}
		}
		if (liste.isEmpty()) {
			liste = "Henüz rezervasyon yok.";
		}
		return liste;
	}
}
