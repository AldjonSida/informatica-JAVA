public abstract class Vagone {
    protected String codice;
    protected double pesoVuoto;
    protected String azienda;
    protected int anno;

    public Vagone(String codice, double pesoVuoto, String azienda, int anno) {
        this.codice = codice;
        this.pesoVuoto = pesoVuoto;
        this.azienda = azienda;
        this.anno = anno;
    }

    public abstract double getPesoTotale();
}
