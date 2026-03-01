package com.example.javasber.lw1.timus;

import java.io.*;

public class T1297 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) s = "";
        int n = s.length();

        int bestStart = 0;
        int bestLen = 0;

        for (int center = 0; center < n; center++) {
            int[] odd = expand(s, center, center);
            bestStart = betterStart(bestStart, bestLen, odd[0], odd[1]);
            bestLen = Math.max(bestLen, odd[1]);

            int[] even = expand(s, center - 1, center);
            bestStart = betterStart(bestStart, bestLen, even[0], even[1]);
            bestLen = Math.max(bestLen, even[1]);
        }

        System.out.print(s.substring(bestStart, bestStart + bestLen));
    }

    private static int[] expand(String s, int l, int r) {
        int n = s.length();
        while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        int start = l + 1;
        int len = r - (l + 1);
        return new int[]{start, len};
    }

    private static int betterStart(int curStart, int curLen, int candStart, int candLen) {
        if (candLen > curLen) return candStart;
        if (candLen == curLen && candLen > 0 && candStart < curStart) return candStart;
        return curStart;
    }
}
