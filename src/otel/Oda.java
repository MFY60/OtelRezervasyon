package otel;

// Oteldeki bir odanın bilgilerini tutan sınıf
public class Oda {

	private int odaNo;
	private String tip;
	private double geceFiyati;

	// Kurucu metot: odanın ilk bilgilerini verir
	public Oda(int odaNo, String tip, double geceFiyati) {
		this.odaNo = odaNo;
		this.tip = tip;
		this.geceFiyati = geceFiyati;
	}

	public int getOdaNo() {
		return odaNo;
	}

	public String getTip() {
		return tip;
	}

	public double getGeceFiyati() {
		return geceFiyati;
	}

	// Oda bilgilerini tek satırlık yazı olarak döndürür
	public String getBilgi() {
		return odaNo + " - " + tip + " - " + geceFiyati + " TL";
	}
}
