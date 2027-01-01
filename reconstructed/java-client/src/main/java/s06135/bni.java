package mc;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Set;

public interface bni {
   Set<String> a();

   bnh a(jy var1) throws FileNotFoundException, IOException;

   List<bnh> b(jy var1) throws IOException;

   bnh getResourceImage(jy var1) throws IOException;

   bnh getResourceIfExists(jy var1) throws IOException;

   InputStream openStreamIfExists(jy var1) throws IOException;

   List<InputStream> getAllStreams(jy var1) throws IOException;

   List<bgm> getAllBlockDefinitions(jy var1) throws IOException;

   bgl getModelBlock(jy var1) throws IOException;
}
