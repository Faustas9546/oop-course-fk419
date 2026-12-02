package s05.Q5;

import java.util.ArrayList;
import java.util.List;

public class Main {

    // James: Good...except for use of static class....why?

    static class Student {
        int numberOfTicks;

        public Student(int number) {
            this.numberOfTicks = number;
        }

        public boolean pass() {
            return this.numberOfTicks >= 20;
        }
    }

    static class CS extends Student {
        public CS(int number) {
            super(number);
        }
    }

    static class NS extends Student {
        public NS(int number) {
            super(number);
        }

        @Override 
        public boolean pass() {
            return numberOfTicks >= 10;
        }
    }

    public static void main(String[] args)
    {
        List<Student> students = new ArrayList<>();

        students.add(new CS(15));
        students.add(new NS(15));

        for(Student student : students) {
            System.out.println(student.pass());
        }
    }
}
