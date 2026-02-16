package main;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Instrument> instruments = new ArrayList<>();

        while (true) {
            System.out.println("1) Lisää soitin");
            System.out.println("2) Listaa soittimet");
            System.out.println("3) Viritä kielisoittimet");
            System.out.println("4) Soita rumpuja");
            System.out.println("0) Lopeta ohjelma");
            
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 0) {
                System.out.println("Kiitos ohjelman käytöstä.");
                break;
                
            } else if (choice == 1) {
                System.out.println("Minkä soittimen haluat lisätä? 1) Kitara, 2) Viulu, 3) Rummut");
                int type = Integer.parseInt(scanner.nextLine());
                
                System.out.println("Anna valmistajan nimi:");
                String name = scanner.nextLine();
                
                System.out.println("Anna hinta euroina:");
                int price = Integer.parseInt(scanner.nextLine());

                if (type == 1) {
                    instruments.add(new Guitar(name, price));
                    System.out.println("Soitin lisätty listaan!");

                } else if (type == 2) {
                    instruments.add(new Violin(name, price));
                    System.out.println("Soitin lisätty listaan!");

                } else if (type == 3) {
                    instruments.add(new Drum(name, price));
                    System.out.println("Soitin lisätty listaan!");

                } else {
                    System.out.println("Virheellinen soitinvalinta.");
                }
            } else if (choice == 2) {
                if (instruments.isEmpty()) {
                    System.out.println("Ei lisättyjä soittimia.");
                } else {
                    for (Instrument inst : instruments) {
                        System.out.println(inst);
                    }


                }
            } else if (choice == 3) {
                for (Instrument inst : instruments) {
                    if (inst instanceof StringInstrument) {
                        StringInstrument si = (StringInstrument) inst;
                        System.out.println(si.getManufacturer() + " soittimesta viritettiin " + si.getNumberOfStrings() + " kieltä!");
                    }


                }
            } else if (choice == 4) {
                for (Instrument inst : instruments) {
                    if (inst instanceof Drum) {
                        System.out.println(inst.getManufacturer() + " rummut soittavat komppia!");
                    }
                }
            }
        }
        scanner.close();
    }
}