import java.util.Random;
import java.util.Arrays;

class Main {

    public static void main(String[] args) {
        int[] pruefsequenz = {1, 20, 3, 40};
        int[] datenstrom = new int[20000000];
        Random zufall = new Random();

        for (int i = 0; i < datenstrom.length; i++) {
            datenstrom[i] = zufall.nextInt(50);
        }
// da sonst die wahrscheinlichkeit dieser aufgabe gegen 0 geht,
// hier die MANUELLE kette von daten zum testen!
       /* datenstrom[50] = 1;
        datenstrom[51] = 20;
        datenstrom[52] = 3;
        datenstrom[53] = 40; */

        System.out.println("Suche nach Sequenz " + Arrays.toString(pruefsequenz) + "...");

        check(datenstrom, pruefsequenz);
    }

    public static void check(int[] datenstrom, int[] pruefsequenz) {
        boolean gefunden = false;

        for (int i = 0; i <= datenstrom.length - pruefsequenz.length; i++) {

            if (datenstrom[i] == pruefsequenz[0] &&
                    datenstrom[i+1] == pruefsequenz[1] &&
                    datenstrom[i+2] == pruefsequenz[2] &&
                    datenstrom[i+3] == pruefsequenz[3]) {

                System.out.println("Prüfsequenz erfolgreich gefunden bei Index: " + i);
                gefunden = true;
            }
        }

        if (!gefunden) {
            System.out.println("Die Übertragung enthält keine gültige Prüfsequenz.");
        }
    }
}