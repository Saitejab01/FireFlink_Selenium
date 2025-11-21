package practice;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.photo.Photo;
public class ImageComparsion {

	    static { System.loadLibrary(Core.NATIVE_LIBRARY_NAME); }

	    public static void main(String[] args) {
	        // Load two images
	        Mat img1 = Imgcodecs.imread("C:\\Users\\User\\OneDrive\\Pictures\\Screenshots 1\\Screenshot 2025-03-31 233523 - Copy.png");
	        Mat img2 = Imgcodecs.imread("C:\\Users\\User\\OneDrive\\Pictures\\Screenshots 1\\Screenshot 2025-03-31 233523.png");
	        // Convert to grayscale
	        Mat gray1 = new Mat();
	        Mat gray2 = new Mat();
	        Imgproc.cvtColor(img1, gray1, Imgproc.COLOR_BGR2GRAY);
	        Imgproc.cvtColor(img2, gray2, Imgproc.COLOR_BGR2GRAY);

	        // Compare using Structural Similarity Index (SSIM)
	        Mat diff = new Mat();
	        Core.absdiff(gray1, gray2, diff);
	        Imgproc.threshold(diff, diff, 50, 255, Imgproc.THRESH_BINARY);

	        double nonZeroPixels = Core.countNonZero(diff);
	        double totalPixels = diff.rows() * diff.cols();
	        double similarity = 100 - ((nonZeroPixels / totalPixels) * 100);

	        System.out.println("Similarity: " + similarity + "%");

	        if (similarity > 90) {
	            System.out.println("✅ Images are similar in content");
	        } else {
	            System.out.println("❌ Images differ in content");
	        }
	}

}
