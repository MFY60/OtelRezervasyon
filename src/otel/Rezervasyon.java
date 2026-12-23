package otel;

// Bir müşteri ile bir odayı birbirine bağlayan sınıf
public class Rezervasyon {

	// Tüm rezervasyonlar için ortak sayaç (sınıf değişkeni)
	private static int sayac = 0;

	private int rezervasyonNo;
	private Musteri musteri;
	private Oda oda;
	private String girisTarihi;
	private int geceSayisi;

	// Her yeni rezervasyonda sayaç bir artar ve rezervasyon numarası olur
	public Rezervasyon(Musteri musteri, Oda oda, String girisTarihi, int geceSayisi) {
		sayac++;
		rezervasyonNo = sayac;
		this.musteri = musteri;
		this.oda = oda;
		this.girisTarihi = girisTarihi;
		this.geceSayisi = geceSayisi;
	}

	// Toplam ücret = odanın gecelik fiyatı x gece sayısı
	public double getToplamUcret() {
		return oda.getGeceFiyati() * geceSayisi;
	}

	// Rezervasyon bilgilerini tek satırlık yazı olarak döndürür
	public String getBilgi() {
		return rezervasyonNo + " - Oda " + oda.getOdaNo() + " - " + musteri.getBilgi()
				+ " - " + girisTarihi + " - " + geceSayisi + " gece - " + getToplamUcret() + " TL";
	}
}
