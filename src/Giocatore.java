public class Giocatore extends Thread {
    //attributi
    private String nome;
    private int punteggio;
    //metodi
    public Giocatore(String nome) {
        this.punteggio = 0;
        this.nome = nome;
    }
    public void comunica(){
        System.out.println("Sono il giocatore " + nome + " e ho iniziato il gioco");
        System.out.println(this);
    }

    public void gioca(){


    }



    @Override
    public void run(){
        comunica();
        try {
            sleep(5000);
        } catch (InterruptedException e) {
            System.err.println("errore nella fase di sleeping");
        }
    }
}
