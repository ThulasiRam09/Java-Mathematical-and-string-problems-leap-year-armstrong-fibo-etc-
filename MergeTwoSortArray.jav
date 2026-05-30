import jaba.util.Arrays;
class MergeTwoSortArray{
    static int[] mergeArray(int[] a, int[] b){
        int n1=a.length;
        int n2 = b.length;
        int[] result=new int[n1 + n1];
        System.arraycopy(a,0,result,0,n1);
        System.arraycopy(b,0,result,n1,n2);
        return result;

    }
    public static void main(String[] args){
        int[] arr1={1,3,5,7};
        int[] arr2={2,4,6,8,10};
       int[] arr= mergeArray(arr1, arr2);
       
        System.out.println(Arrays.toString(arr));
       
    }
}