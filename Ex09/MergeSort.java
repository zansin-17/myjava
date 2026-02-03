import java.util.Arrays;
class MergeSort implements Strategy {

    public void sort(int[] data){
	
	int[]arr = Arrays.copyOf(data,data.length);
	
	mergesort(data,arr,0,data.length-1);
    }
    
	
    public void merge(int[] data, int[] arr,int low , int mid ,int high){
	    int k = low, i = low, j = mid +1;

	    while(i <= mid && j <= high){
		if(data[i] <= data[j]){
		    arr[k++] = data[i++];
		}
		else {
		    arr[k++] = data[j++];
		}
	    }

	    while(i <= mid){
		arr[k++] = data[i++];
	    }

	    for(i = low ; i <=high ; i++){
		data[i] = arr[i];
	    }
	}

    	public void mergesort(int[] data, int[] arr, int low, int high){

	    if(high <= low){
		return;
	    }
	    
	    int mid = (low + high)/2;

	    mergesort(data,arr,low,mid);
	    mergesort(data,arr,mid +1 ,high);
	    merge(data, arr, low, mid , high);
	}


    
}
