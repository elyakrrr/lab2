import ru.ifmo.se.pokemon.*;
public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();
        Azelf p1 = new Azelf("Azelf", 1);
        Roselia p2 = new Roselia("Roselia", 1);
        Roserade p3 = new Roserade("Roserade", 1);
        Mankey p4 = new Mankey("Mankey", 1);
        Primeape p5 = new Primeape("Primeape", 1);
        Budew p6 = new Budew("Budew", 1);
        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);
        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);
        b.go();
    }
}