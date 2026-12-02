package chap07_07;

import java.util.*;

class Location {
	private String name; 
	private int longitude; // 경도
	private int latitude; // 위도
	
	public Location(String name, int l1, int l2) {
		this.name = name;
		this.longitude = l1;
		this.latitude = l2;
	}
	
	public void printLocation() {
		System.out.printf("%s\t%.1f\t%.1f\n", this.name, (float)this.longitude, (float)this.latitude);
	}
	
	public String getName() {
		return name;
	}
}

public class LocationManager {
	private static final int MAX_NUM = 4;
	
	public static void main(String[] args) {
		HashMap<String, Location> h = new HashMap<String, Location>();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("도시,경도,위도를 입력하세요.");
		for (int i=0; i<MAX_NUM; i++) {
			System.out.print(">> ");
			String line = sc.nextLine();
			String [] argv = line.split(", ");
			Location l = new Location(argv[0], Integer.valueOf(argv[1]), Integer.valueOf(argv[2]));
			h.put(l.getName(), l);
		}
		
		System.out.println("-------------------------");
		Set<String> keys = h.keySet();
		for (String key: keys) {
			h.get(key).printLocation();
		}
		
		System.out.println("-------------------------");
		while (true) {
			System.out.print("도시 이름 >> ");
			String cityName = sc.next();
			if (cityName.equals("그만"))
				break;
			if (!h.containsKey(cityName)) {
				System.out.println(cityName + "은/는 없습니다.");
			} else {
				h.get(cityName).printLocation();
			}
		}
	}

}
