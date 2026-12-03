package agh.po.Symulator;

public class Silnik extends Komponent{
    int maxObroty;
    int obroty;
    void uruchom(){
        this.obroty = 1000;
    }
    void zatrzymaj(){
        this.obroty = 0;
    }
    void zwiekszObroty(){
        if (this.obroty+100>maxObroty) {
            this.obroty = maxObroty;
        }
        else {
            this.obroty += 100;
        }
    }
    void zmiejszObroty(){
        if (this.obroty<500){
            zatrzymaj();
        }
        else {
            this.obroty -= 100;
        }
    }


    public Silnik(int maxObroty, int obroty) {
        this.maxObroty = maxObroty;
        this.obroty = obroty;
    }
}
