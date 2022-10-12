package _22generics;

@SuppressWarnings("all")
public class CacheMain {

    public static void main(String[] args) {
        Cache<Integer> genericInteger = new Cache<>(4711);
        System.out.println(genericInteger.getContent());

        Cache<String> genericString = new Cache<>("Senften");
        System.out.println(genericString.getContent());
    }
}
