package agh.po.Symulator;

public class Samochód {
    Silnik silnik;
    Skrzynia_biegów skrzynia;
    public void włącz(){
        this.skrzynia.sprzęgło.wciśnij();
        this.skrzynia.aktualnyBieg = 0;
        this.silnik.uruchom();
    }
    public void wyłącz(){
        this.silnik.zatrzymaj();
        this.skrzynia.aktualnyBieg = 0;
    }

    public Samochód(Silnik silnik, Skrzynia_biegów skrzynia) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
    }
    boolean stabWlaczenia;
    String nrRejest;
    String model;
    double predkoscMax;
    
}
