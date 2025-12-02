class Cylinder{
private double radius; private double height;
public void setRadius(double r){ radius=r; }
public void setHeight(double h){ height=h; }
public double volume(){ return Math.PI*radius*radius*height; }
}
public class CylinderMain{
public static void main(String[] args){
Cylinder c = new Cylinder(); c.setRadius(2); c.setHeight(3);
System.out.println(c.volume());
}
}