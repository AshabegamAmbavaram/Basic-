package Array.prog;
import java.util.Arrays;
//bubble sort
 // program for feature branch
public class Bubblesort {
	public static void main(String[] args) {
		int[]a= {8,6,4,6,3,2,1,8,0};
		sort(a);
		System.out.println(Arrays.toString(a));
	}
	public static void sort(int[]a)
		{
			for(int i=0;i<a.length;i++)
			{
				for(int j=0;j<a.length-1-i;j++)
				{
					if(a[j]>a[j+1])
					{
						int temp=a[j];
						a[j]=a[j+1];
						a[j+1]=temp;
					}
				}
			}
		}
}
