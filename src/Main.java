import java.util.Scanner;

public class Main {
    public static void printDigits(int n) {
        if (n == 0) return;

        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printDigits(n);
    }
}

import java.util.Scanner;

public class Main {

    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) { //
            arr[i] = sc.nextInt();
        }

        double avg = (double) sum(arr, n) / n;
        System.out.println(avg);
    }
}


import java.util.Scanner;

public class Main {

    public static boolean isPrime(int n, int i) {
        if (n <= 2) return n == 2;
        if (n % i == 0) return false;
        if (i * i > n) return true;

        return isPrime(n, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (isPrime(n, 2))
            System.out.println("Prime");
        else
            System.out.println("Composite");
    }
}
*/

import java.util.Scanner;

public class Main {

    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(factorial(n));
    }
}



import java.util.Scanner;

public class Main {

    public static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(fib(n));
    }
}


import java.util.Scanner;

public class Main {

    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int n = sc.nextInt();

        System.out.println(power(a, n));
    }
}


import java.util.Scanner;

public class Main {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;

        int x = sc.nextInt();
        reverse(n - 1, sc);
        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        reverse(n, sc);
    }
}


import java.util.Scanner;

public class Main {

    public static boolean check(String s, int i) {
        if (i == s.length()) return true;

        if (!Character.isDigit(s.charAt(i)))
            return false;

        return check(s, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        if (check(s, 0))
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}


import java.util.Scanner;

public class Main {

    public static int count(String s) {
        if (s.equals("")) return 0;
        return 1 + count(s.substring(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        System.out.println(count(s));
    }
}



import java.util.Scanner;

public class Main {

    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(gcd(a, b));
    }
}
