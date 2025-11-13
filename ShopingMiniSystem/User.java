abstract class User {
    String username;
    String password;


    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    abstract String getUsername();
    abstract String getPassword();
}
