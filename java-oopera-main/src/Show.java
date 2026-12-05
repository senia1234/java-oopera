import java.util.ArrayList;

public class Show {
    String showType; //Я добавил тип спектакля чтобы было понятнее в toString кому пренадлежат параметры.
    String title;
    double duration;
    Director director;
    ArrayList<Actor> listOfActors;

    public Show(String showType, String title, double duration, Director director, ArrayList<Actor> listOfActors) {
        this.showType = showType;
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void printActors() {
        System.out.println("Актёры спектакля " + "'" + showType + "'" + ": ");
              for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Актёр " + actor + " уже в спектакле");
        } else {
            listOfActors.add(actor);
        }
    }

    public void replaceActor(Actor newActor, String newSurname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).surname.equals(newSurname)) {
                listOfActors.set(i, newActor);
                System.out.println("Актёр " + newSurname + " был изменён на " + newActor.surname);
                return;
            }
        }
        System.out.println("Актёр с фамилией " + newSurname + " нету в списке спектакля");
    }

    @Override
    public String toString() {
        return "Show{" +
                "showType='" + showType + '\'' +
                ", title='" + title + '\'' +
                ", duration=" + duration +
                ", director=" + director +
                ", listOfActors=" + listOfActors +
                '}';
    }
}