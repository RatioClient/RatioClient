package mc;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Set;
import net.badlion.clientcommon.util.aT;

public interface bnk {
   InputStream a(jy var1) throws FileNotFoundException;

   boolean b(jy var1);

   Set<String> c();

   <T extends bnw> T a(bny var1, String var2) throws IOException;

   BufferedImage a() throws IOException;

   String b();

   InputStream getInputStreamIfExists(jy var1) throws FileNotFoundException;

   bgm getBlockDefinitionIfExists(jy var1) throws IOException;

   bgl getModelBlockIfExists(jy var1) throws IOException;

   aT getImageDataIfExists(jy var1) throws FileNotFoundException;
}
