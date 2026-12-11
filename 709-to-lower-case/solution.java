// 0 ms | 42.4 MB
class Solution {
    public String toLowerCase(String s) {
        char k=(char)32;
        // //System.out.print(k);
        // for(int i=0;i<s.length();i++){
        //     if(s.charAt(i)<=91){
        //         s.charAt(i)=(char)(s.charAt(i)+k);
        //     }
        // }
        // return s;

        char[] arr = s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if( arr[i]>='A' && arr[i]<='Z'){
                arr[i]=(char)(arr[i]+k);
            }
        }
        return new String(arr);
    }
}