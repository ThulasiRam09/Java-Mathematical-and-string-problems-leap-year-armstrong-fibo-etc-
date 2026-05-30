class DiagonalSum{
    public static void main(String[] args){
        int[][] mat={
            {1,2,3},
            {6,5,5},
            {9,8,7}
        };
        int sum=0,sum1=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){
                
                if(i==j) sum+=mat[i][j];//1st diagonal sum where 0==0,1==1
                if(i==mat.length-1-i) sum1+=mat[i][j];
            }
        }System.out.println(sum+"\n"+sum1);
        System.out.println(mat.length);
    }
}