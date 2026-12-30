package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		
		try {
		
			Student student = new Student("Id","김민수","컴퓨터공학",3);
			
			System.out.println(student);
			
			//학년 변경
			System.out.println("5학년으로 변경");
			student.setGrade(5);
			System.out.println(student);
		} catch (InvalidGradeException e) {
			System.err.println("Error 메세지"+" " +e.getMessage());
		
		}
	}
}
