import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int laneNum = sc.nextInt();
		int infoNum = sc.nextInt();
		
		Queue[] lanes = new Queue[laneNum];
		
		for (int i = 0; i < laneNum; i++) {
			lanes[i] = new Queue();
		}
		
		for (int i = 0; i < infoNum; i++) {
			int operation = sc.nextInt();
			int num = sc.nextInt();
			
			if (operation == 0) {
				num--;
				
				int finishedCarNum = lanes[num].dequeue();
				System.out.println(finishedCarNum);
			} else {
				int minLane = 0;
				
				for (int j = 0; j < laneNum; j++) {
					if (lanes[minLane].getElementNum() > lanes[j].getElementNum()) {
						minLane = j;
					}
				}
				
				lanes[minLane].enqueue(num);
			}
		}
	}
}
