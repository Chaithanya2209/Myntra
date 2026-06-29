public class Animals{
    static void main() {

        eat e=()-> System.out.println("food is nice");
        whats(e);
//        e.foodType();
    }

    public static  void whats(eat es)
    {
        es.foodType();
    }

}

interface eat{
    void foodType();
}