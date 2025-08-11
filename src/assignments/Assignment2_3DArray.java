package assignments;

public class Assignment2_3DArray {

	public static void main(String[] args) {
		
        String[][][] semesters = {
            // Semester 1 (Index 0)
            {
                // Subjects (Index 0)
                {"Mathematics I", "Physics", "Chemistry", "Computer Programming", "Engineering Drawing", "Basic Electrical Eng."},
  //for each subject index = 0  ,    1     ,     2      ,        3              ,           4          ,         5
                
                // Status/Marks (Index 1)
                {"Pass(78)", "Pass(85)", "Fall(21)", "Pass(74)", "Pass(88)", "Pass(79)"}
  //for each Sts Idx = 0   ,   1       ,     2     ,     3     ,     4     ,     5               
            },
            
            // Semester 2 (Index 1)
            {
                {"Mathematics II", "Mechanics", "Environmental Sci.", "Basic Electronics", "Engineering Physics", "Engineering Graphics"},
                {"Pass(82)", "Pass(77)", "Pass(93)", "Fall(19)", "Fall(24)", "Pass(90)"}
            },
            
            // Semester 3 (Index 2)
            {
                {"Data Structures", "Discrete Mathematics", "Digital Electronics", "Operating Systems", "Signals and Systems", "Object-Oriented Prog."},
                {"Pass(88)", "Pass(81)", "Pass(76)", "Fall(32)", "Pass(85)", "Pass(78)"}
            },
            
            // Semester 4 (Index 3)
            {
                {"Algorithms", "Computer Networks", "Database Systems", "Microprocessors", "Communication Eng.", "Software Engineering"},
                {"Pass(91)", "Pass(73)", "Fall(19)", "Pass(80)", "Pass(76)", "Pass(87)"}
            },
            
            // Semester 5 (Index 4)
            {
                {"Probability & Stats", "Machine Learning", "Compiler Design", "Theory of Computation", "Embedded Systems", "Computer Graphics"},
                {"Pass(86)", "Pass(88)", "Pass(84)", "Pass(95)", "Pass(73)", "Pass(90)"}
            }
        };
        
        // Print Semester 2 Subject 4 and Subject 5 names
        System.out.println("Semester 2 Subject 4: " + semesters[1][0][3]); // Basic Electronics
        System.out.println("Semester 2 Subject 5: " + semesters[1][0][4]); // Engineering Physics

        // Print the Status/Marks of Semester 4 Subject 3 and Subject 6
        System.out.println("Semester 4 Subject 3 Status: " + semesters[3][1][2]); // Fall(19)
        System.out.println("Semester 4 Subject 6 Status: " + semesters[3][1][5]); // Pass(87)
	}

}
