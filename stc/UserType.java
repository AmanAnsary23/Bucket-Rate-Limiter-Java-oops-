public enum UserType {

    FREE(6),
    PREMIUM(10);

    private final int maxTokens;

    UserType(int maxTokens) {
        this.maxTokens = maxTokens;
    }

    public int getMaxTokens(){
        return maxTokens;
    }
}