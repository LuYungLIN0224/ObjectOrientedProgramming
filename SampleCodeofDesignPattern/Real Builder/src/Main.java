public class  Main {
    public static void main(String[] args) {
        User user1=new User.UserBuilder("LOKESH","GUPTA")
                .age(30)
                .phone("1234567")
                .address("Fake address 1234")
                .build();
        user1.printInfo();
        User user2=new User.UserBuilder("Super","Man")
                .build();
        user2.printInfo();
    }
}