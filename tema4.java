
class Test {
    private int numar;
    private char litera;

    public void afisare() {
        System.out.println("numar = " + numar);
        System.out.println("litera = " + litera);
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.afisare();
    }
}