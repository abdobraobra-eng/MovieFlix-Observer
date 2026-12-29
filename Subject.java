public interface Subject {
    void subscribe(String genre, Observer user);
    void unsubscribe(String genre, Observer user);
    void notifyUsers(String movieName, String genre);
}