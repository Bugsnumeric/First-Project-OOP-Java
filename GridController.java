package Tema1;

import java.util.ArrayList;
import java.util.Set;

public class GridController {
	private boolean blackout;
	private double mW;
	private int nrTick;

	public void simuleazaTick(double factorSoare, double factorVant, ArrayList<ComponentaRetea> componentaRetea, Set<String> tipuriConsumatori, ArrayList<String> decuplati, ArrayList<String> evenimente) {
		nrTick++;
		seteazaAlimentare(componentaRetea, tipuriConsumatori);
		double productieTotala = productieTotala(componentaRetea, factorSoare, factorVant);
		double cerereTotala = cerereTotala(componentaRetea, tipuriConsumatori);
		calculBalansare(componentaRetea, productieTotala, cerereTotala, decuplati, evenimente);

		for (ComponentaRetea comp : componentaRetea) {
			if (comp instanceof Baterie) {
				mW += ((Baterie) comp).getEnergieStocata();
			}
		}

		System.out.printf("TICK: Productie %.2f, Cerere %.2f. Baterii: %.2f MW. Decuplati: ", productieTotala, cerereTotala, mW);
		System.out.println(decuplati);
		mW = 0;
	}

	public void seteazaAlimentare(ArrayList<ComponentaRetea> componentaRetea, Set<String> tipuriConsumatori) {
		for (ComponentaRetea comp : componentaRetea) {
			if (comp instanceof ConsumatorEnergie) {
				//downcasting explicit
				if (tipuriConsumatori.contains(comp.getTip())) {
					ConsumatorEnergie consumatorEnergie = (ConsumatorEnergie) comp;
					consumatorEnergie.cupleazaLaRetea();
				}
			}
		}
	}

	public double productieTotala(ArrayList<ComponentaRetea> componentaRetea, double factorSoare, double factorVant) {
		double total = 0;

		for (ComponentaRetea comp : componentaRetea) {
			if (comp.getStatusOperational()) {
				if (comp instanceof PanouSolar) {
					total += ((PanouSolar) comp).calculeazaProductie(factorSoare);
				} else if (comp instanceof TurbinaEoliana) {
					total += ((TurbinaEoliana) comp).calculeazaProductie(factorVant);
				} else if (comp instanceof ReactorNuclear) {
					//nu conteaza ce factor pun ca parametru
					total += ((ReactorNuclear) comp).calculeazaProductie(factorSoare);
				}
			}
		}
		return total;
	}

	public double cerereTotala(ArrayList<ComponentaRetea> componentaRetea, Set<String> tipuriConsumatori) {
		double total = 0;
		for (ComponentaRetea comp : componentaRetea) {
			if (comp instanceof ConsumatorEnergie) {
				if (tipuriConsumatori.contains(comp.getTip()) && comp.getStatusOperational()) {
					total += ((ConsumatorEnergie) comp).getCerereEnergie();
				}
			}
		}
		return total;
	}

	public void calculBalansare(ArrayList<ComponentaRetea> componentaRetea, double productieTotal, double cerereTotal, ArrayList<String> decuplati, ArrayList<String> evenimente) {
		double delta = productieTotal - cerereTotal;

		if (delta > 0) {
			for (ComponentaRetea comp : componentaRetea) {
				if (comp instanceof Baterie && comp.getStatusOperational()) {
					Baterie baterie = (Baterie) comp;
					delta = baterie.incarca(delta);
				}
			}
			decuplati.clear();
		} else if (delta < 0) {
			double deficit = -delta;
			for (ComponentaRetea comp : componentaRetea) {
				if (comp instanceof Baterie && comp.getStatusOperational()) {
					Baterie baterie = (Baterie) comp;
					deficit = baterie.descarca(deficit);
				}
			}

			for (ComponentaRetea comp : componentaRetea) {
				if (comp instanceof ConsumatorEnergie) {
					if (((ConsumatorEnergie) comp).getPrioritate() > 1 && deficit > 0) {
						ConsumatorEnergie consumatorEnergie = (ConsumatorEnergie) comp;
						if (consumatorEnergie.getEsteAlimentat()) {
							deficit -= consumatorEnergie.getCerereCurenta();
							consumatorEnergie.decupleazaDeLaRetea();
							decuplati.add(consumatorEnergie.getId());
							StringBuilder sb = new StringBuilder();
							sb.append("Tick ").append(nrTick)
									.append(": Deficit - Decuplat ")
									.append(comp.getId());
							evenimente.add(sb.toString());
						}
					}
				}
			}

			if (deficit > 0) {
				blackout = true;
				StringBuilder sb = new StringBuilder();
				sb.append("Tick ").append(nrTick)
						.append(": BLACKOUT! SIMULARE OPRITA.");
				evenimente.add(sb.toString());
			}
		}
	}

	public boolean getBlackout() {
		return blackout;
	}

	public void setNrTick() {
		nrTick = 0;
	}
}
