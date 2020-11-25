package ch07;

public class CacheMain {

    public static void main(String[] args) {

//        StringCache cache = new StringCache("Daniel");
//        System.out.println(cache.getContent());
//
//        IntegerCache myInteger = new IntegerCache(4711);
//        System.out.println(cache.getContent());

        GenericCache<Integer> genericInteger = new GenericCache<>(4711);
        System.out.println(genericInteger.getContent());

        GenericCache<String> genericString = new GenericCache<>("Senften");
        System.out.println(genericString.getContent());
    }
}
