package Tema1;

public class PanouSolar extends ProducatorEnergie {
	public PanouSolar(String id, double putereMaxima) {
		super(id, putereMaxima);
	}

	public double calculeazaProductie(double factorExtern) {
		return this.getPutereMaxima() * factorExtern;
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getPutereMaxima());

		if (this.getStatusOperational()) {
			return super.toString() + this.getId() + " (PanouSolar) - PutereBaza: " + cerereFormatata
					+ " - Status: Operational";
		} else {
			return super.toString() + this.getId() + " (PanouSolar) - PutereBaza: " + cerereFormatata
					+ " - Status: Defect";
		}
	}
}
