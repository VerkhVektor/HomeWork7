//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int budget1 = 1000;
    int day1 = 1;
    for (;budget1 > 100; day1++){
        if (day1 % 5 != 0){
            budget1 -= 100;
        }
    }
    System.out.println("Денег хватит на " + day1 + " дней");
    // Четвертая задача
    int month = 0;
    double total = 0;
    while(true) {
        if (total >= 12000000){
            break;
        }else if (month % 6 == 0) {
            total = total * 1.07 + 15000;
        }else {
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
    while (charge<=100){

        if (minute % 10 == 0 && minute != 0){
            overheats ++;
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "% ");
                break;
            }
            minuteOfRest +=2;
            minute++;
            continue;
        }
        minute++;
        charge+=2;


    }
    int totalMinute = minute + minuteOfRest;
    System.out.println("«Время зарядки составило  " + totalMinute +" минут  ");


}


