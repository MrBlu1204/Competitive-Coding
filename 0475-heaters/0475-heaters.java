class Solution {
    public int findRadius(int[] houses, int[] heaters) {

        Arrays.sort(houses);
        Arrays.sort(heaters);

        int result = 0;
        int heaterIdx = 0;

        for(int house : houses){
            while(heaterIdx < heaters.length - 1 && Math.abs(heaters[heaterIdx + 1] - house) <= Math.abs(heaters[heaterIdx] - house)){
                heaterIdx++;
            }

            result = Math.max(result, Math.abs(heaters[heaterIdx] - house));
        }       

        return result;
    }
}