package move;

import ru.ifmo.se.pokemon.*;

public final class Roost extends StatusMove {
    public Roost() {
        super(Type.FLYING, 0, 1.0);
    }

    //restaura la mitad de los PS del Pokémon que lo usa
    @Override
    public void applySelfEffects(Pokemon p) {
        int heal = (int) Math.round(p.getStat(Stat.HP) / 2);
        p.setMod(Stat.HP, -heal);
    }

    @Override
    public String describe() {
        return "использует Roost";
    }
}
