package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class PI {
   public final int channelId;
   public final List<PI> aGl;
   public final List<PJ> aGm;
   public final Object aGn = new Object();
   public int channelOrder;
   public boolean aGo;
   public String name;
   public boolean visible;
   public int aGp;
   public boolean aGq;
   public int aGr;
   public int y;
   public boolean toggled = false;

   public PI(int var1, int var2, String var3, boolean var4, int var5, boolean var6, int var7) {
      this.channelId = var1;
      this.channelOrder = var2;
      this.aGl = new ArrayList<>();
      this.aGm = new ArrayList<>();
      this.aGo = var3.matches("\\[.*spacer.*\\].*");
      this.name = var3;
      this.visible = var4;
      this.aGp = var5;
      this.aGq = var6;
      this.aGr = var7;
      this.y = -1;
   }
}
