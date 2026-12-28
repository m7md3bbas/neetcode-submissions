/**
 * // This is the Master's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface Master {
 *     public int guess(String word) {}
 * }
 */
class Solution {
    public void findSecretWord(String[] words, Master master) {
        int n = words.length;

        int[][] matches = new int[n][n];
        for (int i = 0; i < n; i++) {
            matches[i][i] = 6;
            for (int j = i + 1; j < n; j++) {
                int m = countMatches(words[i], words[j]);
                matches[i][j] = m;
                matches[j][i] = m;
            }
        }

        List<Integer> candidates = new ArrayList<>(n);
        boolean[] isCandidate = new boolean[n];
        for (int i = 0; i < n; i++) {
            candidates.add(i);
            isCandidate[i] = true;
        }

        while (!candidates.isEmpty()) {
            int guessIdx = chooseBestGuess(candidates, isCandidate, matches, n);
            int exactMatches = master.guess(words[guessIdx]);
            if (exactMatches == 6) {
                return;
            }

            List<Integer> nextCandidates = new ArrayList<>();
            Arrays.fill(isCandidate, false);
            for (int c : candidates) {
                if (matches[guessIdx][c] == exactMatches) {
                    nextCandidates.add(c);
                    isCandidate[c] = true;
                }
            }
            candidates = nextCandidates;
        }
    }

    private int chooseBestGuess(List<Integer> candidates, boolean[] isCandidate,
                                int[][] matches, int n) {
        if (candidates.size() <= 2) {
            return candidates.get(0);
        }

        int bestIdx = candidates.get(0);
        int bestMaxBucket = Integer.MAX_VALUE;
        boolean bestInCandidates = false;
        int bestSumSq = Integer.MAX_VALUE;

        for (int g = 0; g < n; g++) {
            int[] buckets = new int[6];
            for (int c : candidates) {
                int m = matches[g][c];
                if (m < 6) {
                    buckets[m]++;
                }
            }

            int maxBucket = 0;
            int sumSq = 0;
            for (int m = 0; m < 6; m++) {
                if (buckets[m] > maxBucket) {
                    maxBucket = buckets[m];
                }
                sumSq += buckets[m] * buckets[m];
            }

            boolean inCand = isCandidate[g];
            if (isBetter(maxBucket, inCand, sumSq,
                         bestMaxBucket, bestInCandidates, bestSumSq)) {
                bestMaxBucket = maxBucket;
                bestInCandidates = inCand;
                bestSumSq = sumSq;
                bestIdx = g;
            }
        }

        return bestIdx;
    }

    private boolean isBetter(int maxA, boolean inCandA, int sumSqA,
                             int maxB, boolean inCandB, int sumSqB) {
        if (maxA != maxB) return maxA < maxB;
        if (inCandA != inCandB) return inCandA;
        return sumSqA < sumSqB;
    }

    private int countMatches(String a, String b) {
        int count = 0;
        for (int i = 0; i < 6; i++) {
            if (a.charAt(i) == b.charAt(i)) {
                count++;
            }
        }
        return count;
    }
}