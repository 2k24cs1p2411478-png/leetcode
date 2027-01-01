class Solution {
    public int findKthPositive(int[] arr, int k) {
    int n = arr.length;
    int size = arr[n - 1];
    int[] newarray = new int[size];
    for(int i =0;i<n;i++){
        newarray[arr[i] - 1] = 1;
    }
    for(int i = 0;i<size;i++){
        if(newarray[i] == 0){
            k--;
            if(k == 0)
            return i+1;
        }
    }
    return size + k;
    

    }
}