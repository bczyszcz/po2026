package agh.po.symulatorgui;

import agh.po.Symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.awt.*;

public class SamochodController implements SamochodListener {
    public ComboBox samochodCombo;
    public Button dodajSamochod;
    public Button usunSamochod;
    public TitledPane samochodPane;
    public TextField modelTextField;
    public TextField nrRejestracyjny;
    public TextField wagaSamochodu;
    public TextField predkoscField;
    public Button wlaczSamochod;
    public Button wylaczSamochod;
    public TitledPane skrzyniaBiegowPane;
    public TextField nazwaSkrzyni;
    public TextField cenaSkrzyni;
    public TextField wagaSkrzyni;
    public TextField bieg;
    public Button zwiekszBieg;
    public Button zmniejszBieg;
    public TitledPane silnikPane;
    public TextField nazwaSilnika;
    public TextField cenaSilnika;
    public TextField wagaSilnika;
    public TextField obroty;
    public Button dodajGazu;
    public Button ujmijGazu;
    public TitledPane sprzegloPane;
    public TextField nazwaSprzegla;
    public TextField cenaSprzegla;
    public TextField wagaSprzegla;
    public TextField stanSprzegla;
    public Button nacisnijSprzeglo;
    public Button zwolnijSprzeglo;
    public Pane mapaPane;
    public Label samochodNaMapie;

    Sprzęgło sprzęgło = new Sprzęgło(true);
    Silnik silnik = new Silnik(8000, 1000);
    Skrzynia_biegów skrzynia = new Skrzynia_biegów(0, 5, sprzęgło);
    Samochód samochód = new Samochód(silnik, skrzynia);

    public void wlaczSamochod() {
        samochód.włącz();
    }
    public void wylaczSamochod() {
        samochód.wyłącz();
    }

    public void zmniejszBieg() {
        skrzynia.zmniejszBieg();
    }

    public void zwiekszBieg() {
        skrzynia.zwiększBieg();
    }

    public void ujmijGazu() {
        silnik.zmiejszObroty();
    }

    public void dodajGazu() {
        silnik.zwiekszObroty();
    }

    public void nacisnijSprzeglo() {
        sprzęgło.wciśnij();
    }

    public void zwolnijSprzeglo() {
        sprzęgło.zwolnij();
    }
    private void refresh(){
        modelTextField.setText(samochód.getModel());
        nrRejestracyjny.setText(samochód.getNrRejest());
    }
    @FXML
    public void initialize(){
        refresh();
    }
    @Override
    public void update() {
        refresh();
    }
    private void ustawAktywny(Samochód nowy){
        if (samochód != null){
            samochód.removeListener(this);
            samochód = nowy;
        }
        if (samochód != null){
            samochód.addListener(this);
            refresh();
        }
    }
}
