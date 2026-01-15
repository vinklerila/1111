package moves;

import ru.ifmo.se.pokemon.*;

public final class FocusBlastMove extends SpecialMove {
    public FocusBlastMove() {
        super(Type.FIGHTING, 120, 70);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.10) {
            p.setMod(Stat.SPECIAL_DEFENSE, -1);
        }
    }

    @Override
    protected String describe() {
        return "uses Focus Blast";
    }
}
