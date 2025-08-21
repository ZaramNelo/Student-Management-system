import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import java.awt.*;
public class Under_graduate_GUI extends JPanel{
    Under_graduate student = new Under_graduate("JOHN", 20, 12345, "CPS","cps109",90);
    Under_graduate student1 = new Under_graduate("PAUL", 21, 56789, "ENG", "math", 10);
    Under_graduate student3 = new Under_graduate("JAMES", 19, 45673, "LAW","french",50);
    private JFrame frame;
    private Font font;
    private static List<Circle>myList;
    private boolean flag;
    private mousehelper m;

    //Constructor for this Undergraduate_GUI class
    public Under_graduate_GUI(){
        m = new mousehelper();
        this.addMouseListener(m);
        flag = false;
        font = new Font("Arial", Font.BOLD, 17);
        frame = new JFrame("ZARAM SMS");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(new Dimension(650,750));
        myList = new LinkedList<>();

        this.setPreferredSize(new Dimension(650,750));
        this.setBackground(Color.GRAY);
        this.setLayout(null);
        this.setFocusable(true);
        
        frame.add(this);
        frame.pack();
        frame.setFocusable(true);
        frame.requestFocusInWindow();
        frame.setLayout(null);
        frame.setVisible(true);
    }

    //Getters for the private instance variables
    public JFrame getFrame(){
      return frame;
    }
    public static List<Circle> getMyList() {
      return myList;
   }

   //Nested class used to implement the interface mouselistener
   class mousehelper implements MouseListener{
      @Override
      public void mouseClicked(MouseEvent e) {
      List<Integer>mList = new LinkedList<>(Under_graduate.getStudents_GPA().keySet());
        int x = e.getX();
        int y = e.getY();
        for(int i= 0 ; i < myList.size(); i++){
         int cx = myList.get(i).getx() +25;
         int cy = myList.get(i).gety() +25;
         int dx = x-cx;
         int dy = y -cy;
         double dist = Math.sqrt((dx*dx)+(dy*dy));
         if(dist <= 25){
            for(int j = 0; j < Under_graduate.getMylist().size();j++){
                if(Under_graduate.getMylist().get(j).getID() == mList.get(i)){
                  JOptionPane.showMessageDialog(frame, Under_graduate.getMylist().get(j).toString());
                }        
         }
        }
        }
      }
      @Override
      public void mousePressed(MouseEvent e) {
      }
      @Override
      public void mouseReleased(MouseEvent e) {
      }
      @Override
      public void mouseEntered(MouseEvent e) {
      }
      @Override
      public void mouseExited(MouseEvent e) {
      }
   }

   //This method is used as the Homepage of my application
   //It displays the options that are available to the user
   //It uses JRadioButtons for selecting an option and Jlabels for displaying texts
   //It has a Local class which implements ActionListener,used for a button
   public void showHomepage(){
        this.removeAll();
        this.removeMouseListener(m);
        this.requestFocusInWindow();
        flag = false;
        JButton button = new JButton();
        JLabel label = new JLabel();
        JLabel label2 = new JLabel();
        label.setText("WELCOME TO ZARAM'S STUDENT MANAGEMENT SYSTEM");
        label.setBounds(80, 25, 500, 30);
        label.setFont(font);
        label2.setText("What would you like to do today:");
        label2.setBounds(10, 100, 500, 20);
        label2.setFont(font);
        this.add(label);
        this.add(label2);
        JRadioButton selector = new JRadioButton("View all students");
        JRadioButton selector2 = new JRadioButton("Add/Remove/Search and view details of students");
        JRadioButton selector3 = new JRadioButton("Add/Remove courses for a student");
        JRadioButton selector4 = new JRadioButton("Display Graphical data of all student");
        selector.setBounds(10, 150, 500, 30);
        selector2.setBounds(10, 200, 500, 30);
        selector3.setBounds(10, 250, 500, 30);
        selector4.setBounds(10, 300, 500, 30);
        ButtonGroup group = new ButtonGroup();
        group.add(selector);
        group.add(selector2);
        group.add(selector3);
        group.add(selector4);
        this.add(selector);
        this.add(selector2);
        this.add(selector3);
        this.add(selector4);
        JButton button3 = new JButton();
        button3.setText("REFRESH ↻");
        button3.setBounds(550, 0, 105, 30);
        class buttonhelper3 implements ActionListener{
         @Override
         public void actionPerformed(ActionEvent e) {
            showHomepage();
            return;
         } 
        }
       button3.addActionListener(new buttonhelper3());
       this.add(button3);
       class buttonhelper implements ActionListener{
            @Override
            public void actionPerformed(ActionEvent e) {
               if(selector.isSelected()){
                 viewStudents();
               }
               if(selector2.isSelected()){
                manage_stuidents();
               }
               if(selector3.isSelected()){
                manage_courses();
               }
               if(selector4.isSelected()){
                Display();
               }
               if(!selector.isSelected() && !selector2.isSelected() && !selector3.isSelected() && !selector4.isSelected()){
                JOptionPane.showMessageDialog(frame, "Please select an option");
                showHomepage();
               }
            }
        }
        button.setBounds(500, 400, 150, 50);
        button.setText("SUBMIT");
        button.setFont(font);
        button.addActionListener(new buttonhelper());
        this.add(button);
        this.repaint();
        this.revalidate();
    }


    //This method is used to display students names alongside their emails 
    //It uses a JTextArea and a JScrollPane for easier accessibility
    //It has a Local class which implements ActionListener,used for a button
    public void viewStudents(){
        if (Under_graduate.get_all_student_object().isEmpty()){
            JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
            return;
        }
        flag = false;
        JButton button = new JButton();
        button.setText("<-BACK");
        button.setBounds(10, 5, 70, 50);
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(10,60,600,600);
        textArea.setEditable(false);
        List<Student>list = new LinkedList<>();
        list = Student.getMyList1();
        int count = 0;
          for(Student a : list){
            count++;
            textArea.append(count+"."+a.getName()+".    email: "+a.get_email()+".\n");
          }
        this.removeAll();
        this.removeMouseListener(m);
        this.requestFocusInWindow();
        this.add(scrollPane);
        this.revalidate();
        this.repaint();
        class buttonhelper implements ActionListener{
            @Override
            public void actionPerformed(ActionEvent e) {
               showHomepage();
               return;
            } 
           }
        button.addActionListener(new buttonhelper());
        this.add(button);
        JButton button3 = new JButton();
        button3.setText("REFRESH ↻");
        button3.setBounds(550, 0, 105, 30);
        class buttonhelper3 implements ActionListener{
         @Override
         public void actionPerformed(ActionEvent e) {
            showHomepage();
            return;
         } 
        }
     button3.addActionListener(new buttonhelper3());
     this.add(button3);
    }


    //This method is used to manage students
    //It takes the user to another page which gives them an option to add/remove and search for students
    //It uses JRadioButtons for selecting an option and Jlabels for displaying texts
    //It has a Local class which implements ActionListener,used for a button
    public void manage_stuidents(){
        this.removeAll();
         this.removeMouseListener(m);
        this.requestFocusInWindow();
        flag = false;
        JButton button2 = new JButton();
        button2.setText("<-BACK");
        button2.setBounds(10, 5, 70, 50);
        class buttonhelper2 implements ActionListener{
         @Override
         public void actionPerformed(ActionEvent e) {
            showHomepage();
            return;
         } 
        }
        buttonhelper2 b2 = new buttonhelper2();
        button2.addActionListener(b2);
        this.add(button2);
        JButton button3 = new JButton();
        button3.setText("REFRESH ↻");
        button3.setBounds(550, 0, 105, 30);
        class buttonhelper3 implements ActionListener{
         @Override
         public void actionPerformed(ActionEvent e) {
            showHomepage();
            return;
         } 
        }
        button3.addActionListener(new buttonhelper3());
        this.add(button3);
        JLabel label = new JLabel();
        label.setText("WHAT WOULD YOU LIKE TO DO:");
        label.setBounds(15, 85, 500, 20);
        label.setFont(font);
        this.add(label);
        JRadioButton selector = new JRadioButton("add students");
        JRadioButton selector2 = new JRadioButton("remove students");
        JRadioButton selector3 = new JRadioButton("search and view details of a student");
        selector.setBounds(10, 130, 500, 30);
        selector2.setBounds(10, 180, 500, 30);
        selector3.setBounds(10, 230, 500, 30);
        ButtonGroup g = new ButtonGroup();
        g.add(selector);
        g.add(selector2);
        g.add(selector3);
        this.add(selector);
        this.add(selector2);
        this.add(selector3);
        JButton button = new JButton();
        button.setBounds(500, 400, 150, 50);
        button.setText("SUBMIT");
        button.setFont(font);
        this.add(button);
        repaint();
        revalidate();
        class buttonhelper implements ActionListener{
            @Override
            public void actionPerformed(ActionEvent e) {
                int real_age = 0;
               if(selector.isSelected()){
                 String name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE STUDENT");
                 if(name == null){
                   return;
                 }
                 String major =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE MAJOR(COURSE) OF THE STUDENT");
                 String age =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE AGE OF THE STUDENT");
                 while(true){
                 if(valid_number_checker(age)){
                 real_age = Integer.parseInt(age);
                    break;
                 }
                 else{
                    age = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN A VALID AGE");
                 }
                 }
                 String ID =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE ID OF THE STUDENT");
                 while(true){
                 if(valid_number_checker(ID)){
                    int n = Integer.parseInt(ID);
                     if(ID_checker(n)){
                        Under_graduate student2 = new Under_graduate(name.toUpperCase(), real_age, n, major);
                         JOptionPane.showMessageDialog(frame,"you have successfully added that student" );
                         return;
                     }
                     else{
                        ID = JOptionPane.showInputDialog(frame, "PLEASE TYPE IN ANOTHER ID...THIS ID HAS ALREADY BEEN TAKEN BY A STUDENT");
                     }
                 }
                 else{
                    ID =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN A VALID ID");
                 }
                }
               }
               if(selector2.isSelected()){
                if (Under_graduate.get_all_student_object().isEmpty()){
                    JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
                    return;
                }
                String a = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE STUDENT");
                a = a.toUpperCase();
                int az = 0;
                StringBuffer Builder = new StringBuffer();
                        if (Under_graduate.search_student(a).equals("multiple")){
                
                           int count1 = 1;
                           List<Integer>list_ID = new LinkedList<>();
                           for(Student z : Student.getMyList1()){
                              if(z.getName().equals(a)){
                                Builder.append(count1+"."+z.getName()+" ID:"+z.getID()+"\n");
                                list_ID.add(z.getID());
                                count1++;
                              }
                           }
                        String s = JOptionPane.showInputDialog(frame,"THERE ARE SEVERAL STUDENTS WITH THIS NAME PLEASE TYPE IN THE SPECIFIC ID\n" + Builder);
                        while(true){
                            if(valid_number_checker(s)){
                               az = Integer.parseInt(s);
                               break;
                            }
                            else{
                               s =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN A VALID ID\n"+Builder);
                            }
                           }
                           while(true){
                            boolean flag_40 = true;
                         if(!list_ID.contains(az)){
                         String st = JOptionPane.showInputDialog(frame, "PLEASE TYPE IN ONE OF THE IDs LISTED BELOW\n"+ Builder);
                         if(valid_number_checker(st)){
                            az = Integer.parseInt(st);
                         }
                         else{
                            continue;
                         }
                           flag_40 = false;
                         }
                         if(flag_40 == true){
                            break;
                         }
                        }
                        if (Under_graduate.remove_student(a,az) == true){
                           JOptionPane.showMessageDialog(frame, "The student has been removed");
                            return;
                         }
                        }
                        if (Under_graduate.remove_student(a) == true){
                            JOptionPane.showMessageDialog(frame, "The student has been removed");
                            return;
                        }
                        else{
                            JOptionPane.showMessageDialog(frame, "There is no student with that name");
                            return;
                        }

               }
               if(selector3.isSelected()){
                if (Under_graduate.get_all_student_object().isEmpty()){
                    JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
                    return;
                }
                String b = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE STUDENT YOU WOULD LIKE TO SEARCH FOR");
                b = b.toUpperCase(); 
                if (Under_graduate.search_student(b).equals("nothing_found")){
                   JOptionPane.showMessageDialog(frame,"there is no student with that name");
                    return;
                }
                int az = 0;
                StringBuffer Builder = new StringBuffer();
                        if (Under_graduate.search_student(b).equals("multiple")){
                           int count1 = 1;
                           List<Integer>list_ID = new LinkedList<>();
                           for(Student z : Student.getMyList1()){
                              if(z.getName().equals(b)){
                                Builder.append(count1+"."+z.getName()+" ID:"+z.getID()+"\n");
                                list_ID.add(z.getID());
                                count1++;
                              }
                           }
                        String s = JOptionPane.showInputDialog(frame,"THERE ARE SEVERAL STUDENTS WITH THIS NAME PLEASE TYPE IN THE SPECIFIC ID\n" + Builder);
                        while(true){
                            if(valid_number_checker(s)){
                               az = Integer.parseInt(s);
                               break;
                            }
                            else{
                               s =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN A VALID ID\n"+Builder);
                            }
                           }
                           while(true){
                            boolean flag_40 = true;
                         if(!list_ID.contains(az)){
                         String st = JOptionPane.showInputDialog(frame, "PLEASE TYPE IN ONE OF THE IDs LISTED BELOW\n"+ Builder);
                         if(valid_number_checker(st)){
                            az = Integer.parseInt(st);
                         }
                         else{
                            continue;
                         }
                           flag_40 = false;
                         }
                         if(flag_40 == true){
                            break;
                         }
                        }
                        for (Under_graduate z : Under_graduate.get_all_student_object()){
                            if (z.getID() == az){
                                    JOptionPane.showMessageDialog(frame, z.toString());
                                    return;
                                }
                                
                            }
               }
               for (Under_graduate z : Under_graduate.get_all_student_object()){
                if (z.getName().equals(b)){
                    JOptionPane.showMessageDialog(frame, z.toString());
                        return;
                    }
                }
            }
            if(!selector.isSelected() && !selector2.isSelected() && !selector3.isSelected()){
                  JOptionPane.showMessageDialog(frame, "Please select an option");
                  manage_stuidents();
                 }
        }
    }
        button.addActionListener(new buttonhelper());
    }


   //This method is used to manage student courses
   //It takes the user to another page which gives them an option to add/remove courses for students
   //It uses JRadioButtons for selecting an option and Jlabels for displaying texts
   //It has a Local class which implements ActionListener,used for a button 
   public void manage_courses(){
      if (Under_graduate.get_all_student_object().isEmpty()){
         JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
         return;
     }
      this.removeAll();
      this.removeMouseListener(m);
      this.requestFocusInWindow();
      JButton button2 = new JButton();
      button2.setText("<-BACK");
      button2.setBounds(10, 5, 70, 50);
      class buttonhelper2 implements ActionListener{
       @Override
       public void actionPerformed(ActionEvent e) {
          showHomepage();
          return;
       } 
      }
      JButton button3 = new JButton();
      button3.setText("REFRESH ↻");
      button3.setBounds(550, 0, 105, 30);
      class buttonhelper3 implements ActionListener{
       @Override
       public void actionPerformed(ActionEvent e) {
          showHomepage();
          return;
       } 
      }
     button3.addActionListener(new buttonhelper3());
     this.add(button3);
      buttonhelper2 b2 = new buttonhelper2();
      button2.addActionListener(b2);
      this.add(button2);
      flag = false;
      JLabel label = new JLabel();
      label.setText("WHAT WOULD YOU LIKE TO DO:");
      label.setBounds(15, 85, 500, 20);
      label.setFont(font);
      this.add(label);
      JRadioButton selector = new JRadioButton("add courses");
      JRadioButton selector2 = new JRadioButton("remove courses");
      selector.setBounds(10, 130, 500, 30);
      selector2.setBounds(10, 180, 500, 30);
      ButtonGroup g = new ButtonGroup();
      g.add(selector);
      g.add(selector2);
      this.add(selector);
      this.add(selector2);
      JButton button = new JButton();
      button.setBounds(500, 400, 150, 50);
      button.setText("SUBMIT");
      button.setFont(font);
      this.add(button);
      repaint();
      revalidate();
      class buttonhelper implements ActionListener{
         @Override
         public void actionPerformed(ActionEvent e) {
           if(selector.isSelected()){
            String s_name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE STUDENT YOU WILL LIKE TO ADD A COURSE TO");
            s_name = s_name.toUpperCase();
            if(Under_graduate.search_student(s_name).equals("nothing_found")){
               JOptionPane.showMessageDialog(frame,"PLEASE THERE ARE NO STUDENTS WITH THAT NAME");
               return;
           }
           int az = 0;
           StringBuffer Builder = new StringBuffer();
                   if (Under_graduate.search_student(s_name).equals("multiple")){
                      int count1 = 1;
                      List<Integer>list_ID = new LinkedList<>();
                      for(Student z : Student.getMyList1()){
                         if(z.getName().equals(s_name)){
                           Builder.append(count1+"."+z.getName()+" ID:"+z.getID()+"\n");
                           list_ID.add(z.getID());
                           count1++;
                         }
                      }
                   String s = JOptionPane.showInputDialog(frame,"THERE ARE SEVERAL STUDENTS WITH THIS NAME PLEASE TYPE IN THE SPECIFIC ID\n" + Builder);
                   while(true){
                       if(valid_number_checker(s)){
                          az = Integer.parseInt(s);
                          break;
                       }
                       else{
                          s =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN A VALID ID\n"+Builder);
                       }
                      }
                      while(true){
                       boolean flag_40 = true;
                    if(!list_ID.contains(az)){
                    String st = JOptionPane.showInputDialog(frame, "PLEASE TYPE IN ONE OF THE IDs LISTED BELOW\n"+ Builder);
                    if(valid_number_checker(st)){
                       az = Integer.parseInt(st);
                    }
                    else{
                       continue;
                    }
                      flag_40 = false;
                    }
                    if(flag_40 == true){
                       break;
                    }
                   }
                   String course_name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE COURSE YOU WILL LIKE TO ADD");
                   course_name = course_name.toLowerCase();
                   String grade = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE GRADE OF THE COURSE");
                   while(true){
                     if(valid_number_checker(grade)){
                        int n = Integer.parseInt(grade);
                        if (valid_grade_checker(n)){
                           for(Under_graduate z : Under_graduate.get_all_student_object()){
                              if (z.getID() == az){
                               z.addcourse(course_name, n);
                               JOptionPane.showMessageDialog(frame, "YOU HAVE SUCCESSFULLY ADDED THIS COURSE FOR THIS STUDENT");
                               return;
                              }
                          }
                        }
                     }
                   grade = JOptionPane.showInputDialog(frame,"PLEASE ENTER A VALID GRADE,MUST BE BETWEEN 0-100");
                   }

                 }
                 String course_name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE COURSE YOU WILL LIKE TO ADD");
                 course_name = course_name.toLowerCase();
                 String grade = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE GRADE OF THE COURSE");
                 while(true){
                   if(valid_number_checker(grade)){
                      int n = Integer.parseInt(grade);
                      if (valid_grade_checker(n)){
                         for(Under_graduate z : Under_graduate.get_all_student_object()){
                            if (z.getName().equals(s_name)){
                             z.addcourse(course_name, n);
                             JOptionPane.showMessageDialog(frame, "YOU HAVE SUCCESSFULLY ADDED THIS COURSE FOR THIS STUDENT");
                             return;
                            }
                        }
                      }
                   }
                 grade = JOptionPane.showInputDialog(frame,"PLEASE ENTER A VALID GRADE,MUST BE BETWEEN 0-100");
                 }

           }
           if(selector2.isSelected()){
            String s_name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE STUDENT YOU WILL LIKE TO REMOVE A COURSE FROM");
            s_name = s_name.toUpperCase();
            if(Under_graduate.search_student(s_name).equals("nothing_found")){
               JOptionPane.showMessageDialog(frame,"PLEASE THERE ARE NO STUDENTS WITH THAT NAME");
               return;
           }
           int az = 0;
           StringBuffer Builder = new StringBuffer();
                   if (Under_graduate.search_student(s_name).equals("multiple")){
                      int count1 = 1;
                      List<Integer>list_ID = new LinkedList<>();
                      for(Student z : Student.getMyList1()){
                         if(z.getName().equals(s_name)){
                           Builder.append(count1+"."+z.getName()+" ID:"+z.getID()+"\n");
                           list_ID.add(z.getID());
                           count1++;
                         }
                      }
                   String s = JOptionPane.showInputDialog(frame,"THERE ARE SEVERAL STUDENTS WITH THIS NAME PLEASE TYPE IN THE SPECIFIC ID\n" + Builder);
                   while(true){
                       if(valid_number_checker(s)){
                          az = Integer.parseInt(s);
                          break;
                       }
                       else{
                          s =  JOptionPane.showInputDialog(frame,"PLEASE TYPE IN A VALID ID\n"+Builder);
                       }
                      }
                      while(true){
                       boolean flag_40 = true;
                    if(!list_ID.contains(az)){
                    String st = JOptionPane.showInputDialog(frame, "PLEASE TYPE IN ONE OF THE IDs LISTED BELOW\n"+ Builder);
                    if(valid_number_checker(st)){
                       az = Integer.parseInt(st);
                    }
                    else{
                       continue;
                    }
                      flag_40 = false;
                    }
                    if(flag_40 == true){
                       break;
                    }
                   }
                   String course_name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE COURSE YOU WILL LIKE TO REMOVE");
                   course_name = course_name.toLowerCase();
                   for(Under_graduate z : Under_graduate.get_all_student_object()){
                     if (z.getID() == az){
                         if(z.removecourse(course_name)){
                         JOptionPane.showMessageDialog(frame,"YOU HAVE SUCCESSFULLY REMOVED THIS COURSE FOR THIS STUDENT");
                          return;
                         }
                         else{
                           JOptionPane.showMessageDialog(frame,"THIS STUDENT DOESNT TAKE THIS COURSE");
                           return;
                          }
                     }

                 }
                   }
                  String course_name = JOptionPane.showInputDialog(frame,"PLEASE TYPE IN THE NAME OF THE COURSE YOU WILL LIKE TO REMOVE");
                  course_name = course_name.toLowerCase();
                  for(Under_graduate z : Under_graduate.get_all_student_object()){
                    if (z.getName().equals(s_name)){
                        if(z.removecourse(course_name)){
                        JOptionPane.showMessageDialog(frame,"YOU HAVE SUCCESSFULLY REMOVED THIS COURSE FOR THIS STUDENT");
                         return;
                        }
                        else{
                           JOptionPane.showMessageDialog(frame,"THIS STUDENT DOESNT TAKE THIS COURSE");
                           return;
                          }
                    }
                }
           }
           if(!selector.isSelected() && !selector2.isSelected()){
            JOptionPane.showMessageDialog(frame, "Please select an option");
            manage_courses();
           }
         } 
      }
      button.addActionListener(new buttonhelper());
   }


   //This method displays the students as 2D shapes(circles),where colors differ based on GPA
   //It uses JLabels to write the IDs of the students underneath their individual circles
   //It displays all the information of the student when the user clicks the students circle
   //It has a Local class which implements ActionListener,used for a button
   public void Display(){
      int x = 10;
      int y = 60;
      int y_label = 100;
      JLabel label;
      if (Under_graduate.get_all_student_object().isEmpty()){
         JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
         return;
     }
     this.removeAll();
     this.addMouseListener(m);
     flag = true;
     myList.clear();
     for(Map.Entry<Integer,Double>map : Under_graduate.getStudents_GPA().entrySet()){
      if(map.getValue() == -1){
         myList.add(new Circle(x, y, Color.BLACK));
         label = new JLabel(""+map.getKey());
         label.setBounds(x+3,y_label,60,40);
         this.add(label);
         if(x+100 > Under_graduate_GUI.this.getWidth()-50){
            x = 10;
            y += 90;
            y_label += 90;
         }
         else{
         x = x+100;
         }
      }
      if(map.getValue() <= 2.0 && map.getValue() >= 0.0){
         myList.add(new Circle(x , y,Color.RED));
         label = new JLabel(""+map.getKey());
         label.setBounds(x+3,y_label,60,40);
         this.add(label);
         if(x+100 > Under_graduate_GUI.this.getWidth()-50){
            x = 10;
            y += 90;
            y_label += 90;
         }
         else{
         x = x+100;
         }
      }
      if(map.getValue() > 2.0 && map.getValue() <= 3.0 ){
         myList.add(new Circle(x, y, Color.YELLOW));
         label = new JLabel(""+map.getKey());
         label.setBounds(x+3,y_label,60,40);
         this.add(label);
         if(x+100 > Under_graduate_GUI.this.getWidth()-50){
            x = 10;
            y += 90;
            y_label += 90;
         }
         else{
         x = x+100;
         }
      }
      if(map.getValue() > 3.0){
         myList.add(new Circle(x, y, Color.GREEN));
         label = new JLabel(""+map.getKey());
         label.setBounds(x+3,y_label,60,40);
         this.add(label);
         if(x+100 > Under_graduate_GUI.this.getWidth()-50){
            x = 10;
            y += 90;
            y_label += 90;
         }
         else{
         x = x+100;
         }
      }   
     }
     JButton button = new JButton();
     button.setBounds(10, 5, 70, 50);
     button.setText("<-BACK");
     class buttonhelper implements ActionListener{
      @Override
      public void actionPerformed(ActionEvent e) {
        showHomepage();
      }
     }
     JButton button3 = new JButton();
     button3.setText("REFRESH ↻");
     button3.setBounds(550, 0, 105, 30);
     class buttonhelper3 implements ActionListener{
      @Override
      public void actionPerformed(ActionEvent e) {
         showHomepage();
         return;
      } 
     }
    button3.addActionListener(new buttonhelper3());
    this.add(button3);
     buttonhelper b = new buttonhelper();
     button.addActionListener(b);
     this.add(button);
     this.repaint();
     this.requestFocusInWindow();
   }


   //overriding of paintComponent to display 2D shapes
    @Override
    public void paintComponent(Graphics g){
      super.paintComponent(g);
      if(!flag){
         return;
      }
      for(Circle i : myList){
        i.draw(g);
      }
    }


    //Nested class Circle,this is used to create the circle objects 
    public class Circle{
      private int x;
      private int y;
      private Color c;
      public Circle(int x ,int y, Color c){
         this.x = x;
         this.y = y;
         this.c = c; 
      }
      public int getx(){
         return x;
      }
      public int gety(){
         return y;
      }
      public void draw(Graphics g2){
         Graphics2D g2d = (Graphics2D)g2;
         g2d.setColor(c);
         g2d.fillOval(x, y, 50, 50);
      }
    }


    //This methods below are all helper methods,which are used several times within this class
    //By declaring them here it avoids unnecessary duplication of code
    
    //Checks if number colllected from user is valid
    public boolean valid_number_checker(String s){
      char[] st = s.toCharArray();
      for(Character c : st){
       if (!Character.isDigit(c)){
           return false;
       }
      }
      return true;
   }
   //Checks if ID inputed by user is valid 
   public boolean ID_checker(int ID){
       Boolean n = true;
       for(Student j : Student.getMyList1()){
         if(j.getID() == ID){
           n = false;
           break;
         }
       }
       if(n == true){
           return true;
       }
       else{
          return false;
       }
   }
   //Checks if grade inputed by user is valid
   public boolean valid_grade_checker(int n){
     if (n >= 0 && n <= 100){
        return true;
     }
     else{
        return false;
     }

   }

}
