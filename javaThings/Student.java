import java.util.ArrayList;

record Student(String name, int score ) {}

void main() {

    int num = Integer.parseInt(IO.readln("How many Students? "));
    
    var student = new ArrayList<Student>();
    
    for (int i = 0; i < num; i++) {
        String name = IO.readln("Student " + i + "name:");
        int score = Integer.parseInt(IO.readln("Student " + i + "score:"));

       var s = new Student(name, score);
       student.add(s);
    }
    
    IO.println(student.size());
}