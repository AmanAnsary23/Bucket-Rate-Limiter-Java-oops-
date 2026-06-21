public class TokenBucket {
    
    private final int maxTokens;
    private double currentTokens;
    private final double refillRate;
    private long lastRefillTime;

    public TokenBucket(UserType userType) {
        this.maxTokens = userType.getMaxTokens();
        this.currentTokens = this.maxTokens;
        this.refillRate = (double) this.maxTokens / 86400;
        this.lastRefillTime = System.currentTimeMillis();
    }

    private void refill() {

        long currentTime = System.currentTimeMillis();

        double elapsedSeconds = (currentTime - lastRefillTime) / 1000.0;

        double tokenToAdd = elapsedSeconds * refillRate;

        currentTokens = Math.min(maxTokens, currentTokens + tokenToAdd);

        lastRefillTime = currentTime;
    }

    public boolean tryConsume() {

        refill();

        if(currentTokens >= 1) {
            currentTokens--;
            return true;
        }

        return false;
    }

    @Override
    public String toString() {
        return "TokenBucket{" +
            "maxTokens=" + maxTokens +
            ", currentTokens=" + currentTokens +
            ", refillRate=" + refillRate +
            ", lastRefillTime=" + lastRefillTime +
            '}';
    }


}