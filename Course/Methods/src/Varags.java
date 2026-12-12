public class Varags {

    private static void print(int n, String... strVarags){
        for(String i: strVarags){
            System.out.println(i);
        }
        System.out.println(n);
    }
    public static void main(String[] args) {
        print(5,"hello","world","trisharan","Ayush");


    }
}
