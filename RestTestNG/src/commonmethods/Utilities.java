package commonmethods;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Utilities {
	
	public static File CreateFolder(String foldername) {
		//fetch the current java project path(means where java project exists in your system)
		String ProjectDir =System.getProperty("user.dir");
		System.out.println(ProjectDir);
		

		// Step 2 : Check if foldername coming in variable foldername already exists in
		// projectFolder and create foldername accordingly
		
		File folder = new File(ProjectDir + "\\APILogs\\" + foldername);
		if(folder.exists()) {
			System.out.println(folder + "already exists in current project" +ProjectDir);
		}else {
			System.out.println(folder + "does not exists in current project" +ProjectDir);
			folder.mkdir();
			System.out.println(folder + "created in current project" +ProjectDir);
		}
		return folder;	
	}
	
	public static void createLogFile(String Filename,File FileLocation,int statuscode,
			String endpoint,String requestBody,String responseHeader,String responsebody) throws IOException {
		
		// Step 1 : Create and open a text file using File Class
		File newTextFile = new File(FileLocation + "\\" + Filename + ".txt");
		System.out.println("File created with name : "+newTextFile.getName());
		
		 //Step 2 : Create the object of FileWriter to write the data in text file
		FileWriter WriteData = new FileWriter(newTextFile);
		
		// Step 3 : Write data into the file
		WriteData.write("statuscode is :\n" + statuscode + "\n\n" );
		WriteData.write("endpoint is : \n" + endpoint + "\n\n" );
		WriteData.write("requesBtody is : \n" + requestBody + "\n\n" );
		WriteData.write("responseHeader is : \n" + responseHeader + "\n\n" );
		WriteData.write("responsebody is : \n" + responsebody + "\n\n" );
		
		// Step 4 : Save and close the file
				WriteData.close();

		
		
		
		
	}

}
