package latihaninterfaces;

public class MainElektronik {
    public static void main(String[] args) {

        TV tv1 = new TV("LED", 20, 3000000, "Hitam", "Samsung");
        SmartFridge sf1 = new SmartFridge(10, 2, 5000000, "Silver", "LG");
        Kulkas kulkas1 = new Kulkas(1, 2500000, "Putih", "Sharp");
        Kipas kipas1 = new Kipas("Standing Fan", 150000, "Putih", "Miyako");

        System.out.println(tv1.getInfo());
        System.out.println();

        System.out.println(kulkas1.getInfo());
        System.out.println();

        System.out.println(sf1.getInfo());
        System.out.println();

        System.out.println(kipas1.getInfo());
    }
}