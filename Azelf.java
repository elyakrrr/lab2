import ru.ifmo.se.pokemon.*;
public class Azelf extends Pokemon {
    public Azelf(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC);
        setStats(75, 125, 70, 125, 70, 115);
        this.addMove(new ThunderWave());
        this.addMove(new EnergyBall());
        this.addMove(new Swagger());
        this.addMove(new ShadowBall());
    }
}