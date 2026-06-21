import java.util.*;

public class RateLimiterService {
    
    private final Map<String , TokenBucket> buckets = new HashMap<>();

    public boolean isAllowed(String userId , UserType useType){

        TokenBucket bucket = buckets.get(userId);

        if(bucket == null) {
            
            bucket = new TokenBucket(useType);

            buckets.put(userId , bucket);
        }

        return bucket.tryConsume();
    };
}
