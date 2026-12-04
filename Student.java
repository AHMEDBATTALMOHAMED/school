/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package school_1;

/**
 *
 * @author Ms
 */
public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade; 
    public Student(int id ,String name ,double mathGrade,double scienceGrade){
      this.id=id;
      this.name=name;
      setMathGrade(mathGrade);
      setScienceGrade(scienceGrade);
    }
    public Student(){
    this.id=0;
    this.name="";
    this.mathGrade=0.0;
    this.scienceGrade=0.0;
    }
    public int getId() {
    return id;
    }
    public String getName() {
    return name;
    }
    public double getMathGrade(){
    return mathGrade;
    }
    public double getScienceGrade(){
    return scienceGrade;
    }
    public void setName(String name) {
    this.name=name;
    }
     public void setMathGrade(double mathGrade ){
         if(mathGrade>=0&&mathGrade<=100){
          this.mathGrade=mathGrade;
         }else {System.out.println("Invalid grade.");}
    
    }
     public void setScienceGrade(double scienceGrade){
         if(scienceGrade>=0&&scienceGrade<=100){
         this.scienceGrade=scienceGrade;
         }else{System.out.println("Invalid grade.");}
    
    }
    public double getAverage(){
      return  (mathGrade + scienceGrade) / 2;
    } 
    public String getStatus(){
        if(getAverage() >=60){
           return "Pass";
        }else{return"Fail";}
    }public void displayInfo() {
    System.out.println("ID: " + id);
    System.out.println("Name: " + name);
    System.out.println("Math: " + mathGrade);
    System.out.println("Science: " + scienceGrade);
    System.out.println("Average: " + getAverage());
    System.out.println("Status: " + getStatus());
    }
}
