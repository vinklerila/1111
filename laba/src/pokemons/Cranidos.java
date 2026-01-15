package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public class Cranidos extends Pokemon {
    public Cranidos(String name, int level) {
        super(name, level);
        setType(Type.ROCK);
        setStats(67, 125, 40, 30, 30, 58);
        setMove(new AncientPowerMove(), new RestMove(), new FocusEnergyMove());
    }
}
