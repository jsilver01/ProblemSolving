class Solution {
    boolean solution(String s) {

        String lowerStr = s.toLowerCase();
        int pCnt = 0;
        int yCnt = 0;

        for(char c : lowerStr.toCharArray()){
            if(c == 'p'){
                pCnt++;
            } else if(c == 'y'){
                yCnt++;
            }
        }
        
        if(pCnt == yCnt) {
            return true;
        } else {
            return false;
        }
    }
}