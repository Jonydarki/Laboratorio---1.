public class Entrenador {
    private string nombre; //Nombre del personaje
    private Digimon [] warrios = new Digimon[4]; //Arreglo de Digimons que tiene el personaje
    private int cantidadWarrios = 0; //Cantidad de Digimons que tiene el personaje
    private int victorias; //Victorias obtenidas por el personaje
    private Digimon [] warrios_restantes = new Digimon[4]; //Arreglo de Digimons disponible que tiene el personaje
    private int Digi_used = 0; //Contador para los usados
    private int derrotas; //Derrotas obtenidas por el personaje

    public Entrenador(string nombre, Digimon [] warrios, int victorias, int derrotas) {
        this.nombre = nombre;
        this.warrios = warrios;
        this.victorias = victorias;
        this.derrotas = derrotas;
    }

    //Getters y Setters
    public string getNombre() {
        return nombre;
    }

    public void setNombre(string nombre) {
        this.nombre = nombre;
    }

    public Digimon[] getWarrios() {
        return warrios;
    }

    public void setWarrios(Digimon[] warrios) {
        this.warrios = warrios;
    }

    public int getVictorias() {
        return victorias;
    }

    public void setVictorias(int victorias) {
        this.victorias = victorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public void addWarrios(Digimon digimon) {
        //Se establece el limite de 4
        if (cantidadWarrios < 4) {
            warrios[cantidadWarrios] = digimon;
            cantidadWarrios++;
        }
    }

    public Digimon Elegir_warrior(String nombre) {
        // Debe elegir un Digimon de la lista de warrios
        for (int i = 0; i < cantidadWarrios; i++) {
            if (warrios[i].getNombre().equals(nombre)) {
                return warrios[i];
            }
        }
        return null;
    }

    //Se evaluan que Digimons ya han sido usados
    public boolean rest_warrios(Digimon digimon){
        for (int i = 0; i < Digi_used; i++) {
            if (warrios[i].getNombre().equals(digimon.getNombre())) {
                return true;
            }
        }
        return false;
    }

    //Enlace con la clase Digimon para saber si se gano
    public void Victory(Digimon digimon) {
        if (digimon.getVida() > 0) {
            victorias++;
        }
    }

    //Enlace con la clase Digimon para saber si se perdio
    public void defeat(Digimon digimon) {
        if (digimon.getVida() <= 0) {
            derrotas++;
        }
    }
}
