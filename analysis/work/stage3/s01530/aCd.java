package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.main.Launch;

public abstract class aCd {
   protected boolean csa = true;
   protected aBZ csb;
   protected String name;
   protected int csc;
   protected String channel;
   private boolean hidden = false;
   private boolean csd = false;
   private boolean cse = false;
   private final List<aCl> messages = new ArrayList<>();
   private final List<String> csf = new ArrayList<>();

   public aCd(aBZ var1, String var2, String var3) {
      this.csb = var1;
      this.name = var2;
      this.csc = 0;
      this.channel = var3;
   }

   public boolean bpY() {
      return this.csa;
   }

   public aBZ bpZ() {
      return this.csb;
   }

   public void bqa() {
      this.csc = 0;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public String bqb() {
      return this.name;
   }

   public String getChannel() {
      return this.channel;
   }

   public boolean isSelected() {
      return this.equals(db.jF.MI().getSelectedChat());
   }

   public void setHidden(boolean var1) {
      this.hidden = var1;
      if (var1) {
         this.messages.clear();
      }
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public void a(aCl var1, boolean var2) {
      this.messages.add(var1);
      if (!var2 && !var1.getUuid().equals(Launch.BADLION_UUID.toString())) {
         yM var3 = db.getInstance().fI().r(iE.class);
         if (!this.isSelected() || var3 == null) {
            this.csc++;
            if (var3 != null) {
               db.minecraft.q(new aCe(this, var3));
            }

            dE var4 = db.getInstance().fu();
            String var5 = var1.getMessage();
            if (var5.length() > 100) {
               var5 = var5.substring(0, 97) + "...";
            }

            if (this.csb == aBZ.BLC && var4.hP().booleanValue()) {
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(var1.getUsername() + " (" + this.getName() + ")")
                        .lN(var5)
                        .N(UUID.fromString(var1.getUuid()))
                        .e(LC.b("Read"), new aCf(this))
                        .byS()
                  );
            } else if (this.csb == aBZ.BLC_DM && var4.hO().booleanValue()) {
               aCj var6 = (aCj)this;
               db.getInstance().fJ().a(new aHI().lM(this.getName()).lN(var5).N(var6.getUuid()).e(LC.b("Read"), new aCg(this)).byS());
            }
         }

         this.hidden = false;
         if (this.csb == aBZ.BLC_DM) {
            db.jF.c(this);
         }
      }
   }

   public List<aCl> atq() {
      return this.messages;
   }

   public void bqc() {
      this.messages.sort(Comparator.comparingLong(aCl::getDate));
   }

   public int getTabIndex() {
      return 20;
   }

   public boolean bqd() {
      return this.csd || this.cse;
   }

   public void hb(boolean var1) {
      this.csd = false;
      this.cse = var1;
   }

   public void bqe() {
      if (!this.csd && !this.cse) {
         this.csd = true;
         long var1 = this.messages.isEmpty() ? -1L : this.messages.get(0).getDate();
         db.jF.d(this.channel, var1);
      }
   }

   public List<String> bqf() {
      return this.csf;
   }

   public int getNumberOfUnreadMessages() {
      return this.csc;
   }

   public String bqg() {
      return this.messages.size() == 0 ? null : this.messages.get(this.messages.size() - 1).getMessageId();
   }

   private void bqh() {
      yM var1 = db.getInstance().fI().r(iE.class);
      if (var1 == null) {
         if (!(db.minecraft.US() instanceof Ws)) {
            if (db.minecraft.kA() == null) {
               db.minecraft.k(db.jd.abP().u(yc.class));
            } else {
               db.minecraft.k(db.jd.abP().acM());
            }
         }

         var1 = db.getInstance().fI().k(iE.class);
      }

      db.jF.b(this.csb);
      this.csb.setSelectedChat(this);
      if (var1 != null) {
         iE var2 = (iE)var1;
         var2.pF();
         var2.pE();
      }
   }
}
