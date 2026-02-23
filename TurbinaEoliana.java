package Tema1;

public class TurbinaEoliana extends ProducatorEnergie {
	public TurbinaEoliana(String id, double putereMaxima) {
		super(id, putereMaxima);
	}

	public double calculeazaProductie(double factorExtern) {
		return this.getPutereMaxima() * factorExtern;
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getPutereMaxima());

		if (this.getStatusOperational()) {
			return super.toString() + this.getId() + " (TurbinaEoliana) - PutereBaza: " + cerereFormatata
					+ " - Status: Operational";
		} else {
			return super.toString() + this.getId() + " (TurbinaEoliana) - PutereBaza: " + cerereFormatata
					+ " - Status: Defect";
		}
	}
}
