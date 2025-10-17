//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class GiocaNumeri {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        System.out.println("INIZIA IL GIOCO: ");

        Giocatore g1 = new Giocatore( "Mario");
        g1.start();
        Giocatore g2 = new Giocatore( "Marco");
        g2.start();


        try {
            g1.join();
        } catch (InterruptedException e) {
            System.err.println("Errore");
        }

        try {
            g2.join();
        } catch (InterruptedException e) {
            System.err.println("Errore");
        }


        System.out.println("FINE GIOCO!");


    }
}