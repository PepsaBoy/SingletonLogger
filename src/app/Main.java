package app;

public class Main {
    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        if (logger1 == logger2) {
            System.out.println("Обидва logger посилання вказують на один екземпляр!");
        }

        logger1.log("Перше повідомлення");
        logger2.log("Друге повідомлення");

    }
}
