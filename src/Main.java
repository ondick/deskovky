import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Deskovka> list = new ArrayList<Deskovka>();
        boolean power = true;
        while (power == true) {
            System.out.println("1) Přidat deskovku.");
            System.out.println("2) Vypsat deskovky.");
            System.out.println("3) Vypsat deskovky podle ceny.");
            System.out.println("4) Vyhledání deskovek podle jména.");
            System.out.println("5) Vyhledání deskovek podle ceny.");
            System.out.println("6) Mazání deskovek.");
            System.out.println("7) Ukončit program.");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Kolik chces pridat deskovek?");
                    int cislo = scanner.nextInt();
                    scanner.nextLine();
                    for (int i = 0; i < cislo; i++) {
                        System.out.println("Jak se deskovka jmenuje?");
                        String nazev = scanner.nextLine();
                        System.out.println("Kolik deskovka stojí?");
                        int cena = scanner.nextInt();
                        scanner.nextLine();
                        list.add(new Deskovka(nazev, cena));
                    }
                    break;
                case 2:
                    for (int i = 0; i < list.size(); i++) {
                        System.out.println("Deskovka " + (i+1) + ": " + list.get(i));
                    }
                    break;
                case 3:
                    list.sort(Comparator.comparingInt(l -> l.getCena()));
                    for (int i = 0; i < list.size(); i++) {
                        System.out.println("Deskovka " + (i+1) + ": " + list.get(i));
                    }
                    break;
                case 4:
                        System.out.println("Jakou deskovku chcete najít?");
                        String nazev = scanner.nextLine();
                        for (int i = 0; i < list.size(); i++) {
                            if (list.get(i).getNazev().equals(nazev)) {
                                System.out.println((i+1)+")"+list.get(i).toString());
                            }
                            else {
                                System.out.println("Deskovka se nenašla");
                            }
                        }
                    break;
                case 5:
                    System.out.println("Jakou cenu chcete najít?");
                    int cena = scanner.nextInt();
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).getCena()==cena){
                            System.out.println((i+1)+")"+list.get(i).toString());
                        }
                        else {
                            System.out.println("Deskovka se nenašla");
                        }
                    }
                    break;
                case 6:
                        System.out.println("Napis index deskovky kterou chces odstranit");
                        int index = scanner.nextInt();
                        list.remove(index);
                    break;
                case 7:
                    System.out.println("Program se ukončí.");
                    power = false;
                    break;
            }
        }


    }
}