package otel;

// Rezervasyon yapan müşterinin bilgilerini tutan sınıf
public class Musteri {

	private String adSoyad;
	private String telefon;

	public Musteri(String adSoyad, String telefon) {
		this.adSoyad = adSoyad;
		this.telefon = telefon;
	}

	// Müşteri bilgilerini tek satırlık yazı olarak döndürür
	public String getBilgi() {
		return adSoyad + " (" + telefon + ")";
	}
}
