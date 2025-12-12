package klaseak;

import java.util.ArrayList;

public class saskia {
    // Produktuak gordetzeko zerrenda
    private ArrayList<produktuak> orga;

    // Eraikitzailea
    public saskia() {
        orga = new ArrayList<>();
    }

    // Produktua gehitu
    public void gehitu(produktuak p) {
        orga.add(p);
    }

    // Produktua kendu
    public void kendu(produktuak p) {
        orga.remove(p);
    }

    // Produktu kopurua
    public int kopurua() {
        return orga.size();
    }

    // Guztira prezioa
    public double guztiraPrezioa() {
        double guztira = 0;
        for (produktuak p : orga) {
            guztira += p.getPrezioa();
        }
        return guztira;
    }
}

	


