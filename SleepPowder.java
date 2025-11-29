import ru.ifmo.se.pokemon.*;

public final class SleepPowder extends StatusMove {
    public SleepPowder() {
        super(Type.GRASS, 0, 75); 
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
             Effect e = new Effect().turns((int)(Math.random() * 3) + 1).condition(Status.SLEEP);
        p.addEffect(e);
    }

    @Override
    protected String describe() {
        return "using Sleep Powder";
    }
}