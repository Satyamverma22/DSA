import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> onBulbs = new HashSet<>();
        
        for (int bulb : bulbs) {
            if (!onBulbs.add(bulb)) {
                // add() returns false if the element was already present
                onBulbs.remove(bulb);
            }
        }
        
        List<Integer> result = new ArrayList<>(onBulbs);
        Collections.sort(result); // Sort in ascending order if required
        return result;
    }
}