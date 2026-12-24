/*1.	Create a Rectangle class with private instance variables length and width. Include appropriate methods to access and modify these variables. Also, include methods to calculate area and perimeter of a rectangle. */

class rectangle{
     int len,wid;
    void get(int len,int wid){
        this.len=len;
        this.wid=wid;
    }
    int area;
    void calarea(){
        area=len*wid;
    }
    int peri;
    void calperi(){
        peri = 2*(len+wid);
    }
    void show(){
        System.out.println("area:"+area);
        System.out.println("perimeter:"+peri);
    }
}

public class problem1 {
    public static void main(String[] args) {
        rectangle r1 = new rectangle();
        r1.get(10, 5);
        r1.calarea();
        r1.len=50;
        r1.calperi();
        r1.show();
    }
}
