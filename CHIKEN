public class ChickenOrEgg {
    public static void main(String[] args) throws InterruptedException {
        Thread chicken = new Thread(() -> speak("Курица"));
        Thread egg = new Thread(() -> speak("Яйцо"));
        chicken.start();
        egg.start();
        // порядок вывода заранее неизвестен
        chicken.join();
        egg.join();
        System.out.println("спор закончен");
    }

    static void speak(String word) {
        for (int i = 0; i < 10; i++) {
            System.out.println(word);
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
