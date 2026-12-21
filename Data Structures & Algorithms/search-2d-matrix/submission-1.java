class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] col = new int[m];
        for(int i = 0; i < m ; i++){
            col[i] = matrix[i][0];
        }
        int col_index = binarySearch(col, target);
        int ans_index = binarySearch(matrix[col_index], target);
        return target == matrix[col_index][ans_index];
    }
    public int binarySearch(int[] arr , int target){
        int l = 0;
        int r = arr.length - 1;
        while(l <= r){
            int mid = (l + r) / 2;
            if(arr[mid] == target)return mid;
            else if(arr[mid] > target)r = mid - 1;
            else l = mid + 1;
        }
        return (l - 1) > 0 ? l-1 : 0;
    }
}
