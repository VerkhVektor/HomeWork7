void main() {
    // Первое задание
    int firstFriday = 5;
    for (int i = 1; i <= 31; i++) {
        System.out.println(i);
        if (i == firstFriday) {
            System.out.println("Сегодня пятница," + i + "-е число. Необходимо подготовить отчет");
            firstFriday += 7;
        }

    }

    // Второе задание
    int metr = 0;
    int marathon = 42195;
    do {
        if (metr % 500 == 0) {
            int result = marathon - metr;
            System.out.println("Держитесь! Осталось " + result + " метров1");
        }
        metr++;
    }
    while (metr < 42195);

    for (int i = 0; i <= 42195; i++) {
        if ((i % 500) == 0 || i == 0) {
            int result1 = marathon - i;
            System.out.println("Держитесь! Осталось " + result1 + " метров2");
        }
    }

    // Третье задание
    int day = 1;
    Scanner scanner1 = new Scanner(System.in);
    System.out.println("Введите сумму:");
    int budget = scanner1.nextInt();
    while (budget > 100) {
        day++;
        if (day % 5 == 0) {
            continue;
        } else {
            budget -= 100;
        }

    }
    System.out.println("Денег хватит на " + day + " дней");

    int budget1 = 1000;
    int day1 = 1;
    for (; budget1 > 100; day1++) {
        if (day1 % 5 != 0) {
            budget1 -= 100;
        }
    }
    System.out.println("Денег хватит на " + day1 + " дней");
    // Четвертая задача
    int month = 0;
    double total = 0;
    while (true) {
        if (total >= 12000000) {
            break;
        } else if (month % 6 == 0) {
            total = total * 1.07 + 15000;
        } else {
            total += 15000;
        }
        month++;
        System.out.println("Сейчас " + month + " месяц, наколпленная сумма - " + total);
    }


    // 5ая задача
    int charge = 20;
    int minute = 0;
    int overheats = 0;
    int minuteOfRest = 0;
    while (charge <= 100) {

        if (minute % 10 == 0 && minute != 0) {
            overheats++;
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "% ");
                break;
            }
            minuteOfRest += 2;
            minute++;
            continue;
        }
        minute++;
        charge += 2;


    }
    int totalMinute = minute + minuteOfRest;
    System.out.println("«Время зарядки составило  " + totalMinute + " минут  ");


}





