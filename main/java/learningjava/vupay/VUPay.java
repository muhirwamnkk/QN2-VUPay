/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package learningjava.vupay;
import java.util.Scanner;
/**
 *
 * @author karabo
 */
public class VUPay {
    
    static class VUCourses{
     
        public String module;
        public String moduleCode;
        public int tuition ;
        
        public VUCourses(String module, String moduleCode,int tuition ){
        
            this.module = module;
            this.moduleCode= moduleCode;
            this.tuition= tuition;
            
        }
        
        void output(){
            
           System.out.println("----Course details-----");
           System.out.println("module; "+ module);
           System.out.println("moduleCode; "+ moduleCode);
           System.out.println("tuition; "+ tuition);
            
        }
        
    }

    public static void main(String[] args) {
        
        VUCourses BSF = new VUCourses("BSc. Software Engineering","BSF",900000);
        VUCourses BIT = new VUCourses("BSc. Information Technology","BIT",750000);
        VUCourses BCS = new VUCourses("BSc. Computer Science","BCS",800000);
        VUCourses BCE = new VUCourses("BSc. Computer Engineering","BCE",950000);
        
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the course code ; ");
        String enteredCode = input.next();
        
        if (enteredCode.equals("BSF")){
            BSF.output();  
        } else if (enteredCode.equals("BIT")){
            BIT.output();
        } else if (enteredCode.equals("BCS")){
            BCS.output();
        } else if (enteredCode.equals("BCE")){
            BCE.output();
        } else {
            System.out.println("Wrong Module Code detail !");
        }
    }
}
