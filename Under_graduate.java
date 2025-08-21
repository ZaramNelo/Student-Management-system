import java.util.*;

public class Under_graduate extends Student{
    private  String course_name;
    private int course_grade;
    private static List<Under_graduate>mylist = new LinkedList<>();
    private static Map<Integer,Double>Students_GPA = new LinkedHashMap<>(); 
    
    //constructor for undergraduate class
    public Under_graduate(String name,int age,int ID,String Major_Course){
        super(name, age, ID, Major_Course);
        mylist.add(this);
        Students_GPA.put(ID, generate_GPA());  
    }

    //overloading of constructor
    public Under_graduate(String name,int age,int ID,String Major_Course,String course_name, int course_grade){
        super(name, age, ID, Major_Course);
        this.course_name = course_name;
        this.course_grade = course_grade;
        getMymap().put(course_name, course_grade);
        setMymap(getMymap());
        mylist.add(this);
        Students_GPA.put(ID, generate_GPA());
    }

    //This are getter methods for the private instance variables
    public static List<Under_graduate> getMylist() {
        return mylist;
    }
    public static Map<Integer, Double> getStudents_GPA() {
        return Students_GPA;
    }

    //this method is used to generate and return the GPA for a particular student
    public double generate_GPA(){
        if(getMymap().isEmpty()){
          return -1;
        }
        double max = 0;
        for(int i : getMymap().values()){
            max+=i;
        }
        double numerator = max;
        double denominator = getMymap().size()*100;
        double fraction = numerator/denominator;
        double gpa = fraction * 4.33;
        String answer = String.format("%.1f",gpa);
        return Double.parseDouble(answer);
    }

    //this method is used to return all student objects created in a LIST format
    public static List<Under_graduate> get_all_student_object(){
        return mylist;
    }
    //this method returns the ordered version of all students names in a LIST format
    public static List<String> view_all_students_in_order(){
        if (mylist.isEmpty()){
            return null;
        }
        Collections.sort(getMylist_student_names());
        return getMylist_student_names();
    }

    //this method helps remove a student and returns a boolean indicating if the student was removed
    public static boolean remove_student(String name) {
        boolean flag = false;
    
        if (getMylist_student_names().contains(name.toUpperCase())) {
            getMylist_student_names().remove(name.toUpperCase());
    
            Iterator<Under_graduate> iter1 = mylist.iterator();
            while (iter1.hasNext()) {
                if (iter1.next().getName().equals(name.toUpperCase())) {
                    iter1.remove();
                }
            }
    
            List<Student> studentList = getMyList1();
            Iterator<Student> iter2 = studentList.iterator();
            while (iter2.hasNext()) {
                if (iter2.next().getName().equals(name.toUpperCase())) {
                    iter2.remove();
                }
            }
            Under_graduate.getStudents_GPA().clear();
            for(Under_graduate i : Under_graduate.getMylist()){
             Under_graduate.getStudents_GPA().put(i.getID(), i.generate_GPA());
            }
            Under_graduate_GUI.getMyList().clear();
            flag = true;
        }
        return flag;
    }

    //this method is overloaded,its used to remove students with the same name, requiring ID for removal
    public static boolean remove_student(String name, int ID) {
        boolean flag = false;
        if (getMylist_student_names().contains(name.toUpperCase())) {
            getMylist_student_names().remove(name.toUpperCase());
    
            Iterator<Under_graduate> iter1 = mylist.iterator();
            while (iter1.hasNext()) {
                if (iter1.next().getID() == ID) {
                    iter1.remove();
                }
            }
            List<Student> studentList = getMyList1();
            Iterator<Student> iter2 = studentList.iterator();
            while (iter2.hasNext()) {
                if (iter2.next().getID() == ID) {
                    iter2.remove();
                }
            }
            Under_graduate.getStudents_GPA().clear();
            for(Under_graduate i : Under_graduate.getMylist()){
             Under_graduate.getStudents_GPA().put(i.getID(), i.generate_GPA());
            }
            Under_graduate_GUI.getMyList().clear();
            flag = true;
        }
        return flag;
    }

    //this method helps search for a student and returns a string indicating if duplicates name are found or not.
    public static String  search_student(String name){
        List<String>duplicate = new LinkedList<>(getMylist_student_names());
        int count = 0;
        for(int i = 0; i < duplicate.size();i++){
            if(duplicate.get(i).equals(name.toUpperCase())){
                count++;
            }
        }
        if(count > 1){
            return "multiple";
        }
        if(count == 1){
            return "single";
        }
         return "nothing_found"; 
    }

         
   
    //this helps return the details of a particalar student
    //it returns the name,age,ID,MAJOR,GPA and Courses taken by the student 
    @Override
    public String toString(){
        if (generate_GPA() == -1){
            return "NAME:"+getName()+"\n"+"AGE:"+getAge()+"\n"+"ID:"+getID()+"\n"+"EMAIL:"+get_email()+"\n"+"MAJOR:"+getMajor_Course()+"\n"+"GPA:"+"No Courses Taken";
        }
        return "NAME:"+getName()+"\n"+"AGE:"+getAge()+"\n"+"ID:"+getID()+"\n"+"EMAIL:"+get_email()+"\n"+"MAJOR:"+getMajor_Course()+"\n"+"GPA:"+generate_GPA()+"\n"+"courses taken:"+getMymap();
    }


    
  
    
    
    




}
