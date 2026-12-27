package otel;

// Bir müşteri ile bir odayı birbirine bağlayan sınıf
public class Rezervasyon {

	// Tüm rezervasyonlar için ortak sayaç (sınıf değişkeni)
	private static int sayac = 0;

	private int rezervasyonNo;
	private Musteri musteri;
	private Oda oda;
	private String girisTarihi;
	private int girisGunu; // 1.1.2026'dan başlayarak kaçıncı gün olduğu
	private int geceSayisi;

	// Her yeni rezervasyonda sayaç bir artar ve rezervasyon numarası olur
	public Rezervasyon(Musteri musteri, Oda oda, String girisTarihi, int girisGunu, int geceSayisi) {
		sayac++;
		rezervasyonNo = sayac;
		this.musteri = musteri;
		this.oda = oda;
		this.girisTarihi = girisTarihi;
		this.girisGunu = girisGunu;
		this.geceSayisi = geceSayisi;
	}

	public Oda getOda() {
		return oda;
	}

	// Verilen tarihler bu rezervasyonun geceleriyle çakışıyorsa true döndürür.
	// Çıkış günü oda boşaldığı için aynı gün yeni giriş yapılabilir.
	public boolean cakisiyorMu(int yeniGirisGunu, int yeniGeceSayisi) {
		int cikisGunu = girisGunu + geceSayisi;
		int yeniCikisGunu = yeniGirisGunu + yeniGeceSayisi;
		return yeniGirisGunu < cikisGunu && girisGunu < yeniCikisGunu;
	}

	// Toplam ücret = odanın gecelik fiyatı x gece sayısı
	public double getToplamUcret() {
		return oda.getGeceFiyati() * geceSayisi;
	}

	// İptal kutusunda görünen kısa yazıyı döndürür
	public String getKisaBilgi() {
		return rezervasyonNo + " - Oda " + oda.getOdaNo() + " - " + girisTarihi;
	}

	// Rezervasyon bilgilerini tek satırlık yazı olarak döndürür
	public String getBilgi() {
		return rezervasyonNo + " - Oda " + oda.getOdaNo() + " - " + musteri.getBilgi()
				+ " - " + girisTarihi + " - " + geceSayisi + " gece - " + getToplamUcret() + " TL";
	}
}
