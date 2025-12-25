public class TriangleClassifier {

    public static boolean isEquilateral(double a, double b, double c) {
        return a == b && b == c;
    }

    public static boolean isIsosceles(double a, double b, double c) {
        return a == b || b == c || a == c;
    }

    public static boolean isTriangle(double a, double b, double c){
        return a > 0 && b > 0 && c > 0
                && a + b > c
                && a + c > b
                && b + c > a;
    }

    public static String classify(double a, double b, double c) {
        if (!isTriangle(a, b, c)) {
            return "Không phải tam giác";
        }

        if (isEquilateral(a, b, c)) {
            return "Tam giác đều";
        }

        if (isIsosceles(a, b, c)) {
            return "Tam giác cân";
        }

        return "Tam giác thường";

    }
}
