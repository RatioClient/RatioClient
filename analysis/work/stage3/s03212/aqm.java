package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aqm extends aqh {
   private Map<String, List<aql>> bOj = new HashMap<>();
   private Map<String, List<aql>> bOk = new HashMap<>();

   public aqm(aqg var1) {
      super(var1);
   }

   @Override
   public void start() {
      this.bOj = this.bOk;
      this.bOk = new HashMap<>();
   }

   public boolean isShiftDown() {
      return db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT);
   }

   public boolean a(String var1, int var2, char var3, boolean var4) {
      if (!this.bOk.containsKey(var1)) {
         this.bOk.put(var1, new ArrayList<>());
      }

      this.bOk.get(var1).add(new aql(var2, var3, var4));
      return this.aWm().jo(var1);
   }

   public List<aql> aWw() {
      return (List<aql>)(!this.bOj.containsKey(this.aWh()) ? new ArrayList<>() : this.bOj.get(this.aWh()));
   }
}
