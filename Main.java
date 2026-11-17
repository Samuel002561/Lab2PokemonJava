package lab2;

import ru.ifmo.se.pokemon.*;
import pokemon.*; //todas las clases de ese paquete

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        // Equipo aliado
        b.addAlly(new Tropius("Тропик", 1));
        b.addAlly(new Eevee("Иви", 22));
        b.addAlly(new Vaporeon("Вапорион", 22));

        // Equipo enemigo
        b.addFoe(new Lotad("Лотад", 1));
        b.addFoe(new Lombre("Ломбре", 15));
        b.addFoe(new Ludicolo("Лудиколо", 15));

        b.go();
    }
}
