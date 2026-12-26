class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int bulb:bulbs){
            if(!map.containsKey(bulb)) map.put(bulb,1);
            else{
                int status=map.get(bulb);
                if(status==1) status=0;
                else status=1;
                map.put(bulb,status);
            }
        }

        List<Integer> result=new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()==0) continue;
            result.add(entry.getKey());
        }

        Collections.sort(result);
        return result;
    }
}