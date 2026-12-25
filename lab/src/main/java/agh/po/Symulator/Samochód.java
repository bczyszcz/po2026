package agh.po.Symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochód {
    Silnik silnik;
    Skrzynia_biegów skrzynia;
    boolean stabWlaczenia;
    String nrRejest;
    String model;
    double predkoscMax;
    Pozycja aktualnaPozycja;
    public void włącz(){
        this.skrzynia.sprzęgło.wciśnij();
        this.skrzynia.aktualnyBieg = 0;
        this.silnik.uruchom();
        notifyListeners();
    }
    public void wyłącz(){
        this.silnik.zatrzymaj();
        this.skrzynia.aktualnyBieg = 0;
        notifyListeners();
    }

    public Samochód(Silnik silnik, Skrzynia_biegów skrzynia) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
    }

    public String getModel() {
        return model;
    }
    public double getAktPredkosc(){
        double predkosc = 4*silnik.obroty*skrzynia.getAktualnePrzelozenie();
        return predkosc;
    }

    public String getNrRejest() {
        return nrRejest;
    }


    private final List<SamochodListener> listeners = new ArrayList<>();


    public void addListener(SamochodListener l){listeners.add(l);}
    public void removeListener(SamochodListener l){listeners.remove(l);}

    private void notifyListeners(){
        for (SamochodListener l : listeners){
            l.update();
        }
    }
    public void zwiekszBieg() {
        this.skrzynia.zwiększBieg();
        notifyListeners();
    }
    public void zmiejszBieg(){
        this.skrzynia.zmniejszBieg();
        notifyListeners();
    }
    public void wciscnijSprzeglo(){
        this.skrzynia.sprzęgło.wciśnij();
        notifyListeners();
    }
    public void zwolnijSprzeglo(){
        this.skrzynia.sprzęgło.zwolnij();
        notifyListeners();
    }
    public void zwiekszObroty(){
        this.silnik.zwiekszObroty();
        notifyListeners();
    }
    public void zmiejszObroty(){
        this.silnik.zmiejszObroty();
        notifyListeners();
    }

}
