import ru.ifmo.se.pokemon.*;

public final class CrossChop extends PhysicalMove {
    public CrossChop() {
        super(Type.FIGHTING, 100, 80); 
    }

    @Override
     protected double calcCriticalHit(Pokemon att, Pokemon def) {
        if (Math.random() < 0.125) { 
            return 2.0; 
        }
        return 1.0;
    }

    @Override
    protected String describe() {
        return "using Cross Chop";
    }
}
