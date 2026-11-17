package move;

import ru.ifmo.se.pokemon.*;

public final class IceBeam extends SpecialMove {
    public IceBeam() {
        super(Type.ICE, 95, 1.0);
    }

    @Override
    public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.1) {
            Effect.freeze(p);
        }
    }

    @Override
    public String describe() {
        return "использует Ice Beam";
    }
}
