package net.badlion.a;
import mc.*;


import java.io.InputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class Ug extends Uh {
   public static final Uh aKM = new Ug(Collections.singletonList("optifine/lang/"));

   public Ug(List<String> var1) {
      super(var1);
   }

   @Nullable
   @Override
   protected InputStream j(String var1, String var2) throws IOException {
      WJ var3 = db.jd.dY(var1 + (var1.charAt(var1.length() - 1) == '/' ? "" : "/") + var2);
      WI var4 = db.minecraft.UN().o(var3);
      return var4 != null ? var4.getInputStream() : null;
   }
}
