package net.badlion.clientcommon.util;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.Map;
import net.badlion.a.db;

final class B implements cx<t.a> {
   public void a(t.a var1) {
      String var2 = var1.getContent();
      if (var1.isSuccess() && !var2.isEmpty() && !var2.startsWith("<?xml")) {
         A.B((Map)db.iR.fromJson(var2, new C(this).getType()));
      } else {
         A.eR().error("An error occurred while trying to load the remote biome colors file! Falling back on local data.");
         InputStream var3 = x.getResourceAsStream("blc/biomecolors.json");
         BufferedReader var4 = x.j(var3);

         try {
            A.B((Map)db.iR.fromJson(var4, new D(this).getType()));
         } catch (Exception var6) {
            A.eR().error("An error occurred while trying to fall back on the local biome colors file!", var6);
         }
      }
   }
}
