public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        manager.addUser(new User("Нұрбек", "nurbek@example.com", "Admin"));
        manager.addUser(new User("Амина", "amina@example.com", "User"));

        System.out.println("Бастапқы тізім:");
        manager.printUsers();

        manager.updateUser("amina@example.com", "Амина С.", "Admin");

        manager.removeUser("nurbek@example.com");

        System.out.println("\nӨзгерістен кейінгі тізім:");
        manager.printUsers();
    }
}