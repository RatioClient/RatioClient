package mc;
import com.google.common.collect.Sets;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.filefilter.DirectoryFileFilter;

public class bnd extends bmx {
   public bnd(File var1) {
      super(var1);
   }

   @Override
   protected InputStream getInputStreamByNameIfExists(String var1) throws FileNotFoundException {
      File var2 = new File(this.a, var1);
      return var2.isFile() ? new BufferedInputStream(new FileInputStream(var2)) : null;
   }

   @Override
   protected InputStream a(String var1) throws FileNotFoundException {
      return new BufferedInputStream(new FileInputStream(new File(this.a, var1)));
   }

   @Override
   protected boolean b(String var1) {
      return new File(this.a, var1).isFile();
   }

   @Override
   public Set<String> c() {
      HashSet var1 = Sets.newHashSet();
      File var2 = new File(this.a, "assets/");
      if (var2.isDirectory()) {
         for (File var6 : var2.listFiles((java.io.FileFilter)DirectoryFileFilter.DIRECTORY)) {
            String var7 = a(var2, var6);
            if (!var7.equals(var7.toLowerCase())) {
               this.c(var7);
            } else {
               var1.add(var7.substring(0, var7.length() - 1));
            }
         }
      }

      return var1;
   }
}
