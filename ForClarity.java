import java.util.ArrayList;
import java.util.List;

public class ForClarity {
    public static void main(String[] args) {
        List<Integer> result = new ArrayList<>();
        simpleFor(3,result);
    }

    private static void simpleFor(int i,List<Integer> result) {
        if(i==0){
            result.add(1);
        } else {
            for (int j = 0; j < 3; j++) {
                System.out.println(i);
                simpleFor(i--, result);
            }
        }
    }
}