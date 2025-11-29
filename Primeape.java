import ru.ifmo.se.pokemon.*;
public class Primeape extends Pokemon {
    public Primeape(String name, int level) {
        super(name, level);
        setType(Type.FIGHTING);
        setStats(65, 105, 60, 60, 70, 95);
        this.addMove(new CrossChop());
        this.addMove(new Overheat());
        this.addMove(new BulkUp());
        this.addMove(new StoneEdge());
    }
}