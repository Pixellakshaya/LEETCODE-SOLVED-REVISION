class Solution {
    public int diagonalSum(int[][] mat) {
        int sum =0;
        for(int i =0;i<mat.length;i++){
        for(int j=0;j<mat.length;j++){
          if(i==j){
            sum=sum+mat[i][j];
          }
        }
      }
      for(int i =0,j=mat.length-1;i<mat.length;i++,j--){
        sum=sum+mat[i][j];
      }
      int mid = mat.length/2;
      if(mat.length%2!=0){
        sum=sum-mat[mid][mid];
      }
      return sum;
    }
}