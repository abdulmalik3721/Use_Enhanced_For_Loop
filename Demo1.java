public class Demo1 {
    public static void main(String[] args) {


    Student s1=new Student();
    s1.rollNo=23;
    s1.name="Abdul Malik";
    s1.marks=21;

     Student s2=new Student();
    s2.rollNo=100;
    s2.name="Sheraf Jamal";
    s2.marks=99;

     Student s3=new Student();
    s3.rollNo=29;
    s3.name="Uruza babu";
    s3.marks=76;

    Student[] students = new Student[3];
    students[0]=s1;
    students[1]=s2;
    students[2]=s3;

    for(int i=0;i<students.length;i++){
        System.out.println("student " + i + "roll name" + students[i].rollNo + "," + " name" + students[i].name + ","+ " marks" + students[i].marks);
    }

    //use of Enhanced for each loop
    for(Student stud:students){
        System.out.println(stud.name+":"+stud.rollNo+":"+stud.marks);
    }

    }
   
    
}
