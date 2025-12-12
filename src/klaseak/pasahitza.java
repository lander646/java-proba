package klaseak;

import java.util.Random;



public class pasahitza {
    // Pasahitza gordetzeko karaktere-zerrenda
    private char[] pasahitza;

    // Eraikitzaile hutsik (pasahitzik gabe)
    public pasahitza() {
        this.pasahitza = new char[0];
    }

    // Eraikitzaile bat, testu batetik pasahitza sortzeko
    public pasahitza(String testua) {
        this.pasahitza = testua.toCharArray();
    }

    // Pasahitza lortu (getter)
    public String getPasahitza() {
        return new String(pasahitza);
    }

    // Pasahitza aldatu (setter)
    public void setPasahitza(String berria) {
        this.pasahitza = berria.toCharArray();
    }

    // Pasahitzaren luzera
    public int luzera() {
        return pasahitza.length;
    }

    // Pasahitza sendoa den egiaztatu
    public boolean daSendoa() {
        if (pasahitza.length < 8 || pasahitza.length > 20) return false;

        boolean maiuskula = false;
        boolean minuskula = false;
        boolean zenbaki = false;
        boolean berezi = false;

        for (char c : pasahitza) {
            if (Character.isUpperCase(c)) maiuskula = true;
            else if (Character.isLowerCase(c)) minuskula = true;
            else if (Character.isDigit(c)) zenbaki = true;
            else if ("%$._*".indexOf(c) >= 0) berezi = true;
        }

        return maiuskula && minuskula && zenbaki && berezi;
    }

    // Pasahitz ausazkoa sortu
    public static String sortuAusazkoa(int luzera) {
        String karaktereak = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789%$._*";
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < luzera; i++) {
            int pos = rand.nextInt(karaktereak.length());
            sb.append(karaktereak.charAt(pos));
        }

        return sb.toString();
    }
}

	

