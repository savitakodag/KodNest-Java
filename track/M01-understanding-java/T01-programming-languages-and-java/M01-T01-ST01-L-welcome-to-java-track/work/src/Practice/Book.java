public class Book{
    private int pagenumber;
    public void setData(int x) {
        if (x > 0) {
            pagenumber = x;
        }
    }
    public void getData()
    {
        System.out.println(pagenumber);

    }

}