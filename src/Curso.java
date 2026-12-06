import java.io.Serializable;
import java.util.ArrayList;
public class Curso implements Serializable{
    private String nombre;
    private final ArrayList<Fase> fases = new ArrayList<>();
    private final double notaAprobatoriaMinima = ReglamentoUNSA.NOTA_APROBATORIA;

    public Curso(String nombre) {
        this.nombre = nombre;
    }

    public void agregarFase(Fase fase) {
        this.fases.add(fase);
    }

    public double calcularPromedioPonderadoActual() {
        double suma = 0;
        for (Fase f : fases) {
            suma += f.calcularAporteTotal();
        }
        return suma*100/100;
    }

    public double calcProyeccionAprobar(double puntajeObtenido) {
        return Math.max(0, notaAprobatoriaMinima - puntajeObtenido);
    }
    public void registrarParcial(double NP, double PNP, int nFase){
        fases.get(nFase-1).getExamen().setNota(NP);
        fases.get(nFase-1).getExamen().setPeso(PNP);
        fases.get(nFase-1).verificarFase();
    }
    public void registrarContinua(double NC, double PNC, int nFase){
        fases.get(nFase-1).getContinua().setNota(NC);
        fases.get(nFase-1).getContinua().setPeso(PNC);
        fases.get(nFase-1).verificarFase();
    }
    public boolean isDistribucionPesosCorrecto(){
        double suma = 0;
        for(Fase f: fases){
            suma+=f.getContinua().getPeso();
            suma+=f.getExamen().getPeso();
        }
        if(suma!=1){
            return false;
        }
        else{
            return true;
        }
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ArrayList<Fase> getListaFases() { return fases; }
}