package myFamily5;
import java.util.ArrayList;
public class QSPIDERS {

	public static void main(String[] args) {
		ArrayList javaStudents=new ArrayList();
		javaStudents.add("Raju");
		javaStudents.add("Ram");
		javaStudents.add("Hemanth");
		javaStudents.add("Vadiraj"); 
		javaStudents.add("Maharani");
		javaStudents.add("Sanjay");
		javaStudents.add("Droupadi");
		javaStudents.add("Krishna");
		ArrayList pythonStudents=new ArrayList();
		pythonStudents.add("Ravi");
		pythonStudents.add("Santhosh");
		pythonStudents.add("Tejas");
		pythonStudents.add("Jonsnow");
		pythonStudents.add("Selva");
		pythonStudents.add("Sanjay");
		ArrayList proStudents=new ArrayList();
		proStudents.add("Vishal");
		proStudents.add("Pradeep");
		proStudents.add("Gowtham");
		proStudents.add("Yashas");
		proStudents.add("Avinash");
		proStudents.add("Shreya");
		proStudents.add("Droupadi");
		proStudents.add("Krishna");
		System.out.println("JAVA STUDENTS : "+javaStudents);
		System.out.println("PYTHON STUDENTS : "+pythonStudents);
		System.out.println("PROSTUDENTS : "+proStudents);
		ArrayList allStudents=new ArrayList();
		allStudents.addAll(javaStudents);
		allStudents.addAll(pythonStudents);
		allStudents.addAll(proStudents);
		System.out.println("ALL STUDENTS : "+allStudents);
		allStudents.remove("Shreya");
		System.out.println("ALL STUDENTS AFTER REMOVING SHREYA: "+allStudents);
		ArrayList common =new ArrayList(javaStudents);
		System.out.println(common);
		common.retainAll(pythonStudents);
		System.out.println("Common Student"+common);
		common.clear();
		System.out.println(common);
		common.addAll(javaStudents);
		common.retainAll(proStudents);
		System.out.println("Common Student"+common);
		allStudents.removeAll(proStudents);
		System.out.println("ALL STUDENTS AFTER REMOVING PROSTUDENTS"+allStudents);
		System.out.println("STUDENT AT INDEX 3"+allStudents.get(3));
		System.out.println("IS VADIRAJ IS PRESENT"+allStudents.contains("Vadiraj"));
		System.out.println("ALL JAVA STUDENTS ARE PRESENT IN COMMON LIST "+allStudents.containsAll(javaStudents));
		System.out.println("ALL STUDENTS "+allStudents.size());
		System.out.println("JAVASTUDENTS "+javaStudents.size());
		System.out.println("PYTHON STUDENTS "+pythonStudents.size());
		System.out.println("PRO STUDENTS "+proStudents.size());
		
		
		
	}

}
