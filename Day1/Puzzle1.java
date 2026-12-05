import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Puzzle1{
    public static void main(String[] args){
        Map<String, Integer> freqID = new HashMap<>();
        List<String> ids = new ArrayList<>();
        
        System.out.println(System.getProperty("user.dir"));
        try (BufferedReader br = new BufferedReader(new FileReader("Day1/input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                ids.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
        int i;        
        for (String id : ids){
            if (freqID.get(id) == null){
                i = 0;
                i += 1;
                freqID.put(id, i);
            }
            else if (freqID.get(id) != null){
                freqID.put(id, freqID.get(id) + 1);
            }
        }
        
        int curVal = 0;
        int curKey = 0;
        for (Map.Entry<String, Integer> entry : freqID.entrySet()){
            if (curVal == 0){
                curVal = entry.getValue();
                curKey = Integer.parseInt(entry.getKey());
            }
            else{
               if (curVal > entry.getValue()){
                continue;
               } 
               else if (curVal == entry.getValue()){
                if (Integer.parseInt(entry.getKey()) > curKey){
                    curKey = Integer.parseInt(entry.getKey());
                }
                else{
                    continue;
                }
               }
               else{
                curVal = entry.getValue();
               }

            }



        }
        System.out.println(curKey);
        System.out.println(curVal);
    }

}
