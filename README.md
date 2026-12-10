# Об'єктно-орієнтоване програмування на Java — лабораторні роботи

Виконав: Слабідкер Влад, студент 4 курсу спеціальності 113 «Прикладна математика».

Кожна лабораторна робота — в окремій папці:

| Папка | Тема | Звіт |
|---|---|---|
| [lab01](lab01) | Введення в типи даних і операції над ними | [PDF](lab01/Laboratorna_robota_1_Slabidker_Vlad.pdf) |
| [lab02](lab02) | Аспекти роботи з символами та рядками | [PDF](lab02/Laboratorna_robota_2_Slabidker_Vlad.pdf) |
| [lab03](lab03) | Робота з умовними операторами | [PDF](lab03/Laboratorna_robota_3_Slabidker_Vlad.pdf) |
| [lab04](lab04) | Базові операції з циклами. Типи циклів | [PDF](lab04/Laboratorna_robota_4_Slabidker_Vlad.pdf) |
| [lab05](lab05) | Аспекти застосування масивів | [PDF](lab05/Laboratorna_robota_5_Slabidker_Vlad.pdf) |
| [lab06](lab06) | Налаштунки аргументів командного рядку | [PDF](lab06/Laboratorna_robota_6_Slabidker_Vlad.pdf) |
| [lab07](lab07) | Елементи ООП. Класи та об'єкти | [PDF](lab07/Laboratorna_robota_7_Slabidker_Vlad.pdf) |
| [lab08](lab08) | Цілісність класів та наслідування | [PDF](lab08/Laboratorna_robota_8_Slabidker_Vlad.pdf) |
| [lab09](lab09) | Створення і використання інтерфейсів | [PDF](lab09/Laboratorna_robota_9_Slabidker_Vlad.pdf) |
| [lab10](lab10) | Призначення та обробка виключень | [PDF](lab10/Laboratorna_robota_10_Slabidker_Vlad.pdf) |

Структура папки лабораторної роботи:

```
labNN/
├── src/ua/opu/slabidker/labN/   вихідний код (клас LabN з методом main)
├── report/report.tex            джерело звіту (XeLaTeX)
├── report/output*.txt           протоколи запуску програми, що включені у звіт
└── Laboratorna_robota_N_Slabidker_Vlad.pdf
```

## Запуск

Потрібен JDK 17+.

```bash
javac -encoding UTF-8 -d lab07/out $(find lab07/src -name '*.java')
java -cp lab07/out ua.opu.slabidker.lab7.Lab7
```

Лабораторна №6 приймає аргументи командного рядка:

```bash
java -cp lab06/out ua.opu.slabidker.lab6.Lab6 --name Влад --surname Слабідкер --birthday 05.08.2004 --text "ООП на Java"
```

Проєкт також відкривається в IntelliJ IDEA (`Lab.iml` — кожна `labNN/src` позначена як source root).
