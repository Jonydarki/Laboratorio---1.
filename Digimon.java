import java.util.List;

public class Digimon {
    private String nombre; //Nombre del Digimon
    private String tipo; //Tipo del Digimon
    private float ataque; //Ataque del Digimon
    private float defensa; //Defensa del Digimon
    private float vida; //Vida del Digimon
    private List<Evolucion> evoluciones; //Agregacion con la clase Evolucion del Digimon

    public Digimon(String nombre, String tipo, float ataque, float defensa, float vida, int special_move, List<Evolucion> evoluciones) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.vida = vida;
        this.evoluciones = evoluciones;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public float getAtaque() {
        return ataque;
    }

    public void setAtaque(float ataque) {
        this.ataque = ataque;
    }

    public float getDefensa() {
        return defensa;
    }

    public void setDefensa(float defensa) {
        this.defensa = defensa;
    }

    public float getVida() {
        return vida;
    }

    public void setVida(float vida) {
        this.vida = vida;
    }

    public List<Evolucion> getEvoluciones() {
        return evoluciones;
    }

    public void setEvoluciones(List<Evolucion> evoluciones) {
        this.evoluciones = evoluciones;
    }

    //Segun el tipo, se aumenta o disminuye la efectividad del ataque del Digimon
    public float calcularEfectividad(String tipoEnemigo) {
    // Ataques efectivos: +20
        if (this.tipo.equals("Fuego") && tipoEnemigo.equals("Planta")) {
            return this.ataque + 20f;
    } else if (this.tipo.equals("Planta") && tipoEnemigo.equals("Agua")) {
        return this.ataque + 20f;
    } else if (this.tipo.equals("Agua") && tipoEnemigo.equals("Fuego")) {
        return this.ataque + 20f;
    } else if (this.tipo.equals("Electrico") && tipoEnemigo.equals("Agua")) {
        return this.ataque + 20f;

    // Ataques débiles: -10
    } else if (this.tipo.equals("Fuego") && tipoEnemigo.equals("Agua")) {
        return this.ataque - 10f;
    } else if (this.tipo.equals("Planta") && tipoEnemigo.equals("Fuego")) {
        return this.ataque - 10f;
    } else if (this.tipo.equals("Agua") && tipoEnemigo.equals("Planta")) {
        return this.ataque - 10f;
    } else if (this.tipo.equals("Agua") && tipoEnemigo.equals("Electrico")) {
        return this.ataque - 10f;

    // Neutral: sin modificación
    } else {
        return this.ataque;
        }
    }

    //Ejecutar ataque al contricante
    public void ataque(Digimon enemigo) {
        //Calcular la efectividad del ataque segun el tipo de Digimon
        float efectividad = calcularEfectividad(enemigo.getTipo());
        float daño = efectividad - enemigo.getDefensa();
        enemigo.setVida(enemigo.getVida() - daño);
    }

    //Ejecutar aumento en la vida segun su defensa
    public float defensa(float defensa, float vida){
        float refuerzo = vida + defensa;
        this.vida = refuerzo;
        return this.vida;
    }
}