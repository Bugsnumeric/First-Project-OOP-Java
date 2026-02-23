package Tema1;

public class Baterie extends ComponentaRetea {
	private double capacitateMaxima;
	private double energieStocata;

	public Baterie(String id, double capacitateMaxima) {
		this.setId(id);
		this.capacitateMaxima = capacitateMaxima;
	}

	public double getEnergieStocata() {
		return energieStocata;
	}

	public double incarca(double energieDisponibila) {
		if (energieDisponibila <= capacitateMaxima) {
			energieStocata += energieDisponibila;
			energieDisponibila = 0;
		} else {
			energieStocata = capacitateMaxima;
			energieDisponibila -= capacitateMaxima;
		}

		return energieDisponibila;
	}

	public double descarca(double energieCeruta) {
		double res = energieStocata - energieCeruta;

		if (res >= 0) {
			energieStocata -= energieCeruta;
			energieCeruta = 0;
		} else {
			energieCeruta -=  energieStocata;
			energieStocata = 0;
		}

		return energieCeruta;
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getEnergieStocata());
		String maximFormatata = String.format("%.2f", capacitateMaxima);

		if (this.getStatusOperational()) {
			return "Baterie " + this.getId() + " - Stocare: " + cerereFormatata + "/" + maximFormatata
					+ " - Status: Operational";
		} else {
			return "Baterie " + this.getId() + " - Stocare: " + cerereFormatata + "/" + maximFormatata
					+ " - Status: Defect";
		}
	}
}
