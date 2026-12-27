package net.badlion.a;
import mc.*;


import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;

public class un extends uv<aib> {
   protected aib wP() {
      return this.wO();
   }


   static Hr a(un var0) {
      return var0.Pb;
   }

   static DateFormat b(un var0) {
      return var0.OZ;
   }

   private long currentTime;
   private long Oe;
   private DateFormat OZ = new SimpleDateFormat("mm:ss");
   private EI<?> Pa;
   private Hr Pb;
   private Hr Pc;
   private Hr Pd;
   private Hr Pe;
   private EJ Pf;
   private EE<?> Pg;
   private EE<?> Ph;
   private EE<?> Pi;
   private EE<?> Pj;
   private final net.badlion.clientcommon.util.cx<String> Pk = new uo(this);

   public un(long var1, long var3) {
      super(LC.b("Create Circle Preset"));
      this.currentTime = var1;
      this.Oe = var3;
      this.setup();
   }

   @Override
   public Collection<zu<?>> wI() {
      agw var1 = this.wt();
      return Arrays.asList(
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Duration (seconds)")).bT("replay-edit-popup-entry-text"),
                  this.Pa = new EI<EI<EI<EI<?>>>>("", String.valueOf(5.0)).z(this.Pk).c(EP.aff).bT("replay-edit-popup-entry-partial")
               }
            ),
         this.Pb = new Hr(LC.b("Starting time"), null)
            .a(new uq(this))
            .bT("replay-edit-popup-entry")
            .aM(0.1F)
            .D(0.0F, (float)this.Oe / 1000.0F)
            .aN((float)this.currentTime / 1000.0F)
            .p(new up(this)),
         this.Pc = new Hr(LC.b("Radius"), null)
            .a(new net.badlion.a.ur(this))
            .bT("replay-edit-popup-entry")
            .aM(0.1F)
            .D(1.0F, 50.0F)
            .aN(5.0F)
            .a(new DecimalFormat("0.00")),
         this.Pd = new Hr(LC.b("Start rotation"), null)
            .a(new us(this))
            .bT("replay-edit-popup-entry")
            .aM(1.0F)
            .D(0.0F, 360.0F)
            .aN(0.0F)
            .a(new DecimalFormat("0.00")),
         this.Pe = new Hr(LC.b("Rotation amount"), null)
            .a(new ut(this))
            .bT("replay-edit-popup-entry")
            .aM(1.0F)
            .D(0.0F, 360.0F)
            .aN(360.0F)
            .a(new DecimalFormat("0.00")),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Frame count")).bT("replay-edit-popup-entry-text"),
                  this.Pf = new EJ(null, new uu(this)).cl(String.valueOf(10)).g(1).h(100).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("X Position")).bT("replay-edit-popup-entry-text"),
                  this.Pg = new EE<EE<?>>(var1.bdI.x, this.Pk).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Y Position")).bT("replay-edit-popup-entry-text"),
                  this.Ph = new EE<EE<?>>(var1.bdI.y, this.Pk).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Z Position")).bT("replay-edit-popup-entry-text"),
                  this.Pi = new EE<EE<?>>(var1.bdI.z, this.Pk).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(new zu[]{new Ah(LC.b("Pitch")).bT("replay-edit-popup-entry-text"), this.Pj = new EE<EE<?>>(0.0, this.Pk).bT("replay-edit-popup-entry-partial")})
      );
   }

   protected aib wO() {
      try {
         long var1 = (long)(Double.parseDouble(this.Pa.Eg().DU()) * 1000.0);
         long var3 = this.Pb.getLongValue();
         double var5 = this.Pc.getValue();
         float var7 = this.Pd.getValue();
         float var8 = this.Pe.getValue();
         int var9 = this.Pf.getValue();
         double var10 = Double.parseDouble(this.Pg.Eg().DU());
         double var12 = Double.parseDouble(this.Ph.Eg().DU());
         double var14 = Double.parseDouble(this.Pi.Eg().DU());
         float var16 = Float.parseFloat(this.Pj.Eg().DU());
         agw var17 = new agw(var10, var12, var14, 0.0F, var16, ahU.aBC());
         return new aib(var3, var3 + var1, var17, var5, var7, var8, var9);
      } catch (Exception var18) {
         return null;
      }
   }
}
