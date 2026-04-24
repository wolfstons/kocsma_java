package kocsma;

import java.util.Objects;

public class Sor {
    private double fok = 5;
    private int mennyiseg = 5;
    private String szin = "világos";

    public Sor(double fok, int mennyiseg, String szin) {
        this.fok = fok;
        this.mennyiseg = mennyiseg;
        this.szin = szin;
    }

    public Sor(int mennyiseg, String szin) {
        this.mennyiseg = mennyiseg;
        this.szin = szin;
    }

    public Sor(double fok, int mennyiseg) {
        this.fok = fok;
        this.mennyiseg = mennyiseg;
    }

    public Sor(double fok, String szin) {
        this.fok = fok;
        this.szin = szin;
    }

    public Sor(double fok) {
        this.fok = fok;
    }

    public Sor(int mennyiseg) {
        this.mennyiseg = mennyiseg;
    }

    public Sor(String szin) {
        this.szin = szin;
    }

    public Sor() {
        
    }

    // Getterek
    public double getFok() {
        return fok;
    }

    public int getMennyiseg() {
        return mennyiseg;
    }

    public String isSzin() {
        return szin;
    }

    public void setMennyiseg(int mennyiseg) {
        this.mennyiseg = mennyiseg;
    }

    @Override
    public String toString() {
        return "Sor{" + "fok=" + fok + ", mennyiseg=" + mennyiseg + ", szin=" + szin + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.fok) ^ (Double.doubleToLongBits(this.fok) >>> 32));
        hash = 67 * hash + this.mennyiseg;
        hash = 67 * hash + Objects.hashCode(this.szin);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Sor other = (Sor) obj;
        if (Double.doubleToLongBits(this.fok) != Double.doubleToLongBits(other.fok)) {
            return false;
        }
        if (this.mennyiseg != other.mennyiseg) {
            return false;
        }
        return Objects.equals(this.szin, other.szin);
    }

    
    
}