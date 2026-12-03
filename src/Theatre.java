// Проект «Опера» — Яндекс Практикум, модуль 5 ООП
// GitHub: https://github.com/Ckomopox80/java-oopera
import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {

        Director director1 = new Director("Иван", "Петров", Gender.MALE, 15);
        Director director2 = new Director("Елена", "Смирнова", Gender.FEMALE, 8);

        Actor actor1 = new Actor("Анна", "Иванова", Gender.FEMALE, 165);
        Actor actor2 = new Actor("Пётр", "Сидоров", Gender.MALE, 180);
        Actor actor3 = new Actor("Мария", "Козлова", Gender.FEMALE, 170);
        Actor actor4 = new Actor("Ольга", "Смирнова", Gender.FEMALE, 168); // для замены

        Person musicAuthor = new Person("Пётр", "Чайковский", Gender.MALE);
        Person choreographer = new Person("Мариус", "Петипа", Gender.MALE);

        Show regularShow = new Show("Вишнёвый сад", 150, director1, new ArrayList<>());
        System.out.println("Создан спектакль \"Вишнёвый сад\"");
        System.out.println("Добавляем актёров:");
        regularShow.addActor(actor1);
        regularShow.addActor(actor2);


        Opera opera = new Opera("Травиата", 180, director2, new ArrayList<>(), musicAuthor, "Либретто оперы Травиата о любви и трагедии...", 25);
        System.out.println("\nСоздана опера \"Травиата\"");
        System.out.println("Добавляем актёров:");
        opera.addActor(actor2);
        opera.addActor(actor3);

        Ballet ballet = new Ballet("Лебединое озеро", 120, director1, new ArrayList<>(), musicAuthor, "Либретто балета Лебединое озеро о принцессе-лебеде...", choreographer);
        System.out.println("\nСоздан балет \"Лебединое озеро\"");
        System.out.println("Добавляем актёров:");
        ballet.addActor(actor1);
        ballet.addActor(actor3);

        System.out.println("\nПытаемся повторно добавить актёра Анну Иванову в балет \"Лебединое озеро\":");
        ballet.addActor(actor1);

        System.out.println("\nПытаемся повторно добавить актёра Петра Сидорова в оперу \"Травиата\":");
        opera.addActor(actor2);

        System.out.println("\nСпектакль \"Вишнёвый сад\":");
        regularShow.printListOfActors();

        System.out.println("\nОпера \"Травиата\":");
        opera.printListOfActors();

        System.out.println("\nБалет \"Лебединое озеро\":");
        ballet.printListOfActors();

        System.out.println("\nЗаменяем актёра с фамилией \"Иванова\" в балете \"Лебединое озеро\" на " + actor4.name + " " + actor4.surname);
        ballet.changeActor(actor4, "Иванова");

        System.out.println("\nОбновлённый список актёров балета \"Лебединое озеро\":");
        ballet.printListOfActors();

        System.out.println("Пытаемся заменить актёра с фамилией \"Петрова\" в опере \"Травиата\":");
        opera.changeActor(actor4, "Петрова");

        Actor actor5 = new Actor("Екатерина", "Сидорова", Gender.FEMALE, 172);
        Actor actor6 = new Actor("Ольга", "Сидорова", Gender.FEMALE, 165);

        Show testShow = new Show("Тестовый спектакль", 100, director1, new ArrayList<>());
        System.out.println("\nДобавляем двух актёров с фамилией \"Сидорова\":");
        testShow.addActor(actor5);
        testShow.addActor(actor6);

        System.out.println("\nСписок актёров в тестовом спектакле:");
        testShow.printListOfActors();

        System.out.println("\nПытаемся заменить актёра с фамилией \"Сидорова\":");
        Actor newActor = new Actor("Анна", "Петрова", Gender.FEMALE, 170);
        testShow.changeActor(newActor, "Сидорова");

        Actor actor7 = new Actor("Дмитрий", "Волков", Gender.MALE, 185);
        System.out.println("\nДобавляем нового актёра " + actor7.name + " " + actor7.surname + " в спектакль \"Вишнёвый сад\":");
        regularShow.addActor(actor7);

        System.out.println("\nОбновлённый список актёров спектакля \"Вишнёвый сад\":");
        regularShow.printListOfActors();

        System.out.println("\nЛибретто оперы \"Травиата\":");
        opera.printLibrettoText();

        System.out.println("\nЛибретто балета \"Лебединое озеро\":");
        ballet.printLibrettoText();
    }
}