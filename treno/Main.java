public class Main {
    public static void main(String[] args) {

        Treno t = new Treno();

        t.aggiungiVagone(new VagonePasseggeri("2301", 30000, "TrenoItalia", 2010,
                2, 80, 57));

        t.aggiungiVagone(new VagoneMerci("8901", 20000, "Hitachi", 2015,
                50, 30000, 25000));

        System.out.println("Peso totale treno: " + t.getPesoTotale() + " kg");
    }
}
