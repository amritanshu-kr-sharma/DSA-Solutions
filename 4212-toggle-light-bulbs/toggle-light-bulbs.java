class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        // // 1st method in this we use the count the frequency array apprach in which we found the odd no of occurence will keep the bulb ON
        // int arr[] = new int[101];
        // // Counting the frequency 
        // for(int i=0; i<bulbs.size(); i++) {
        //     arr[bulbs.get(i)]++;
        // }
        // List<Integer> res = new ArrayList<>();
        // // Checking the array to ON or OFF
        // for(int i=1; i<arr.length; i++) {
        //     if(arr[i] % 2 != 0) res.add(i);
        // }
        // return res;

        // 2nd Method in which we will use the boolean array where we will directly store the bulb value and with the help of ! we can easily toggle the value
        boolean[] arr = new boolean[101];
        for(int bulb : bulbs) {
            arr[bulb] = !arr[bulb];  // Changing the value true to false and false to true
        }
        List<Integer> res = new ArrayList<>();
        for(int i=1; i<arr.length; i++) {
            if(arr[i]) res.add(i);
        }
        return res;
    }
}