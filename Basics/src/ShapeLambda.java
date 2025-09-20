public class ShapeLambda {
   public static void main() {
        Shape sh=(x,y)->(x*y);
      double rec= sh.area(10,20);
       System.out.println("rectangle"+rec);
       Shape shs=(x,y)->(x*y);
       double sq=shs.area(20,20);
       System.out.println("square"+sq);

    }
    }

