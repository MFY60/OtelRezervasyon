package otel;

// Odaları ve rezervasyonları yöneten sınıf
public class Otel {

	// 2026 ve 2027 yıllarındaki toplam gün sayısı
	private static final int GUN_SAYISI = 730;

	private String ad;
	private Oda[] odalar;

	// Rezervasyonlar dizide baştan itibaren sırayla tutulur.
	// Dizinin kaç elemanının dolu olduğunu rezervasyonSayisi gösterir.
	private Rezervasyon[] rezervasyonlar;
	private int rezervasyonSayisi;

	public Otel(String ad) {
		this.ad = ad;

		odalar = new Oda[6];
		odalar[0] = new Oda(101, "Tek Kişilik", 1000);
		odalar[1] = new Oda(102, "Tek Kişilik", 1000);
		odalar[2] = new Oda(201, "Çift Kişilik", 1500);
		odalar[3] = new Oda(202, "Çift Kişilik", 1500);
		odalar[4] = new Oda(301, "Aile Odası", 2000);
		odalar[5] = new Oda(302, "Aile Odası", 2000);

		// Bir odaya aynı gün en fazla bir giriş yapılabildiği için bu dizi dolmaz
		rezervasyonlar = new Rezervasyon[odalar.length * GUN_SAYISI];
		rezervasyonSayisi = 0;
	}

	public String getAd() {
		return ad;
	}

	public Oda[] getOdalar() {
		return odalar;
	}

	public int getRezervasyonSayisi() {
		return rezervasyonSayisi;
	}

	public Rezervasyon getRezervasyon(int sira) {
		return rezervasyonlar[sira];
	}

	// Oda verilen tarihlerde boşsa true döndürür
	public boolean odaBosMu(int odaSirasi, int girisGunu, int geceSayisi) {
		int odaNo = odalar[odaSirasi].getOdaNo();
		for (int i = 0; i < rezervasyonSayisi; i++) {
			if (rezervasyonlar[i].getOda().getOdaNo() == odaNo
					&& rezervasyonlar[i].cakisiyorMu(girisGunu, geceSayisi)) {
				return false;
			}
		}
		return true;
	}

	// Oda o tarihlerde boşsa rezervasyon yapar ve true döndürür, doluysa false döndürür
	public boolean rezervasyonYap(int odaSirasi, Musteri musteri, String girisTarihi, int girisGunu, int geceSayisi) {
		if (!odaBosMu(odaSirasi, girisGunu, geceSayisi)) {
			return false;
		}
		rezervasyonlar[rezervasyonSayisi] = new Rezervasyon(musteri, odalar[odaSirasi], girisTarihi, girisGunu,
				geceSayisi);
		rezervasyonSayisi++;
		return true;
	}

	// Sırası verilen rezervasyonu siler, öyle bir rezervasyon yoksa false döndürür
	public boolean rezervasyonIptalEt(int sira) {
		if (sira < 0 || sira >= rezervasyonSayisi) {
			return false;
		}
		// Silinen rezervasyondan sonrakileri birer sıra öne kaydırıyoruz
		for (int i = sira; i < rezervasyonSayisi - 1; i++) {
			rezervasyonlar[i] = rezervasyonlar[i + 1];
		}
		rezervasyonSayisi--;
		rezervasyonlar[rezervasyonSayisi] = null;
		return true;
	}

	// Bütün odaları, verilen tarihlerdeki durumlarıyla alt alta yazı olarak döndürür
	public String getOdaListesi(int girisGunu, int geceSayisi) {
		String liste = "";
		for (int i = 0; i < odalar.length; i++) {
			String durum;
			if (odaBosMu(i, girisGunu, geceSayisi)) {
				durum = "BOŞ";
			} else {
				durum = "DOLU";
			}
			liste += odalar[i].getBilgi() + " - " + durum + "\n";
		}
		return liste;
	}

	// Yapılmış rezervasyonları alt alta yazı olarak döndürür
	public String getRezervasyonListesi() {
		if (rezervasyonSayisi == 0) {
			return "Henüz rezervasyon yok.";
		}
		String liste = "";
		for (int i = 0; i < rezervasyonSayisi; i++) {
			liste += rezervasyonlar[i].getBilgi() + "\n";
		}
		return liste;
	}
}
