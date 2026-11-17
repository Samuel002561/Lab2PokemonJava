package move;

import ru.ifmo.se.pokemon.*;

public final class FurySwipes extends PhysicalMove {
    public FurySwipes() {
        super(Type.NORMAL, 18, 0.8, 0, 2 + (int) (Math.random() * 4));
    } //tipo, potencia, precision, prioridad y num de golpes

    @Override
    public String describe() {
        return "использует Fury Swipes";
    }
}
