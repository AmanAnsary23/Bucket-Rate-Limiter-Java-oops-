public class Main {
    public static void main(String[] args) {
        
        RateLimiterService rateLimiter =
                new RateLimiterService();

        for(int i = 1; i <= 6; i++) {

            System.out.println(
                    "Aman Request " + i +
                    " -> " +
                    rateLimiter.isAllowed(
                            "aman",
                            UserType.FREE));
        }

        System.out.println();

        System.out.println(
                "Rahul Request 1 -> " +
                rateLimiter.isAllowed(
                        "rahul",
                        UserType.FREE));
    }
}
