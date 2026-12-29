import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieFlix implements Subject {
    private Map<String, List<Observer>> subscribers = new HashMap<>();

    public MovieFlix() {
        subscribers.put("Thriller", new ArrayList<>());
        subscribers.put("Horror", new ArrayList<>());
        subscribers.put("Comedy", new ArrayList<>());
    }

    @Override
    public void subscribe(String genre, Observer user) {
        if (subscribers.containsKey(genre)) {
            subscribers.get(genre).add(user);
        }
    }

    @Override
    public void unsubscribe(String genre, Observer user) {
        if (subscribers.containsKey(genre)) {
            subscribers.get(genre).remove(user);
        }
    }

    @Override
    public void notifyUsers(String movieName, String genre) {
        List<Observer> users = subscribers.get(genre);
        if (users != null) {
            for (Observer user : users) {
                user.update(movieName, genre);
            }
        }
    }

    public void uploadMovie(String movieName, String genre) {
        System.out.println("\n[MovieFlix] Uploading: " + movieName + " (" + genre + ")");
        notifyUsers(movieName, genre);
    }
}