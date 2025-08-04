import java.util.HashSet;
import java.util.Set;

public class ControlPokemon {
    private Set<String> nombresUsados;

    public ControlPokemon() {
        nombresUsados = new HashSet<>();
    }

    public boolean agregarPokemon(Pokemon pokemon) {
        if (nombresUsados.contains(pokemon.getNombre())) {
            // El nombre ya fue usado
            return false;
        } else {
            nombresUsados.add(pokemon.getNombre());
            return true;
        }
    }

}
