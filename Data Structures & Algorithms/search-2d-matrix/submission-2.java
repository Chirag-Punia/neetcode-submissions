class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int top = 0;
        int bottom = m - 1;
        while(top <= bottom){
            int mid = (top + bottom) / 2;
            if(matrix[mid][0] == target)return true;
            else if (matrix[mid][0] > target){
                bottom = mid - 1;
            }
            else {
                top = mid + 1;
            }
        }
        if(top - 1 < 0)return false;
        int ans = binarySearch(matrix[top - 1], target);
        return matrix[top - 1][ans] == target;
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
