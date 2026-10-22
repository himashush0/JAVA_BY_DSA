public class bubble_sort {
    public static void arrayprint(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int []arr = {5,8,7,2,9,6,9,1};
        arrayprint(arr);
        for(int i = 0; i < arr.length-1; i++){
            int swap = 0; 
            for (int j = 0; j < arr.length - 1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap++;
                }
            }
            if(swap == 0 ) break;
        }
        arrayprint(arr);
    }
}
