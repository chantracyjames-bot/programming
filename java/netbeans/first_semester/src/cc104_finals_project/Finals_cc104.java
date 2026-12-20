/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cc104_finals_project;
import java.util.ArrayList;
/**
 *
 * @author tracy
 */
public class Finals_cc104 {
    private static ArrayList<Integer> nums;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        nums = new ArrayList<>();
        
        // TODO code application logic here
    }
   
    public static void addNum(int num) {
        nums.add(num);
    }
    
    public static String getNumsString() {
        return nums.toString();
    }
}
