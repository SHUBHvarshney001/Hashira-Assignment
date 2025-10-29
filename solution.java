import java.util.*;
import java.io.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) sb.append(sc.nextLine());
        sc.close();
        String json = sb.toString();

        int n = extractInt(json, "\"n\"");
        int k = extractInt(json, "\"k\"");
        int m = k - 1;

        List<BigInteger> roots = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String key = "\"" + i + "\"";
            if (json.contains(key)) {
                int base = extractInt(json, key + ".?\"base\"\\s:\\s*\"(\\d+)\"");
                String value = extractString(json, key + ".?\"value\"\\s:\\s*\"([0-9a-zA-Z]+)\"");
                if (!value.isEmpty()) {
                    BigInteger decimal = new BigInteger(value, base);
                    roots.add(decimal);
                }
            }
        }

        System.out.println("Converted roots (decimal):");
        for (int i = 0; i < roots.size(); i++) {
            System.out.println("Root " + (i + 1) + ": " + roots.get(i));
        }

        
        BigInteger constant = BigInteger.ONE;
        for (int i = 0; i < m && i < roots.size(); i++) {
            constant = constant.multiply(roots.get(i));
        }
        if (m % 2 != 0) constant = constant.negate();

        System.out.println("\nPolynomial degree (m) = " + m);
        System.out.println("Constant term (a0) = " + constant);
    }

    
    private static String extractString(String text, String pattern) {
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(text);
        if (m.find()) return m.group(1);
        return "";
    }

    private static int extractInt(String text, String pattern) {
        try { return Integer.parseInt(extractString(text, pattern)); }
        catch (Exception e) { return -1; }
    }
}
