import java.util.ArrayList;

public class Opera extends MusicalShow {
    private final int choreSize;

    public Opera(String showType, String title, double duration, Director director, ArrayList<Actor> listOfActors, MusicAuthor musicAuthor, String librettoText, int choreSize) {
        super(showType, title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreSize = choreSize;
    }
}