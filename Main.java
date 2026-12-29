public class Main {
    public static void main(String[] args) {
        MovieFlix app = new MovieFlix();

        User u1 = new User("Abdallah");
        User u2 = new User("Ahmad");
        User u3 = new User("Omar");

        app.subscribe("Thriller", u1);
        app.subscribe("Comedy", u1);

        app.subscribe("Horror", u2);

        app.subscribe("Comedy", u3);
        app.subscribe("Horror", u3);

        app.uploadMovie("The Dark Night", "Thriller");
        app.uploadMovie("The Conjuring", "Horror");

        app.unsubscribe("Comedy", u1);

        app.uploadMovie("Home Alone", "Comedy");
    }
}