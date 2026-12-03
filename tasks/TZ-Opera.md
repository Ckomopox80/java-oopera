# Техническое задание проекта «Опера»

> Яндекс Практикум, модуль 5 «ООП Продвинутый уровень»

## Описание

Смоделировать работу оперного театра с использованием ООП: наследование, полиморфизм, абстрактные классы и интерфейсы.

## Иерархия классов

```
Gender (enum)
  ├── MALE
  └── FEMALE

Person (базовый)
  ├── name, surname, gender
  ├── Actor (extends Person) — height
  └── Director (extends Person) — numberOfShows

Show (базовый)
  ├── title, duration, director, listOfActors
  ├── MusicalShow (extends Show) — librettoText, musicAuthor
  │   ├── Ballet (extends MusicalShow) — choreographer
  │   └── Opera (extends MusicalShow) — choirSize

Theatre (main) — точка входа
```

## Требования к методам

### Show
- `printDirector()` — печать режиссёра
- `printListOfActors()` — печать списка актёров
- `addActor(Actor)` — добавить актёра (проверка дубликатов)
- `changeActor(Actor, surname)` — заменить актёра

### Actor
- `equals()` и `hashCode()` по name, surname, height
- `toString()` — имя + фамилия + рост

### MusicalShow
- `printLibrettoText()` — печать либретто

### Theatre.main
1. Создать 3 актёра и 2 режиссёра
2. Создать Composer и Choreographer (Person)
3. Создать 3 спектакля: Show, Opera, Ballet
4. Распределить актёров
5. Вывести списки актёров
6. Заменить актёра
7. Вывести либретто для Opera и Ballet

## Проходной балл
5 баллов. После сдачи на дополнительную итерацию проект не принимается.
