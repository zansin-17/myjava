package package_Be;
import package_Al.Alpha;
import package_Al.Gamma;
public class Beta extends Alpha{
private int y = 30;
public void show(Gamma g){
System.out.println("Beta");
System.out.println("u: " + u);
System.out.println("v: " + g.v);
System.out.println("y: " + y);
System.out.println();
}
}
/*
~/ex10$javac ./package_Be/Delta.java
~/ex10$java package_Be.Delta
*/
