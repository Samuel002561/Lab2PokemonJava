package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public final class Tropius extends Pokemon {
    public Tropius(String name, int level) {
        super(name, level);
        setType(Type.GRASS, Type.FLYING);
        setStats(99, 68, 83, 72, 87, 51);
        addMove(new EnergyBall());
        addMove(new AerialAce());
        addMove(new DragonDance());
        addMove(new Roost());
    }
}
