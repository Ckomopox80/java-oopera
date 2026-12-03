# Проект «Опера»

Модуль 5. ООП Продвинутый уровень — Яндекс Практикум

## Описание

Java-проект, моделирующий работу оперного театра с использованием ООП:
наследования, полиморфизма, абстрактных классов и интерфейсов.

## Структура

```
src/
├── Gender.java          — enum: MALE, FEMALE
├── Person.java          — базовый класс: name, surname, gender
├── Actor.java           — актёр (extends Person)
├── Director.java        — режиссёр (extends Person)
├── Show.java            — базовый спектакль
├── MusicalShow.java     — музыкальный спектакль (extends Show)
├── Ballet.java          — балет (extends MusicalShow)
├── Opera.java           — опера (extends MusicalShow)
└── Theatre.java         — точка входа (main)

tasks/
└── TZ-Opera.md          — Техническое задание
```

## Иерархия наследования

```
Gender (enum) → MALE / FEMALE

Person
├── Actor (height)
└── Director (numberOfShows)

Show
├── MusicalShow (librettoText, musicAuthor)
│   ├── Ballet (choreographer)
│   └── Opera (choirSize)

Theatre (main)
```

## Как запустить

```bash
cd src
javac *.java
java Theatre
```

## Исходник

Шаблон репозитория: https://github.com/tema-practicum/java-oopera
