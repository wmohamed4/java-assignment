package parta;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class Recursion {

    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static String reverse(String s) {
        if (s == null) return null;
        return reverseHelper(s, s.length() - 1, new StringBuilder());
    }

    private static String reverseHelper(String s, int idx, StringBuilder out) {
        if (idx < 0) {
            return out.toString();
        }
        out.append(s.charAt(idx));
        return reverseHelper(s, idx - 1, out);
    }

    public static void traverseDirectory(Path start) throws IOException {
        if (!Files.exists(start)) {
            System.out.println("[missing] " + start.toAbsolutePath());
            return;
        }

        BasicFileAttributes attrs = Files.readAttributes(start, BasicFileAttributes.class);
        if (attrs.isRegularFile()) {
            System.out.println("FILE  : " + start.toAbsolutePath());
            return;
        } else if (attrs.isDirectory()) {
            System.out.println("DIR   : " + start.toAbsolutePath());
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(start)) {
                for (Path child : stream) {
                    traverseDirectory(child);
                }
            }
        } else {
            System.out.println("OTHER : " + start.toAbsolutePath());
        }
    }

    public static int tailSum(int n, int acc) {
        if (n == 0) return acc;
        return tailSum(n - 1, acc + n);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("reverse('Linked List') = " + reverse("Linked List"));
        System.out.println("Tail sum 1..10 = " + tailSum(10, 0));
        System.out.println("(Traversal method implemented; call traverseDirectory(path) to run.)");
    }
}
