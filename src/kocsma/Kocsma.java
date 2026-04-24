
package kocsma;

public class Kocsma {


    public static void main(String[] args) {
        Sor sor1=new Sor( 12, 4,"Barna");
        Sor sor2=new Sor(20,3,"Világos");
        Sor sor3=new Sor(90,1,"Barna");

        
        Asztal a=new Asztal();
        a.hozzaad(sor1);
        a.hozzaad(sor2);
        a.hozzaad(sor3);

        a.kiir();
        a.rajzol();
    }
    
}
