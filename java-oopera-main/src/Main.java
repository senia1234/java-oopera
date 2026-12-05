import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Actor actor1 = new Actor("Johnny", "Depp", Gender.MALE, 173.0);
        Actor actor2 = new Actor("Nicolas", "Cage", Gender.MALE, 183.0);
        Actor actor3 = new Actor("Sigourney", "Weaver", Gender.FEMALE, 182.0);
        Actor actor4 = new Actor("Keanu", "Reeves", Gender.MALE, 186.0);
        Director director1 = new Director("Ridley", "Scott", Gender.MALE, 50);
        Director director2 = new Director("Michael", "Bay", Gender.MALE, 23);
        MusicAuthor musicAuthor = new MusicAuthor("Richard", "Vaghner");
        Choreographer choreographer = new Choreographer("Boris", "Eifman");
        Show drama = new Show("Драма", "Still in time for love", 3, director1, new ArrayList<>());
        Opera opera = new Opera("Опера", "The Rhine gold", 4, director2, new ArrayList<>(), musicAuthor, "The entrance of the gods into Valhalla", 80);
        Ballet ballet = new Ballet("Балет", "The Drunken Pirate", 2, director2, new ArrayList<>(), musicAuthor, "Collection of Pirate Stories", choreographer);

        drama.addActor(actor2);
        drama.addActor(actor3);
        System.out.println();
        System.out.println(drama);
        System.out.println();

        opera.addActor(actor1);
        opera.addActor(actor2);
        opera.addActor(actor3);
        System.out.println(opera);
        System.out.println();

        ballet.addActor(actor4);
        ballet.addActor(actor2);
        System.out.println(ballet);
        System.out.println();

        drama.printActors();
        System.out.println();
        opera.printActors();
        System.out.println();
        ballet.printActors();
        System.out.println();

        opera.replaceActor(actor4, "Cage");
        opera.printActors();
        System.out.println();

        drama.replaceActor(actor4, "Reeves");
        drama.printActors();
        System.out.println();


        opera.printLibretto();
        System.out.println();
        ballet.printLibretto();
    }
}
