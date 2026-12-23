import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.io.IOException;

public class InspectArchive {
    public static void main(String[] args) throws IOException {
        String zipPath = args[0];
        String search = args.length > 1 ? args[1] : "Launch";
        
        ZipFile zf = new ZipFile(zipPath);
        System.out.println("Entries matching '" + search + "':");
        Enumeration entries = zf.entries();
        while (entries.hasMoreElements()) {
            ZipEntry entry = (ZipEntry) entries.nextElement();
            if (entry.getName().contains(search)) {
                System.out.println("  " + entry.getName() + " (" + entry.getSize() + " bytes)");
            }
        }
        zf.close();
    }
}