import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Digimon Squirtle = new Digimon("Squirtle", "Agua", 48f, 65f, 44f, new ArrayList<>());
        Digimon Vulpix = new Digimon("Vulpix", "Fuego", 55f, 40f, 80f, new ArrayList<>());
        Digimon Bulbasaur = new Digimon("Bulbasaur", "Planta", 49f, 49f, 45f, new ArrayList<>());
        Digimon Psyduck = new Digimon("Psyduck", "Agua", 52f, 48f, 50f, new ArrayList<>());

        // Crear la lista de Digimons para los entrenadores
        Digimon[] warrios = {Squirtle, Vulpix};
        Digimon[] warrios2 = {Bulbasaur, Psyduck};

        // Crear un entrenador con los Digimons
        Entrenador entrenador1 = new Entrenador("Ash", warrios, 0);
        Entrenador enemigo1 = new Entrenador("Gary", warrios2, 0);

        //Elegir los Digimons para la batalla
        System.out.println("Entrenador 1: " + entrenador1.getNombre() + " Eliga a su digimon para la batalla: ");
        for (int i =0; i < entrenador1.getWarrios().length; i++) {
            System.out.println(entrenador1.getWarrios()[i].getNombre());
        }
        String nombreDigimon = scanner.nextLine(); // Se obtiene la eleccion del usuario
        Elegido = entrenador1.Elegir_warrior(nombreDigimon);

        System.out.println("Entrenador 2: " + enemigo1.getNombre() + " Eliga a su digimon para la batalla: ");
        for (int i =0; i < enemigo1.getWarrios().length; i++) {
            System.out.println(enemigo1.getWarrios()[i].getNombre());
        }
        String nombreEnemy = scanner.nextLine(); // Se obtiene la eleccion del usuario
        Elegido = enemigo1.Elegir_warrior(nombreEnemy);

        //Simular la batalla entre los Digimons elegidos
        Batalla batalla = new Batalla(1, entrenador1, enemigo1);
        while (batalla.getRonda() <= 3) {
            System.out.println("Ronda " + batalla.getRonda() + ":");
            System.out.println("1. Ataque, 2. Defensa, 3. Usar Digievolucion:");
            int opcion = scanner.nextInt();
            if (opcion == 1) {
                digimonJugador.ataque(digimonEnemigo);
            } else if (opcion == 2) {
                digimonJugador.defensa(digimonEnemigo);
            } else if (opcion == 3) {
                System.out.println("Elija la opcion de Digievolucion: ");
                System.out.println("1. Adult, 2. Mega, 3. Ultimate");
                int opcionEvolucion = scanner.nextInt();
                float efecto = digimonJugador.getEvoluciones().get(0).efectoEvolucion(opcionEvolucion);
                if (efecto > 0) {
                    System.out.println("Digievolucion exitosa! Efecto aplicado: " + efecto);
                } else {
                    System.out.println("Digievolucion fallida!");
                }
            }

            // Mostrar la vida restante de ambos Digimons
            System.out.println(entrenador1.getNombre() + " y " + Elegido.getNombre() + " Vida: " + Elegido.getVida());
            System.out.println(enemigo1.getNombre() + " y " + Elegido.getNombre() + " Vida: " + Elegido.getVida());

            // Determinar el ganador de la ronda
            if (batalla.GanadorRonda()) {
                System.out.println(entrenador1.getNombre() + " gana la ronda!");
                entrenador1.setVictorias(entrenador1.getVictorias() + 1);
            } else {
                System.out.println(enemigo1.getNombre() + " gana la ronda!");
                enemigo1.setVictorias(enemigo1.getVictorias() + 1);
            }

            batalla.siguienteRonda();
        }
    }
}
