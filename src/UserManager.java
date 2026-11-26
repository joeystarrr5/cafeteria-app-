public interface UserManager<T extends User> {
    boolean register(T user);
    T get(String id);
}