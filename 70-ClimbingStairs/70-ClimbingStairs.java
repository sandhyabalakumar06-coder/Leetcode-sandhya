// Last updated: 12/7/2026, 11:57:40 AM
1class Solution {
2    public int climbStairs(int n) {
3
4        if (n <= 2)
5            return n;
6
7        int a = 1, b = 2;
8
9        for (int i = 3; i <= n; i++) {
10
11            int c = a + b;
12            a = b;
13            b = c;
14        }
15
16        return b;
17    }
18}