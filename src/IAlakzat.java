public interface IAlakzat {
    double Kerulet();
    double Terulet();

    default void PrintInfo(){
        System.out.println("Alakzatinfo");
    }
}

class Kor implements  IAlakzat{
    double r;

    public Kor(double r) {
        this.r = r;
    }

    @Override
    public double Kerulet() {
        return Math.PI * r * r;
    }

    @Override
    public double Terulet() {
        return 2 * Math.PI * r;
    }

    @Override
    public void PrintInfo() {
        IAlakzat.super.PrintInfo();
    }
}
