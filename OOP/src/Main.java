public class Main {
    public static void main(String[] args) {
        bikeProperties bike1 = new bikeProperties();
        bike1.functionalityTest();
        bike1.stability();
        bike1.startBike();
        bike1.tiresReady();

        mammals cow = new mammals("Cow", 4);
        mammals dog = new mammals("Dog", 4);
        System.out.println(cow.species);
        System.out.println(dog.species);
        System.out.println(cow.WalksOn);
        System.out.println(dog.WalksOn);
        mammals m1 = new mammals("dog", 4);
        mammals m2 = new mammals("cow", 4);
        System.out.println(m1.species);
        System.out.println(m2.species);
        System.out.println(m1.WalksOn);
        System.out.println(m2.WalksOn);
    }
}