class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean [] light = new boolean[101];
        for(int bulb : bulbs){
            light[bulb] = !light[bulb];
            }

            List<Integer> ans = new ArrayList<>();
            for(int i = 1 ; i <= 100 ; i++){
                if(light[i]) ans.add(i);
        }

        return ans;
    }
}