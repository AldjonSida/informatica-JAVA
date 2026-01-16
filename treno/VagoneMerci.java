public class VagoneMerci extends Vagone {

    private double volume;
    private double peso_max_carico;
    private double peso_effetivo_carico;

    public VagoneMerci(String codice, double pesoVuoto, String azienda, int anno,
                       double volume, double peso_max_carico, double peso_effetivo_carico) {
        super(codice, pesoVuoto, azienda, anno);
        this.volume = volume;
        this.peso_max_carico = peso_max_carico;
        this.peso_effetivo_carico = peso_effetivo_carico;
    }
    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public double getPeso_max_carico() {
        return peso_max_carico;
    }

    public void setPeso_max_carico(double peso_max_carico) {
        this.peso_max_carico = peso_max_carico;
    }

    public double getPeso_effetivo_carico() {
        return peso_effetivo_carico;
    }

    public void setPeso_effetivo_carico(double peso_effetivo_carico) {
        this.peso_effetivo_carico = peso_effetivo_carico;
    }

    @Override
    public double getPesoTotale() {
        return pesoVuoto + peso_effetivo_carico;
    }
}
