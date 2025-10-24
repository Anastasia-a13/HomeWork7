public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        int firstFriday = 5;
        for (int dayNumber = 1; dayNumber <= 31; dayNumber++) {
            if ((dayNumber - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + dayNumber + "-е число. Необходимо подготовить отчет");
            }
        }
        System.out.println("Задача №2");
        System.out.println("Вариант решения задачи с циклом do-while:");
        int totalDistance = 42195;
        int currentDistance = 0;
        do {
            int distanceToRun = totalDistance - currentDistance;
            System.out.println("Держитесь! Осталось " + distanceToRun + " метров");
            currentDistance += 500;
        } while (currentDistance < totalDistance);
        System.out.println("Ура! Ты пробежал марафон!");
        System.out.println("Вариант решения задачи c циклом for:");
        int totalDistance2 = 42195;
        for (int currentDistance2 = 0; currentDistance2 < totalDistance2; currentDistance2 += 500) {
            int distanceToRun2 = totalDistance2 - currentDistance2;
            System.out.println("Держитесь! Осталось " + distanceToRun2 + " метров");
        }
        System.out.println("Ура! Ты пробежал марафон!");
        System.out.println("Задача №3");
        System.out.println("Вариант решения с циклом while:");
        int parkingBudget = 5000;
        int totalDays = 0;
        int currentDay = 1;
        while (parkingBudget >= 100) {
            currentDay++;
            if (currentDay % 5 == 0) {
                totalDays++;
                continue;
            }
            parkingBudget -= 100;
            totalDays++;
        }
        System.out.println("Вы можете припарковаться на " + totalDays + " дней");
        System.out.println("Вариант решения с циклом for:");
        int parkingBudget2 = 1500;
        int totalDays2 = 0;
        for (int currentDay2 = 1; parkingBudget2 >= 100; currentDay2++) {
            if (currentDay2 % 5 == 0) {
                totalDays2++;
                continue;
            }
            parkingBudget2 -= 100;
            totalDays2++;
        }
        System.out.println("Вы можете припарковаться на " + totalDays2 + " дней");
        System.out.println("Задача №4");
        int month = 0;
        double total = 0;
        while (true) {
            total += 15_000;
            month++;
            if (month % 6 == 0) {
                total *= 1.07;
            }
            System.out.println(month + " месяц, сумма накоплений " + String.format("%.2f", total) + " рублей");
            if (total >= 12_000_000) {
                System.out.println("Ура, вы накопили " + String.format("%.2f", total) + " рублей за " + month + " месяцев");
                break;
            }
        }
        System.out.println("Задача №5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                System.out.println("Зарядное устройство перегрелось на " + minute + " минуте");
                overheats++;
                if (overheats > 3) {
                    break;
                }
                minute += 2;
                continue;
            }
            charge += 2;
        }
        if (overheats > 3) {
            System.out.println("Из-за перегрева зарядка завершена досрочно. Текущий заряд: " + charge + " %");
        } else {
            System.out.println("Зарядка полностью завершена!");
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}