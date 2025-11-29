import ru.ifmo.se.pokemon.*;

public final class BulkUp extends StatusMove {
    public BulkUp() {
        super(Type.FIGHTING, 0, 0); 
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
         Effect e = new Effect().condition(Status.SLEEP);
        p.addEffect(e);
        p.setMod(Stat.HP, 0);
        
            p.setMod(Stat.ATTACK, 1);
            p.setMod(Stat.DEFENSE, 1);
    }

    @Override
    protected String describe() {
        return "using Bulk Up";
    }
}
