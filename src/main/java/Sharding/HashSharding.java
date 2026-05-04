package Sharding;

public class HashSharding {

    private static final int NUMBER_OF_SHARD = 3;

    public static int getShard(Long userId){

      return  Math.abs((int) (userId % NUMBER_OF_SHARD));
    }

    /* calling hashFunction shard */
    public static void main(String[] args) {
        int assignOne = HashSharding.getShard(122L);
        int assignTwo = HashSharding.getShard(426L);
        System.out.println("Assign shard is : " + assignOne + " Another shard is : " + assignTwo);
    }
}
