//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
// Задание №1
    byte clientOS = 0;
    if (clientOS == 0) {
        System.out.println("Установите версию приложения для iOS по ссылке");
    } else if (clientOS == 1){
        System.out.println("Установите версию приложения для Android по ссылке");
    }
    //Задание №2
    short clientDeviceYear = 2014;
    if (clientDeviceYear < 2015 && clientOS == 1) {
        System.out.println("Установите версию приложения для Android по ссылке" + " Установите облегченную версию приложения для Android по ссылке");
    } else if (clientDeviceYear < 2015 && clientOS == 0) {
        System.out.println("Установите версию приложения для iOS по ссылке" + " Установите облегченную версию приложения для IOS по ссылке");
    } else if (clientDeviceYear >= 2015 && clientOS == 1) {
        System.out.println("Установите версию приложения для Android по ссылке");
    } else if (clientDeviceYear >= 2015 && clientOS == 0){
        System.out.println("Установите версию приложения для iOS по ссылке");
    }
    //Задание №3
    short year = 2024;
    short startYear = 1584;
    int everyFourthYear = year % 4;
    int everyFourHundredthYear = year % 400;
    int everyHundredthYear = year % 100;
    if ((everyFourthYear == 0 || everyFourHundredthYear == 0 && everyHundredthYear != 0) && year >= startYear) {
        System.out.println(year + " год является високосным");
    } else {
        System.out.println(year + " год не является високосным");
    }
    //Задание №4
    byte deliveryDistance = 2;
    byte day1 = 1;
    byte day2 = 2;
    byte day3 = 3;
    if (deliveryDistance > 0 && deliveryDistance <= 20) {
        System.out.println("Потребуется дней: " + day1);
    } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
        System.out.println("Потребуется дней: " + day2);
    } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
        System.out.println("Потребуется дней: " + day3);
    } else {
        System.out.println("Доставка не осуществляется");
    }
    //Задание №5
    byte monthNumber = 6;
    switch (monthNumber) {
        case 1:
            System.out.println("Зима");
            break;
        case 2:
            System.out.println("Зима");
            break;
        case 3:
            System.out.println("Весна");
            break;
        case 4:
            System.out.println("Весна");
            break;
        case 5:
            System.out.println("Весна");
            break;
        case 6:
            System.out.println("Лето");
            break;
        case 7:
            System.out.println("Лето");
            break;
        case 8:
            System.out.println("Лето");
            break;
        case 9:
            System.out.println("Осень");
            break;
        case 10:
            System.out.println("Осень");
            break;
        case 11:
            System.out.println("Осень");
            break;
        case 12:
            System.out.println("Зима");
            break;
        default:
            System.out.println("номер месяца больше 12");
    }
}

