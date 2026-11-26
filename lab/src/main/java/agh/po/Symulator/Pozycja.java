package agh.po.Symulator;
import java.math.*;

public class Pozycja {
    double x;
    double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    void przemiesc (double dt,  double v, Pozycja cel){
        double droga = v*dt;
        double odleglosc = Math.sqrt(Math.pow(getX()-cel.x, 2)+Math.pow(getY()-cel.y, 2));
        double dx = v*dt*(cel.x-getX())/odleglosc;
        double dy = v*dt*(cel.y-getY())/odleglosc;
        if (droga>odleglosc){
            y=cel.y;
            x=cel.x;
        }
        else {
            aktualizujPozycje(dx, dy);
        }
    }
}
