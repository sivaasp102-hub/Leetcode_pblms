class minimumpricesellhigh{
    public static void main(String args[]){
        int price[] = new int[]{8,20,1,3,5,7};
        int n = price.length;
        int minprice = price[0];
        int index = 0;
        int maxprofit = 0;
        for(int i =1;i<n;i++){
            if(minprice > price[i]){
                minprice = price[i];
                index = i;
            }
        }
        for(int j = index; j <n; j++) {
            int profit = price[j] - minprice;
            if (profit > maxprofit) {
                maxprofit = profit;
            }
        }
        System.out.print(minprice + " " + " " + maxprofit);
    }
}