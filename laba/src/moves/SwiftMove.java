package moves;

import ru.ifmo.se.pokemon.*;

public final class SwiftMove extends SpecialMove {
    public SwiftMove() {
        super(Type.NORMAL, 60, Double.POSITIVE_INFINITY);
    }

    @Override
    protected boolean checkAccuracy(Pokemon att, Pokemon def) {
        return true; // Swift never misses
    }

    @Override
    protected String describe() {
        return "uses Swift";
    }
}
