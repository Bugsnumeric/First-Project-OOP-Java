package Tema1;

public abstract class ConsumatorEnergie extends ComponentaRetea implements Comparable<ComponentaRetea>{
	private double cerereEnergie;
	private int prioritate;
	private boolean esteAlimentat;

	public ConsumatorEnergie(String id, double cerereEnergie, String tip) {
		this.setId(id);
		this.setTip(tip);
		this.cerereEnergie = cerereEnergie;
		this.esteAlimentat = true;
		this.setStatusOperational(true);
	}

	public double getCerereCurenta() {
		if (this.esteAlimentat) {
			return this.cerereEnergie;
		}

		return 0;
	}

	public double getCerereEnergie() {
		return this.cerereEnergie;
	}

	public void cupleazaLaRetea() {
		this.esteAlimentat = true;
	}

	public void decupleazaDeLaRetea() {
		this.esteAlimentat = false;
	}

	public void setPrioritate(int prioritate) {
		this.prioritate = prioritate;
	}

	public int getPrioritate() {
		return this.prioritate;
	}

	public boolean getEsteAlimentat() {
		return this.esteAlimentat;
	}

	public int compareTo(ComponentaRetea o) {
		if (o instanceof ConsumatorEnergie) {
			ConsumatorEnergie c = (ConsumatorEnergie) o;
			return c.getPrioritate() - this.getPrioritate();
		}

		return 0;
	}

	public String toString() {
		return "Consumator ";
	}
}
