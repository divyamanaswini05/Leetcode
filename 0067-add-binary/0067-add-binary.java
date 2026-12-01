import java.math.BigInteger;

class Solution {
    public String addBinary(String a, String b) {
        BigInteger s1 = new BigInteger(a, 2);
        BigInteger s2 = new BigInteger(b, 2);

        return s1.add(s2).toString(2);
    }
}