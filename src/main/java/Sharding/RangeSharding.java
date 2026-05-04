 package Sharding;

public class RangeSharding {

    /* demo code for range shard */
    private final int userId;

    public RangeSharding(int userId) {
        this.userId = userId;
    }

    private int assignShard() {
        if (userId <= 1000) {
            return 1;
        } else if (userId <= 2000) {
            return 2;
        } else {
            return 3;
        }
    }

    /* calling main method for assign shard */
    public static void main(String[] args) {
        RangeSharding sharding = new RangeSharding(123);
        System.out.println("Assign shared is : " + sharding.assignShard());
    }
}
