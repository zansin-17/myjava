public class BubbleSort implements Strategy{


    
    public void sort(int [] data){
	for(int i =0; i < data.length-1 ; i++){
	    for(int j = data.length -1 ; j > i ; j--){
		if(data[j-1] > data[j]){
		    int a = data[j-1];
		    data[j-1] = data[j];
		    data[j] = a;
		}
		
	    }
	}
    }

}
