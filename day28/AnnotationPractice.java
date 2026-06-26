package day28;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@interface Author {
    String name();
}
@Author(name="prashanth")
class Student {
	
}

public class AnnotationPractice {
	public static void main(String[] args) {
		Author author=Student.class.getAnnotation(Author.class);
		System.out.println(author.name());
	}

}
