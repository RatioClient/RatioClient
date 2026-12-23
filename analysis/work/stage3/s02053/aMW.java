package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

public class aMW {
   public aMZ cRO;
   public final File cRP;
   public final aMM cRC;
   @Nullable
   public final azX cRQ;
   private final aMS cRR = new aMS();
   public boolean cRS = true;
   public boolean cRT = false;
   public String cQd;
   public aMV cRU;
   public String cRV;
   public String[] cRW;
   public boolean cRX = false;
   public int cRY = 0;
   public final Map<String, String> cRZ = new HashMap<>();

   public aMW(File var1, aMM var2, String var3, aMV var4, @Nullable azX var5) {
      this.cRP = var1;
      this.cRC = var2;
      this.cQd = var3;
      this.cRU = var4;
      this.cRQ = var5;
   }

   public void a(aMR var1) {
      this.cRR.a(var1);
   }

   public Set<aMR> bGT() {
      return this.cRR.getOptions();
   }
}
