package com.practice.patterns;

public class NamePattern {
    static int n = 7;
    static int start = 0;
    static int end = n;

    public static void main(String[] args) {
        for (int i = 0; i < n; i++) {
            // v
            for (int v = start; v < end; v++) {
                if (((v == start || v == end - 1) && i <= n / 2)
                        || (i > n / 2 && (v == start + (i - n / 2) || v == end - 1 - (i - n / 2)))) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            replace();
            // I
            for (int j = start; j < end; j++) {
                if (i == 0 || i == n - 1 || j == (start + end) / 2) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            replace();
            // S
            for (int s = start; s < end; s++) {
                if (i == 0 || (s == start && i <= n / 2) || i == n / 2 || (s == end - 1 && i >= n / 2) || i == n - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            replace();
            // H
            for (int h = start; h < end; h++) {
                if (h == start || i == n / 2 || h == end - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            replace();
            // v
            for (int v = start; v < end; v++) {
                if (((v == start || v == end - 1) && i <= n / 2)
                        || (i > n / 2 && (v == start + (i - n / 2) || v == end - 1 - (i - n / 2)))) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            replace();
            // A
            for (int a = start; a < end; a++) {
                if ((a == start && i >= n / 2) || (a == end - 1 && i > n / 2) || i == n / 2
                        || (i < n / 2 && a == (start + end) / 2 + i) || (i < n / 2 && a == (start + end) / 2 - i)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            replace();
            System.out.println();
        }
    }

    public static void replace() {
        start = end;
        end = end + n;
        for (int s = start; s < end; s++) {
            System.out.print("  ");
        }
        start = end;
        end = end + n;
    }
}
