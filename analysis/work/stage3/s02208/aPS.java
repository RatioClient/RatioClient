package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aPS implements Wr {
   private static final Map<Class<? extends avp>, Wk> cWb = new HashMap<>();
   private final axu cWc;
   private final Wk guiType;

   public aPS(axu var1) {
      this.cWc = var1;
      if (cWb.containsKey(var1.getClass())) {
         this.guiType = cWb.get(var1.getClass());
      } else {
         this.guiType = var1 instanceof ayl ? Wk.CONTAINER : Wk.UNKNOWN;
      }
   }

   @Override
   public int getWidth() {
      return this.cWc.l;
   }

   @Override
   public int getHeight() {
      return this.cWc.m;
   }

   @Override
   public Wk afJ() {
      return this.guiType;
   }

   @Override
   public boolean isButtonOccludedByOtherGui(int var1, int var2) {
      return this.cWc.isButtonOccludedByOtherGui(var1, var2);
   }

   @Override
   public boolean afK() {
      return this.cWc instanceof ayo;
   }

   @Override
   public VO afL() {
      if (this.cWc instanceof ayo) {
         du var1 = ((ayo)this.cWc).y;
         if (var1 != null) {
            return new aPy(var1);
         }
      }

      return null;
   }

   @Override
   public int afM() {
      return this.cWc instanceof ayo ? ((ayo)this.cWc).x : 0;
   }

   @Override
   public boolean afN() {
      return this.cWc instanceof ayr;
   }

   @Override
   public boolean afO() {
      return false;
   }

   @Override
   public UZ afP() {
      return this.cWc instanceof ayr ? (UZ)((ayr)this.cWc).h.getBadlionContainer() : null;
   }

   @Override
   public Wq afQ() {
      return this.cWc instanceof aze ? new aPR((aze)this.cWc) : null;
   }

   @Override
   public boolean afR() {
      return this.cWc instanceof ayl;
   }

   public axu bJw() {
      return this.cWc;
   }

   @Override
   public void dp(int var1) {
      if (this.afN()) {
         ayr var2 = (ayr)this.cWc;
         var2.a(var2.h.a(var1), var1, 0, 0);
      }
   }

   @Override
   public void L(int var1, int var2, int var3) {
      if (this.afN()) {
         ayr var4 = (ayr)this.cWc;
         var4.a(var4.h.a(var1), var1, var2, var3);
      }
   }

   @Override
   public Vg bb(int var1, int var2) {
      if (!this.afR()) {
         return null;
      } else {
         ayl var3 = (ayl)this.cWc;
         yg var4 = var3.c(var1, var2);
         return var4 != null && var4.e() ? new aOO(var4.d()) : null;
      }
   }

   @Override
   public Vk afS() {
      if (!(this.cWc instanceof ayl)) {
         return null;
      } else {
         ayl var1 = (ayl)this.cWc;
         return var1.u == null ? null : var1.u.getBadlionSlot();
      }
   }

   @Override
   public void a(int var1, int var2, List<String> var3) {
      this.cWc.a(var3, var1, var2);
   }

   @Override
   public int getGuiLeft() {
      return this.cWc instanceof ayl ? ((ayl)this.cWc).i : -1;
   }

   @Override
   public int afT() {
      return this.cWc instanceof ayl ? ((ayl)this.cWc).r : -1;
   }

   @Override
   public boolean afU() {
      return this.cWc instanceof awv;
   }

   @Override
   public void afV() {
      this.cWc.c();
   }

   @Override
   public void handleKeyPressOnState(aqk var1, char var2, int var3) {
      this.cWc.handleKeyPressOnState(var1, var2, var3);
   }

   @Override
   public void handleMousePressOnState(aqk var1, int var2, int var3, int var4) {
      this.cWc.handleMousePressOnState(var1, var2, var3, var4);
   }

   @Override
   public void setHoveredSlot(int var1) {
      this.cWc.setHoveredSlot(var1);
   }

   @Override
   public boolean afW() {
      return this.cWc instanceof ayl;
   }

   @Override
   public String afX() {
      return null;
   }

   @Override
   public Object afY() {
      return this.cWc;
   }

   @Override
   public int dq(int var1) {
      ayy var2 = (ayy)this.cWc;
      return var2.H.g[var1];
   }

   static {
      cWb.put(aPT.class, Wk.BADLION_OVERLAY);
      cWb.put(awv.class, Wk.CHAT);
      cWb.put(ayq.class, Wk.COMMAND_BLOCK);
      cWb.put(ayj.class, Wk.CONTROLS);
      cWb.put(axa.class, Wk.CREATE_FLAT_WORLD);
      cWb.put(axb.class, Wk.CREATE_WORLD);
      cWb.put(axx.class, Wk.CUSTOMIZE_SKIN);
      cWb.put(axd.class, Wk.CUSTOMIZE_WORLD_SCREEN);
      cWb.put(axh.class, Wk.DISCONNECTED);
      cWb.put(axs.class, Wk.DOWNLOAD_TERRAIN);
      cWb.put(axj.class, Wk.ERROR_SCREEN);
      cWb.put(axq.class, Wk.FLAT_PRESETS);
      cWb.put(axe.class, Wk.GAME_OVER);
      cWb.put(axp.class, Wk.INGAME_MENU);
      cWb.put(azc.class, Wk.INVENTORY);
      cWb.put(ayu.class, Wk.INVENTORY);
      cWb.put(axl.class, Wk.LANGUAGE);
      cWb.put(aya.class, Wk.MAIN_MENU);
      cWb.put(axo.class, Wk.MEMORY_ERROR_SCREEN);
      cWb.put(azh.class, Wk.MULTIPLAYER);
      cWb.put(axn.class, Wk.OPTIONS);
      cWb.put(axt.class, Wk.RENAME_WORLD);
      cWb.put(axi.class, Wk.SCREEN_ADD_SERVER);
      cWb.put(ayo.class, Wk.SCREEN_BOOK);
      cWb.put(axc.class, Wk.SCREEN_CUSTOMIZE_PRESETS);
      cWb.put(axf.class, Wk.SCREEN_DEMO);
      cWb.put(axz.class, Wk.SCREEN_OPTIONS_SOUNDS);
      cWb.put(awr.class, Wk.SCREEN_REALMS_PROXY);
      cWb.put(azo.class, Wk.SCREEN_RESOURCE_PACKS);
      cWb.put(axg.class, Wk.SCREEN_SERVER_LIST);
      cWb.put(axr.class, Wk.SCREEN_WORKING);
      cWb.put(axv.class, Wk.SELECT_WORLD);
      cWb.put(axw.class, Wk.SHARE_TO_LAN);
      cWb.put(axy.class, Wk.SNOOPER);
      cWb.put(ayb.class, Wk.VIDEO_SETTINGS);
      cWb.put(ayc.class, Wk.WIN_GAME);
      cWb.put(awy.class, Wk.YES_NO);
      cWb.put(awu.class, Wk.SCREEN_CHAT_OPTIONS);
      cWb.put(aye.class, Wk.ACHIEVEMENTS);
      cWb.put(ayf.class, Wk.STATS);
      cWb.put(ayl.class, Wk.CONTAINER);
      cWb.put(aze.class, Wk.EDIT_SIGN);
      cWb.put(azy.class, Wk.INGEST_SERVERS);
      cWb.put(azz.class, Wk.STREAM_OPTIONS);
      cWb.put(baa.class, Wk.STREAM_UNAVAILABLE);
      cWb.put(bab.class, Wk.TWITCH_USER_MODE);
      cWb.put(awz.class, Wk.CONNECTING);
      cWb.put(cs.class, Wk.REPLAY_EMPTY_MENU);
      cWb.put(ct.class, Wk.REPLAY_LOADING);
   }
}
