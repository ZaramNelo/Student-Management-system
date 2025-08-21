import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import java.util.List;
import javax.swing.*;

//This shortcut class is only used for shorcuts
//It contains a nested class which implements Keylistener
//It has no methods, its only purpose is to enable shorcuts in the application
public class Shortcuts extends Under_graduate_GUI {
    private JFrame frame;
    private Keyboard_helper key;
    public Shortcuts(){
        frame = getFrame();
        key = new Keyboard_helper();
        this.addKeyListener(key);
    }
    //Nested class,which implements keylistener
    public class Keyboard_helper implements KeyListener{
        @Override
        public void keyPressed(KeyEvent e) {
            int n = e.getKeyCode();
            int modifiers = e.getModifiersEx();
            if((modifiers & KeyEvent.CTRL_DOWN_MASK) != 0 && n == KeyEvent.VK_D){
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

            if((modifiers & KeyEvent.CTRL_DOWN_MASK)!= 0 && n == KeyEvent.VK_A){
               int real_age = 0;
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
                  int nu = Integer.parseInt(ID);
                   if(ID_checker(nu)){
                      Under_graduate student2 = new Under_graduate(name.toUpperCase(), real_age, nu, major);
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

            if((modifiers & KeyEvent.ALT_DOWN_MASK) != 0 && n == KeyEvent.VK_A){
               if (Under_graduate.get_all_student_object().isEmpty()){
                  JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
                  return;
              }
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
                           int num = Integer.parseInt(grade);
                           if (valid_grade_checker(num)){
                              for(Under_graduate z : Under_graduate.get_all_student_object()){
                                 if (z.getID() == az){
                                  z.addcourse(course_name, num);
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
                         int numb = Integer.parseInt(grade);
                         if (valid_grade_checker(numb)){
                            for(Under_graduate z : Under_graduate.get_all_student_object()){
                               if (z.getName().equals(s_name)){
                                z.addcourse(course_name, numb);
                                JOptionPane.showMessageDialog(frame, "YOU HAVE SUCCESSFULLY ADDED THIS COURSE FOR THIS STUDENT");
                                return;
                               }
                           }
                         }
                      }
                    grade = JOptionPane.showInputDialog(frame,"PLEASE ENTER A VALID GRADE,MUST BE BETWEEN 0-100");
                    }

            }
            if((modifiers & KeyEvent.ALT_DOWN_MASK) != 0 && n == KeyEvent.VK_D){
               if (Under_graduate.get_all_student_object().isEmpty()){
                  JOptionPane.showMessageDialog(frame, "THERE ARE NO STUDENTS, PLEASE ADD SOME");
                  return;
              }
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

            if((modifiers & KeyEvent.CTRL_DOWN_MASK)!= 0 && n == KeyEvent.VK_F){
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
            
        }
        @Override
        public void keyReleased(KeyEvent e) {
        }
        @Override
        public void keyTyped(KeyEvent e) {
        }
    } 

}
