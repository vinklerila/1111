package moves;

import ru.ifmo.se.pokemon.*;

public final class PeckMove extends PhysicalMove {
    public PeckMove() {
        super(Type.FLYING, 35, 100);
    }

    @Override
    protected String describe() {
        return "uses Peck";
    }
}
