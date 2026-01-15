package moves;

import ru.ifmo.se.pokemon.*;

public final class DazzlingGleamMove extends SpecialMove {
    public DazzlingGleamMove() {
        super(Type.FAIRY, 80, 100);
    }

    @Override
    protected String describe() {
        return "uses Dazzling Gleam";
    }
}
