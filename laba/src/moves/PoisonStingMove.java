package moves;

import ru.ifmo.se.pokemon.*;

public final class PoisonStingMove extends PhysicalMove {
    public PoisonStingMove() {
        super(Type.POISON, 15, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.30) {
            Effect.poison(p);
        }
    }

    @Override
    protected String describe() {
        return "uses Poison Sting";
    }
}
