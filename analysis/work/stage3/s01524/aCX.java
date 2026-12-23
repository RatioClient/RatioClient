package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class aCX {
   private static final Logger LOGGER = LogManager.getLogger(aCX.class);
   public static final boolean csB = net.badlion.clientcommon.util.x.mk("assets/minecraft/blc/textures/cosmetics/wing/21/wing_21.avif");
   public static final WJ csC = db.jd.dY("blc/textures/cosmetics/wing/dragon.png");
   public static final aCU csD = new aCU(1, aNH.BLC_NAMETAG_ICON, new JsonObject());
   private final ExecutorService csE = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Cosmetic Thread %d").build());
   private final Cache<UUID, aDo> csF = Caffeine.newBuilder().expireAfterAccess(3L, TimeUnit.MINUTES).build();
   private final HashMap<UUID, aCU> csG = new HashMap<>();
   private boolean csH = false;
   private final Map<aCW, Set<String>> csI = new HashMap<>();
   private final Cache<UUID, JsonObject> csJ = Caffeine.newBuilder().expireAfterAccess(3L, TimeUnit.MINUTES).build();
   private int csK = 0;
   private int csL = 0;
   private int adj = 0;
   private long csM = -1L;
   private long csN = -1L;
   private net.badlion.clientcommon.type.cosmetics.response.a csO;
   private net.badlion.clientcommon.type.cosmetics.response.b csP;
   private boolean csQ = false;
   private final aEc csR;
   private final aEc csS;
   private final Map<UUID, aDY> csT = new HashMap<>();
   private boolean csU;
   private boolean csV;
   private final aFG csW;
   private final aDW csX;
   private final aFO csY;
   private final aFP csZ;
   private final aEv cta;
   private final aDB ctb;
   private final aEl ctc;
   private final aDU ctd;
   private final aDT cte;
   private final aFL ctf;
   private final aDS ctg;
   private final aEI cth;
   private final aEH cti;
   private final aDL ctj;
   private final aDK ctk;
   private final aEJ ctl;
   private final aFq ctm;
   private final aEo ctn;
   private final aDy cto;
   private final aFC ctp;
   private final Map<Integer, aFQ> ctq = new HashMap<>();
   private final aDu ctr;
   private final Map<aCW, aNM> registeredCosmetics = new HashMap<>();
   private final aDe cts = new aDe();
   private final Map<UUID, Set<aNH>> ctt = new ConcurrentHashMap<>();
   private final net.badlion.clientcommon.type.cosmetics.load.d ctu;
   private final Lk ctv = new Lk(2.0F);
   private int ctw = -1;
   private boolean ctx = false;

   public aCX() {
      this.csR = new aEc(1, 0.0F, 0.0F);
      this.csS = new aEc(6, 5.0F, 0.0F);
      this.ctl = new aEJ();
      this.ctm = new aFq();
      this.csX = new aDW();
      this.csY = new aFO();
      this.csZ = new aFP();
      this.cta = new aEv();
      this.ctb = new aDB();
      this.ctc = new aEl(this);
      this.ctd = new aDU(this);
      this.cte = new aDT(this);
      this.csW = new aFG(this);
      this.ctn = new aEo();
      this.cto = new aDy(this);
      this.ctp = new aFC();
      this.ctf = new aFL();
      this.ctr = new aDu();
      this.ctg = new aDS(this);
      this.cth = new aEI();
      this.cti = new aEH();
      this.ctj = new aDL();
      this.ctk = new aDK(this.ctj, this);
      this.ctu = (net.badlion.clientcommon.type.cosmetics.load.d)(csB
         ? new net.badlion.clientcommon.type.cosmetics.load.a(this)
         : new net.badlion.clientcommon.type.cosmetics.load.f(this));
   }

   public void load() {
      net.badlion.clientcommon.util.ag var1 = db.jp.a(this.cts::btQ, "cosmetic-load-models");
      net.badlion.clientcommon.util.ag var2 = db.jp.a(() -> {
         long var1x = System.currentTimeMillis();
         this.brU();
         aEq.a(this);
         this.ctf.a(this);
         LOGGER.debug("Loading cosmetics took {}ms", System.currentTimeMillis() - var1x);
      }, "cosmetic-load-generic");
      net.badlion.clientcommon.util.aC.a(var1, var2).U(() -> {
         Map var1x = this.cts.btT().get(aNH.WINGS);

         for (Entry var3 : this.registeredCosmetics.entrySet()) {
            aNM var4 = (aNM)var3.getValue();
            if (var4.buI() == aNH.WINGS && var4.bHI() != null) {
               this.ctq.put(var4.bru(), new aFQ(var4.bru(), (aDl)var1x.get(var4.bHI())));
            }
         }
      });
      this.csP = new net.badlion.clientcommon.type.cosmetics.response.b();
   }

   public void fw() {
      db.jp.cU("cosmetic-load-models");
      db.jp.cU("cosmetic-load-generic");
   }

   @Nullable
   public aNM a(aCW var1) {
      return this.registeredCosmetics.get(var1);
   }

   public aNM M(aCU var1) {
      return this.a(var1.bru(), var1.brv());
   }

   @Nullable
   public aNM a(int var1, aNH var2) {
      return this.registeredCosmetics.get(new aCW(var1, var2));
   }

   public void brU() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/cosmetics/cosmetics.json");

      try {
         if (var1 == null) {
            throw new FileNotFoundException();
         }

         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            Map var4 = ((aNQ)db.iR.fromJson(var2, aNQ.class)).bsD();

            for (Entry var6 : var4.entrySet()) {
               if (var6.getKey() == null) {
                  LOGGER.info("Cosmetic Key is null while loading!");
               } else {
                  for (aNM var8 : (List)var6.getValue()) {
                     var8.k((aNH)var6.getKey());
                     this.registeredCosmetics.put(new aCW(var8.bru(), var8.buI()), var8);
                  }
               }
            }
         }

         aEJ.a(this);
         LOGGER.info("Loaded Cosmetics JSON!");
      } catch (FileNotFoundException var20) {
         LOGGER.error("ERROR: Unable to load cosmetics json file: file not found");
      } catch (Exception var21) {
         LOGGER.error("ERROR: Unable to load cosmetics json file: {}", var21.getMessage(), var21);
      }
   }

   public void brV() {
      this.R(null);
   }

   public void R(@Nullable Runnable var1) {
      db.jp
         .a(
            () -> {
               Future var2 = this.csE
                  .submit(
                     () -> {
                        try {
                           LOGGER.debug("Loading users cloaks");
                           String var2x = db.getInstance().getWrapper().getAvailableCosmetics("{}");
                           LOGGER.debug("availableCapes response: '{}'", var2x);
                           if (var2x.contains("rate_limited")) {
                              Thread.sleep(5100L);
                              LOGGER.debug("Loading users cloaks 2nd try");
                              var2x = db.getInstance().getWrapper().getAvailableCosmetics("{}");
                              LOGGER.debug("availableCapes response: '{}'", var2x);
                           }

                           net.badlion.clientcommon.type.cosmetics.response.a var3 = (net.badlion.clientcommon.type.cosmetics.response.a)db.iR
                              .fromJson(var2x, net.badlion.clientcommon.type.cosmetics.response.a.class);
                           Iterator var4x = var3.buK().iterator();

                           while (var4x.hasNext()) {
                              aCU var5 = (aCU)var4x.next();
                              if (var5.brv() == null) {
                                 var4x.remove();
                              } else {
                                 db.getInstance().fH().LP().L(var5);
                                 switch (var5.brv()) {
                                    case INSIDER_NAMETAG_BORDER:
                                       if (var5.brw().has("borderStyle")) {
                                          var5.a((aCL)db.iR.fromJson(var5.brw().get("borderStyle").getAsString(), aCL.class));
                                       } else {
                                          var5.a(new aCL());
                                       }
                                       break;
                                    case INSIDER_NAMETAG_ICON:
                                    case INSIDER_NAMETAG_MESSAGE:
                                       db.getInstance().fe().b(aNy.INSIDER);
                                    case BLC_NAMETAG_ICON:
                                    case HD_SKIN:
                                    default:
                                       break;
                                    case SUPPORTER_PASS_ICON:
                                       var5.a((aDs)db.iR.fromJson(var5.brw(), aDs.class));
                                 }
                              }
                           }

                           aCU var17 = new aCU(1, aNH.BLC_NAMETAG_ICON, new JsonObject(), null);
                           var17.setActive(true);
                           var3.buK().add(var17);
                           this.a(var3);
                           LOGGER.debug("Loaded user cosmetics {}. Now Loading Store cosmetics.", this.bsc().buK().size());
                           var2x = db.getInstance().getWrapper().getStoreItems();
                           LOGGER.debug("Store response: '{}'", var2x);
                           net.badlion.clientcommon.type.cosmetics.response.b var6 = (net.badlion.clientcommon.type.cosmetics.response.b)db.iR
                              .fromJson(var2x, net.badlion.clientcommon.type.cosmetics.response.b.class);
                           this.a(var6);
                           this.c(var6);
                           this.b(var6);
                           LOGGER.debug("Loaded {} cosmetics from the store.", this.bsi().buK().size());
                           int[] var7 = db.getInstance().fu().gT();
                           if (var7 != null && var7.length > 0) {
                              for (aCU var9 : this.bsi().buK()) {
                                 boolean var10 = false;

                                 for (int var14 : var7) {
                                    if (var14 == var9.brA()) {
                                       var10 = true;
                                       break;
                                    }
                                 }

                                 if (!var10) {
                                    this.he(true);
                                    break;
                                 }
                              }
                           } else {
                              this.he(true);
                           }
                        } catch (Exception var15) {
                           LOGGER.info("Error Loading Users Cosmetics: {}", var15.getMessage());
                           LOGGER.catching(var15);
                        }

                        this.csM = System.currentTimeMillis();
                        if (var1 != null) {
                           var1.run();
                        }
                     }
                  );

               try {
                  var2.get();
               } catch (Exception var4) {
                  LOGGER.error("Error while executing tryLoadCosmetics", var4);
               }
            },
            "try-load-cosmetics"
         );
   }

   private void a(net.badlion.clientcommon.type.cosmetics.response.b var1) {
      if (var1.bwQ().isEmpty()) {
         LOGGER.warn("Cosmetic store response didn't send latest product ids!");
      } else {
         var1.buK().sort(Comparator.comparing(var1x -> {
            int var2 = var1.bwQ().indexOf(var1x.brA());
            return var2 == -1 ? Integer.MAX_VALUE : var2;
         }));
      }
   }

   public void brW() {
      if (!db.getInstance().fu().iu().isFalse()) {
         this.csO.i(aNH.PLAYER_PET).stream().findAny().ifPresent(var0 -> {
            aDm var1 = var0.brG();
            if (var1 != null) {
               aDn var2 = var1.buz();
               if (var2 != null) {
                  var1.a(var2.aLx(), var2.getName(), null, null);
               }
            }
         });
      }
   }

   private void b(net.badlion.clientcommon.type.cosmetics.response.b var1) {
      db.jp.b(() -> {
         boolean var2 = MG.dh("new_cosmetics_glowing_button");
         List var3 = var1.buK();
         Map var4 = db.getInstance().fu().it();
         if (!var4.isEmpty() && !this.ctx && var2) {
            for (aCU var6 : var3) {
               Set var7 = (Set)var4.get(var6.brv());
               if (var7 == null || !var7.contains(var6.bru())) {
                  this.ctx = true;
                  break;
               }
            }
         }

         var4.clear();
         var3.forEach(var1xx -> var4.computeIfAbsent(var1xx.brv(), var0x -> new HashSet()).add(var1xx.bru()));
         db.getInstance().fB();
      }, 0L);
   }

   public void N(aCU var1) {
      this.a(var1, null);
   }

   public void a(aCU var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      Pair var3 = this.U(var1);
      this.csE.submit(() -> this.a(var1, (Integer)var3.getA(), (aNH)var3.getB(), var2));
   }

   private void a(aCU var1, Integer var2, aNH var3, net.badlion.clientcommon.util.cx<Boolean> var4) {
      try {
         LOGGER.info("Disabling all cosmetics...");
         String var5 = db.iR.toJson(new net.badlion.clientcommon.type.cosmetics.request.b(var1.brv()));
         String var6 = db.getInstance().getWrapper().disableCosmetic(var5);
         net.badlion.clientcommon.type.cosmetics.response.f var7 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iQ
            .fromJson(var6, net.badlion.clientcommon.type.cosmetics.response.f.class);
         if (!var7.isSuccess()) {
            LOGGER.info("Disable Not Success: {}", var7.getError());
            db.getInstance().fJ().a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("Please wait a bit before doing this again!")).a(aHH.a.WARNING).byS());
            if (var2 != null) {
               LOGGER.debug("Enabling last cosmetic {}", var2);

               for (aCU var13 : this.csO.buK()) {
                  if (var13.bru() == var2 && var13.brv().equals(var3)) {
                     var13.setActive(true);
                  } else if (var13.brv().equals(var1.brv())) {
                     var13.setActive(false);
                  }
               }
            }
         } else {
            for (aCU var9 : this.csO.buK()) {
               if (var9.brv().equals(var1.brv())) {
                  var9.setActive(false);
               }
            }

            JsonObject var11 = new JsonObject();
            var11.addProperty("cosmetic_type", var1.brv().toString());
            var11.addProperty("cosmetic_id", var1.bru());
            var11.addProperty("mc_version", db.minecraft.getVersionName());
            db.getInstance().fn().a(No.COSMETIC_DISABLE, var11);
         }

         this.csO.ht(true);
         if (var4 != null) {
            var4.update(var7.isSuccess());
         }
      } catch (Exception var10) {
         LOGGER.info("Error Disabling Cosmetics");
         LOGGER.catching(var10);
         if (var4 != null) {
            var4.update(false);
         }
      }
   }

   public void O(aCU var1) {
      this.b(var1, null);
   }

   public void b(aCU var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      Pair var3 = this.U(var1);
      this.csE.submit(() -> this.b(var1, (Integer)var3.getA(), (aNH)var3.getB(), var2));
   }

   private void b(aCU var1, Integer var2, aNH var3, net.badlion.clientcommon.util.cx<Boolean> var4) {
      try {
         LOGGER.info("Enabling cosmetic: {}", var1.bru());
         net.badlion.clientcommon.type.cosmetics.request.d var5 = new net.badlion.clientcommon.type.cosmetics.request.d(var1.bru(), var1.brv());
         String var6 = db.getInstance().getWrapper().enableCosmetic(db.iR.toJson(var5));
         net.badlion.clientcommon.type.cosmetics.response.f var7 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iQ
            .fromJson(var6, net.badlion.clientcommon.type.cosmetics.response.f.class);
         if (!var7.isSuccess()) {
            LOGGER.info("Enable Not Success: {}", var7.getError());
            db.getInstance().fJ().a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("Please wait a bit before doing this again!")).a(aHH.a.WARNING).byS());
            if (var2 != null) {
               LOGGER.debug("Enabling last cosmetic {}", var2);

               for (aCU var13 : this.bsc().buK()) {
                  if (var13.bru() == var2 && var13.brv().equals(var3)) {
                     var13.setActive(true);
                  } else if (var13.brv().equals(var1.brv())) {
                     var13.setActive(false);
                  }
               }
            }
         } else {
            for (aCU var9 : this.csO.buK()) {
               if (var9 == var1) {
                  var9.setActive(true);
               } else if (var9.brv().equals(var1.brv())) {
                  var9.setActive(false);
               }
            }

            var1.setActive(true);
            JsonObject var11 = new JsonObject();
            var11.addProperty("cosmetic_type", var1.brv().toString());
            var11.addProperty("cosmetic_id", var1.bru());
            var11.addProperty("mc_version", db.minecraft.getVersionName());
            db.getInstance().fn().a(No.COSMETIC_ENABLE, var11);
         }

         this.csO.ht(true);
         if (var4 != null) {
            var4.update(var7.isSuccess());
         }
      } catch (Exception var10) {
         LOGGER.info("Error Enabling Cosmetics");
         LOGGER.catching(var10);
         if (var4 != null) {
            var4.update(false);
         }
      }
   }

   public void a(List<aCU> var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      this.csE.submit(() -> {
         try {
            ArrayList var3 = new ArrayList();

            for (aCU var5 : this.csO.bwP().buE()) {
               switch (var5.brv()) {
                  case INSIDER_NAMETAG_BORDER:
                  case INSIDER_NAMETAG_ICON:
                  case INSIDER_NAMETAG_MESSAGE:
                  case BLC_NAMETAG_ICON:
                  case HD_SKIN:
                  case SUPPORTER_PASS_ICON:
                     break;
                  default:
                     var3.add(var5);
               }
            }

            boolean var7 = this.aJ(var3);
            if (var7) {
               var7 = this.b(var1, var3);
            }

            if (var2 != null) {
               var2.update(var7);
            }
         } catch (Exception var6) {
            LOGGER.error(var6);
         }
      });
   }

   private boolean aJ(List<aCU> var1) {
      try {
         LOGGER.debug("Disabling cosmetic bulk size: {}", var1.size());
         ArrayList var2 = new ArrayList();

         for (aCU var4 : var1) {
            var2.add(var4.brv());
         }

         net.badlion.clientcommon.type.cosmetics.request.a var8 = new net.badlion.clientcommon.type.cosmetics.request.a(var2);
         net.badlion.clientcommon.type.cosmetics.response.f var9 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iQ
            .fromJson(db.getInstance().getWrapper().disableCosmeticBulk(db.iR.toJson(var8)), net.badlion.clientcommon.type.cosmetics.response.f.class);
         LOGGER.debug("Response: {}", db.iQ.toJson(var9));
         if (var9.isSuccess()) {
            for (aCU var6 : this.csO.buK()) {
               if (var2.contains(var6.brv())) {
                  var6.setActive(false);
               }
            }
         } else {
            LOGGER.debug("Disable Not Success: {}", var9.getError());
            db.getInstance().fJ().a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("Please wait a bit before doing this again!")).a(aHH.a.WARNING).byS());
         }

         this.csO.ht(true);
         return var9.isSuccess();
      } catch (Exception var7) {
         LOGGER.error("Error Disabling Cosmetics");
         LOGGER.catching(var7);
         return false;
      }
   }

   private boolean b(List<aCU> var1, List<aCU> var2) {
      try {
         LOGGER.debug("Enabling cosmetic bulk size: {}", var1.size());
         ArrayList var3 = new ArrayList();

         for (aCU var5 : var1) {
            var3.add(new net.badlion.clientcommon.type.cosmetics.request.c.a(var5.bru(), var5.brv()));
         }

         net.badlion.clientcommon.type.cosmetics.request.c var11 = new net.badlion.clientcommon.type.cosmetics.request.c(var3);
         net.badlion.clientcommon.type.cosmetics.response.f var12 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iQ
            .fromJson(db.getInstance().getWrapper().enableCosmeticsBulk(db.iR.toJson(var11)), net.badlion.clientcommon.type.cosmetics.response.f.class);
         if (var12.isSuccess()) {
            for (aCU var7 : this.csO.buK()) {
               for (aCU var9 : var1) {
                  if (var7.brv() == var9.brv() && var7.bru() == var9.bru()) {
                     var7.setActive(true);
                  }
               }
            }
         } else {
            LOGGER.debug("Enable Not Success: {}", var12.getError());
            db.getInstance().fJ().a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("Please wait a bit before doing this again!")).a(aHH.a.WARNING).byS());
            if (var2 != null) {
               LOGGER.debug("Enabling last cosmetic");

               for (aCU var14 : var1) {
                  var3.add(new net.badlion.clientcommon.type.cosmetics.request.c.a(var14.bru(), var14.brv()));
               }
            }
         }

         this.csO.ht(true);
         return var12.isSuccess();
      } catch (Exception var10) {
         LOGGER.error("Error Enabling Cosmetics");
         LOGGER.catching(var10);
         return false;
      }
   }

   public void a(aNH var1, JsonObject var2) {
      this.a(var1, var2, null);
   }

   public void a(aNH var1, JsonObject var2, @Nullable net.badlion.clientcommon.util.cx<net.badlion.clientcommon.type.cosmetics.response.f> var3) {
      this.c(new aCU(-1, var1, var2), var3);
   }

   public void P(aCU var1) {
      this.c(var1, null);
   }

   public void c(aCU var1, @Nullable net.badlion.clientcommon.util.cx<net.badlion.clientcommon.type.cosmetics.response.f> var2) {
      this.a(var1, var2, false);
   }

   public void a(aCU var1, @Nullable net.badlion.clientcommon.util.cx<net.badlion.clientcommon.type.cosmetics.response.f> var2, boolean var3) {
      this.csE
         .submit(
            () -> {
               try {
                  String var4 = db.iR.toJson(new net.badlion.clientcommon.type.cosmetics.request.g(var1, var3));
                  LOGGER.info("Sending Update Cosmetic Data Request: '{}'", var4);
                  String var5 = db.getInstance().getWrapper().updateCosmetic(var4);
                  LOGGER.info("Got Update Cosmetic Data Response: '{}'", var5);
                  net.badlion.clientcommon.type.cosmetics.response.f var6 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iR
                     .fromJson(var5, net.badlion.clientcommon.type.cosmetics.response.f.class);
                  if (!var6.isSuccess()) {
                     LOGGER.info("Cosmetic Update Not Success!" + var6.getError());
                     db.getInstance().fJ().a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("Please wait a bit before doing this again!")).a(aHH.a.WARNING).byS());
                  } else {
                     List var7 = this.csO.buK();
                     if (var1.bru() < 0) {
                        boolean var8 = var1.brv() == aNH.MASK || var1.brv() == aNH.EYES || var1.brv() == aNH.NOSE;

                        for (aCU var10 : var7) {
                           if (var10.brv() == var1.brv() || var8 && (var10.brv() == aNH.MASK || var10.brv() == aNH.EYES || var10.brv() == aNH.NOSE)) {
                              var10.q(var1.brw());
                              db.getInstance().fH().LP().L(var10);
                           }
                        }
                     } else {
                        for (aCU var13 : var7) {
                           if (var13.brv() == var1.brv() && var13.bru() == var1.bru()) {
                              var13.p(var1.brw());
                           }
                        }
                     }

                     this.csO.ht(true);
                  }

                  if (var2 != null) {
                     var2.update(var6);
                  }

                  this.csN = System.currentTimeMillis();
               } catch (Exception var11) {
                  LOGGER.info("Error Updating Cosmetic Data");
                  LOGGER.catching(var11);
               }
            }
         );
   }

   public void brX() {
      this.csU = true;
      this.csV = true;
      if (!db.minecraft.Vs()) {
         this.brY();
         this.bsE().bwE();
      }
   }

   public void brY() {
      boolean var1 = true;
      agB var2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      net.badlion.a.aid var3 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
      if (var3 != null && var2 != null && var3.isRecording()) {
         var1 = false;
         int var4 = var2.frames;
         double var5 = 1.0 / var2.bdS;
         double var7 = var5 * var4;
         this.adj = (int)(var7 / 0.05);
         this.csL = this.adj * 2 / 3;
         this.csK = this.adj * 4 / 5;
      }

      if (var1) {
         this.adj++;
         if (this.adj % 3 != 0.0) {
            this.csL++;
         }

         if (this.adj % 5 != 0.0) {
            this.csK++;
         }
      }

      if (Launch.BADLION_UUID != null) {
         this.bsa().getIfPresent(Launch.BADLION_UUID);
      }
   }

   public boolean a(aEA var1) {
      db.jl.ad(var1.key, var1.bvR());
      if (!csB) {
         return db.jl.lZ(var1.key);
      } else {
         net.badlion.a.dx var2 = db.jl.ma(var1.key);
         if (var2 == null) {
            LOGGER.debug("Not binding because avif data for {} is null", var1.key);
            return false;
         } else {
            int var3 = var1.cuW;
            if (var3 < 0) {
               var3 = 0;
            }

            int var4 = var2.P(var3);
            LOGGER.debug("Binding texture for {}/{} ; {}", var1.key, var3, var4);
            db.iW.cw(var4);
            return true;
         }
      }
   }

   public boolean lw(String var1) {
      if (!csB) {
         return db.jl.lZ(var1);
      } else {
         net.badlion.a.dx var2 = db.jl.ma(var1);
         if (var2 == null) {
            return false;
         } else {
            db.iW.cw(var2.P(0));
            return true;
         }
      }
   }

   public boolean a(aCU var1, aNM var2, boolean var3) {
      int var4 = this.a(var2, var1.brv(), var1.bru());
      String var5 = this.a(var2, !csB ? var4 : -1);
      if (var3) {
         var5 = var5 + "-1";
      }

      if (csB) {
         net.badlion.a.dx var6 = db.jl.ma(var5);
         if (var6 != null) {
            db.iW.cw(var6.P(var4));
            return true;
         } else {
            return false;
         }
      } else {
         return db.jl.lZ(var5);
      }
   }

   public boolean Q(aCU var1) {
      return this.a(var1, -1);
   }

   public boolean a(aCU var1, int var2) {
      aNM var3 = this.a(var1.brK());
      if (var3 != null && !var3.bHG()) {
         return true;
      } else {
         db.iW.aea();
         return this.ctu.a(var1, var3, var2);
      }
   }

   public void R(aCU var1) {
      aNM var2 = this.a(var1.brK());
      if (var2 != null && var2.bHG()) {
         if (var1.brv() != aNH.SWORD && var1.brv() != aNH.BOW) {
            if (var1.brv() == aNH.SHIELD) {
               aEr var3 = aEq.cxG.get(var1.brK());
               if (var3 != null) {
                  var3.bvM();
               }
            } else {
               this.ctu.a(var2, var1);
            }
         }
      }
   }

   public boolean a(aCU var1, aDl var2) {
      if (!var2.bup().bIC()) {
         return true;
      } else {
         String var3 = var2.bup().bHI();
         int var4 = var1.bru();
         aNH var5 = var1.brv();
         aCW var6 = var1.brK();
         aNM var7 = this.registeredCosmetics.get(var6);
         if (var7 == null) {
            return false;
         } else {
            Map var8 = this.bsB().btS().get(var1.brv());
            if (var8 == null) {
               return false;
            } else {
               aNZ var9 = (aNZ)var8.get(var7.bHI());
               if (var7.bHH() != null) {
                  boolean var10 = true;
                  HashSet var11 = new HashSet();

                  for (int var12 = 0; var12 < var7.bHH().btO(); var12++) {
                     String var13 = this.ctu.a(var7, var12, var9.bHI()).getAsString();
                     if (!db.jl.md(var13)) {
                        var10 = false;
                        break;
                     }

                     var11.add(var13);
                  }

                  if (!var10) {
                     return false;
                  }

                  this.csI.put(var6, var11);
               } else {
                  String var14 = this.ctu.b(var7, var9.bHI()).getAsString();
                  if (!db.jl.md(var14)) {
                     return false;
                  }

                  this.csI.put(var6, Sets.newHashSet(new String[]{var14}));
               }

               if (var1.brq() && var1.brw() != null && var1.brw().has("color") && var2.bup().bIz()) {
                  this.V(var1);
               } else {
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               }

               String var15 = "";
               if (var7.bHH() != null) {
                  int var16 = this.a(var7, var5, var4);
                  if (var16 != -1) {
                     var15 = this.a(var7, var3, var16);
                  }
               } else {
                  var15 = this.a(var7, var3);
               }

               return this.csI.containsKey(var6) ? db.jl.lZ(var15) : false;
            }
         }
      }
   }

   public double ai(UI var1) {
      boolean var2 = var1.equals(db.minecraft.UP());
      List var3 = var2 ? this.bsd() : this.H(var1.WI());
      if (var3 != null && !var3.isEmpty()) {
         double var4 = 0.0;
         afa var6 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
         if (var6.awN() && (var2 && var6.awE() || !var2)) {
            for (aCU var8 : var3) {
               if (var8.brv() == aNH.INSIDER_NAMETAG_MESSAGE) {
                  JsonObject var9 = var8.brw();
                  JsonElement var10 = var9.get("message");
                  if (var10 != null && !var10.isJsonNull() && !var10.getAsString().isEmpty()) {
                     for (aCU var12 : var3) {
                        if (var12.brv() == aNH.HAT && var12.bru() == 45) {
                           var4 = 0.5;
                        }
                     }

                     var4 = 0.3;
                  }
               }
            }
         }

         return aEI.a(var1, var4);
      } else {
         return 0.0;
      }
   }

   public boolean v(UP var1) {
      return !db.getInstance().getWrapper().getActiveModProfile().getNameTags().o(var1) && agf.shouldRenderNameTags() ? var1.dA(false) && var1.YT() : false;
   }

   public boolean a(aCW var1, String var2) {
      Set var3 = this.csI.get(var1);
      return var3 != null && var3.contains(var2);
   }

   public void a(aCW var1, Set<String> var2) {
      this.csI.put(var1, var2);
   }

   public Map<aCW, Set<String>> brZ() {
      return this.csI;
   }

   public boolean S(aCU var1) {
      Map var2 = this.bsB().btS().get(var1.brv());
      if (var2 == null) {
         return false;
      } else {
         aNM var3 = this.a(var1.bru(), var1.brv());
         if (var3 == null) {
            return false;
         } else {
            aNZ var4 = (aNZ)var2.get(var3.bHI());
            return var4 != null && var4.bIB();
         }
      }
   }

   public boolean a(List<aCU> var1, aCZ var2, Wa var3) {
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      boolean var4 = false;
      boolean var5 = false;
      dF var6 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      yM var7 = db.getInstance().fI().Ab();
      boolean var8 = var7 != null && var7.zQ();
      var8 |= yQ.ei();
      boolean var9 = var6.getShowCloaks().getValue() || var8;
      boolean var10 = var6.getShowWings().getValue() || var8;
      boolean var11 = var6.getShowPets().getValue() || var8;
      boolean var12 = var6.getShowHats().getValue() || var8;
      boolean var13 = var6.getShowShield().getValue()
            && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().getValue()
         || var8;
      boolean var14 = var6.getShowItemCosmetics().getValue() || var8;
      boolean var15 = var6.getShowBoots().getValue() || var8;
      this.aK(var1);
      HashSet var16 = new HashSet();

      for (aCU var18 : var1) {
         if (!var18.Tw()) {
            if (db.getInstance().fr().is1_15AndUp()) {
               if (var2.dH()) {
                  db.iW.dM(true);
                  db.iW.dd(515);
                  db.iW.adY();
                  db.iW.aeb();
               } else {
                  db.iW.dM(true);
                  db.iW.dd(518);
                  db.iW.adY();
               }
            }

            switch (var18.brv()) {
               case CAPE:
                  if (var9 && !var4 && !var2.btk()) {
                     if (var18.bru() <= 1) {
                        continue;
                     }

                     if (this.S(var18)) {
                        if (this.Q(var18)) {
                           this.bsv().a(var2, var3, var18);
                        }
                     } else if (this.Q(var18)) {
                        this.bss().a(var2, var3, var18);
                     }

                     var4 = true;
                  }
                  break;
               case WINGS:
                  if (var10 && !var5) {
                     if (this.S(var18)) {
                        if (this.Q(var18)) {
                           this.bsx().a(var2, var3, var18);
                        }
                     } else if (this.Q(var18)) {
                        Object var22 = this.ctq.get(var18.bru());
                        if (var22 == null) {
                           switch (var18.bru()) {
                              case 1:
                              case 49:
                              case 50:
                                 var22 = this.bst();
                                 break;
                              case 4:
                              case 5:
                              case 28:
                              case 47:
                              case 48:
                                 var22 = this.bsz();
                           }
                        }

                        if (var22 != null) {
                           ((aDA)var22).a(var2, var3, var18);
                           db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                        }
                     }

                     var5 = true;
                  }
                  break;
               case SHIELD:
                  if (var13) {
                     aDg var21 = aDg.fromGlobalData(var18.bry());
                     if (!var16.contains(var21) && this.bso().at(var18) && this.Q(var18)) {
                        this.bso().a(var2, var3, var18);
                        var16.add(var21);
                     }
                  }
                  break;
               case BOW:
                  if (var14) {
                     aDg var19 = aDg.fromGlobalData(var18.bry());
                     if (var19 == aDg.BACK && !var2.btF()) {
                        this.bsp().a(var2, var3, var18);
                     }
                  }
                  break;
               case ARM_BAND:
                  if (this.Q(var18)) {
                     this.ctg.a(var2, var3, var18);
                  }
                  break;
               case BACK:
               case HAT:
               case EARS:
               case NOSE:
               case MOUTH:
               case EYES:
               case NECK:
               case BANDANA:
               case TAIL:
               case MASK:
               case BELT:
                  if (var12 && this.Q(var18)) {
                     if (this.S(var18)) {
                        this.bsy().a(var2, var3, var18);
                     } else {
                        this.ctc.a(var2, var3, var18);
                     }
                  }
                  break;
               case PET:
                  if (var11 && this.Q(var18)) {
                     this.bsw().a(var2, var3, var18);
                  }
                  break;
               case PLAYER_PET:
                  if (var11) {
                     this.ctb.a(var2, var3, var18, var1);
                  }
                  break;
               case BOOTS:
                  if (var15) {
                     this.ctd.a(var2, var3, var18);
                  }
                  break;
               case AURA:
                  this.cte.a(var2, var3, var18);
            }

            if (var18.brq()) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      }

      if (db.iV.isPresent()) {
         db.iV.get().Wf();
      }

      return var4;
   }

   public List<aCU> H(UUID var1) {
      if (var1 != null && var1.version() == 4) {
         aDo var2 = (aDo)this.bsa().getIfPresent(var1);
         return var2 != null ? var2.buE() : null;
      } else {
         return null;
      }
   }

   public List<aCU> a(UUID var1, aNH var2) {
      if (var1 != null && var1.version() == 4) {
         aDo var3;
         if (db.minecraft.lT().getPlayerUUID().equals(var1)) {
            net.badlion.clientcommon.type.cosmetics.response.a var4 = this.bsc();
            if (var4 != null) {
               var3 = var4.bwP();
            } else {
               var3 = null;
            }
         } else {
            var3 = (aDo)this.bsa().getIfPresent(var1);
         }

         return var3 != null ? var3.f(var2) : null;
      } else {
         return null;
      }
   }

   public Cache<UUID, aDo> bsa() {
      return this.csF;
   }

   public Map<UUID, JsonObject> bsb() {
      return this.csJ.asMap();
   }

   public net.badlion.clientcommon.type.cosmetics.response.a bsc() {
      return this.csO;
   }

   public void a(net.badlion.clientcommon.type.cosmetics.response.a var1) {
      this.csO = var1;
   }

   public List<aCU> a(aNH var1) {
      return this.csO == null ? null : this.csO.bwP().f(var1);
   }

   public List<aCU> bsd() {
      return this.csO == null ? null : this.csO.bwP().buE();
   }

   public boolean bse() {
      return this.csH && db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arR();
   }

   public boolean I(UUID var1) {
      return this.bse() && this.csG.containsKey(var1);
   }

   public void bsf() {
      this.csG.clear();
      this.csH = false;
   }

   public boolean a(VH var1, int var2, int var3) {
      return var1 != null && var1.getId() != null ? this.a(var1.getId(), var2, var3) : false;
   }

   public boolean a(UUID var1, int var2, int var3) {
      aCU var4 = this.csG.get(var1);
      if (!this.csG.containsKey(var1)) {
         List var5;
         if (db.minecraft.UP().WI().equals(var1)) {
            var5 = this.bsd();
         } else {
            var5 = this.H(var1);
         }

         if (var5 != null && !var5.isEmpty()) {
            for (aCU var7 : var5) {
               if (!var7.Tw() && (var7.brv() == aNH.BLC_NAMETAG_ICON || var7.brv() == aNH.INSIDER_NAMETAG_ICON)) {
                  if (var7.brv() == aNH.INSIDER_NAMETAG_ICON && var7.bru() != 1) {
                     boolean var8 = this.a(aNH.INSIDER_NAMETAG_ICON, var1);
                     if (var8) {
                        var7 = csD;
                     }
                  }

                  var4 = var7;
                  this.csG.put(var1, var7);
                  this.csH = true;
                  break;
               }
            }

            if (var4 == null) {
               this.csG.put(var1, null);
            }
         }

         if (var4 == null) {
            return false;
         }
      }

      if (var4 != null && this.Q(var4)) {
         aCN var9 = var4.getModColor();
         boolean var10 = var4.bru() == 1;
         boolean var11 = var10 && var9.brj();
         int var12 = var10 && !var9.brj() ? var9.brc() : -1;
         net.badlion.clientcommon.util.W.v(var12, true);
         db.iW.adZ();
         if (var11) {
            db.iW.dg(7425);
            net.badlion.clientcommon.util.aP.a(var2, var3 + 0.25, 0.0F, 0.0F, 7.5, 7.5, 7.5F, 7.5F, var9);
            db.iW.dg(7424);
         } else {
            net.badlion.clientcommon.util.aP.a(var2, var3 + 0.25, 0.0F, 0.0F, 7.5, 7.5, 7.5F, 7.5F);
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         return true;
      } else {
         return false;
      }
   }

   public void T(aCU var1) {
      aNM var2 = this.a(var1.bru(), var1.brv());
      if (var2 == null) {
         LOGGER.info("Cosmetic Data is null for: {}:::{}:::{} ", var1.brv(), var1.getName(), var1.bru());
      } else {
         Set var3 = this.csI.remove(var1.brK());
         if (var3 != null) {
            this.ctu.d(var1.brK());

            for (String var5 : var3) {
               db.jl.mg(var5);
            }
         }
      }
   }

   public void bsg() {
      Object var1 = this.bsd();
      if (var1 == null) {
         var1 = new ArrayList();
      }

      Set var2 = var1.stream().map(aCU::brK).collect(Collectors.toSet());

      for (Entry var4 : this.csI.entrySet()) {
         if (!var2.contains(var4.getKey())) {
            for (String var6 : (Set)var4.getValue()) {
               db.jl.mg(var6);
            }

            this.ctu.d((aCW)var4.getKey());
         }
      }

      HashMap var7 = new HashMap();

      for (Entry var9 : this.csI.entrySet()) {
         if (var2.contains(var9.getKey())) {
            var7.put(var9.getKey(), var9.getValue());
         }
      }

      this.csI.clear();
      this.csI.putAll(var7);
   }

   public Pair<Integer, aNH> U(aCU var1) {
      Integer var2 = null;
      aNH var3 = null;

      for (aCU var5 : this.csO.buK()) {
         if (var5.isActive() && var5.brv().equals(var1.brv())) {
            var2 = var5.bru();
            var3 = var5.brv();
         }
      }

      return Pair.of(var2, var3);
   }

   public String a(aNM var1) {
      return this.ctu.b(var1).getAsString();
   }

   public String a(aNM var1, int var2) {
      return this.ctu.b(var1, var2).getAsString();
   }

   public String a(aNM var1, String var2) {
      return this.ctu.b(var1, var2).getAsString();
   }

   public String a(aNM var1, String var2, int var3) {
      return this.ctu.a(var1, var3, var2).getAsString();
   }

   public Lk bsh() {
      return this.ctv;
   }

   public void V(aCU var1) {
      aCN var2 = var1.getModColor();
      boolean var3 = var2.zM() && var2.bqU() != aCN.a.BREATHING;
      if (var2.isEnabled() && !var3 && var1.brq() && var2.hM(net.badlion.clientcommon.hooks.f.KQ())) {
         var1.awq();
      }

      try {
         db.iW.adZ();
         db.iW.aW(770, 771);
         var2.bind();
      } catch (Exception var5) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   public int a(aNM var1, aNH var2, int var3) {
      if (this.ctw >= 0) {
         return this.ctw;
      } else {
         long var4 = System.currentTimeMillis();
         agB var6 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
         net.badlion.a.aid var7 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
         if (var7 != null && var6 != null && var7.isRecording()) {
            int var8 = var6.frames;
            double var9 = 1.0 / var6.bdS;
            double var11 = var9 * var8;
            var4 = (long)(var11 * 1000.0);
         }

         afR var13 = db.getInstance().fC();
         if (var13 != null && var13.ayv() && var13.ayt().isPaused()) {
            var4 = 1000L;
         }

         int var14 = -1;
         if (var1.bHH().btN()) {
            switch (var2) {
               case CAPE:
                  if (var3 == 4 || var3 == 3 || var3 == 11) {
                     byte var31 = 11;
                     var14 = this.csL % (var31 * 2);
                     if (var14 >= var31) {
                        var14 = var31 * 2 - 1 - var14;
                     }
                  } else if (var3 == 7 || var3 == 12) {
                     byte var30 = 12;
                     var14 = this.csL % var30;
                  } else if (var3 == 13) {
                     byte var24 = 21;
                     var14 = this.csL % var24;
                  } else if (var3 == 15 || var3 == 96 || var3 == 97) {
                     byte var29 = 29;
                     var14 = this.csK % var29;
                     var14 -= 10;
                     if (var14 < 0) {
                        var14 = 0;
                     }

                     if (var14 > 8) {
                        var14 = 8;
                     }
                  } else if (var3 == 16 || var3 == 95 || var3 == 98) {
                     byte var28 = 30;
                     var14 = this.csL % var28;
                     var14 -= 10;
                     if (var14 < 0) {
                        var14 = 0;
                     }

                     if (var14 > 12 && var14 < 17) {
                        var14 = 12;
                     } else if (var14 >= 17) {
                        var14 = 13;
                     }
                  } else if (var3 == 17) {
                     byte var25 = 20;
                     var14 = this.csL % var25 / 2;
                  } else if (var3 == 30) {
                     byte var26 = 10;
                     var14 = (int)(var4 / 150L % var26);
                     if (var14 > 6) {
                        var14 = 6;
                     }
                  } else if (var3 == 118 || var3 == 119) {
                     byte var27 = 12;
                     var14 = (int)(var4 / 150L % var27);
                     if (var14 < 5) {
                        var14 = 0;
                     } else if (var14 == 5 || var14 == 11) {
                        var14 = 1;
                     } else if (var14 == 6 || var14 == 10) {
                        var14 = 2;
                     } else if (var14 != 7 && var14 != 9) {
                        var14 = 4;
                     } else {
                        var14 = 3;
                     }
                  }
                  break;
               case SHIELD:
                  if (var3 == 1) {
                     byte var20 = 8;
                     var14 = (int)(var4 / 100L % (var20 * 2));
                     if (var14 >= var20) {
                        var14 = var20 * 2 - 1 - var14;
                     }
                  } else if (var3 == 2) {
                     byte var21 = 3;
                     var14 = (int)(var4 / 200L % (var21 * 2));
                     if (var14 >= var21) {
                        var14 = var21 * 2 - 1 - var14;
                     }
                  } else if (var3 == 6) {
                     byte var22 = 5;
                     var14 = (int)(var4 / 100L % (var22 * 2));
                     if (var14 >= var22) {
                        var14 = var22 * 2 - 1 - var14;
                     }
                  } else if (var3 == 31 || var3 == 32) {
                     byte var23 = 7;
                     var14 = (int)(var4 / 166L) % var23;
                     if (var14 >= 4) {
                        var14 = 3 - (var14 - 3);
                     }
                  }
                  break;
               case NOSE:
                  if (var3 == 6) {
                     byte var19 = 5;
                     var14 = (int)(var4 / 100L % (var19 * 2));
                     if (var14 >= var19) {
                        var14 = var19 * 2 - 1 - var14;
                     }
                  }
                  break;
               case EYES:
                  if (var3 == 7 || var3 == 8) {
                     byte var18 = 3;
                     var14 = (int)(var4 / 150L % var18);
                  }
                  break;
               case PET:
                  if (var3 == 16) {
                     int var10 = (int)(var4 / var1.bHH().bHx() % 4L);
                     var14 = var10 * 8 + (int)(var4 / 100L % 8L);
                  }
            }
         } else {
            var14 = (int)(var4 / var1.bHH().bHx() % var1.bHH().btO());
         }

         return var14;
      }
   }

   public net.badlion.clientcommon.type.cosmetics.response.b bsi() {
      return this.csP;
   }

   public void c(net.badlion.clientcommon.type.cosmetics.response.b var1) {
      this.csP = var1;
   }

   public boolean bsj() {
      return this.csQ;
   }

   public void he(boolean var1) {
      this.csQ = var1;
   }

   public aEc bsk() {
      return this.csS;
   }

   public aEc bsl() {
      return this.csR;
   }

   public Map<UUID, aDY> bsm() {
      return this.csT;
   }

   public void bsn() {
      for (aDY var2 : this.csT.values()) {
         var2.buP();
      }

      this.csT.clear();
   }

   public void a(net.badlion.clientcommon.type.cosmetics.request.e var1) {
      this.csE
         .submit(
            () -> {
               String var1x = db.getInstance().getWrapper().playCosmetic(db.iR.toJson(var1));
               net.badlion.clientcommon.type.cosmetics.response.f var2 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iR
                  .fromJson(var1x, net.badlion.clientcommon.type.cosmetics.response.f.class);
               LOGGER.info("Send Cosmetic Request Success: {}", var2.isSuccess());
            }
         );
   }

   public aFG bso() {
      return this.csW;
   }

   public aEo bsp() {
      return this.ctn;
   }

   public aDy bsq() {
      return this.cto;
   }

   public aFC bsr() {
      return this.ctp;
   }

   public aDW bss() {
      return this.csX;
   }

   public aFO bst() {
      return this.csY;
   }

   public aDL bsu() {
      return this.ctj;
   }

   public aDG b(aNH var1) {
      switch (var1) {
         case CAPE:
            return this.bsv();
         case WINGS:
            return this.bsx();
         case HAT:
            return this.bsy();
         case PET:
            return this.bsw();
         default:
            return null;
      }
   }

   public aDG bsv() {
      return this.ctk.buZ();
   }

   public aDG bsw() {
      return this.ctk.bva();
   }

   public aDG bsx() {
      return this.ctk.bvb();
   }

   public aDG bsy() {
      return this.ctk.bvc();
   }

   public aFP bsz() {
      return this.csZ;
   }

   public aEv bsA() {
      return this.cta;
   }

   public aDe bsB() {
      return this.cts;
   }

   public aEl bsC() {
      return this.ctc;
   }

   public Map<aCW, aNM> bsD() {
      return this.registeredCosmetics;
   }

   public aFL bsE() {
      return this.ctf;
   }

   public aDu bsF() {
      return this.ctr;
   }

   public void hf(boolean var1) {
      this.csU = var1;
   }

   public void hg(boolean var1) {
      this.csV = var1;
   }

   public boolean bsG() {
      return this.csU;
   }

   public boolean bsH() {
      return this.csV;
   }

   public int aAi() {
      return this.adj;
   }

   public void hP(int var1) {
      this.ctw = var1;
   }

   public aEI bsI() {
      return this.cth;
   }

   public aEH bsJ() {
      return this.cti;
   }

   public Map<Integer, aFQ> bsK() {
      return this.ctq;
   }

   public aNZ b(aCW var1) {
      aNM var2 = this.a(var1);
      if (var2 == null) {
         return null;
      } else {
         Map var3 = this.cts.btS().get(var1.brv());
         return var3 == null ? null : (aNZ)var3.get(var2.bHI());
      }
   }

   public void W(aCU var1) {
      aCN var2 = this.X(var1);
      db.iW.color(var2.bqZ(), var2.bra(), var2.brb(), var2.getAlpha());
   }

   public aCN X(aCU var1) {
      aCN var2 = var1.getModColor();
      if (var2 != null && var1.brq()) {
         long var3 = var2.bri();
         boolean var5 = var2.zM() && var2.bqU() != aCN.a.BREATHING;
         if (var2.isEnabled() && !var5 && var1.brq() && var2.hM(net.badlion.clientcommon.hooks.f.KQ())) {
            var1.awq();
         }

         return var2;
      } else {
         return aCN.afV;
      }
   }

   public void a(aDp var1) {
      if ("disable_cosmetics".equals(var1.type)) {
         if (var1.uuid == null || var1.cuS == null || var1.cuS.isEmpty()) {
            return;
         }

         ArrayList var2 = new ArrayList();

         for (String var4 : var1.cuS) {
            if ("nametag".equals(var4)) {
               var2.add(aNH.INSIDER_NAMETAG_ICON);
               var2.add(aNH.INSIDER_NAMETAG_MESSAGE);
               var2.add(aNH.INSIDER_NAMETAG_BORDER);
            }
         }

         if (!var2.isEmpty()) {
            boolean var9 = db.minecraft.UP().WI().equals(var1.uuid);
            List var8;
            if (var9) {
               var8 = this.bsd();
            } else {
               var8 = this.H(var1.uuid);
            }

            Set var5 = this.ctt.get(var1.uuid);
            if (var5 == null) {
               var5 = Collections.newSetFromMap(new ConcurrentHashMap());
               this.ctt.put(var1.uuid, var5);
            }

            if (var1.cuR) {
               var5.addAll(var2);
            } else {
               for (aNH var7 : var2) {
                  var5.remove(var7);
               }
            }

            if (var5.isEmpty()) {
               this.ctt.remove(var1.uuid);
            }

            this.a(var1.uuid, var8, var2, var1.cuR);
            if (var9) {
               if (var1.cuR) {
                  db.getInstance()
                     .fJ()
                     .a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("The server has disabled some of your cosmetics!")).a(aHH.a.WARNING).aC(3000L).byS());
               } else {
                  db.getInstance()
                     .fJ()
                     .a(new aHI().lM(LC.b("Cosmetics")).lN(LC.b("The server has re-enabled some of your cosmetics!")).a(aHH.a.SUCCESS).aC(3000L).byS());
               }
            }
         }
      }
   }

   public void a(UUID var1, List<aCU> var2) {
      Set var3 = this.ctt.get(var1);
      if (var3 != null && !var3.isEmpty()) {
         this.a(var1, var2, var3, true);
      }
   }

   private void a(UUID var1, List<aCU> var2, Collection<aNH> var3, boolean var4) {
      for (aNH var6 : var3) {
         if (var6 == aNH.INSIDER_NAMETAG_ICON) {
            this.csG.remove(var1);
         } else if (var2 != null) {
            for (aCU var8 : var2) {
               if (var8.brv() == var6) {
                  var8.setDisabled(var4);
               }
            }
         }
      }
   }

   public void bsL() {
      for (Entry var2 : this.ctt.entrySet()) {
         UUID var3 = (UUID)var2.getKey();
         List var4;
         if (db.minecraft.UP().WI().equals(var3)) {
            var4 = this.bsd();
         } else {
            var4 = this.H(var3);
         }

         this.a((UUID)var2.getKey(), var4, (Collection<aNH>)var2.getValue(), false);
      }

      this.csG.clear();
      this.ctt.clear();
   }

   public boolean a(aNH var1, UUID var2) {
      Set var3 = this.ctt.get(var2);
      return var3 == null ? false : var3.contains(var1);
   }

   public aEJ bsM() {
      return this.ctl;
   }

   public aFq bsN() {
      return this.ctm;
   }

   public static String getExtension() {
      return csB ? ".avif" : ".png";
   }

   public void J(UUID var1) {
      if (var1 != null) {
         if (var1.version() == 4) {
            db var2 = db.getInstance();
            if (this.csF.getIfPresent(var1) == null) {
               var2.fH().LP().addPlayer(var1);
            }

            if (var2.fr().is1_8AndUp()) {
               net.badlion.clientcommon.mods.render.bc var3 = var2.getActiveModProfile().getLevelHead();
               if (var3.isEnabled() && var3.beX() && !var2.eY().bsb().containsKey(var1)) {
                  var2.fH().LQ().addPlayer(var1);
               }
            }
         }
      }
   }

   public boolean bsO() {
      return db.getInstance().getWrapper().getPermissions().contains("insider");
   }

   private void aK(List<aCU> var1) {
      var1.sort((var1x, var2) -> Boolean.compare(this.Y(var1x), this.Y(var2)));
   }

   private boolean Y(aCU var1) {
      aNM var2 = this.a(var1.brK());
      if (var2 == null) {
         return false;
      } else {
         aNO var3 = var2.bHA();
         return var3 == null ? false : var3.bHY();
      }
   }

   public boolean Z(aCU var1) {
      aNM var2 = this.a(var1.brK());
      return var2 != null && !var2.bHG() ? true : this.ctu.b(var1, this.registeredCosmetics.get(var1.brK()), -1);
   }

   public void a(aDo var1) {
      for (aCU var3 : var1.buE()) {
         db.getInstance().eY().R(var3);
      }
   }

   public boolean bsP() {
      return this.ctx;
   }

   public void hh(boolean var1) {
      this.ctx = var1;
   }

   public void bsQ() {
      db.jp.l(() -> {
         LOGGER.info("Running cosmetic tests!");
         List var1 = this.bsc().i(aNH.CAPE).stream().limit(500L).collect(Collectors.toList());
         int var2 = Math.min(var1.size(), 10);
         Semaphore var3 = new Semaphore(var2);
         AtomicBoolean var4 = new AtomicBoolean(false);

         try {
            for (int var5 = 0; var5 < var1.size(); var5++) {
               aCU var6 = (aCU)var1.get(var5);
               int var7 = var5 + 1;
               var3.acquire();
               if (var4.get()) {
                  var3.release();
                  break;
               }

               db.jp.l(() -> {
                  try {
                     this.aa(var6);
                     LOGGER.info("Run #" + var7 + " passed!");
                  } catch (Exception var9) {
                     LOGGER.error("Tests failed on run #" + var7 + ": ", var9);
                     var4.set(true);
                  } finally {
                     var3.release();
                  }
               });
            }

            var3.acquire(var2);
            if (!var4.get()) {
               LOGGER.info("All cosmetic tests passed!");
            }
         } catch (InterruptedException var8) {
         }
      });
   }

   private void aa(aCU var1) {
      this.ac(var1);
      Set var2 = this.csI.get(var1.brK());
      this.ad(var1);
      this.j(var2);
      this.ab(var1);
      this.ad(var1);
      this.j(var2);
      this.ad(var1);
      this.ab(var1);
      this.a(var2, var1);
      this.ab(var1);
      this.ab(var1);
      this.a(var2, var1);
      this.ab(var1);
      this.ad(var1);
      this.ac(var1);
      this.ad(var1);
      this.j(var2);
   }

   private void ab(aCU var1) {
      db.jp.c(() -> this.Q(var1));
   }

   private void ac(aCU var1) {
      while (!db.jp.c(() -> this.Q(var1)).get()) {
         Thread.sleep(50L);
      }
   }

   private void bsR() {
      db.jp.c(() -> null).get();

      while (db.jl.bAe()) {
         Thread.sleep(50L);
      }
   }

   private void ad(aCU var1) {
      db.jp.m(() -> this.T(var1));
   }

   private void j(Set<String> var1) {
      this.bsR();

      for (String var3 : var1) {
         if (db.jl.md(var3)) {
            throw new Exception("Texture " + var3 + " is still loaded!");
         }
      }
   }

   private void a(Set<String> var1, aCU var2) {
      this.bsR();

      for (String var4 : var1) {
         if (!db.jl.md(var4)) {
            throw new Exception("Texture " + var4 + " is not loaded!");
         }
      }

      this.ad(var2);
      this.j(var1);
   }
}
