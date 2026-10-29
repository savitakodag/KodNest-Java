
public class Book2 {

    private int pagenumber;

    public void setData(int x) {
        if (x > 0) {
            pagenumber = x;
        }
    }

    public int getData() {
        return pagenumber;
    }
}
