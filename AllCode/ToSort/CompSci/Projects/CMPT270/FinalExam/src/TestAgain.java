import java.util.HashMap;
import java.util.Map;

public class TestAgain {
    public static void main(String[] args){
        Map<Integer,String> maptoStrings = new HashMap<Integer,String>();
        maptoStrings.put(10,"ten");
        maptoStrings.put(50, "fifty");
        maptoStrings.put(80, "eighty");
        for (Integer key : maptoStrings.keySet()){
            System.out.println(maptoStrings.get(key));
        }
    }
}
