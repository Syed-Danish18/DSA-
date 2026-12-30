class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> freq=new HashMap<>();
        int count=0;
        for(int i=0;i<arr.length;i++){
            freq.put(arr[i],freq.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(freq.get(arr[i])==1){
                count++;
            }
            if(count==k){
                return arr[i];
            }
        }
        return "";
    }
}