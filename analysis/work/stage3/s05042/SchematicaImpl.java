package net.badlion.client.mods.render.schematica;
import mc.*;

import java.util.List;
import net.badlion.a.UP;
import net.badlion.a.Xe;
import net.badlion.a.Yc;
import net.badlion.a.aBP;
import net.badlion.a.aOu;
import net.badlion.a.aQG;
import net.badlion.a.aZ;
import net.badlion.a.awC;
import net.badlion.a.awD;
import net.badlion.a.awF;
import net.badlion.a.awI;
import net.badlion.a.awO;
import net.badlion.a.awP;
import net.badlion.a.bF;
import net.badlion.a.bX;
import net.badlion.a.ca;
import net.badlion.a.cc;
import net.badlion.a.ce;

@aBP
public class SchematicaImpl implements awD {
   private final bX blockList = new bX();

   @Override
   public awP createWorld(awF var1) {
      return new ce(var1);
   }

   @Override
   public awC getRenderSchematic() {
      return bF.INSTANCE;
   }

   @Override
   public awI getPrinter() {
      return aZ.fq;
   }

   @Override
   public boolean flip(awP var1, Xe var2, boolean var3) {
      return ca.gH.a(var1, cq.n[var2.ordinal()], var3);
   }

   @Override
   public boolean rotate(awP var1, Xe var2, boolean var3) {
      return cc.gI.b(var1, cq.n[var2.ordinal()], var3);
   }

   @Override
   public List<awO> getMaterials(UP var1, awP var2, Yc var3) {
      return this.blockList.a(((aOu)var1).bJf(), (ce)var2, ((aQG)var3).bJN());
   }
}
