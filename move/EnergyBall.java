package move;

import ru.ifmo.se.pokemon.*; //SpecialMove, Type, Pokemon y Stat

public final class EnergyBall extends SpecialMove {
    public EnergyBall() { //le pasa tres datos al constructor de especiales
        super(Type.GRASS, 80, 1.0); //Potencia y precision
    }

    @Override
    public void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.1) {
            p.setMod(Stat.SPECIAL_DEFENSE, -1);
        }
    }

    @Override
    public String describe() {
        return "использует Energy Ball";
    }
}
