package move;

import ru.ifmo.se.pokemon.*;

public final class AerialAce extends PhysicalMove {
    public AerialAce() {
        super(Type.FLYING, 60, 1.0);
    }

    // Aerial Ace nunca falla, por lo que se sobreescribe el método checkAccuracy para que siempre devuelva true
    @Override
    public boolean checkAccuracy(Pokemon att, Pokemon def) {
        return true;
    }

    @Override
    public String describe() {
        return "использует Aerial Ace";
    }
}
