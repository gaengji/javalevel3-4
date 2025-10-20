package ref;

public class NullMain4 {
    public static void main(String[] args) {
       BigData BigData = new BigData();
       BigData.data = new Data();
       System.out.println("BigData.count = " + BigData.count);
       System.out.println("BigData.data = " + BigData.data);
       System.out.println("BigData.data.value = " + BigData.data.value);
    }
}
