package move;

import ru.ifmo.se.pokemon.*;

public final class Waterfall extends PhysicalMove {
    public Waterfall() {
        super(Type.WATER, 80, 1.0);
    }

    @Override
    public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.2) {
            Effect.flinch(p);
        }
    }

    @Override
    public String describe() {
        return "использует Waterfall";
    }
}
