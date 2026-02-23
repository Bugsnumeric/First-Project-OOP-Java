package Tema1;

public class ReactorNuclear extends ProducatorEnergie {
	public ReactorNuclear(String id, double putereMaxima) {
		super(id, putereMaxima);
		this.setStatusOperational(true);
	}

	public double calculeazaProductie(double factorExtern) {
		if (this.getStatusOperational()) {
			return this.getPutereMaxima();
		}

		return 0;
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getPutereMaxima());

		if (this.getStatusOperational()) {
			return super.toString() + this.getId() + " (ReactorNuclear) - PutereBaza: " + cerereFormatata
					+ " - Status: Operational";
		} else {
			return super.toString() + this.getId() + " (ReactorNuclear) - PutereBaza: " + cerereFormatata
					+ " - Status: Defect";
		}
	}
}
