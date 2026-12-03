package agh.po.Symulator;

import junit.framework.TestCase;
public class PozycjaTest extends TestCase {

    public void testPrzemiesc() {
        Pozycja pozycja = new Pozycja(0,0);
        Pozycja cel = new Pozycja(100, 200);
        double odleglosc = Math.sqrt(Math.pow(100, 2)+Math.pow(200, 2));
        double exx = 2*0.1*100/odleglosc;
        double exy = 2*0.1*200/odleglosc;
        pozycja.przemiesc(0.1, 2, cel);
        assertEquals(pozycja.x, exx);
        assertEquals(pozycja.y, exy);

        Pozycja pozycja2 = new Pozycja(0,0);
        cel.x=50;
        cel.y=-300;
        double odleglosc2 = Math.sqrt(Math.pow(50, 2)+Math.pow(-300, 2));
        double exx2 = 2*0.1*50/odleglosc2;
        double exy2 = 2*0.1*(-300)/odleglosc2;
        pozycja2.przemiesc(0.1, 2, cel);
        assertEquals(pozycja2.x, exx2);
        assertEquals(pozycja2.y, exy2);

        Pozycja pozycja3 = new Pozycja(0,0);
        cel.x=1;
        cel.y=0.5;
        double exx3 = 1;
        double exy3 = 0.5;
        pozycja3.przemiesc(0.1, 300, cel);
        assertEquals(pozycja3.x, exx3);
        assertEquals(pozycja3.y, exy3);
    }
}