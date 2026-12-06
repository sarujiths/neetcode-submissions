class Solution {
/*
5 # H e l l o 5 # w o  r  l  d
0 1 2 3 4 5 6 7 8 9 10 11 12 13
*/
    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for (String str: strs) {
            result.append(Integer.toString(str.length()));
            result.append('#');
            result.append(str);
        }
        return result.toString();
    }

    public List<String> decode(String str) {
        int index = 0;
        int len = 0;
        List<String> result = new ArrayList<>();
        while (index < str.length()) {
            len = 0;
            while (str.charAt(index) != '#') {
                len = (len * 10) + (str.charAt(index) - '0');
                index++;
            }
            result.add(str.substring(++index, index + len));
            index = index + len;
        }
        return result;
    }
}

