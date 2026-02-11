//  given an array elements check if there exist a pair [i,j] such that array[i] + array[j]
// is == k and i != j 
// note: i and j are the index value k is the given sum



import java.util.HashSet;

public class PairSum {
    
    public static void main(String[] args) {
        int arr[]={3,-2,1,4,3,6,8};
        int k =6;
        boolean value=true && false;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(i != j && arr[i]+arr[j]==k){
                    value =true;
                }
            }
            System.out.println(false);
        }
    }
}








