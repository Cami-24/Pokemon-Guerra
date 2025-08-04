import java.util.Scanner;

public class Pelea {
    private Entrenador entrenador1;
    private Entrenador entrenador2;

    public Pelea(Entrenador entrenador1, Entrenador entrenador2) {
        this.entrenador1 = entrenador1;
        this.entrenador2 = entrenador2;
    }

    public ResultadoPelea iniciarPeleaInteractiva(Scanner scanner) {
        int rondasGanadas1 = 0;
        int rondasGanadas2 = 0;
        int[] ganadorRonda = new int[4]; // 1: gana entrenador1, 2: gana entrenador2, 0: empate
        boolean[] habilidadUsada1 = new boolean[4];
        boolean[] habilidadUsada2 = new boolean[4];

        for (int ronda = 1; ronda <= 4; ronda++) {
            System.out.println("\n--- RONDA " + ronda + " ---");

            Pokemon poke1 = obtenerPokemonPorRonda(entrenador1, ronda);
            Pokemon poke2 = obtenerPokemonPorRonda(entrenador2, ronda);

            System.out.println(entrenador1.getNombre() + " usa a " + poke1.getNombre());
            System.out.println(entrenador2.getNombre() + " usa a " + poke2.getNombre());

            boolean usar1 = preguntarUsoHabilidad(scanner, entrenador1, poke1);
            boolean usar2 = preguntarUsoHabilidad(scanner, entrenador2, poke2);

            int ataqueTotal1 = poke1.getAtaque();
            int ataqueTotal2 = poke2.getAtaque();

            habilidadUsada1[ronda - 1] = false;
            habilidadUsada2[ronda - 1] = false;

            if (usar1 && !poke1.isYaUsado() && poke1.activarHabilidad()) {
                ataqueTotal1 += poke1.getValorEfecto();
                poke1.marcarComoUsado();
                habilidadUsada1[ronda - 1] = true;
                System.out.println("→ " + entrenador1.getNombre() + " activó su habilidad con éxito.");
            }

            if (usar2 && !poke2.isYaUsado() && poke2.activarHabilidad()) {
                ataqueTotal2 += poke2.getValorEfecto();
                poke2.marcarComoUsado();
                habilidadUsada2[ronda - 1] = true;
                System.out.println("→ " + entrenador2.getNombre() + " activó su habilidad con éxito.");
            }

            ataqueTotal1 = aplicarEfectoTipo(poke1, poke2, ataqueTotal1);
            ataqueTotal2 = aplicarEfectoTipo(poke2, poke1, ataqueTotal2);

            System.out.println("Ataque total de " + poke1.getNombre() + ": " + ataqueTotal1);
            System.out.println("Ataque total de " + poke2.getNombre() + ": " + ataqueTotal2);

            if (ataqueTotal1 > ataqueTotal2) {
                rondasGanadas1++;
                ganadorRonda[ronda - 1] = 1;
            } else if (ataqueTotal2 > ataqueTotal1) {
                rondasGanadas2++;
                ganadorRonda[ronda - 1] = 2;
            } else {
                ganadorRonda[ronda - 1] = 0;
            }
        }

        int ganadorFinal = 0;
        if (rondasGanadas1 > rondasGanadas2) {
            ganadorFinal = 1;
        } else if (rondasGanadas2 > rondasGanadas1) {
            ganadorFinal = 2;
        }

        return new ResultadoPelea(rondasGanadas1, rondasGanadas2, ganadorRonda, ganadorFinal, habilidadUsada1, habilidadUsada2);
    }

    // Método auxiliar para preguntar si se usa habilidad especial
    private boolean preguntarUsoHabilidad(Scanner scanner, Entrenador entrenador, Pokemon poke) {
        if (poke.isYaUsado()) {
            System.out.println(entrenador.getNombre() + ": " + poke.getNombre() + " ya usó su habilidad.");
            return false;
        }

        System.out.print(entrenador.getNombre() + ", ¿quieres usar la habilidad especial de " + poke.getNombre() +
                " (" + poke.getNombreHabilidad() + ")? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s");
    }

    // Método para obtener el Pokémon correspondiente a la ronda
    private Pokemon obtenerPokemonPorRonda(Entrenador entrenador, int ronda) {
        switch (ronda) {
            case 1: return entrenador.getPokemon1();
            case 2: return entrenador.getPokemon2();
            case 3: return entrenador.getPokemon3();
            case 4: return entrenador.getPokemon4();
            default: return null;
        }
    }

    // Aplica efecto según tipo elemental
    private int aplicarEfectoTipo(Pokemon atacante, Pokemon defensor, int ataqueBase) {
        String tipoA = atacante.getTipo().toLowerCase();
        String tipoD = defensor.getTipo().toLowerCase();

        // Ventajas elementales
        if ((tipoA.equals("fuego") && tipoD.equals("planta")) ||
            (tipoA.equals("planta") && tipoD.equals("agua")) ||
            (tipoA.equals("agua") && tipoD.equals("fuego")) ||
            (tipoA.equals("eléctrico") && tipoD.equals("agua"))) {
            return ataqueBase + 20;
        }

        // Desventajas elementales
        if ((tipoA.equals("fuego") && tipoD.equals("agua")) ||
            (tipoA.equals("planta") && tipoD.equals("fuego")) ||
            (tipoA.equals("agua") && tipoD.equals("planta")) ||
            (tipoA.equals("agua") && tipoD.equals("eléctrico"))) {
            return ataqueBase - 10;
        }

        return ataqueBase; // neutral
    }

    // Clase interna para encapsular el resultado
    public static class ResultadoPelea {
        public final int rondasGanadas1;
        public final int rondasGanadas2;
        public final int[] ganadorRonda;
        public final int ganadorFinal;
        public final boolean[] habilidadUsada1;
        public final boolean[] habilidadUsada2;

        public ResultadoPelea(int r1, int r2, int[] gr, int gf, boolean[] hu1, boolean[] hu2) {
            this.rondasGanadas1 = r1;
            this.rondasGanadas2 = r2;
            this.ganadorRonda = gr;
            this.ganadorFinal = gf;
            this.habilidadUsada1 = hu1;
            this.habilidadUsada2 = hu2;
        }
    }
}
