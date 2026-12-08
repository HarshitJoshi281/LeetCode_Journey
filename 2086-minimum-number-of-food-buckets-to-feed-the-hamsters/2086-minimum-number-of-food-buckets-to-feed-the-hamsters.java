class Solution {
    public int minimumBuckets(String hamsters) {
       int count = 0;
       int[] arr = new int[hamsters.length()];
       for(int i =0;i<arr.length;i++){
            if(hamsters.charAt(i)=='.'){
                arr[i]=0;
            }
            else{
                arr[i]=1;
            }
       }
       for(int i =0;i<arr.length;i++){

           if(arr[i]==1){
              if (i + 1 < arr.length && arr[i + 1] == 0) {
                    arr[i + 1] = 2; 
                    count++;
                    i += 2; 
                } 
               
                else if (i - 1 >= 0 && arr[i - 1] == 0) {
                    arr[i - 1] = 2;
                    count++;
                }
            else{
                return -1;
            }
           }
       }
       return count;
    }
}