class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String s : strs) {
            sb.append(s.length()).append("ع").append(s);
        }    

        return sb.toString(); // 5عHello5عWorld
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        char[] sc = str.toCharArray();
        int j = 0;
        
        while(j < sc.length) {
            int length = 0;
            while (sc[j] != 'ع') {
                length = length * 10 + Character.getNumericValue(sc[j]);
                j++;
            }

            j++;

            StringBuilder sb = new StringBuilder();

            for (int i = 0 ; i < length; i++) {
                sb.append(sc[j]);
                j++;
            }

            result.add(sb.toString());
        }
        
        return result;
    }
}
