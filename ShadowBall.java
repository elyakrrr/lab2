import ru.ifmo.se.pokemon.*;

public final class ShadowBall extends StatusMove {
    public ShadowBall() {
        super(Type.GHOST, 80, 100); 
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.2) {
            p.setMod(Stat.SPECIAL_DEFENSE, -1);
        }
    }

    @Override
    protected String describe() {
        return "using Shadow Ball";
    }
}