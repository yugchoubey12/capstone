//cctv camera footage rotation 
// a security office stores the last few camera snapshots in an array 
// input =[100,20,30] k=2

public class day1prob4 {

  public static void main(String[] args) {
      int[]arr ={101,102,103,104,105,106};
      int k=3 ;
      rotate(arr,k);
      System.out.println("");



     
  }
  static void rotate(int []arr,int k){
  int n = arr.length;
  k = k%n;
  reverse(arr,0,n-1);//REVERSE THE WHOLE ARRAY
  reverse(arr,0,k-1);//REVERSE THE FIRST K ELEMENTS
  reverse(arr,k,n-1);

}
static void reverse(int []arr,int start , int end){
  while (start<end){
    int temp = arr[start];
    arr[start]=arr[end];
    arr[end]=temp;
    start++;
    end--;  
  }
}

  
}