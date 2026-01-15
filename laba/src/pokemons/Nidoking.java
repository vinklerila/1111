package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public final class Nidoking extends Nidorino {
    public Nidoking(String name, int level) {
        super(name, level);
        setType(Type.POISON, Type.GROUND);
        setStats(81, 102, 77, 85, 75, 85);
        addMove(new PoisonStingMove());
    }
}
