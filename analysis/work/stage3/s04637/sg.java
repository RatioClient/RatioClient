package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class sg extends yM {
   private static final Logger LOGGER = LogManager.getLogger(sg.class);
   private static final DateFormat Hf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
   private static final String MM = LC.b("Loading ...");
   private static final aio MN = new aio();
   private final File MO = new File(db.minecraft.UE(), "replay_recordings/");
   private final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Menu Thread").build());
   private final List<sg.a> MP = new CopyOnWriteArrayList<>();
   private sg.a MQ;
   private boolean MR = false;
   private final zu<?> MS;

   public sg() {
      this.g(yQ.Aj());
      this.aN(true);
      this.aM(true);
      Ab var1 = (Ab)((Ab)new Ab().bT("full-screen-menu-container"))
         .d(
            new zu[]{
               new Ac(LC.b("Replay Viewer")).BV(),
               new zt()
                  .bT("replay-loading-menu-main-container")
                  .d(
                     new zu[]{
                        this.MS = ((Ab)new Ab().bT("replay-loading-menu-center-container")).l(this.aw(true)),
                        ((Ab)new Ab().bT("replay-loading-menu-bottom-container"))
                           .d(
                              new zu[]{
                                 ((AO)new AO(LC.b("Load")).bT("replay-loading-menu-button")).f(new sh(this)),
                                 ((AO)new AO(LC.b("Rename")).bT("replay-loading-menu-button")).f(new si(this)),
                                 ((AO)new AO(LC.b("Delete")).bT("replay-loading-menu-button")).f(new sj(this))
                              }
                           )
                     }
                  )
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
      He.aiN = 200.0F;
   }

   public void wi() {
      sg.a var1 = this.MQ;
      if (var1 != null && !var1.Nf) {
         aio var2 = var1.Na;
         if (var2 != null) {
            LOGGER.info("Loading replay on server {} {}", var2.getServerName(), var2.aCn());
         }

         agV.aAC().clear();
         db.getInstance().fI().zW();
         db.getInstance().fC().q(var1.file);
         this.close();
      } else {
         db.getInstance()
            .fI()
            .a(
               new qk(
                  LC.b("Incompatible Replay"),
                  LC.b(
                     "This replay file's version is not compatible with the current version of Minecraft and/or the mod.{0}",
                     "\n" + (var1 != null ? var1.Ng : LC.b("(unknown reason)"))
                  ),
                  LC.b("Understood"),
                  null,
                  null
               ),
               true
            );
      }
   }

   private void wj() {
      sg.a var1 = this.MQ;
      if (var1 != null) {
         db.getInstance().fI().a(new qp(var1.name, LC.b("Renaming Replay"), LC.b("New Replay Name"), LC.b("Cancel"), LC.b("Rename"), null, new sk(this)), true);
      }
   }

   private void wk() {
      db.getInstance().fI().a(new qk(LC.b("Delete Replay"), LC.b("Are you sure you want to delete the replay?"), LC.b("Yes"), LC.b("No"), new sl(this)), true);
   }

   private void wl() {
      this.MP.clear();
      this.executor.execute(new sm(this));
   }

   private void av(boolean var1) {
      this.MS.rE();
      this.MS.getChildren().clear();
      this.MS.l(this.aw(var1));
      this.MS.k(this);
      this.MS.Bl();
   }

   private Collection<Hj<?>> aw(boolean var1) {
      ArrayList var2 = new ArrayList();
      if (var1) {
         this.wl();
      }

      Collections.sort(this.MP);

      for (sg.a var4 : this.MP) {
         Hj var5 = (Hj)new Hj(var4).f(new sp(this, var4));
         var5.j(new sq(this, var5));
         var2.add(var5);
      }

      return var2;
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Replay").Qr());
   }

   static {
      MN.ec(MM);
   }

   public static class a implements Comparable<sg.a> {
      public File file;
      public final agW MX;
      public String name;
      public BufferedImage MY;
      public WJ MZ;
      public final aio Na;
      public String Nb;
      public String Nc;
      public boolean Nd;
      public boolean Ne;
      public boolean Nf;
      public String Ng;

      public a(File var1, agW var2, String var3) {
         this.file = var1;
         this.MX = var2;
         this.name = var3;
         this.MY = null;
         this.MZ = null;
         if (this.MX == null) {
            this.Na = sg.MN;
            this.Ne = true;
         } else {
            this.Na = var2.aAE().aAJ();
            if (this.Na == null) {
               this.Ne = true;
            }
         }

         this.Nb = sg.MM;
         this.Nc = "";
         this.Nd = true;
      }

      public int a(@NotNull sg.a var1) {
         if (this.Na == null && var1.Na == null) {
            return 0;
         } else if (this.Na == null) {
            return -1;
         } else {
            return var1.Na == null ? -1 : Long.compare(var1.Na.getDate(), this.Na.getDate());
         }
      }
   }
}
