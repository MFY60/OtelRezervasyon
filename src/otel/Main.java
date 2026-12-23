package otel;

// Programın başladığı sınıf
public class Main {

	public static void main(String[] args) {
		Otel otel = new Otel("Papatya Otel");
		new OtelEkrani(otel);
	}
}
