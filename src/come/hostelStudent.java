package come;

public class hostelStudent extends regularStudent {
    String hostel_name;
    int roomNo;
   public hostelStudent(String Name,String department,int Roll_no,int Age,int attendance_per,String class_room,String hostel_name,int roomNo){
       super(Name,department,Roll_no,Age,attendance_per,class_room);
       this.hostel_name="Aryabhat";
       this.roomNo=403;

   }

    @Override
    public void payfee() {
        System.out.println("The student "+Name+" paid the tution fee + Library fee + Lab fee");
    }
}
