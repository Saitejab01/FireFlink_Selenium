package practice;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/railways/listing?date=20250926&srcStn=SC&srcCity=Hyderabad&destStn=KYN&destCity=Mumbai&classCode=");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//p[.='Departure']")).click();	
		int size=driver.findElements(By.xpath("(//span[@class=\"ListingCard_timeText__VVsOS ListingCard_latoBlack__g7ftF\"])")).size();
		List<String> strTimes = new ArrayList<>();
		for (int i = 1; i <= size; i=i+2) {
			String strTime = driver.findElement(By.xpath("(//span[@class=\"ListingCard_timeText__VVsOS ListingCard_latoBlack__g7ftF\"])["+i+"]")).getText();
			strTimes.add(strTime);
		}
		boolean flag = true;
		List<Double> times = time(strTimes);
		for (int i = 0; i < times.size()-1; i++) {
			if (times.get(i)>times.get(i+1)) {
				flag=false;
				break;
			}
		}
		if (flag) {
			System.out.println("yes");
		}else {
			System.out.println("no");
		}
		driver.quit();
	}
	public static List<Double> time(List<String> times) {
		List<Double> formated = new ArrayList<Double>();

		for (String time : times) {
			if (time.contains("PM")) {
				 String output = time.replaceAll(" PM,", "");
			        output = output.replaceAll(":", ".");
			        Double time24 =Double.parseDouble(output);
			        if (!time24.toString().contains("12")) {
						time24=time24+12;
					}
			        formated.add(time24);
			}else if(time.contains("AM")) {
				String output = time.replaceAll(" AM,", "");
		        output = output.replaceAll(":", ".");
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
}
