package Mthree_Prep;
public class BuyAndSell {
    public static int maxProfit(int days[]){
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for(int i=0;i<days.length;i++){
            minPrice = Math.min(minPrice,days[i]);
            maxProfit = Math.max(maxProfit,days[i] - minPrice);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int days[] = {7,1,5,3,6,4};
        System.out.println(maxProfit(days));
    }
}