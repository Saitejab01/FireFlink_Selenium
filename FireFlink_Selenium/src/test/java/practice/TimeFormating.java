package practice;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TimeFormating {
	public static List<Double> time(List<String> times) {
		List<Double> formated = new ArrayList<Double>();

		for (String time : times) {
			if (time.contains("PM")) {
				 String output = time.replaceAll(" PM", "");
		            output = output.replace(":", ".");
		            output = output.replaceAll(",", "");
			        Double time24 =Double.parseDouble(output);
			        if (!time24.toString().contains("12")) {
						time24=time24+12;
					}
			        formated.add(time24);
			}else if(time.contains("AM")) {
				String output = time.replaceAll(" AM", "");
	            output = output.replace(":", ".");
	            output = output.replaceAll(",", "");
		        Double time24 =Double.parseDouble(output);
		        if (time24>=12) {
					time24=time24-12;
					time24= Math.round(time24 * 100) / 100.0;
					
				}
		        formated.add(time24);
			}
		}
		return formated;
	}
	public static void main(String[] args) throws InterruptedException {
		
//		listOfTimes.add("11:00 AM");
//		listOfTimes.add("1:00 PM");
//		listOfTimes.add("1:00 PM");
//		listOfTimes.add("1:10 PM");
//		listOfTimes.add("2:55 PM");
//		listOfTimes.add("11:05 PM");
//
//		boolean flag = true;
//		List<Double> times = time(listOfTimes);
//		for (int i = 0; i < times.size()-1; i++) {
//			if (times.get(i)>times.get(i+1)) {
//				flag=false;
//				break;
//			}
//		}
//		if (flag) {
//			System.out.println("yes");
//		}else {
//			System.out.println("no");
//		}
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		int oddorevenelements = 1;
		List <String> listOfTimes= new  ArrayList<>();
		int size = driver.findElements(By.xpath("//span[@class='ListingCard_timeText__VVsOS ListingCard_latoBlack__g7ftF']")).size();
		List<WebElement> times = driver.findElements(By.xpath("//span[@class='ListingCard_timeText__VVsOS ListingCard_latoBlack__g7ftF']"));
		for (WebElement time : times) {
			System.out.println(time.getText());
		}
		System.out.println(size);
		for (int i = 1; i < size; i++) {
			if (i%2==oddorevenelements) {
				listOfTimes.add(driver.findElement(By.xpath("(//span[@class='ListingCard_timeText__VVsOS ListingCard_latoBlack__g7ftF'])["+i+"]")).getText());
			}
		}
		
		System.out.println(time(listOfTimes));
		System.out.println(time(listOfTimes).size());
		driver.quit();
	}
}
