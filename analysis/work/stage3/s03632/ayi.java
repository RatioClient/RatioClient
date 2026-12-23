package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.List;

public class ayi extends net.badlion.a.ayl {
   public ayi(String var1) {
      super(var1);
   }

   @Override
   protected Collection<net.badlion.a.ayl.a> bmK() {
      return (List)db.iR.fromJson(this.data, new net.badlion.a.ayj(this).getType());
   }
}
