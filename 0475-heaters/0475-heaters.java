class Solution {
    public int findRadius(int[] houses, int[] heaters) {

        Arrays.sort(heaters);

        int result = 0;

        for(int house : houses){
            int left = 0;
            int right = heaters.length - 1;
            int idx = heaters.length;

            while(left <= right){
                int mid = left + (right - left)/2;

                if(heaters[mid] < house){
                    left = mid + 1;
                } else {
                    idx = mid;
                    right = mid - 1;
                }
            }

            int leftDist =  idx > 0 ? house - heaters[idx - 1] : Integer.MAX_VALUE;
            int rightDist = idx < heaters.length ? heaters[idx] - house : Integer.MAX_VALUE;
            int closestDist = Math.min(leftDist, rightDist);
            result = Math.max(result, closestDist);
        }

        return result;        
    }
}