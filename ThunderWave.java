import ru.ifmo.se.pokemon.*;

public final class ThunderWave extends StatusMove {
    public ThunderWave() {
        super(Type.ELECTRIC, 0, 90); 
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.25) {
           Effect e = new Effect().condition(Status.PARALYZE);
            p.addEffect(e);
            p.setMod(Stat.SPEED, (int)(p.getStat(Stat.SPEED) * 0.5));
        }
    }

    @Override
    protected String describe() {
        return "using Thunder Wave";
    }
}