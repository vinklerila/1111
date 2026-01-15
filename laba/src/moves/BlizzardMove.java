package moves;

import ru.ifmo.se.pokemon.*;

public final class BlizzardMove extends SpecialMove {
    public BlizzardMove() {
        super(Type.ICE, 110, 70);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        for (Type t : p.getTypes()) {
            if (t == Type.ICE) return; // Ice type can't be frozen (как в играх)
        }
        if (Math.random() <= 0.10) {
            Effect.freeze(p);
        }
    }

    @Override
    protected String describe() {
        return "uses Blizzard";
    }
}
