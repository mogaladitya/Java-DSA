public class SeachInRotatedAndSorted {

        public int search(int[] nums, int target) {
            
    
            int l=0;  
            int r= nums.length -1; 
            int m= 0;
    
            while(l<=r){
    
                m= (l+r)/2;
    
                if(nums[m] == target){
                    return m;
                }
    //         left sorted array
              else if(nums[l] <= nums[m]) {
                    if(target >= nums[l] && target < nums[m]){
                        r = m -1;
                    }else{
                        l = m + 1;
                    }
              }

              // right sorted array
    
              else {
                if(target <= nums[r] && target > nums[m]){
                    l = m + 1;
                } else {
                    r = m - 1;
                }
              }
            }
    
            return -1;
        }
    }

