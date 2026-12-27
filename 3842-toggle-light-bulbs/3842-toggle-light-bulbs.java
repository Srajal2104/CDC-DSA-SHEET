class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set=new TreeSet<>();
        for(int bulb : bulbs){
            if(!set.remove(bulb)){
                set.add(bulb);
            }
        }
        return new ArrayList<>(set);
    }
}