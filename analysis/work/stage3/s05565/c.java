package net.badlion.clientcommon.type.cosmetics.load;
import mc.*;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.aCW;
import net.badlion.a.aNM;
import net.badlion.a.db;

public abstract class c implements d {
   protected final Set<aCW> cuT = new HashSet<>();
   protected final Set<String> cuU = new HashSet<>();

   @Override
   public void d(aCW var1) {
      this.cuT.remove(var1);
   }

   @Override
   public boolean a(e var1) {
      return db.jl.md(var1.getAsString());
   }

   @Override
   public e b(aNM var1) {
      return new e(var1.buI(), var1.bru(), var1.bHI());
   }

   @Override
   public e b(aNM var1, int var2) {
      return new e(var1.buI(), var1.bru(), var1.bHI(), var2);
   }

   @Override
   public e b(aNM var1, String var2) {
      return new e(var1.buI(), var1.bru(), var1.bHI(), var2);
   }

   @Override
   public e a(aNM var1, int var2, String var3) {
      return new e(var1.buI(), var1.bru(), var1.bHI(), var2, var3);
   }
}
