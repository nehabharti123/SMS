package Sms;

public class Student {

    private int id;
    private String name;
    private int grade;
    private int feespaid;
    private int feesTotal;


    public Student(int id,String name, int garde){

        this.feespaid =0;
        this.feesTotal = 30000;
        this.id = id;
        this.name = name;
        this.grade = grade;

    }

    public void setGrade(int grade){
        this.grade = grade;
    }
    public void updatefeesPaid(int fees){
        feespaid += fees;
    }

    public int getId(){
        return id;
    }

    public void payFees(int fees){
        feespaid += fees;
        School.updateTotalMoneyearned(feespaid);
    }
    public int getGrade(){
        return grade;
    }

    public int getFeespaid(){
        return feespaid;
    }
    public int getFeesTotal(){
        return feesTotal;
    }

    public int getremainigFees(){
        return feesTotal-feespaid;
    }

}
