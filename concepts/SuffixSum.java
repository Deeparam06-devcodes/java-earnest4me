//CONCEPT:suffix[i] = arr[i] + suffix[i+1] //
//Prefix Sum calculates the cumulative sum from left to right.
//Suffix Sum calculates the cumulative sum from right to left.
public class SuffixSum{
  public static void main(String[] args){
    int[] arr = {2,4,6,8,10,12};
    int[] suffix = new int[arr.length];

    // Handle the last element
    suffix[arr.length - 1] = arr[arr.length - 1];

    //Traversing L--->R reverse direction so i--
    for(int i = arr.length-2; i>=0 ; i--){
      suffix[i]= suffix[i+1] + arr[i];
    }
    //print suffix array
    for (int i=0; i<arr.length; i++){
      System.out.print(suffix[i]+ " ");
    }



  }
}

