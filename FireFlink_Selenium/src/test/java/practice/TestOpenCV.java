package practice;
import org.opencv.core.Core;

public class TestOpenCV {
    static {
        System.load("C:\\opencv\\build\\java\\x64\\opencv_java430.dll");
    }

    public static void main(String[] args) {
        System.out.println("OpenCV version: " + Core.VERSION);
    }
}
