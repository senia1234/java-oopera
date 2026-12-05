public class Director extends Person {
    Gender gender;
    int numberOfShows;

    public Director(String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname);
        this.gender = gender;
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return "Director{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", numberOfShows=" + numberOfShows +
                '}';
    }
}