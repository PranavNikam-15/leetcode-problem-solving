
class Solution {
    public boolean detectCapitalUse(String word) {

        if(word.length() <= 1) {
            return true;
        }

        int n = word.length();

        if(Character.isLowerCase(word.charAt(0))) {

            for(int i=1; i < n; i++) {
                if(!Character.isLowerCase(word.charAt(i))) {
                    return false;
                }
            }
        }
        else {

            boolean firstCharResult =
                Character.isUpperCase(word.charAt(1));

            for(int i=2; i < n; i++) {

                boolean currCharResult =
                    Character.isUpperCase(word.charAt(i));

                if(firstCharResult != currCharResult) {
                    return false;
                }
            }
        }

        return true;
    }
}