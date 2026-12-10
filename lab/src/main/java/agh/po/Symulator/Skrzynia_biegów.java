package agh.po.Symulator;

public class Skrzynia_biegów extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;
    Sprzęgło sprzęgło;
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
    public double aktualnePrzelozenie;
}
