package Tema1;

public abstract class ProducatorEnergie extends ComponentaRetea {
	private double putereMaxima;
	public abstract double calculeazaProductie(double factorExtern);

	public ProducatorEnergie(String id, double putereMaxima) {
		setId(id);
		this.putereMaxima = putereMaxima;
	}

	public double getPutereMaxima() {
		return putereMaxima;
	}

	public void setPutereMaxima(double putereMaxima) {
		this.putereMaxima = putereMaxima;
	}

	public String toString() {
		return "Producator ";
	}
}
