import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControlPokemon control = new ControlPokemon();

        List<Pokemon> disponibles = List.of(
                new Pokemon("Pikachu", "eléctrico", 55, 40, "Impacto Relámpago", "ataque", -10, 30),
                new Pokemon("Charizard", "fuego", 84, 78, "Llama Final", "ataque", 15, 30),
                new Pokemon("Bulbasaur", "planta", 49, 49, "Escudo Natural", "defensa", 20, 30),
                new Pokemon("Squirtle", "agua", 48, 65, "Burbuja", "ataque", 10, 30),
                new Pokemon("Magnemite", "eléctrico", 35, 70, "Imán", "ataque", 10, 30),
                new Pokemon("Oddish", "planta", 50, 55, "Polvo Veneno", "defensa", 20, 30),
                new Pokemon("Vulpix", "fuego", 41, 40, "Llama Ilusoria", "ataque", 10, 30),
                new Pokemon("Poliwag", "agua", 50, 40, "Burbuja Veloz", "ataque", 15, 30)
        );

        System.out.print("Nombre del Entrenador 1: ");
        String nombre1 = scanner.nextLine();
        System.out.println();
        Entrenador entrenador1 = seleccionarPokemones(scanner, control, disponibles, nombre1);

        System.out.print("\nNombre del Entrenador 2: ");
        String nombre2 = scanner.nextLine();
        System.out.println();
        Entrenador entrenador2 = seleccionarPokemones(scanner, control, disponibles, nombre2);

        Pelea pelea = new Pelea(entrenador1, entrenador2);
        Pelea.ResultadoPelea resultado = pelea.iniciarPeleaInteractiva(scanner);

        System.out.println("\n--- RESULTADO DEL COMBATE ---");
        for (int i = 0; i < 4; i++) {
            System.out.print("Ronda " + (i + 1) + ": ");
            switch (resultado.ganadorRonda[i]) {
                case 1 -> System.out.println(entrenador1.getNombre() + " gana la ronda");
                case 2 -> System.out.println(entrenador2.getNombre() + " gana la ronda");
                default -> System.out.println("Empate");
            }
            System.out.println("  - " + entrenador1.getNombre() + (resultado.habilidadUsada1[i] ? " usó" : " no usó") + " su habilidad especial.");
            System.out.println("  - " + entrenador2.getNombre() + (resultado.habilidadUsada2[i] ? " usó" : " no usó") + " su habilidad especial.");
        }

        System.out.println("\nRondas ganadas por " + entrenador1.getNombre() + ": " + resultado.rondasGanadas1);
        System.out.println("Rondas ganadas por " + entrenador2.getNombre() + ": " + resultado.rondasGanadas2);
        if (resultado.ganadorFinal == 1) {
            System.out.println("\n¡Gana el combate: " + entrenador1.getNombre() + "!");
        } else if (resultado.ganadorFinal == 2) {
            System.out.println("\n¡Gana el combate: " + entrenador2.getNombre() + "!");
        } else {
            System.out.println("\n¡El combate termina en empate!");
        }

        scanner.close();
    }

    public static Entrenador seleccionarPokemones(Scanner scanner, ControlPokemon control, List<Pokemon> disponibles, String nombre) {
        List<Pokemon> seleccionados = new ArrayList<>();
        System.out.println("Selecciona 4 Pokémon para " + nombre + ":");

        while (seleccionados.size() < 4) {
            for (int i = 0; i < disponibles.size(); i++) {
                Pokemon p = disponibles.get(i);
                System.out.println((i + 1) + ". " + p.getNombre() + " | Tipo: " + p.getTipo() + " | Habilidad: " + p.getNombreHabilidad());
            }

            System.out.print("Elige el número del Pokémon: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            if (opcion < 1 || opcion > disponibles.size()) {
                System.out.println("Opción inválida. Intenta nuevamente.");
                continue;
            }

            Pokemon elegido = disponibles.get(opcion - 1);
            if (!control.agregarPokemon(elegido)) {
                System.out.println("Este Pokémon ya fue seleccionado por otro entrenador.");
            } else {
                seleccionados.add(elegido);
                System.out.println("¡Has seleccionado a " + elegido.getNombre() + "!\n");
            }
        }

        return new Entrenador(nombre, seleccionados.get(0), seleccionados.get(1), seleccionados.get(2), seleccionados.get(3));
    }
}
