class Roated_array {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int[] temp = new int[n];  

        // Copy the rotated elements to the temporary array
        for (int i = 0; i < n; i++) {
            temp[(i + k) % n] = nums[i];
        }

        // Copy the elements from the temporary array back to the original array
        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }
}
