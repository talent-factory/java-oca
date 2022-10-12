package _23lambda;

@SuppressWarnings("java:S106")
public class AnonymousClass {

    public static void main(String[] args) {

           Processor<String> processor = String::length;
           System.out.println(processor.getStringLength("Daniel"));
       }
}
