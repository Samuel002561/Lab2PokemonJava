package move;

import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 1.0);
    }

    // полностью восстанавливает HP и усыпляет на 2 хода
    @Override
    public void applySelfEffects(Pokemon p) {
        p.restore();
        p.setCondition(new Effect().condition(Status.SLEEP).turns(2));
    }

    @Override
    public String describe() {
        return "использует Rest";
    }
}
