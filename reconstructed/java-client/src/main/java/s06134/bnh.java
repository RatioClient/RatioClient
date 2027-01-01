package mc;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import net.badlion.a.aBP;
import net.badlion.clientcommon.util.aT;

public interface bnh {
   jy a();

   InputStream b() throws IOException;

   boolean c();

   <T extends bnw> T a(String var1);

   String d();

   @aBP
   int getResourcePackPosition();

   bnk getResourcePack();

   aT readImageData() throws FileNotFoundException, IOException;
}
