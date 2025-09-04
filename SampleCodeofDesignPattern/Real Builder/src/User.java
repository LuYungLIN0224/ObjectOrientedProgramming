public class User {
    private String firstName;
    private String lastName;
    private int age;
    private String phone;
    private String address;
    public User(){

    }
    public User(UserBuilder builder){
        this.firstName=builder.firstName;
        this.lastName=builder.lastName;
        this.age=builder.age;
        this.phone=builder.phone;
        this.address=builder.address;
    }
    public void printInfo() {
        System.out.println("firstName: " + firstName);
        System.out.println("lastName: " + lastName);
        System.out.println("Age: " + age + ", phone: " + phone );
        System.out.println("Address: " + address);
    }

    public static class UserBuilder{
        private final String firstName;
        private final String lastName;
        private int age;
        private String phone;
        private String address;
        public UserBuilder(String firstName,String lastName){
            this.firstName=firstName;
            this.lastName=lastName;
        }
        public UserBuilder age(int age){
            this.age=age;
            return this;
        }
        public  UserBuilder phone(String phone){
            this.phone=phone;
            return this;
        }
        public  UserBuilder address(String adderss){
            this.address=adderss;
            return this;
        }

        public User build(){
            User user=new User(this);
            return user;
        }
    }
}

