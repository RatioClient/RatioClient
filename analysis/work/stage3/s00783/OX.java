package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class OX extends OR {
   protected static List<OX> aEI = new ArrayList<>();
   protected static final FloatBuffer aEJ = BufferUtils.createFloatBuffer(264);
   protected static final FloatBuffer aEK = BufferUtils.createFloatBuffer(8);
   protected static boolean initialized = false;
   protected boolean aql = false;
   protected final FloatBuffer aEL = BufferUtils.createFloatBuffer(16);
   protected final FloatBuffer aEM = BufferUtils.createFloatBuffer(16);

   public OX() {
      this("blc/shaders/shaders/terrainv.glsl", "blc/shaders/shaders/terrainf.glsl");
   }

   public OX(String var1, String var2) {
      super(var1, var2);
      aEI.add(this);
   }

   public static void RW() {
      initialized = false;
   }

   @Override
   protected void b(String var1, String var2, boolean var3) {
      super.b(var1, var2, var3);
      int var4 = db.getInstance().ft() ? 1 : 0;
      this.e(0, "position");
      this.e(1, "color");
      this.e(2, "tex0");
      this.e(3 + var4, "tex1");
      this.e(4 + var4, "normals");
      this.RE();
      this.RX();
      this.validate();
   }

   protected void RX() {
      this.a(new Po("defaultSampler"));
      this.a(new Po("lightMapSampler"));
      this.a(new Po("shadowTextures"));
      this.a(new Po("chunkColor"));
      this.a(new Po("chunkDepth"));
      this.a(new Px("blocks"));
      this.a(new Px("water"));
      this.a(new Pr("modelViewMatrix"));
      this.a(new Pr("projectionMatrix"));
      this.a(new Pr("inverseProjectionMatrix"));
      this.a(new Pu("chunkOffset"));
      this.a(new Pm("time"));
      this.a(new Pl("waving"));
      this.a(new Pm("plantSpeed"));
      this.a(new Pu("cameraPosition"));
      this.a(new Pu("lightDirection"));
      this.a(new Pv("lightColor"));
      this.a(new Pl("shadowMapping"));
      this.a(new Ps("shadowSpaces"));
      this.a(new Po("pass"));
      this.a(new Pv("color0"));
      this.a(new Pv("FogColor"));
      this.a(new Pm("FogStart"));
      this.a(new Pm("FogEnd"));
      this.a(new Pl("of"));
      this.a(new Pl("reflection"));
      this.a(new Pm("shaderTime"));
      this.a(new Pl("customSky"));
      this.a(new Po("skyBox"));
      this.enable();
      int var1 = db.getInstance().ft() ? 1 : 0;
      this.<Boolean>dr("of").r(db.getInstance().ft());
      this.<Integer>dr("defaultSampler").r(0);
      this.<Integer>dr("lightMapSampler").r(1 + var1);
      this.<Integer>dr("shadowTextures").r(2 + var1);
      this.<Integer>dr("chunkColor").r(3 + var1);
      this.<Integer>dr("chunkDepth").r(4 + var1);
      this.<Integer>dr("skyBox").r(5 + var1);
      this.disable();
   }

   public void a(OW var1, Vector3f var2) {
      if (!initialized) {
         RY();
         initialized = true;
      }

      axb var3 = db.getInstance().getWrapper().getActiveModProfile().getShaders();
      int var4 = db.getInstance().ft() ? 1 : 0;
      this.enable();
      ((Buffer)this.aEM).rewind();
      ((Buffer)this.aEL).rewind();
      this.<Matrix4f>dr("modelViewMatrix").r(new Matrix4f(this.aEM));
      this.<Matrix4f>dr("projectionMatrix").r(new Matrix4f(this.aEL));
      ((Buffer)this.aEL).rewind();
      this.<Matrix4f>dr("inverseProjectionMatrix").r(new Matrix4f(this.aEL).invert());
      this.<Vector4f>dr("color0").r(db.jx.RR());
      this.<Vector4f>dr("FogColor").r(db.jx.RS());
      this.<Float>dr("FogStart").r(db.jx.RT());
      this.<Float>dr("FogEnd").r(db.jx.RU());
      this.<Float>dr("time").r(db.jx.RV());
      this.<Boolean>dr("waving").r(var3.bkS() && (var1 == OW.CUTOUT || var1 == OW.CUTOUT_MIPPED));
      this.<Float>dr("plantSpeed").r(XG.e((var3.bkU() - 1.0F) / 10.0F, 1.0F, 1.5F));
      this.<Integer>dr("pass").r(var1 == OW.CUTOUT ? 1 : (var1 == OW.CUTOUT_MIPPED ? 2 : 0));
      this.<Vector3f>dr("cameraPosition").r(var2);
      Vector3f var5 = db.jx.RQ().negate().normalize();
      Vector4f var6 = db.jx.RP();
      this.<Vector3f>dr("lightDirection").r(var5);
      this.<Vector4f>dr("lightColor").r(var6);
      if (this.aql) {
         OY.RY();
         this.<Boolean>dr("of").r(db.getInstance().ft());
         this.<Integer>dr("defaultSampler").r(0);
         this.<Integer>dr("lightMapSampler").r(1 + var4);
         this.<Integer>dr("shadowTextures").r(2 + var4);
         this.<Integer>dr("chunkColor").r(3 + var4);
         this.<Integer>dr("chunkDepth").r(4 + var4);
         this.<Integer>dr("skyBox").r(5 + var4);
         this.<FloatBuffer>dr("blocks").r(aEJ);
         this.<FloatBuffer>dr("water").r(aEK);
         this.aql = false;
      }

      boolean var7 = var3.bkQ() && !db.jA.ei();
      this.<Boolean>dr("shadowMapping").r(var7);
      this.<Boolean>dr("reflection").r(var1 == OW.TRANSLUCENT && var3.bkT());
      this.<Float>dr("shaderTime").r(OS.aED);
      if (var7) {
         GL13.glActiveTexture(33986 + var4);
         GL11.glBindTexture(35866, db.jA.Sl());
         this.<FloatBuffer>dr("shadowSpaces").r(db.jA.Sf());
      }

      GL13.glActiveTexture(33987 + var4);
      GL11.glBindTexture(3553, OS.aEB.cd(0).getId());
      GL13.glActiveTexture(33988 + var4);
      GL11.glBindTexture(3553, OS.aEB.cd(1).getId());
      GL13.glActiveTexture(33984);
   }

   public void s(double var1, double var3, double var5) {
      this.d(net.badlion.clientcommon.util.bi.N((float)var1, (float)var3, (float)var5));
   }

   public void d(Vector3f var1) {
      this.<Vector3f>dr("chunkOffset").r(var1);
   }

   public void b(Matrix4f var1) {
      ((Buffer)this.aEM).rewind();
      var1.get(this.aEM);
      ((Buffer)this.aEM).rewind();
      this.<Matrix4f>dr("modelViewMatrix").r(new Matrix4f(this.aEM));
   }

   public static void RY() {
      for (OX var1 : aEI) {
         var1.aql = true;
      }

      ((Buffer)aEJ).clear();
      ((Buffer)aEK).clear();
      String[] var6 = new String[]{
         "minecraft:block/oak_leaves",
         "minecraft:block/spruce_leaves",
         "minecraft:block/jungle_leaves",
         "minecraft:block/dark_oak_leaves",
         "minecraft:block/birch_leaves",
         "minecraft:block/acacia_leaves",
         "minecraft:block/azalea_leaves",
         "minecraft:block/flowering_azalea_leaves",
         "minecraft:block/bamboo_large_leaves",
         "minecraft:block/bamboo_small_leaves",
         "minecraft:block/vine",
         "minecraft:block/cave_vines",
         "minecraft:block/cave_vines_lit",
         "minecraft:block/cave_vines_plant",
         "minecraft:block/cave_vines_plant_lit",
         "minecraft:block/spore_blossom",
         "minecraft:block/grass",
         "minecraft:block/fern",
         "minecraft:block/seagrass",
         "minecraft:block/sweet_berry_bush",
         "minecraft:block/lily_of_the_valley",
         "minecraft:block/wither_rose",
         "minecraft:block/dead_bush",
         "minecraft:block/poppy",
         "minecraft:block/dandelion",
         "minecraft:block/blue_orchid",
         "minecraft:block/allium",
         "minecraft:block/azure_bluet",
         "minecraft:block/red_tulip",
         "minecraft:block/orange_tulip",
         "minecraft:block/white_tulip",
         "minecraft:block/pink_tulip",
         "minecraft:block/oxeye_daisy",
         "minecraft:block/cornflower",
         "minecraft:block/tube_coral",
         "minecraft:block/brain_coral",
         "minecraft:block/bubble_coral",
         "minecraft:block/fire_coral",
         "minecraft:block/horn_coral",
         "minecraft:block/dead_tube_coral",
         "minecraft:block/dead_brain_coral",
         "minecraft:block/dead_bubble_coral",
         "minecraft:block/dead_fire_coral",
         "minecraft:block/dead_horn_coral",
         "minecraft:block/tube_coral_fan",
         "minecraft:block/brain_coral_fan",
         "minecraft:block/bubble_coral_fan",
         "minecraft:block/fire_coral_fan",
         "minecraft:block/horn_coral_fan",
         "minecraft:block/dead_tube_coral_fan",
         "minecraft:block/dead_brain_coral_fan",
         "minecraft:block/dead_bubble_coral_fan",
         "minecraft:block/dead_fire_coral_fan",
         "minecraft:block/dead_horn_coral_fan",
         "minecraft:block/tall_grass_bottom",
         "minecraft:block/sunflower_bottom",
         "minecraft:block/lilac_bottom",
         "minecraft:block/large_fern_bottom",
         "minecraft:block/rose_bush_bottom",
         "minecraft:block/peony_bottom",
         "minecraft:block/tall_grass_top",
         "minecraft:block/sunflower_top",
         "minecraft:block/peony_top",
         "minecraft:block/rose_bush_top",
         "minecraft:block/large_fern_top",
         "minecraft:block/lilac_top"
      };

      for (String var4 : var6) {
         WM var5 = db.minecraft.dG(var4);
         aEJ.put(var5.aiC());
         aEJ.put(var5.aiD());
         aEJ.put(var5.aiE());
         aEJ.put(var5.aiF());
      }

      var6 = new String[]{"minecraft:block/water_flow", "minecraft:block/water_still"};

      for (String var12 : var6) {
         WM var13 = db.minecraft.dG(var12);
         aEK.put(var13.aiC());
         aEK.put(var13.aiD());
         aEK.put(var13.aiE());
         aEK.put(var13.aiF());
      }

      ((Buffer)aEJ).rewind();
      ((Buffer)aEK).rewind();
   }

   public FloatBuffer RZ() {
      ((Buffer)this.aEL).rewind();
      return this.aEL;
   }

   public FloatBuffer Sa() {
      ((Buffer)this.aEM).rewind();
      return this.aEM;
   }
}
