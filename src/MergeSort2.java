
class Order 
{
    int orderId;
    String customerType;
    double orderValue;
    int deliveryTime;
    
    Order(int orderId, String customerType, double orderValue, int deliveryTime) 
    {
        this.orderId = orderId;
        this.customerType = customerType;
        this.orderValue = orderValue;
        this.deliveryTime = deliveryTime;
    }
    public String toString()
    {
    		return "{"+orderId+", "+customerType+", "+orderValue+", "+deliveryTime+"}";
    }
}

public class MergeSort2
{
	public static void main(String[] args) 
	{

	    Order arr[] = {
	    		new Order(101, "Regular",500.0, 5),
	        new Order(102, "Prime",300.0, 3),
	        new Order(103, "Prime", 700.0, 4),
	        new Order(104, "Regular",500.0, 2),
	        new Order(105, "Prime",700.0, 2)
	    };

	    mergeSort(arr, 0, arr.length - 1);
	    for(Order o:arr)
	    {
	    		System.out.println(o);
	    }
	}
    static void mergeSort(Order arr[],int left,int right) 
    {
        if (left < right) 
        {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            
            merge(arr, left, mid, right);
        }
    }
    static void merge(Order arr[], int left, int mid, int right) 
    {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        Order L[] = new Order[n1];
        Order R[] = new Order[n2];
        
        for (int i = 0; i < n1; i++)
        {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++)
        {
            R[j] = arr[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = left;
        
        while (i < n1 && j < n2) 
        {
            if (compare(L[i],R[j])<=0) 
            {
                arr[k++] = L[i++];
            } 
            else 
            {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) 
        {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) 
        {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
    
    static int compare(Order a,Order b)
    {
    		//first priority - customerType - Prime
    		if(!a.customerType.equals(b.customerType))
    		{
    			return a.customerType.equals("Prime")? -1:1;
    		}
    		//second priority - orderValue - highest order value
    		if(a.orderValue!=b.orderValue)
    		{
    			return Double.compare(b.orderValue, a.orderValue);
    		}
    		//third priority - orderValue - highest order value
    		if(a.deliveryTime!=b.deliveryTime)
    		{
    			return Integer.compare(a.deliveryTime, b.deliveryTime);
    		}
    		return 0; //maintain the stability
    }
}






