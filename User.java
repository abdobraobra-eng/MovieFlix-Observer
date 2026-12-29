public class User implements Observer {
    private String username;

    public User(String username) {
        this.username = username;
    }

    @Override
    public void update(String movieName, String genre) {
        System.out.println("Hi " + username + "! New " + genre + " movie uploaded: " + movieName);
    }
}