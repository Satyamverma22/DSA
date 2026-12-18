class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> qR = new LinkedList<>();
        Queue<Integer> qD = new LinkedList<>();

        for(int i = 0;i < senate.length();i++){
            if(senate.charAt(i) == 'R') qR.offer(i);
            else qD.offer(i);
        }

        while(qR.size() > 0 && qD.size() > 0){
            int R_ind = qR.peek();
            int D_ind = qD.peek();

            R_ind = qR.poll();
            D_ind = qD.poll();

            if(R_ind < D_ind){
                qR.offer(R_ind + senate.length());
            }else{
                qD.offer(D_ind + senate.length());
            }
        }
        return qR.isEmpty() ? "Dire" : "Radiant";
    }
}