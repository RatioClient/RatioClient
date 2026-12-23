package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

public class aPr implements VJ {
   private String serverName;
   private String serverIp;
   private String cVj;
   private int version;
   private String cVk;
   private BufferedImage cVl;
   private String cVm;
   private String playerList;
   private boolean cVn;
   private long ahL;
   private boolean cVo;
   private int bacCount;
   private boolean cVp;
   private VJ.a cVq;
   private VJ.b Kg;
   private boolean cVr = false;

   public aPr(
      String var1,
      String var2,
      String var3,
      int var4,
      String var5,
      BufferedImage var6,
      String var7,
      String var8,
      boolean var9,
      long var10,
      boolean var12,
      int var13,
      boolean var14,
      VJ.a var15,
      VJ.b var16
   ) {
      this.serverName = var1;
      this.serverIp = var2;
      this.cVj = var3;
      this.version = var4;
      this.cVk = var5;
      this.cVl = var6;
      this.cVm = var7;
      this.playerList = var8;
      this.cVn = var9;
      this.ahL = var10;
      this.cVo = var12;
      this.bacCount = var13;
      this.cVp = var14;
      this.cVq = var15;
      this.Kg = var16;
   }

   @Override
   public void ec(String var1) {
      this.serverName = var1;
   }

   @Override
   public void ed(String var1) {
      this.serverIp = var1;
   }

   @Override
   public void ee(String var1) {
      this.cVj = var1;
   }

   @Override
   public void i(Xl var1) {
   }

   @Override
   public void setVersion(int var1) {
      this.version = var1;
   }

   @Override
   public void ef(String var1) {
      this.cVk = var1;
   }

   @Override
   public void i(BufferedImage var1) {
      this.cVl = var1;
   }

   @Override
   public void eg(String var1) {
      this.cVm = var1;
   }

   @Override
   public void eh(String var1) {
      this.playerList = var1;
   }

   @Override
   public void dH(boolean var1) {
      this.cVn = var1;
   }

   @Override
   public void o(long var1) {
      this.ahL = var1;
   }

   @Override
   public void dI(boolean var1) {
      this.cVo = var1;
   }

   @Override
   public void cW(int var1) {
      this.bacCount = var1;
   }

   @Override
   public void dJ(boolean var1) {
      this.cVr = var1;
   }

   @Override
   public String getServerName() {
      return this.serverName;
   }

   @Override
   public String Vy() {
      return this.serverIp;
   }

   @Override
   public String adc() {
      return this.cVj;
   }

   @Override
   public Xl add() {
      return null;
   }

   @Override
   public int getVersion() {
      return this.version;
   }

   @Override
   public String ade() {
      return this.cVk;
   }

   @Override
   public BufferedImage adf() {
      return this.cVl;
   }

   @Override
   public String adg() {
      return this.cVm;
   }

   @Override
   public String adh() {
      return this.playerList;
   }

   @Override
   public boolean adi() {
      return this.cVn;
   }

   @Override
   public long adj() {
      return this.ahL;
   }

   @Override
   public boolean adk() {
      return this.cVo;
   }

   @Override
   public int adl() {
      return this.bacCount;
   }

   @Override
   public boolean adm() {
      return this.cVp;
   }

   @Override
   public VJ.a adn() {
      return this.cVq;
   }

   @Override
   public VJ.b ado() {
      return this.Kg;
   }

   @Override
   public void connect() {
      ave var1 = ave.A();
      bde var2 = new bde(this.serverName, this.serverIp, this.cVp);
      var1.a(new awz(new aPT(pJ.class), var1, var2));
   }

   @Override
   public boolean adp() {
      return this.cVr;
   }
}
