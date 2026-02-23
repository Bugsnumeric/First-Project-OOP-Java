package Tema1;

public class SistemSuportViata extends ConsumatorEnergie {
	public SistemSuportViata(String id, double cerereEnergie, String tip) {
		super(id, cerereEnergie, tip);
		this.setPrioritate(1);
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getCerereEnergie());

		if (this.getEsteAlimentat()) {
			return super.toString() + this.getId() + " (SistemSuportViata) - Cerere: " + cerereFormatata
					+ " - Prioritate: "  + this.getPrioritate() + " - Status: Alimentat";
		} else {
			return super.toString() + this.getId() + " (SistemSuportViata) - Cerere: " + cerereFormatata
					+ " - Prioritate: "  + this.getPrioritate() + " - Status: Decuplat";
		}
	}
}
