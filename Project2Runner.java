public class Project2Runner {
   /*
     * Name: <name>
     * Chizaram Agbanelo
     * Student ID: <id>
     * 501341178
     * 
     ******** Project Description ********
     * 
     * Describe in plain English the overall program/program in a paragraph or 2.
     * 
     * Universities struggle to efficiently manage student data, especially with duplicate names. Manual records are also error-prone and slow.
     * This system provides a digital solution to store, organize, and access student information through an interactive graphical interface.
     * The Student class contains overriden methods and basic methods for adding and removing courses alongside getters and setters.
     * The Undergraduate class contains more complex functions such as searching,removing and displaying details of undergraduate students.It inherits from student class
     * This project builds upon *Project 1*, which focused solely on data management without graphical components.
     * In this *Project 2* an Undergraduate_GUI class is added for better visualization and a Shortcuts class which inherits from it, is also added for easier accessibility
     * Three students has been added to the system by default.Alongside a course taken and the grade,this allows for better user experience!  
     *
     ******** Swing Requirement ********
     * 
     * Describe in 1 paragraph how your program satisfies the requirement that
     * there is at least 3 unique components. Be clear to identify in what
     * files and the lines number (just the starting line is fine) that the
     * components are defined on.
     * This program uses:
     *  - JLabel for displaying text-based information. ---------------------> File -> Under_graduate_GUI -------> Line:98
     *  - JRadioButtons for allowing users to select options. ---------------> File -> Under_graduate_GUI -------> Line:108
     *  - JButtons for submitting choices or returning back to Homepage. ----> File -> Under_graduate_GUI -------> Line:97
     *  - JTextArea for displaying student names and emails. ----------------> File -> Under_graduate_GUI -------> Line:180
     * 
     * 
     ******** 2D Graphics Requirement ********
     *
     * Describe in 1 paragraph how your program satisfies the requirement that
     * there is at least 1 JPanel used for drawing something. Be clear to
     * identify in what files and the line numbers that this panel is defined on.
     * 
     * This program represents Students visually as circles on a JPanel where colors of the circles indicate GPA levels.
     * The Under_graduate_GUI class extends the JPanel.
     * File -> Under_graduate_GUI -------> Line:10
     * 
     ******** Event Listener Requirement ********
     *
     * Describe in 1 paragraph how your program satisfies the requirement that
     * there is at least one ActionListener, and there is additionally at least
     * one MouseListener or ActionListener. Be clear to identify in what file
     * and the line numbers that these listeners are defined in.
     * This program uses:
     *  - ActionListeners which handles button interactions for adding, removing, and managing students.
     *  - KeyListener which enables keyboard shortcuts for quick actions.
     *  - MouseListener which detects when a user clicks on a student's circle, displaying additional details about the student.
     * 
     *  - ActionListeners ------------>  File -> Under_graduate_GUI -------> Line:137
     *  - KeyListener  --------------->  File -> Shortcuts-----------------> Line:19
     *  - MouseListener -------------->  File -> Under_graduate_GUI -------> Line:53
     */



     /*

    Description:
    * Universities struggle to efficiently manage student data, especially with duplicate names. Manual records are also error-prone and slow.
    * This system provides a digital solution to store, organize, and access student information through an interactive graphical interface.
    * The Student class contains overriden methods and basic methods for adding and removing courses alongside getters and setters.
    * The Undergraduate class contains more complex functions such as searching,removing and displaying details of undergraduate students.It inherits from student class
    * This project builds upon *Project 1*, which focused solely on data management without graphical components.
    * In this *Project 2* an Undergraduate_GUI class is added for better visualization and a Shortcuts class which inherits from it, is also added for easier accessibility
    * Three students has been added to the system by default.Alongside a course taken and the grade,this allows for better user experience! 
    
    Technical Overview:
    * 1. **Swing Components**: 
    *    - JFrame serves as the main application window.
    *    - JLabel is used for displaying text-based information.
    *    - JRadioButtons allow users to select options.
    *    - JButtons are used to submit choices or return back to Homepage.
    *    - JTextArea displays student names and emails.
    *    - JScrollPane makes the JTextArea scrollable for better accessibility.
    *    - JOptionPane is used for prompting user input and displaying messages.

    * 2. **Graphical Representation**: 
    *    - Students are visually represented as circles on a JPanel.
    *    - Colors indicate GPA levels:
    *      - **Black**: No courses taken.
    *      - **Red**: GPA ≤ 2.0.
    *      - **Yellow**: 2.0 < GPA ≤ 3.0.
    *      - **Green**: GPA > 3.0.
    *    - Each circle has a student ID label underneath for easy identification.

    * 3. **Event Handling**:
    *    - **ActionListener**: Handles button interactions for adding, removing, and managing students.
    *    - **KeyListener**: Enables keyboard shortcuts for quick actions.
    *    - **MouseListener**: Detects when a user clicks on a student's circle, displaying additional details about the student.

    * 4. **Keyboard Shortcuts (KeyListener)**:
    *    - **Ctrl + A** → Add a new student.
    *    - **Ctrl + D** → Delete a student.
    *    - **Ctrl + F** → Search for a student.
    *    - **Alt + A** → Add a course.
    *    - **Alt + D** → Delete a course.

    Instructions:
    * - If shortcut is not responsive, please click the refresh button at the top right to refresh,This may happen as the keylistener loses focus sometimes.
    * - Student names and emails are displayed in a scrollable text area, while their graphical representation appears as colored circles.
    * - Circle colors indicate GPA (Black: no courses taken, Red: ≤2.0, Yellow: 2.0–3.0, Green: >3.0); clicking a circle shows students full details.
    * - The interface automatically updates the graphics as changes are made.
 
*/
    public static void main(String[] args) {
        Shortcuts s = new Shortcuts();
        s.showHomepage();
    }
}
