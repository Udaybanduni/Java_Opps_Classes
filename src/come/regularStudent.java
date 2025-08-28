package come;

    public class regularStudent extends Student {
        int attendance_per;
        String class_room;
        public regularStudent(String Name, String D, int Roll_No, int Age, int attendance_per, String class_room) {
            super(Name, D, Roll_No, Age); //calls student class connstructor
            this.attendance_per = attendance_per;
            this.class_room = class_room;
        }
public regularStudent(){

}
        public void payfee() {
            System.out.println("The student " + Name + " paid the tution fee + Library fee + Lab fee");
        }
    }

