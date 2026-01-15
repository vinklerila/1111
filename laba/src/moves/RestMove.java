package moves;

import ru.ifmo.se.pokemon.*;

public final class RestMove extends StatusMove {
    public RestMove() {
        super(Type.PSYCHIC, 0, Double.POSITIVE_INFINITY);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        int damageTaken = (int) Math.round(p.getStat(Stat.HP) - p.getHP());
        if (damageTaken > 0) {
            p.setMod(Stat.HP, -damageTaken); // heal to full
        }
        Effect.sleep(p);
    }

    @Override
    protected String describe() {
        return "uses Rest";
    }
}
