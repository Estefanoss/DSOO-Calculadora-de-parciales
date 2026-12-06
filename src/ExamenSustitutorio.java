
import java.io.Serializable;
import java.util.ArrayList;
public class ExamenSustitutorio implements Serializable {
    private double nota;
    private ExamenParcial examenReemplazado;
    private boolean aplicado;

    public static boolean esElegible(ArrayList<Fase> fases) {
        boolean valor = fases.get(0).isCerrada() && fases.get(1).isCerrada() && fases.get(2).isCerrada();
        return valor;
    }

    public static ExamenParcial evaluarReemplazoOptimo(ExamenParcial parcial1, ExamenParcial parcial2) {
        ExamenParcial menor = parcial1;
        if (parcial2 != null && parcial2.getNota() < menor.getNota()) menor = parcial2;
        return menor;
    }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
    public ExamenParcial getExamenReemplazado() { return examenReemplazado; }
    public boolean isAplicado() { return aplicado; }
}