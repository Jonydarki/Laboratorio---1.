public class Evolucion {
    private final int probabilidad = 30; //Probabilidad de evolucion del Digimon
    private int efecto; //Efecto que tiene la evolucion en el Digimon
    private Digimon digimon; //Digimon al que pertenece la evolucion
    private int opcion = 0; //Opcion de evolucion que tiene el Digimon

    public Evolucion(int opcion, int efecto, Digimon digimon) {
        this.opcion = opcion;
        this.efecto = efecto;
        this.digimon = digimon;
    }

    // Getters and Setters
    public int getOpcion() {
        return opcion;
    }

    public void setOpcion(int opcion) {
        this.opcion = opcion;
    }

    public int getEfecto() {
        return efecto;
    }

    public void setEfecto(int efecto) {
        this.efecto = efecto;
    }

    public Digimon getDigimon() {
        return digimon;
    }

    public void setDigimon(Digimon digimon) {
        this.digimon = digimon;
    }

    public boolean try_evolucion() {
        // Generar un número aleatorio entre 0 y 1
        int random = (int) (Math.random()*100);
        if (random <= this.probabilidad) {
            return true; // Evoluciona
        } else {
            return false; // No evoluciona
        }
    }

    //Aplica el efecto segun la desicion del jugador
    public float efectoEvolucion(int opcion) {
    if (!tryEvolucion()) {
        return 0;
    }
    if (opcion == 1) {
        return digimon.getAtaque() + 15;

    } else if (opcion == 2) {
        return digimon.getDefensa() + 20;

    } else if (opcion == 3) {
        return -10;
    }
        return 0;
    }
}
