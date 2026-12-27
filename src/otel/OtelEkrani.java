package otel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

// Kullanıcının gördüğü pencereyi oluşturan sınıf
public class OtelEkrani {

	// Ocak'tan Aralık'a kadar ayların gün sayıları (2026 ve 2027'de Şubat 28 gündür)
	private static final int[] AY_GUNLERI = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
	private static final int ILK_YIL = 2026;
	private static final int EN_FAZLA_GECE = 14;

	private Otel otel;

	private JFrame pencere;
	private JTextField adSoyadKutusu;
	private JTextField telefonKutusu;
	private JComboBox<String> odaKutusu;
	private JComboBox<String> gunKutusu;
	private JComboBox<String> ayKutusu;
	private JComboBox<String> yilKutusu;
	private JComboBox<String> geceKutusu;
	private JComboBox<String> rezervasyonKutusu;
	private JButton rezervasyonButonu;
	private JButton iptalButonu;
	private JTextArea odaAlani;
	private JTextArea rezervasyonAlani;

	public OtelEkrani(Otel otel) {
		this.otel = otel;
		formuOlustur();
		kutulariDoldur();
		butonlariAyarla();
		listeleriYenile();
		pencere.setVisible(true);
	}

	// Pencereyi ve içindeki bileşenleri oluşturur
	private void formuOlustur() {
		pencere = new JFrame(otel.getAd() + " - Rezervasyon Sistemi");
		pencere.setSize(1060, 480);
		pencere.setLayout(null); // Bileşenlerin yerini setBounds ile biz veriyoruz
		pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		etiketEkle("Ad Soyad:", 20, 20, 100);
		adSoyadKutusu = new JTextField();
		adSoyadKutusu.setBounds(120, 20, 230, 30);
		pencere.add(adSoyadKutusu);

		etiketEkle("Telefon:", 20, 60, 100);
		telefonKutusu = new JTextField();
		telefonKutusu.setBounds(120, 60, 230, 30);
		pencere.add(telefonKutusu);

		etiketEkle("Oda:", 20, 100, 100);
		odaKutusu = new JComboBox<String>();
		odaKutusu.setBounds(120, 100, 230, 30);
		pencere.add(odaKutusu);

		etiketEkle("Giriş Tarihi:", 20, 140, 100);
		gunKutusu = new JComboBox<String>();
		gunKutusu.setBounds(120, 140, 70, 30);
		pencere.add(gunKutusu);
		ayKutusu = new JComboBox<String>();
		ayKutusu.setBounds(190, 140, 70, 30);
		pencere.add(ayKutusu);
		yilKutusu = new JComboBox<String>();
		yilKutusu.setBounds(260, 140, 90, 30);
		pencere.add(yilKutusu);

		etiketEkle("Gece Sayısı:", 20, 180, 100);
		geceKutusu = new JComboBox<String>();
		geceKutusu.setBounds(120, 180, 70, 30);
		pencere.add(geceKutusu);

		rezervasyonButonu = new JButton("Rezervasyon Yap");
		rezervasyonButonu.setBounds(120, 230, 230, 35);
		pencere.add(rezervasyonButonu);

		etiketEkle("Rezervasyon:", 20, 305, 100);
		rezervasyonKutusu = new JComboBox<String>();
		rezervasyonKutusu.setBounds(120, 305, 230, 30);
		pencere.add(rezervasyonKutusu);

		iptalButonu = new JButton("Rezervasyon İptal Et");
		iptalButonu.setBounds(120, 345, 230, 35);
		pencere.add(iptalButonu);

		etiketEkle("Odalar (seçilen tarihteki durumu):", 380, 20, 300);
		odaAlani = new JTextArea();
		odaAlani.setEditable(false);
		JScrollPane odaKaydirma = new JScrollPane(odaAlani);
		odaKaydirma.setBounds(380, 50, 650, 140);
		pencere.add(odaKaydirma);

		etiketEkle("Rezervasyonlar:", 380, 210, 300);
		rezervasyonAlani = new JTextArea();
		rezervasyonAlani.setEditable(false);
		JScrollPane rezervasyonKaydirma = new JScrollPane(rezervasyonAlani);
		rezervasyonKaydirma.setBounds(380, 240, 650, 180);
		pencere.add(rezervasyonKaydirma);
	}

	// Verilen konuma bir yazı (etiket) ekler
	private void etiketEkle(String yazi, int x, int y, int genislik) {
		JLabel etiket = new JLabel(yazi);
		etiket.setBounds(x, y, genislik, 30);
		pencere.add(etiket);
	}

	// Seçim kutularının içini döngülerle doldurur
	private void kutulariDoldur() {
		Oda[] odalar = otel.getOdalar();
		for (int i = 0; i < odalar.length; i++) {
			odaKutusu.addItem(odalar[i].getOdaNo() + " - " + odalar[i].getTip());
		}
		for (int gun = 1; gun <= 31; gun++) {
			gunKutusu.addItem("" + gun);
		}
		for (int ay = 1; ay <= AY_GUNLERI.length; ay++) {
			ayKutusu.addItem("" + ay);
		}
		yilKutusu.addItem("" + ILK_YIL);
		yilKutusu.addItem("" + (ILK_YIL + 1));
		yilKutusu.setSelectedIndex(1); // Başlangıçta 2027 seçili gelir
		for (int gece = 1; gece <= EN_FAZLA_GECE; gece++) {
			geceKutusu.addItem("" + gece);
		}
	}

	// Butonlara tıklanınca hangi metodun çalışacağını belirler
	private void butonlariAyarla() {
		rezervasyonButonu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rezervasyonYap();
			}
		});
		iptalButonu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rezervasyonIptalEt();
			}
		});

		// Tarih veya gece sayısı değişince odaların durumu yeniden yazılır
		ActionListener tarihDinleyici = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				odaListesiniYenile();
			}
		};
		gunKutusu.addActionListener(tarihDinleyici);
		ayKutusu.addActionListener(tarihDinleyici);
		yilKutusu.addActionListener(tarihDinleyici);
		geceKutusu.addActionListener(tarihDinleyici);
	}

	// Seçilen ayda seçilen gün varsa true döndürür (örneğin 31 Şubat için false)
	private boolean tarihGecerliMi() {
		int gun = gunKutusu.getSelectedIndex() + 1;
		return gun <= AY_GUNLERI[ayKutusu.getSelectedIndex()];
	}

	// Seçilen tarihin 1.1.2026'dan başlayarak kaçıncı gün olduğunu hesaplar.
	// Tarihleri karşılaştırmak için kullanılır, örneğin 1.1.2027 için 366 döndürür.
	private int girisGunuHesapla() {
		int toplam = yilKutusu.getSelectedIndex() * 365;
		for (int i = 0; i < ayKutusu.getSelectedIndex(); i++) {
			toplam += AY_GUNLERI[i];
		}
		return toplam + gunKutusu.getSelectedIndex() + 1;
	}

	// "Rezervasyon Yap" butonuna basılınca çalışır
	private void rezervasyonYap() {
		String adSoyad = adSoyadKutusu.getText();
		String telefon = telefonKutusu.getText();

		// getSelectedIndex() 0'dan başlar, bu yüzden gün, ay ve geceye 1 ekliyoruz
		int odaSirasi = odaKutusu.getSelectedIndex();
		int gun = gunKutusu.getSelectedIndex() + 1;
		int ay = ayKutusu.getSelectedIndex() + 1;
		int yil = ILK_YIL + yilKutusu.getSelectedIndex();
		int geceSayisi = geceKutusu.getSelectedIndex() + 1;

		if (adSoyad.isEmpty() || telefon.isEmpty()) {
			mesajGoster("Ad soyad ve telefon boş bırakılamaz.");
		} else if (!tarihGecerliMi()) {
			mesajGoster("Seçtiğiniz ayda " + gun + ". gün yoktur.");
		} else {
			Musteri musteri = new Musteri(adSoyad, telefon);
			String girisTarihi = gun + "." + ay + "." + yil;
			boolean yapildi = otel.rezervasyonYap(odaSirasi, musteri, girisTarihi, girisGunuHesapla(),
					geceSayisi);

			if (yapildi) {
				listeleriYenile();
				adSoyadKutusu.setText("");
				telefonKutusu.setText("");
				// Yeni rezervasyon dizinin son sırasındadır
				Rezervasyon yeni = otel.getRezervasyon(otel.getRezervasyonSayisi() - 1);
				mesajGoster("Rezervasyon yapıldı.\nToplam ücret: " + yeni.getToplamUcret() + " TL");
			} else {
				mesajGoster("Bu oda seçilen tarihlerde dolu.\nLütfen başka bir oda veya tarih seçiniz.");
			}
		}
	}

	// "Rezervasyon İptal Et" butonuna basılınca çalışır, kutuda seçili olan rezervasyonu siler
	private void rezervasyonIptalEt() {
		boolean iptalEdildi = otel.rezervasyonIptalEt(rezervasyonKutusu.getSelectedIndex());
		if (iptalEdildi) {
			listeleriYenile();
			mesajGoster("Rezervasyon iptal edildi.");
		} else {
			mesajGoster("İptal edilecek rezervasyon yok.");
		}
	}

	// Listeleri ve iptal için kullanılan rezervasyon kutusunu günceller
	private void listeleriYenile() {
		odaListesiniYenile();
		rezervasyonAlani.setText(otel.getRezervasyonListesi());

		rezervasyonKutusu.removeAllItems();
		for (int i = 0; i < otel.getRezervasyonSayisi(); i++) {
			rezervasyonKutusu.addItem(otel.getRezervasyon(i).getKisaBilgi());
		}
	}

	// Odaların seçilen tarihteki durumunu yazar
	private void odaListesiniYenile() {
		if (tarihGecerliMi()) {
			int geceSayisi = geceKutusu.getSelectedIndex() + 1;
			odaAlani.setText(otel.getOdaListesi(girisGunuHesapla(), geceSayisi));
		} else {
			odaAlani.setText("Seçilen tarih geçerli değil.");
		}
	}

	// Ekranda küçük bir mesaj penceresi açar
	private void mesajGoster(String mesaj) {
		JOptionPane.showMessageDialog(pencere, mesaj);
	}
}
