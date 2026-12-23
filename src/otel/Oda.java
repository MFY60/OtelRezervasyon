package otel;

// Oteldeki bir odanın bilgilerini tutan sınıf
public class Oda {

	private int odaNo;
	private String tip;
	private double geceFiyati;
	private boolean dolu;

	// Kurucu metot: yeni oluşturulan oda boş olarak başlar
	public Oda(int odaNo, String tip, double geceFiyati) {
		this.odaNo = odaNo;
		this.tip = tip;
		this.geceFiyati = geceFiyati;
		dolu = false;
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

	public boolean isDolu() {
		return dolu;
	}

	public void setDolu(boolean dolu) {
		this.dolu = dolu;
	}

	// Oda bilgilerini tek satırlık yazı olarak döndürür
	public String getBilgi() {
		String durum;
		if (dolu) {
			durum = "DOLU";
		} else {
			durum = "BOŞ";
		}
		return odaNo + " - " + tip + " - " + geceFiyati + " TL - " + durum;
	}
}
