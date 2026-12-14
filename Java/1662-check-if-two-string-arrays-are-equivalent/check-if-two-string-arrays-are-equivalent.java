class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {

        StringBuilder str1 = new StringBuilder();
        StringBuilder str2 = new StringBuilder();

        int i = 0, j = 0;

        while(i < word1.length || j < word2.length) {

            if(i < word1.length) {

                str1.append(word1[i++]);
            }

            if(j < word2.length) {
                
                str2.append(word2[j++]);
            }
        }

        return str1.toString().equals(str2.toString());
    }
}