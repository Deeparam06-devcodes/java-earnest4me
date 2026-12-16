//CONCEPT: prefix[i]= prefix[i-1] + arr[i];//
public class PrefixSum{
    public static void main(String[] args){
    int[] arr={2,4,6,8,10};
    int[] prefix= new int[arr.length];
    prefix[0]= arr[0];
    //take elements from array traverse through
    for (int i=1; i< arr.length; i++){
      prefix[i]= prefix[i-1] + arr[i];
    }
    //now took elements are added one by one and in prefix array of
    //prefix[0,0,0,0,0] formatted now printed with added elements array [2, arr[1], arr[2],arr[3]...]

    for(int i=0; i<arr.length;i++){
      System.out.print(prefix[i] + " ");
    }

  }
}