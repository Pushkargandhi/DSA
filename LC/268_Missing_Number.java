// Brute

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        
        for(int i=0;i<=n;i++) {
            int flag = 0;
            for(int j=0;j<n;j++) {
                if(nums[j]==i) {
                    flag++;
                    break;
                }
            }
            if(flag==0) return i;
        }
        return -1;
    }
}

// Better - 

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int hash[] = new int[n+1];
        int j = 0;

        for(int i=0;i<nums.length;i++) {
            hash[nums[i]]++;
        }
        for(int i=0;i<hash.length;i++) {
            if(hash[i]==0) return i;
        }
        return -1;
    }
}

// optimal - 

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = (n*(n+1))/2;
        int actual = 0;

        for(int i=0;i<nums.length;i++) {
            actual += nums[i];
        }
        return sum-actual;
    }
}