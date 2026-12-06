package Part2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Puzzle2{
    public static void main(String[] args){
        Map<String, Integer> freqID = new HashMap<>();
        List<String> ids = new ArrayList<>();
        
        System.out.println(System.getProperty("user.dir"));
        try (BufferedReader br = new BufferedReader(new FileReader("Day1/Part2/input.txt"))) {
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
        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int u = 0;
        while(u != 3){
            u++;
            int curVal = 0;
            int curKey = 0;
            for (Map.Entry<String, Integer> entry : freqID.entrySet()){
                if (curVal == 0){
                    curVal = entry.getValue();
                    curKey = Integer.parseInt(entry.getKey());
                }
                else{
                if (curVal < entry.getValue()){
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
                    curKey = Integer.parseInt(entry.getKey());
                }

                }

            }
            if (u == 1){
                num1 = curKey;
                freqID.remove(String.valueOf(curKey));
            }
            else if (u == 2){
                num2 = curKey;
                freqID.remove(String.valueOf(curKey));
            }
            else{
                num3 = curKey;
                freqID.remove(String.valueOf(curKey));
            }
        }
        
        System.out.println(num1 * num2 * num3);
    }

}
