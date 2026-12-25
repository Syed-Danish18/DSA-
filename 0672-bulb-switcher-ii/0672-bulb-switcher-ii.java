class Solution {
    public int flipLights(int n, int presses) {
        if(n==1 && presses>0){
            return 2;
        }
        if(presses==1){
            if(n<4){
                return n+1;
            }
            else{
                return 4;
            }
        }
        if(presses==0){
            return 1;
        }
        if(n>=3){
            if(presses==2){
                return 7;
            } 
            if(presses>=3){
                return 8;
            }
        }
        else{
            return 4;
        }
        return 1;
    }
}