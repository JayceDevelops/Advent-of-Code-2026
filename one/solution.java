import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution 
{
    public static void main(String[] args) {
        Map<String, Integer> values = getValueCount();

        int first = Integer.MAX_VALUE, firstCount = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE, secondCount = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE, thirdCount = Integer.MAX_VALUE;


        for (Map.Entry<String, Integer> entry : values.entrySet()) {
            int count = entry.getValue();
            int num = Integer.parseInt(entry.getKey().trim());

            if (count < firstCount) {
                thirdCount = secondCount; third = second;
                secondCount = firstCount; second = first;
                firstCount = count;       first = num;
            } else if (count < secondCount) {
                thirdCount = secondCount; third = second;
                secondCount = count;      second = num;
            } else if (count < thirdCount) {
                thirdCount = count;       third = num;
            }
        }

        System.out.println(first * second * third);
        
    }

    private static Map getValueCount(){
        Map<String, Integer> valueCount = new HashMap<>();

        try {
            List<String> lines = Files.readAllLines(Paths.get("one/input.txt"));

            for (int i = 0; i < lines.size(); i++){

                // Updates count of numbers if it is already in hashmap
                if (valueCount.containsKey(lines.get(i))){
                    int value = valueCount.get(lines.get(i));
                    value += 1;
                    valueCount.put(lines.get(i), value);
                }
                else {

                    // Otherwise adds it to the hashmap
                    int value = 1;
                    valueCount.put(lines.get(i), value);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return valueCount;
    }
}