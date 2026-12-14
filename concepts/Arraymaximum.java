public class Arraymaximum{
  public static void main(String[] args){
    int[] arr ={20,30,40,78,96};
    int max= arr[0];
    for( int i=1; i<arr.length;i++){
      if(arr[i]>max){
        max= arr[i];
      }
    }
    System.out.println("Max element is:"+ max);
  }
}