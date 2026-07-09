public class Main {
    public static void main(String[] args) {
        //task1
        int firstFriday = 5;

        for (int day = firstFriday; day <= 31; day += 7) {
            System.out.println("сегодня пятница," + day + " число. Необходимо подготовить отчет");
        }


//task2
        int distanse = 0;
        do {
            System.out.println("Держитесь! Осталось" + distanse + "метров");
            distanse = distanse + 500;
        } while (distanse < 42195);
        int dist2 = 0;
        for (; dist2 <= 42195; dist2 += 500) {
            System.out.println("Держитесь! Осталось" + dist2 + "метров");
        }
        //task3
        int dayInParking = 0;
        int money = 500;
        int minusMoney = 0;

        while (minusMoney < money) {
            dayInParking++;
            if (dayInParking % 5 == 0) {
                System.out.println("free day");
                continue;
            }
            minusMoney += 100;
            System.out.println("Списано 100 рублей");
        }
        System.out.println("Денег" + minusMoney + "хватит на" + dayInParking + "дней");
        int dayInParking2 = 0;
        int money2 = 500;
        int minusMoney2 = 0;
        for (; minusMoney2<money2; dayInParking2++) {
            if (dayInParking2%5==0) {
                System.out.println("free day");
                continue;
            }
            minusMoney2+=100;
            System.out.println("Списано 100 рублей");
        }
        System.out.println("Денег" + minusMoney + "хватит на" + dayInParking + "дней");


        //task 4
        int month = 0;
        int total = 0;
        int moneyTasks = 12000000;
        while (true) {
            month++;
            total = total + 15000;
            System.out.println("Месяц" + month + "денег" + total);
            if (month % 6 == 0) {
                total = total + (total / 100 * 7);
                System.out.println("Месяц" + month + "денег" + total);
            }
            if (total >= moneyTasks) {
                System.out.println("Для накопления затрачено месяцев" + month);
                break;
            }
        }

        //task5
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100) {
            minute++;
            charge += 2;
            if (minute % 10 == 0) {
                System.out.println("Перегрев устройства");
                overheats++;
                if (overheats > 3) {
                    System.out.println("Критический перегрев! Прерывание зарядки...");
                    break;
                }
            }
            System.out.println("Месяц " + minute + ": Текущая сумма " + charge + "%");
        }
        System.out.println("Время, затраченное на процесс: " + minute + " минут.");
        System.out.println("Итоговый заряд батареи: " + charge + "%");

    }
}

