public class sample {

  public static void pairs(int a[]){
    int prefix[]=new int[a.length];

    prefix[0]=a[0];

    for(int i=1;i<a.length;i++){
      prefix[i]=prefix[i-1]+a[i];
    }

    
  }

  public static void main(String args[]){  
    int no[]={2,4,6,8,10};
        pairs(no);
  }
}