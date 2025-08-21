import java.util.*;
public class Student implements Comparable<Under_graduate>{
    private String name;
    private int age;
    private int ID;
    private String Major_Course;
    private String student_email;
    private Map<String,Integer>mymap;
    private static List<Student>myList1 = new LinkedList<>();
    private static List<String>mylist_student_names = new LinkedList<>();
    private int count;

    //constructor for Student
    //Using overridden method "equals()" to generate different email,if name exist already.
    public Student(String name,int age,int ID,String Major_Course){
        mymap = new LinkedHashMap<>();
        this.name = name;
        this.age = age;
        this.ID = ID;
        this.Major_Course = Major_Course;
        mylist_student_names.add(name);
        this.student_email = name+"@torontomu.ca";
        count = 1;
        boolean n = true; 
        while(true){
        for(Student i : myList1){
            n = true;
            if(i.equals(this)){
               this.student_email = name+count+"@torontomu.ca";
               count++;
               n = false;
            }
        }
        if(n){
            break;
        }
    }
           myList1.add(this);    
    }
    //setters and getters for the private instance variables
    public static List<Student> getMyList1() {
        return myList1;
    }
    public Map<String, Integer> getMymap() {
        return mymap;
    }
    public void setMymap(Map<String, Integer> mymap) {
        this.mymap = mymap;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getID() {
        return ID;
    }
    public String getMajor_Course() {
        return Major_Course;
    }
    public void setMajor_Course(String major_Course) {
        Major_Course = major_Course;
    }
    public String get_email(){
        return student_email;
    }
    public static List<String> getMylist_student_names() {
        return mylist_student_names;
    }

    // this method helps compare student using emails 
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if (!(o instanceof Under_graduate)){
            return false;
        }
       Student s = (Student)o;
        return this.student_email.equals(s.student_email);
    }
    //this method helps sort students emails in order
    @Override
    public int compareTo(Under_graduate u){
      return this.get_email().compareTo(u.get_email());
    }
    //this method is used to add a course to a particular student
    public void addcourse(String course_name,int course_grade){
        mymap.put(course_name.toLowerCase(), course_grade);
        Under_graduate.getStudents_GPA().clear();
           for(Under_graduate i : Under_graduate.getMylist()){
            Under_graduate.getStudents_GPA().put(i.getID(), i.generate_GPA());
           }
        
    }
    //this method is used to remove a course from a particular student
    public boolean removecourse(String course_name){
        boolean flag = false;
        String s = course_name;
        if (mymap.containsKey(s.toLowerCase())){
        mymap.remove(s.toLowerCase());
        flag = true;
        Under_graduate.getStudents_GPA().clear();
        for(Under_graduate i : Under_graduate.getMylist()){
         Under_graduate.getStudents_GPA().put(i.getID(), i.generate_GPA());
        }
        }
        return flag;
    }
    

}
