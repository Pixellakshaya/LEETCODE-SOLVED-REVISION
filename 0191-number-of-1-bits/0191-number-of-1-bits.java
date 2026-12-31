class Solution {
    public int hammingWeight(int n) {
        StringBuilder binary =new StringBuilder();
        HashMap<Character,Integer> hm = new HashMap<>();
     for (int i = n;i>0;i=i/2){
      int x = i%2;
      binary.append(x);
     }
     for(int i =0;i<binary.length();i++){
        char x = binary.charAt(i);
      if(hm.containsKey(x)){
        hm.put(x,hm.get(x)+1);
      }else{hm.put(x,1);}
    }
    return hm.get('1');
 }
}