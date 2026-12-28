class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        int n = tickets.size();
        int[] edges = new int[n];
        for (int i = 0; i < n; i++) {
            List<String> t = tickets.get(i);
            edges[i] = (encode(t.get(0)) << 15) | encode(t.get(1));
        }
        Arrays.sort(edges);

        int[] fromIds = new int[n];
        int[] nextEdge = new int[n];
        int[] endEdge = new int[n];
        int m = 0;
        for (int i = 0; i < n; ) {
            int u = edges[i] >>> 15;
            int start = i;
            while (i < n && (edges[i] >>> 15) == u) {
                i++;
            }
            fromIds[m] = u;
            nextEdge[m] = start;
            endEdge[m] = i;
            m++;
        }

        int[] stack = new int[n + 1];
        int top = 0;
        stack[top++] = encode("JFK");

        String[] res = new String[n + 1];
        int writePos = n;

        while (top > 0) {
            int u = stack[top - 1];
            int idx = Arrays.binarySearch(fromIds, 0, m, u);
            if (idx >= 0 && nextEdge[idx] < endEdge[idx]) {
                int v = edges[nextEdge[idx]++] & 0x7FFF;
                stack[top++] = v;
            } else {
                res[writePos--] = decode(u);
                top--;
            }
        }

        return Arrays.asList(res);
    }

    private static int encode(String s) {
        return (s.charAt(0) - 'A') * 676
             + (s.charAt(1) - 'A') * 26
             + (s.charAt(2) - 'A');
    }

    private static String decode(int code) {
        return new String(new char[]{
            (char) ('A' + code / 676),
            (char) ('A' + (code / 26) % 26),
            (char) ('A' + code % 26)
        });
    }
}