public class Main {
    public static void main(String[] args) {
        //Exercise 1
        System.out.println("***Задача 1***");
        int firstFriday = 5;
        for (int date = 1; date <= 31; date++) {
            if (date == firstFriday) {
                System.out.println("Сегодня пятница, " + date + "-е число. Необходимо подготовить отчет.");
                firstFriday = firstFriday + 7;
            }
        }
        //Exercise 2.1
        System.out.println("***Задача 2.1***");
        int dist = 0;
        int distLeft;
        do {
            dist++;
            if (dist % 500 == 0) {
                distLeft = 42195 - dist;
                System.out.println("Держитесь! Осталось" + distLeft + " метров.");
            }
        } while (dist <= 42195);
        //Exercise 2.2
        System.out.println("***Задача 2.2***");
        dist = 0;
        for ( ; dist <= 42195; ) {
            dist++;
            if (dist % 500 == 0) {
                distLeft = 42195 - dist;
                System.out.println("Держитесь! Осталось" + distLeft + " метров.");
            }
        }
        //Exercise 3.1
        System.out.println("***Задача 3.1***");
        int Balance = 1500;
        int CurrentDay = 0;
        System.out.println("Ваш депозит: " + Balance);
        while (Balance >= 100) {
            CurrentDay++;
            if (CurrentDay % 5 == 0) {
                //System.out.println("Сегодня 5-й день, для вас бесплатная парковка");
                continue;
            }
            Balance = Balance - 100;
            //System.out.println("Текущий баланс: " + Balance + ", текущий день " + CurrentDay);
        }
        System.out.println("Депозита хватит на: " + CurrentDay + " дней парковки.");
        //Exercise 3.2
        System.out.println("***Задача 3.2***");
        Balance = 1500;
        CurrentDay = 0;
        System.out.println("Ваш депозит: " + Balance);
        for (; Balance >= 100; ) {
            CurrentDay++;
            if (CurrentDay % 5 == 0) {
                //System.out.println("Сегодня 5-й день, для вас бесплатная парковка");
                continue;
            }
            Balance = Balance - 100;
            //System.out.println("Текущий баланс: " + Balance + ", текущий день " + CurrentDay);
        }
        System.out.println("Депозита хватит на: " + CurrentDay + " дней парковки.");

        //Exercise 4
        System.out.println("***Задача 4***");
        int month = 0;
        double total = 0;
        do {
            if (total >= 12_000_000) {
                System.out.printf("Прошёл %d месяц. Цель достигнута, на счёте %.2f RUR%n", month, total);
                break;
            } else {
                month++;
                if (month % 6 == 0) {
                    total = total * 1.07;
                    System.out.println("Прошло пол года, мы начислили вам 7% от текущих накоплений.");
                    System.out.printf("Сейчас на счёте %.2f RUR%n", total);
                }
                if (total >= 12_000_000) {
                    System.out.printf("Прошёл %d месяц. Цель достигнута, на счёте %.2f RUR%n", month, total);
                    break;
                }
                total = total + 15_000;
                System.out.printf("Прошёл %d месяц. С учётом пополнения на счёте %.2f RUR%n", month, total);
            }
        } while (total > 0);
        //Exercise 5
        System.out.println("***Задача 5***");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        int timeToStop = 10;
        while (charge < 100) {
            if (overheats == 3) {
                System.out.println("Зарядка прекращена из-за перегрева. Текущий заряд: " + charge + " %.");
                break;
            } else if (minute > 0 && minute % timeToStop == 0) {
                System.out.println("Время зарядки: " + minute + " минут. Случился перегрев, зарядка прерывается на 2 минуты");
                overheats++;
                minute = minute + 2;
                timeToStop = timeToStop + 12;
            } else {
                minute++;
                charge = charge + 2;
            }
        }
        System.out.println("Время зарядки составило: " + minute + " минут.");
    }
}