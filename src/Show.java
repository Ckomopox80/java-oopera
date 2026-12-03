import java.util.ArrayList;

public class Show {
    protected String title;
    protected int duration;
    protected Director director;
    protected ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors != null ? listOfActors : new ArrayList<>();
    }

    public void printDirector() {
        System.out.println(director);
    }

    public void printListOfActors() {
        if (listOfActors.isEmpty()) {
            System.out.println("Список актёров пуст.");
            return;
        }
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addActor(Actor newActor) {
        if (newActor == null) {
            System.out.println("Ошибка: передан пустой актёр.");
            return;
        }

        if (listOfActors.contains(newActor)) {
            System.out.println("Такой актёр уже есть в списке!");
            return;
        }
        listOfActors.add(newActor);
        System.out.println("Актёр " + newActor.name + " " + newActor.surname + " добавлен.");
    }

    public void changeActor(Actor newActor, String previousActorSurname) {
        if (newActor == null) {
            System.out.println("Ошибка: передан пустой актёр.");
            return;
        }

        ArrayList<Actor> foundActors = new ArrayList<>();
        for (Actor actor : listOfActors) {
            if (actor.surname.equals(previousActorSurname)) {
                foundActors.add(actor);
            }
        }

        if (foundActors.isEmpty()) {
            System.out.println("Актёр с фамилией \"" + previousActorSurname + "\" не найден!");
            return;
        } else if (foundActors.size() > 1) {
            System.out.println("Найдено несколько актёров с фамилией \"" + previousActorSurname + "\":");
            for (int i = 0; i < foundActors.size(); i++) {
                Actor actor = foundActors.get(i);
                System.out.println("  " + (i + 1) + ". " + actor.name + " " + actor.surname +
                        " (" + actor.height + " см), " + actor.gender);
            }
            System.out.println("Невозможно однозначно определить актёра для замены.");
            System.out.println("Для замены используйте полные данные актёра.");
            return;
        }

        Actor oldActor = foundActors.get(0);
        int index = listOfActors.indexOf(oldActor);
        listOfActors.set(index, newActor);
        System.out.println("Актёр " + oldActor.name + " " + oldActor.surname +
                " (" + oldActor.height + " см) заменён на " +
                newActor.name + " " + newActor.surname +
                " (" + newActor.height + " см)");
    }
}