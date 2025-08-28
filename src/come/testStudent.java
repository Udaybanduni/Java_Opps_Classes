package come;

public class testStudent {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
//        Student S1 = new Student("Rohan", "CSEAI", 67, 20);
//        System.out.println("The namme of the student is " + S1.Name);
      regularStudent rs = new regularStudent("Riya", "AI", 90, 19, 90, "H703");
      hostelStudent hs=new hostelStudent("riya","CSE",67,19,75,"h909","Aryabhat",403) ;
      rs.displayInfo();
      rs.payfee();
      hs.displayInfo();
      hs.payfee();
      hs.Search("Ram",267,"CSE");
    }

}
