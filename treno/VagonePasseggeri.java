public class VagonePasseggeri extends Vagone {

    private int classe;
    private int postiDisponibili;
    private int postiOccupati;
    private static double peso_medio_occupante = 65; 

    public VagonePasseggeri(String codice, double pesoVuoto, String azienda, int anno,
                            int classe, int postiDisponibili, int postiOccupati) {
        super(codice, pesoVuoto, azienda, anno);
        this.classe = classe;
        this.postiDisponibili = postiDisponibili;
        this.postiOccupati = postiOccupati;
    }

    public int getClasse() {
        return classe;
    }

    public int getPostiDisponibili() {
        return postiDisponibili;
    }

    public int getPostiOccupati() {
        return postiOccupati;
    }

    public static double getPeso_medio_occupante() {
        return peso_medio_occupante;
    }

     public void setClasse(int classe) {
        this.classe = classe;
    }

    public void setPostiDisponibili(int postiDisponibili) {
        this.postiDisponibili = postiDisponibili;
    }

    public void setPostiOccupati(int postiOccupati) {
        this.postiOccupati = postiOccupati;
    }

    public static void setPeso_medio_occupante(double nuovoPeso) {
        peso_medio_occupante = nuovoPeso;
    }

    @Override
    public double getPesoTotale() {
        return pesoVuoto + postiOccupati * peso_medio_occupante;
    }

    public static void setPesoMedioOccupante(double nuovoPeso) {
        peso_medio_occupante = nuovoPeso;
    }
}
