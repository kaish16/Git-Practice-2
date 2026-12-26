
class LoginTest {

    public static void main(String[] args) {

        check("Valid credentials",
              Login.validateLogin("kaish", "java12345"), true);

        check("Empty username",
              Login.validateLogin("", "java12345"), false);

        check("Spaces in username",
              Login.validateLogin("   ", "java12345"), false);

        check("Exactly 8 character password",
              Login.validateLogin("kaish", "java1234"), true);

        check("Short password",
              Login.validateLogin("kaish", "java12"), false);

        check("Null username",
              Login.validateLogin(null, "java12345"), false);

        check("Null password",
              Login.validateLogin("kaish", null), false);
    }

    static void check(String testName, boolean actual, boolean expected) {

        if (actual == expected) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }
}
