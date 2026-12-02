package strings;

public class SortString {
    public static void main(String[] args) {
        String s = "Now is the time for all good men to come to the aid of their country";
        String[] sArray = s.split(" ");
        // bubble
        for(int i = 0 ; i < sArray.length; i++){
            for(int j = i + 1; j < sArray.length; j++){
                if(sArray[i].compareToIgnoreCase(sArray[j]) > 0){
                    String t = sArray[j];
                    sArray[j] = sArray[i];
                    sArray[i] = t;
                }
            }
        }
        for(int k = 0; k < sArray.length; k++){
            System.out.println(sArray[k]);
        }
    }
}
