
package classes;


public class Triangle {
    //atributos
    private Point p1;
    private Point p2;
    private Point p3;

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
    
    public Triangle() {
        this.p1 = new Point();
        this.p2 = new Point();
        this.p3 = new Point();
    }
    
    
    
    public Double getDet(){   
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        double det = (p1.getX()*p2.getY() + p1.getY()*p3.getX() + p2.getX()*p3.getY())
                    - (p2.getY()*p3.getX() + p1.getX()*p3.getY() + p1.getY()*p2.getX());
        return det;
    }
    
    public boolean areCollinar(){
        
        if(getDet() == 0){
            return true;
        }
        
        return false;
    }
    
    public double getArea(){
        double det = getDet();
        if(det < 0){
            det = det*-1;
        }
        
        double area = det/2;
        
        return area;
    }
    
    public Point getP1() {
        return p1;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public Point getP2() {
        return p2;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    public Point getP3() {
        return p3;
    }

    public void setP3(Point p3) {
        this.p3 = p3;
    }
}
