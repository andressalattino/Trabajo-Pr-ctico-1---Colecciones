import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Alumno>alumnos=new ArrayList<>();
        alumnos.add(new Alumno("juan", 10));
        alumnos.add(new Alumno("pedro", 9));
        alumnos.add(new Alumno("javier", 8));
        for (Alumno a : alumnos) {
            System.out.println(a);
        }
    }
}