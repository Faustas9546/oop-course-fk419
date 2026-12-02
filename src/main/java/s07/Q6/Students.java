package s07.Q6;

import java.util.TreeMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;

public class Students {
    private Map<String, Integer> students = new TreeMap<>();

    public void add(String name, Integer mark) {
        students.put(name, mark);
    }

    public ArrayList<String> allStudents() {
        ArrayList<String> names = new ArrayList<>();
        students.forEach((key, value) -> names.add(key));
        return names;
    }

    public ArrayList<String> bestStudents(double P) {
        ArrayList<String> names = allStudents();
        
        ArrayList<Integer> marks = new ArrayList<>();
        students.forEach((key, value) -> marks.add(value));
        marks.sort(null);

        int number = students.size();
        int howMany = (int) (P/100*number);

        if(howMany == 0) {
            return new ArrayList<>();
        }
        int passingMark = marks.get(number - howMany);

        Iterator<String> iterator = names.iterator();
        while(iterator.hasNext()) {
            if(students.get(iterator.next()) < passingMark) {
                iterator.remove();
            }
        }

        return names;
    }

    public double medianMark() {
        ArrayList<Integer> marks = new ArrayList<>();
        students.forEach((key, value) -> marks.add(value));
        marks.sort(null);

        int number = marks.size();
        if(number % 2 == 1) {
            return marks.get(number/2);
        } else {
            return (marks.get(number/2-1) + marks.get(number/2))/2.0;
        }
    }
}
