package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public final class Azelf extends Pokemon {
    public Azelf(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC);
        setStats(75, 125, 70, 125, 70, 115);
        setMove(new PsychicMove(), new DazzlingGleamMove(), new NastyPlotMove(), new SwiftMove());
    }
}
