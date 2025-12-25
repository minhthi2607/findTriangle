import static org.junit.jupiter.api.Assertions.*;

class TriangleClassifierTest {

    @org.junit.jupiter.api.Test
    void testEquilateralTriangle() {
        double a = 2;
        double b = 2;
        double c = 2;
        assertEquals("Tam giác đều", TriangleClassifier.classify(a, b, c));

    }

    @org.junit.jupiter.api.Test
    void testIsoscelesTriangle() {
        double a = 2;
        double b = 2;
        double c = 3;
        assertEquals("Tam giác cân", TriangleClassifier.classify(a, b, c));

    }
    @org.junit.jupiter.api.Test
    void testTriangle() {
        double a = 3;
        double b = 4;
        double c = 5;
        assertEquals("Tam giác thường", TriangleClassifier.classify(a, b, c));

    }
}