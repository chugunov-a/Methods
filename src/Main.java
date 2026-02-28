import java.time.LocalDate;

public class Main {
    public static void printTask1(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(" " + year + " год является високосным");
        } else {
            System.out.println(" " + year + " год не является високосным");
        }
    }

    public static void printTask2(int osType, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (osType != 0 && osType != 1) {
            throw new RuntimeException(" Операционная система устройства введена некорректно.");
        } else if (String.valueOf(clientDeviceYear).length() != 4 && clientDeviceYear > currentYear) {
            throw new RuntimeException(" Год производства устройства введен некорретно.");
        }
        switch (osType) {
            case 0:
                if (clientDeviceYear >= 2015) {
                    System.out.println(" Установите версию приложения для iOS по ссылке");
                } else if (clientDeviceYear < 2015) {
                    System.out.println(" Установите облегченную версию приложения для iOS по ссылке");
                }
                break;
            case 1:
                if (clientDeviceYear >= 2015) {
                    System.out.println(" Установите версию приложения для Android по ссылке");
                } else if (clientDeviceYear < 2015) {
                    System.out.println(" Установите облегченную версию приложения для Android по ссылке");
                }
                break;
        }
        }

    public static void printTask3(int deliveryDistance) {
        if (deliveryDistance < 0) {
            throw new RuntimeException("Расстояние введно некорректно.");
        }
        if (deliveryDistance <= 20) {
            System.out.println(" Потребуется дней: 1");
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println(" Потребуется дней: 2");
        } else if (deliveryDistance >= 60 && deliveryDistance <= 100) {
            System.out.println(" Потребуется дней: 3");
        } else if (deliveryDistance > 100) {
            System.out.println(" Свыше 100 км доставки нет");
        }
    }
    static void main(String[] args) {
        System.out.println("Задание №1: ");
        printTask1(2021);
        System.out.println("Задание №2: ");
        printTask2(1, 2014);
        System.out.println("Задание №3: ");
        printTask3(0);
    }
    }


