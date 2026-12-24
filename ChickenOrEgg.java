public class ChickenOrEgg {
    static String last = "";

    static synchronized void say(String word) {
        System.out.println(word);
        last = word;
    }

    static class Speaker extends Thread {
        String word;
        Speaker(String word) {
            this.word = word;
        }
        public void run() {
            for (int i = 0; i < 10; i++) {
                say(word);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Speaker chicken = new Speaker("Курица");
        Speaker egg = new Speaker("Яйцо");
        chicken.start();
        egg.start();
        while (chicken.isAlive() || egg.isAlive()) {
            Thread.sleep(5);
        }
        chicken.join();
        egg.join();
        System.out.println("победил: " + last);
    }
}
