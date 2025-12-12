package klaseak;

public class main {
    public static void main (String[] args) {
        // Pasahitz ausazkoa sortu
        String sortua = pasahitza.sortuAusazkoa(12);

        // Pasahitza objektua sortu
        pasahitza p = new pasahitza(sortua);

        // Informazioa erakutsi
        System.out.println("Pasahitza: " + p.getPasahitza());
        System.out.println("Luzera: " + p.luzera());
        System.out.println("Sendoa da? " + p.daSendoa());
    }
}



