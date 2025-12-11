package array;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Reverse {

	public static void main(String[] args) {
		int arr[] = {1,2,4,5,6};
		
		int[] array = IntStream.range(0, arr.length).map(i->arr[arr.length-1-i]).toArray();
		
		System.out.println(Arrays.toString(array));
		
		int rearr[] = new int[arr.length];
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			rearr[j] = arr[i];
			j++;
		}
		
		System.out.println(Arrays.toString(rearr));
	}

}
