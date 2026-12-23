package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class cz {
   public final ExecutorService hV = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("BLC-Lighting-Thread-%d").build());

   public boolean a(ads var1, cj var2, adm var3) {
      cj var4 = cX.J(var2);
      this.hV.submit(new cA(this, var3, var1, var4));
      return var3.a(var2, 17, false);
   }

   public void a(boolean var1, amy var2) {
      this.hV.submit(new cB(this, var2, var1));
   }
}
