package move;

import ru.ifmo.se.pokemon.*;

public final class DragonDance extends StatusMove {
    public DragonDance() {
        super(Type.DRAGON, 0, 1.0);
    }

    @Override
    public void applySelfEffects(Pokemon p) {
        p.setMod(Stat.ATTACK, 1);
        p.setMod(Stat.SPEED, 1);
    }

    @Override
    public String describe() {
        return "использует Dragon Dance";
    }
}
