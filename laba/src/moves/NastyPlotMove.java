package moves;

import ru.ifmo.se.pokemon.*;

public final class NastyPlotMove extends StatusMove {
    public NastyPlotMove() {
        super(Type.DARK, 0, Double.POSITIVE_INFINITY);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.SPECIAL_ATTACK, 2);
    }

    @Override
    protected String describe() {
        return "uses Nasty Plot";
    }
}
