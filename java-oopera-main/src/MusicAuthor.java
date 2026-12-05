public class MusicAuthor extends Person {

    public MusicAuthor(String name, String surname) {
        super(name, surname);
    }

    @Override
    public String toString() {
        return "MusicAuthor{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
