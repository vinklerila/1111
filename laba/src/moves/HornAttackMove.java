package moves;

import ru.ifmo.se.pokemon.*;

public final class HornAttackMove extends PhysicalMove {
    public HornAttackMove() {
        super(Type.NORMAL, 65, 100);
    }

    @Override
    protected String describe() {
        return "uses Horn Attack";
    }
}
