import java.util.ArrayList;

public class Ballet extends MusicalShow {
    private final Choreographer choreographer;

    public Ballet(String showType, String title, double duration, Director director, ArrayList<Actor> listOfActors, MusicAuthor musicAuthor, String librettoText, Choreographer choreographer) {
        super(showType, title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }
}