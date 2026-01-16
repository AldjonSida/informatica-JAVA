import java.util.ArrayList;

public class Treno {
    private ArrayList<Vagone> vagoni;

    public Treno() {
        vagoni = new ArrayList<>();
    }

    public void aggiungiVagone(Vagone v) {
        vagoni.add(v);
    }

    public double getPesoTotale() {
        double somma = 0;
        for (Vagone v : vagoni) {
            somma += v.getPesoTotale();
        }
        return somma;
    }

    public ArrayList<Vagone> getVagoni() {
        return vagoni;
    }

    public void setVagoni(ArrayList<Vagone> vagoni) {
        this.vagoni = vagoni;
    }
}
