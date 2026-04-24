package kocsma;

public class Asztal {
    private Sor[] sorok = new Sor[4];
    private int db = 0;

    public Asztal() {
        
    }
    
    public void hozzaad(Sor sor) {
        if (db < 4) {
            sorok[db++] = sor;
        } else {
            System.out.println("Az asztal tele van!");
        }
    }

    public void kiir() {
        for (int i = 0; i < db; i++) {
            System.out.println((i + 1) + ". " + sorok[i]);
        }
    }

    public void rajzol() {
        for (int sor = 0; sor < 2; sor++) {
            System.out.print("|");
            for (int oszlop = 0; oszlop < 2; oszlop++) {
                int index = sor * 2 + oszlop;
                if (index < db) {
                    System.out.print("O ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println("|");
        }
    }
}