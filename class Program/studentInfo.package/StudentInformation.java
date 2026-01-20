//program of importing package

package StudentInfo;
public class StudentInformation
{
    String name;
    int rollno;
    public StudentInformation (String name,int rollno)
    {
        this.name=name;
        this.rollno=rollno;
    }
    public void display()
    {
        System.out.println("Name of student"+ name);
        System.out.println("rollno of student"+ rollno);
    }
}