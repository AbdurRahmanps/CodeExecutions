package Optional;

import java.util.Optional;

class User {
    private String name;
    private String email;
    private Integer age;

    public User(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
}

public class OptionalExml {
    public static void main(String[] args) {

        // ofNullable() – wrap nullable database value
        Optional<User> userOpt = Optional.ofNullable(fetchUserFromDb());


        // isPresent() / isEmpty()
        if (userOpt.isEmpty()) {
            System.out.println("User not found..!");
        }

        if (userOpt.isPresent()) {
            System.out.println("User  found..!");
        }

        // orElse() – return default value when empty
        User user = userOpt.orElse(new User("Guest", "guest@xyz.com", 0));

        System.out.println("\nUser Name (orElse): " + user.getName());

        // orElseGet() – lazy default
        User user2 = userOpt.orElseGet(() -> createDefaultUser());

        System.out.println("User Name (orElseGet): " + user2.getName());

        // orElseThrow() – throw exception if empty
        try {
            User user3 = userOpt.orElseThrow(() -> new RuntimeException("User Missing"));
            System.out.println("User from orElseThrow: " + user3.getName());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // ifPresent() – run only if value exists
        userOpt.ifPresent(u -> System.out.println("\nUser Email: " + u.getEmail()));

        // map() – transform value
        Optional<Integer> ageOpt = userOpt.map(User::getAge);
        ageOpt.ifPresent(age -> System.out.println("Age: " + age));

        // Bonus: filter() – condition check
        Optional<User> adultOpt = userOpt.filter(u -> u.getAge() >= 18);

        System.out.println("Is Adult? " + adultOpt.isPresent());
    }

    // Simulate DB fetch (can return null)
    static User fetchUserFromDb() {

        // returning null to simulate "user not found"
          return new User("Abdur" , "abdur@gmail.com" , 22);
         //return null;
    }

    static User createDefaultUser() {
        System.out.println("Lazy default user created (orElseGet executed)");
        return new User("Lazy-Guest", "lazy@xyz.com", 0);
    }
}
