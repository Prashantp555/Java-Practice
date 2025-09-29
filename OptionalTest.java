import java.util.Optional;

public class OptionalTest {
    private static String email = null;

    public static Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}

    public static void main(String[] args) {
        OptionalTest.getEmail().ifPresent(e -> System.out.println("Email: " + e));
}