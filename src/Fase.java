import java.io.Serializable;
public class Fase implements Serializable{
    private int numeroFase = 0;
    private NotaContinua continua;
    private ExamenParcial examen;
    private boolean cerrada;

    public Fase(int numeroFase, NotaContinua continua, ExamenParcial examen) {
        this.numeroFase = numeroFase;
        this.continua = continua;
        this.examen = examen;
        this.cerrada = continua.getNota() != -1 && examen.getNota() != -1 && continua.getPeso() != 1 && examen.getPeso() != 1;
    }
    public double calcularAporteTotal() {
        return continua.calcularAporteFase() + examen.calcularAporteFase();
    }
    public void verificarFase(){
        this.cerrada = continua.getNota() != -1 && examen.getNota() != -1 && continua.getPeso() != 1 && examen.getPeso() != 1;
    }
    public int getNumeroFase() { return numeroFase; }
    public NotaContinua getContinua() { return continua; }
    public void setContinua(NotaContinua continua) { this.continua = continua; }
    public ExamenParcial getExamen() { return examen; }
    public void setExamen(ExamenParcial examen) { this.examen = examen; }
    public boolean isCerrada() { return cerrada; }
    public void setCerrada(boolean cerrada) { this.cerrada = cerrada; }
}