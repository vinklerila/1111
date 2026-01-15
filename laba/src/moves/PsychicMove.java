package moves;

import ru.ifmo.se.pokemon.*;

public final class PsychicMove extends SpecialMove {
    public PsychicMove() {
        super(Type.PSYCHIC, 90, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.10) {
            p.setMod(Stat.SPECIAL_DEFENSE, -1);
        }
    }

    @Override
    protected String describe() {
        return "uses Psychic";
    }
}
