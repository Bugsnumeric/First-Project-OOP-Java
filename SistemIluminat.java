package Tema1;

public class SistemIluminat extends ConsumatorEnergie {
	public SistemIluminat(String id, double cerereEnergie, String tip) {
		super(id, cerereEnergie, tip);
		this.setPrioritate(3);
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getCerereEnergie());

		if (this.getEsteAlimentat()) {
			return super.toString() + this.getId() + " (SistemIluminat) - Cerere: " + cerereFormatata
					+ " - Prioritate: "  + this.getPrioritate() + " - Status: Alimentat";
		} else {
			return super.toString() + this.getId() + " (SistemIluminat) - Cerere: " + cerereFormatata
					+ " - Prioritate: "  + this.getPrioritate() + " - Status: Decuplat";
		}
	}
}
