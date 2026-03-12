public class Main {
    public static void main(String[] args) throws InterruptedException {
        TokenBucket tokenBucket = new TokenBucket(5, 1);
        System.out.println("Token Bucket:");
        for (int i = 0; i < 10; i++) {
            System.out.println(tokenBucket.allowRequest());
        }
        System.out.println("\nFixed Window:");

        FixedWindowCounter fixed = new FixedWindowCounter(3, 5000);
        for (int i = 0; i < 6; i++) {
            System.out.println(fixed.allowRequest());
        }
        System.out.println("\nSliding Window Log:");

        SlidingWindowLog log = new SlidingWindowLog(3, 5000);
        for (int i = 0; i < 6; i++) {
            System.out.println(log.allowRequest());
        }
    }
}