import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class TryTryAgain {
    public static void main(String[] args) {
        // findFileWithSpecificEx("C:\\Users\\mades\\OneDrive\\Pictures\\practice","exe");
        //appendContentLineByLine("C:\\Users\\mades\\OneDrive\\Pictures\\practice\\example.txt");
        copyFileWithProgress("C:\\Users\\mades\\OneDrive\\Pictures\\practice\\example.txt", "C:\\Users\\mades\\OneDrive\\Pictures\\practice\\hello.txt");
    }
    // find files with specific extension
    private static void findFileWithSpecificEx(String path, String exe){
        File directory = new File(path);
        if(!directory.exists()||!directory.isDirectory()){
            System.out.println("enter the proper directory name");
        }
        File[] files = directory.listFiles();
        Arrays.stream(files).filter(f -> f.getName().endsWith(exe)).forEach(l -> System.out.println(l.getName()));;
        File[] files2= directory.listFiles((dir, name) -> name.toLowerCase().endsWith("."+exe));
        for (File file : files2) {
            System.out.println(file.getName());
        }
    }

    private static void appendContentLineByLine(String filePath){
        try {
            // new File(filePath).delete();
            FileWriter writer = new FileWriter(filePath,true);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.newLine();
            bufferedWriter.write("king");
            bufferedWriter.newLine();
            bufferedWriter.write("is");
            bufferedWriter.newLine();
            bufferedWriter.write("back!");
            bufferedWriter.close();
            writer.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public static void copyFileWithProgress(String sourcePath, String destinationPath){
        try {
            File source = new File(sourcePath);
            File dest = new File(destinationPath);
            if(!source.exists()){
                System.out.println("Source file not exist");
                return;
            }
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(dest);

            byte[] buffer = new byte[1024];
            int bytesRead;
            long totalBytes = source.length();
            long bytesCopied = 0;

            System.out.println("--------Copying a file--------");
            while ((bytesRead=fis.read(buffer))!=-1) {
                fos.write(buffer,0,bytesRead);
                bytesCopied+=bytesRead;
                int progress = (int) ((bytesCopied*100)/totalBytes);
                System.out.println("progress: "+progress+" %.");
            }
            fis.close();
            fos.close();
            System.out.println("File copied successfully!");
        } catch (IOException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
