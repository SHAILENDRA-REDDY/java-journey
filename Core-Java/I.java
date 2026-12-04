class Solutions {
    public int maximumWealth(int[][] accounts) {
        int maxwealth = 0;
        for(int i =0 ; i < accounts.length ; i++ ){
            int wealth = 0;
            int j = 0 ;
            while(j < accounts[i].length){
                wealth = accounts[i][j] + wealth;
                j++;
            }
            if(wealth > maxwealth){
                maxwealth = wealth;
            }
        }
        return maxwealth;

    }
}

public class I{
    public static void main(String args[]){
        int[][] accounts = { {1,2,3}
                ,{3,2,1}
        };
        Solutions rich = new Solutions();
        System.out.println(rich.maximumWealth(accounts));
    }
}