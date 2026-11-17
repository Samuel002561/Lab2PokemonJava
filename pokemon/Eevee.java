package pokemon;

import ru.ifmo.se.pokemon.*;
import move.*;

public class Eevee extends Pokemon {
    public Eevee(String name, int level) {
        super(name, level); //la clase padre, Pokemon
        setType(Type.NORMAL);
        setStats(55, 55, 50, 45, 65, 55);
        addMove(new ShadowBall());
        addMove(new Rest());
        addMove(new QuickAttack()); //esta y el tipo las puedo llamar desde acá por que estan protejidos
    }
}
