import ru.ifmo.se.pokemon.*;
public class Mankey extends Pokemon {
    public Mankey(String name, int level) {
        super(name, level);
        setType(Type.FIGHTING);
        setStats(0, 0, 0, 0, 0, 0);
        this.addMove(new CrossChop());
        this.addMove(new Overheat());
        this.addMove(new BulkUp());
    }
}