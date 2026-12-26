class Login {

    public static boolean validateLogin(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        if (password == null || password.length() < 8) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        String username = "kaish";
        String password = "java12345";

        if (validateLogin(username, password)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Credentials!");
        }
    }
}