package Tema1;

import java.io.*;
import java.util.*;

public class App {
    private Scanner scanner;
	GridController gridController = new GridController();
	private static ArrayList<ComponentaRetea> componentaRetea = new ArrayList<>();
	private static ArrayList<String> decuplati = new ArrayList<>();
	private static ArrayList<String> evenimente = new ArrayList<>();
	private static final Set<String> tipuriProducatori = Set.of("solar", "turbina", "reactor");
	private static final Set<String> tipuriConsumatori = Set.of("suport_viata", "laborator", "iluminat");

    public App(InputStream input) {
        this.scanner = new Scanner(input);
    }

    public void run() {
        // Implementați aici cerințele din enunț
        // Pentru citirea datelor de la tastatura se folosește câmpul scanner.
		while (scanner.hasNext()) {
			String input = scanner.nextLine();
			String[] parts =  input.split(" ");
			String command = parts[0];

			switch (command) {
				case "0":
					if (parts.length != 4) {
						System.out.println("EROARE: Format comanda invalid");
						break;
					}

					if (gridController.getBlackout()) {
						System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
						break;
					}

					String tip = parts[1];
					String id = parts[2];
					int putereSpecifica = Integer.parseInt(parts[3]);

					if (putereSpecifica <= 0) {
						System.out.println("EROARE: Putere invalida");
						break;
					}

					if (!tipuriProducatori.contains(tip)) {
						System.out.println("EROARE: Tip producator invalid");
						break;
					}

					boolean existaID = false;

					for (ComponentaRetea comp : componentaRetea) {
						if (comp.getId().equals(id)) {
							existaID = true;
							System.out.println("EROARE: Exista deja o componenta cu id-ul " + id);
							break;
						}
					}

					if (existaID) {
						break;
					}

					if (tip.equals("solar")) {
						PanouSolar ps = new PanouSolar(id, putereSpecifica);
						ps.setStatusOperational(true);
						componentaRetea.add(ps);
					} else if (tip.equals("turbina")) {
						TurbinaEoliana te = new TurbinaEoliana(id, putereSpecifica);
						te.setStatusOperational(true);
						componentaRetea.add(te);
					} else {
						ReactorNuclear rn =  new ReactorNuclear(id, putereSpecifica);
						rn.setStatusOperational(true);
						componentaRetea.add(rn);
					}

					System.out.println("S-a adaugat producatorul " + id + " de tip " + tip);
					break;
				case "1":
					if (parts.length != 4) {
						System.out.println("EROARE: Format comanda invalid");
						break;
					}

					if (gridController.getBlackout()) {
						System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
						break;
					}

					String tip_consumator = parts[1];
					String id_consumator = parts[2];
					double cererePutere = Double.parseDouble(parts[3]);

					if (cererePutere <= 0) {
						System.out.println("EROARE: Cerere putere invalida");
						break;
					}

					if (!tipuriConsumatori.contains(tip_consumator)) {
						System.out.println("EROARE: Tip consumator invalid");
						break;
					}

					boolean existaIDConsumator = false;
					for (ComponentaRetea comp : componentaRetea) {
						if (comp.getId().equals(id_consumator)) {
							existaIDConsumator = true;
							System.out.println("EROARE: Exista deja o componenta cu id-ul " + id_consumator);
							break;
						}
					}

					if (existaIDConsumator) {
						break;
					}

					if (tip_consumator.equals("suport_viata")) {
						componentaRetea.add(new SistemSuportViata(id_consumator, cererePutere, tip_consumator));
					} else if (tip_consumator.equals("laborator")) {
						componentaRetea.add(new LaboratorStiintific(id_consumator, cererePutere, tip_consumator));
					} else {
						componentaRetea.add(new SistemIluminat(id_consumator, cererePutere, tip_consumator));
					}

					System.out.println("S-a adaugat consumatorul " + id_consumator + " de tip " + tip_consumator);
					break;
				case "2":
					if (parts.length != 3) {
						System.out.println("EROARE: Format comanda invalid");
						break;
					}

					if (gridController.getBlackout()) {
						System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
						break;
					}

					String id_baterie = parts[1];
					double capacitateMaxima = Double.parseDouble(parts[2]);

					if (capacitateMaxima <= 0) {
						System.out.println("EROARE: Capacitate invalida");
						break;
					}

					boolean existaIDBaterie = false;
					for (ComponentaRetea comp : componentaRetea) {
						if (comp.getId().equals(id_baterie)) {
							existaIDBaterie = true;
							System.out.println("EROARE: Exista deja o componenta cu id-ul " + id_baterie);
							break;
						}
					}

					if (existaIDBaterie) {
						break;
					}

					Baterie btr = new Baterie(id_baterie, capacitateMaxima);
					btr.setStatusOperational(true);
					componentaRetea.add(btr);

					System.out.println("S-a adaugat bateria " + id_baterie + " cu capacitatea "+ capacitateMaxima);
					break;
				case "3":
					if (parts.length != 3) {
						System.out.println("EROARE: Format comanda invalid");
						break;
					}

					try {
						double factorSoare = Double.parseDouble(parts[1]);
						double factorVant = Double.parseDouble(parts[2]);

						Collections.sort(componentaRetea);

						if (gridController.getBlackout()) {
							System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
							break;
						}

						gridController.simuleazaTick(factorSoare, factorVant, componentaRetea, tipuriConsumatori, decuplati, evenimente);

						if (gridController.getBlackout()) {
							System.out.println("BLACKOUT! SIMULARE OPRITA.");
						}
					} catch (NumberFormatException e) {
						System.out.println("EROARE: Factori invalizi");
						break;
					}
					break;
				case "4":
					if (!parts[2].equalsIgnoreCase("true") && !parts[2].equalsIgnoreCase("false")) {
						System.out.println("EROARE: Status invalid");
						break;
					}

					if (gridController.getBlackout()) {
						System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
						break;
					}

					String idRepair = parts[1];
					boolean status = Boolean.parseBoolean(parts[2]);

					boolean gasit = false;

					for (ComponentaRetea comp : componentaRetea) {
						if (comp.getId().equals(idRepair)) {
							gasit = true;
							comp.setStatusOperational(status);

							if (status) {
								System.out.println("Componenta " + idRepair + " este acum operationala.");
								break;
							} else {
								System.out.println("Componenta " + idRepair + " este acum defecta.");
								break;
							}
						}
					}

					if (!gasit) {
						System.out.println("EROARE: Nu exista componenta cu id-ul " + idRepair);
						break;
					}
					break;
				case "5":
					if (componentaRetea.isEmpty()) {
						System.out.println("Reteaua este goala.");
						break;
					}


					if (gridController.getBlackout()) {
						System.out.println("Stare Retea: BLACKOUT");

						for (ComponentaRetea comp : componentaRetea) {
							System.out.println(comp.toString());
						}
					} else {
						System.out.println("Stare Retea: STABILA");

						for (ComponentaRetea comp : componentaRetea) {
							System.out.println(comp.toString());
						}
					}
					break;
				case "6":
					if (evenimente.isEmpty()) {
						System.out.println("Istoric evenimente gol.");
						break;
					}

					for (String evenimente : evenimente) {
						System.out.println(evenimente);
					}
					break;
				case "7":
					componentaRetea.clear();
					decuplati.clear();
					evenimente.clear();
					gridController.setNrTick();
					System.out.println("Simulatorul se inchide.");
					break;
				default:
					System.out.println("EROARE: Comanda necunoscuta.");
			}

		}
    }

    public static void main(String[] args) {
        App app = new App(System.in);
        app.run();
    }
}