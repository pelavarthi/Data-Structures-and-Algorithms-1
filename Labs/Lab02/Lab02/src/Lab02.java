// Pranav Elavarthi
// DSA Lab02 - Arrays and Strings

public class Lab02 {
    public static void main(String[] args) {
        // Test Case for method 1, input is [hello, world, bananasanans], output should be 2
        String[] s = new String[3];
        s[0] = "hello";
        s[1] = "world";
        s[2] = "bananasanans";
        System.out.println(findLongest(s));

        // Test Case for method 2, input is [cat, dog, cat, ca, dog, at], output is three
        String[] testString = new String[7];
        testString[0] = "cat";
        testString[1] = "dog";
        testString[2] = "cat";
        testString[3] = "ca";
        testString[4] = "dog";
        testString[5] = "at";
        testString[6] = "atatat";
        System.out.println(countSubstring(testString, "at"));

        // Test Case for method 3, input is [cat, dog, cat, ca, dog, at], output is [c, dog, c, ca, dog, ""]
        removeSubstring(testString, "at");

        testString = new String[6];
        testString[0] = "cat";
        testString[1] = "dog";
        testString[2] = "cat";
        testString[3] = "ca";
        testString[4] = "dog";
        testString[5] = "at";
        // Test Case for method 4, input is [cat, dog, cat, ca, dog, at], output is [cat, dog, ca, at]
        String[] output = removeDup(testString);
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i] + " ");
        }
    }

    public static int findLongest(String[] strArr) {
        int max = 0;
        int maxIndex = 0;
        for (int i = 0; i < strArr.length; i++) {
            int len = strArr[i].length();
            if (len > max) {
                max = len;
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    public static int countSubstring(String[] strArr, String substring) {
        int count = 0;
        for (int i = 0; i < strArr.length; i++) {
            int temp = countOccurences(strArr[i], substring);
            count += temp;
        }
        return count;
    }
    public static int countOccurences(String s, String sub) {
        int count = 0;
        for (int i = 0; i < s.length()-(sub.length()-1); i++) {
            if (s.substring(i, i + sub.length()).equals(sub)) {
                count++;
            }
        }
        return count;
    }

    public static void removeSubstring(String[] strArr, String substring) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].contains(substring)) {
                strArr[i] = strArr[i].replace(substring, "");
            }
        }

        for (int i = 0; i < strArr.length; i++) {
            System.out.print(strArr[i] + " ");
        }
    }

    public static String[] removeDup(String[] strArr) {
        String[] copy = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            copy[i] = strArr[i];
        }
        String str = " ";
        for (int i = 0; i < copy.length; i++) {
            String val = copy[i];
            if (str.contains(" " + val + " ") == false) {
                str = str + " " + val;
            }
        }
        String[] finalArr = str.split(" ");
        return finalArr;
    }
}
