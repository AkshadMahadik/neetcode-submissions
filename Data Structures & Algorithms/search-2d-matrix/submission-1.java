class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        int row=0;
        while(row<rows){
            if(matrix[row][cols-1]>=target){
                int low=0;
                int high=cols-1;
                while(low<=high){
                    int mid=low+(high-low)/2;
                    if(matrix[row][mid]==target){
                        return true;
                    }
                    else if(matrix[row][mid]<target){
                        low=mid+1;
                    }else{
                        high=mid-1;
                    }
                }
                return false;
            }else{
                row++;
            }
        }
        return false;
    }
}
