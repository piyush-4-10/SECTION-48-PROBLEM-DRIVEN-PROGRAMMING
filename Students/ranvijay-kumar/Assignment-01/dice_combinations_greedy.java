
class Solution {

    public int numRollsToTarget(int n, int k, int target) {

        int count = 0;

        while(n > 0) {

            int face = Math.min(k, target - (n - 1));

            if(face < 1) {
                return 0;
            }

            target -= face;
            n--;
            count++;
        }

        if(target == 0) {
            return 1;
        }

        return 0;
    }
}
