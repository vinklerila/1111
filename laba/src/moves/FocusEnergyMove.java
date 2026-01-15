package moves;

import ru.ifmo.se.pokemon.*;

public final class FocusEnergyMove extends StatusMove {
    public FocusEnergyMove() {
        super(Type.NORMAL, 0, Double.POSITIVE_INFINITY);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {

        p.setMod(Stat.SPEED, 2);
    }

    @Override
    protected String describe() {
        return "uses Focus Energy";
    }
}
