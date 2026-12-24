public class ChickenOrEgg {
    static volatile String last = "";

    static class Speaker extends Thread {
        String word;
        Speaker(String word) {
            this.word = word;
        }
        public void run() {
            for (int i = 0; i < 10; i++) {
                System.out.println(word);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    return;
                }
            }
            last = word;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Speaker chicken = new Speaker("Курица");
        Speaker egg = new Speaker("Яйцо");
        chicken.start();
        egg.start();
        chicken.join();
        egg.join();
        System.out.println("победил: " + last);
    }
}
