package FileHandling;

import java.io.File;
import java.io.IOException;

public class FileProgram7 {
	public static void main(String[] args) throws IOException {
		String p1="C:\\Advance Java\\File Handling\\IOprgms\\IOprogs\\File1.txt";
		File f1=new File(p1);
		f1.createNewFile();//create the file specified in the path 
		System.out.println(f1.exists());//checks if the file in the path is present
		System.out.println(f1.canExecute());//checks if the file have execute rights
		System.out.println(f1.canWrite());//checks if the file have write access
		System.out.println(f1.canRead());//checks if the file have read rights or not
		System.out.println(f1.getAbsolutePath());//display the file path
		System.out.println(f1.getCanonicalPath());//display the file path
		System.out.println(f1.getFreeSpace());//display the unallocated space
		System.out.println(f1.getName());
		System.out.println(f1.getParent());
		System.out.println(f1.getPath());
		System.out.println(f1.getTotalSpace());
		System.out.println(f1.getUsableSpace());
		System.out.println(f1.hashCode());
		System.out.println(f1.isAbsolute());
		System.out.println(f1.isDirectory());
		System.out.println(f1.isFile());
		System.out.println(f1.isHidden());
		File f2= new File("F:\\IOPrgs\\hidden.txt");
		System.out.println(f2.isHidden());
		System.out.println(f1.lastModified());
		System.out.println(f1.length());
		
		
	}

}
