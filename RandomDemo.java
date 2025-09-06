package javafundamentals;



		import java.util.Random;
		import java.util.concurrent.ThreadLocalRandom;
		import java.security.SecureRandom;

		public class RandomDemo {
		    public static void main(String[] args) {
		        Random rand = new Random();
		        System.out.println("java.util.Random: " + rand.nextInt(100)); // 0–99

		        double mathRand = Math.random();
		        System.out.println("Math.random(): " + mathRand);

		        int min = 50, max = 100;
		        int mathInRange = min + (int)(Math.random() * ((max - min) + 1));
		        System.out.println("Math.random() in range: " + mathInRange);

		        int threadRand = ThreadLocalRandom.current().nextInt(min, max + 1);
		        System.out.println("ThreadLocalRandom in range: " + threadRand);

		        SecureRandom secureRand = new SecureRandom();
		        System.out.println("SecureRandom (0–999): " + secureRand.nextInt(1000));
		    }
		}

