// 0 ms | 42.7 MB
class Solution {
    public String toLowerCase(String s) {
        char k=(char)32;
        char[] arr = s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if( arr[i]>='A' && arr[i]<='Z'){
                arr[i]=(char)(arr[i]+k);
            }
        }
        return new String(arr);
    }
}