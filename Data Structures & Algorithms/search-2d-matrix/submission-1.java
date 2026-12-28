class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l=0;
        int h=matrix.length-1;

        int a=matrix[0].length-1;
        int x=0;
        int y=a;
        while(l<=h) {
            int m=l+(h-l)/2;
            if(matrix[m][0]<=target && matrix[m][a]>=target) {
                
                while(x<=y) {
                    int m2=x+(y-x)/2;
                    if(matrix[m][m2]==target) return true;
                    else if(matrix[m][m2]>target) y=m2-1;
                    else x=m2+1; 
                    
                }
                return false;
            } else if (matrix[m][0]>target) {
                h=m-1;
            } else {
                l=m+1;
            }
        }
        return false;
    }
}
