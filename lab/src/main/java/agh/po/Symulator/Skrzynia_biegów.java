package agh.po.Symulator;

public class Skrzynia_biegów extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;
    Sprzęgło sprzęgło;
    double aktualnePrzelozenie;
    public void zwiększBieg(){
        if (aktualnyBieg<iloscBiegow || sprzęgło.stanSprzęgła){
            this.aktualnyBieg += 1;
        }
    }
    public void zmniejszBieg(){
        if (aktualnyBieg>0 || sprzęgło.stanSprzęgła){
            this.aktualnyBieg -=1;
        }

    }

    public Skrzynia_biegów(int aktualnyBieg, int iloscBiegow, Sprzęgło sprzęgło) {
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.sprzęgło = sprzęgło;
    }


    public double getAktualnePrzelozenie() {
        switch(this.aktualnyBieg){
            case 1:
                this.aktualnePrzelozenie = 1.49;
                break;
            case 2:
                this.aktualnePrzelozenie = 1.79;
                break;
            case 3:
                this.aktualnePrzelozenie = 2.11;
                break;
            case 4:
                this.aktualnePrzelozenie = 2.4;
                break;
            default:
                this.aktualnePrzelozenie = 1;
        }
        return aktualnePrzelozenie;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

}
