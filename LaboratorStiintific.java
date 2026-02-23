package Tema1;

public class LaboratorStiintific extends ConsumatorEnergie {
	public LaboratorStiintific(String id, double cerereEnergie, String tip) {
		super(id, cerereEnergie, tip);
		this.setPrioritate(2);
	}

	public String toString() {
		String cerereFormatata = String.format("%.2f", this.getCerereEnergie());

		if (this.getEsteAlimentat()) {
			return super.toString() + this.getId() + " (LaboratorStiintific) - Cerere: " + cerereFormatata
					+ " - Prioritate: "  + this.getPrioritate() + " - Status: Alimentat";
		} else {
			return super.toString() + this.getId() + " (LaboratorStiintific) - Cerere: " + cerereFormatata
					+ " - Prioritate: "  + this.getPrioritate() + " - Status: Decuplat";
		}
	}
}
