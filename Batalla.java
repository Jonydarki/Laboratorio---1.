public class Batalla {
    private int ronda;
    private Digimon digimonEntrenador;
    private Digimon digimonEnemigo;
    private Entrenador entrenador;
    private Entrenador enemigo;

    public Batalla(int ronda, Entrenador entrenador, Entrenador enemigo) {
        this.ronda = ronda;
        this.entrenador = entrenador;
        this.enemigo = enemigo;
        this.ronda = 0;
    }

    //getters/setters necesarios
    public int getRonda() {
        return ronda;
    }

    public void setRonda(int ronda) {
        this.ronda = ronda;
    }
    
    public void siguienteRonda() {
        this.ronda++;
    }

    public boolean GanadorRonda() {
        if (digimonEntrenador.getVida() > digimonEnemigo.getVida()) {
            return true;
        } else if (digimonEnemigo.getVida() > digimonEntrenador.getVida()) {
            return false;
        } else {
            return false; // Empate
        }
    }

    public boolean determinarGanadorFinal() {
        if (entrenador.getVictorias() > enemigo.getVictorias()) {
            return true;
        } else if (enemigo.getVictorias() > entrenador.getVictorias()) {
            return false;
        } else {
            return false; // Empate
        }
    }
}