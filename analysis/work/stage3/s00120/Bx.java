package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Collections;

public class Bx extends zu<Bx> {
   private final aFw ZQ = new aFw();
   private aCU Cf;
   private aFw.a ZR;
   private WJ ZS;
   private boolean ZT;
   private boolean ZU;
   private boolean ZV;

   public Bx(aCU var1) {
      this.Cf = var1;
      this.ZQ.ho(true);
      this.a(new Kc[]{Kc.RENDER, Kc.TICK});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (this.isRegistered()) {
         db.iW.color(0.0F, 0.0F, 0.0F, 0.0F);
         aNH var2 = this.Cf.brv();
         float var3 = 0.0F;
         if (var2.isHatType()) {
            var3 = 1.0F;
         } else if (var2.equals(aNH.CAPE)) {
            var3 = 0.65F;
         } else if (var2.equals(aNH.BOW)) {
            var3 = 0.35F;
         } else if (var2.equals(aNH.SHIELD) || var2 == aNH.BACK) {
            var3 = 0.35F;
         }

         aFw.a var4;
         if (this.ZR != null) {
            var4 = this.ZR;
         } else {
            var4 = var2 == aNH.BANDANA ? aFw.a.HEAD : aFw.a.NONE;
         }

         float var5 = 0.0F;
         float var6 = 0.0F;
         float var7 = 0.0F;
         float var8 = 1.0F;
         int var9 = this.Cf.bru();
         switch (var2) {
            case HAT:
               var7 = this.aM(var9);
               if (var9 == 186) {
                  var3 = 0.6F;
               }
               break;
            case PLAYER_PET:
            case PET:
               var6 = 0.75F;
               var7 = 1.2F;
               var3 = 2.0F;
               var5 = 10.0F;
               if (var9 == 60) {
                  var6 += 0.35F;
                  var7 += 0.15F;
               }
               break;
            case NOSE:
            case BANDANA:
            case MASK:
            case EYES:
               var7 = 0.7F;
               break;
            case EARS:
               var6 = 0.1F;
               var7 = 0.84F;
               var8 = 0.8F;
               break;
            case NECK:
               var7 = 0.35F;
               break;
            case MOUTH:
               var7 = 0.49F;
               break;
            case WINGS:
               var6 = 0.1F;
               var7 = 0.2F;
               var8 = 0.8F;
               if (xt.Sb) {
                  var5 = -30.0F;
               }
               break;
            case BACK:
               var7 = 0.0F;
               var5 = 220.0F;
               break;
            case SHIELD:
               var7 = 0.0F;
               break;
            case BOW:
               var5 = -180.0F;
               break;
            case TAIL:
               var6 = 0.2F;
               var7 = 0.1F;
               var5 = 220.0F;
               break;
            case ARM_BAND:
               var6 = 0.52F;
               var3 = 2.0F;
         }

         JsonObject var10 = null;
         JsonObject var11 = null;
         aNH var12 = this.Cf.brv();
         if (var12 == aNH.BOW || var12 == aNH.SHIELD) {
            var11 = new JsonObject();
            var11.addProperty("location", "BACK");
            var10 = this.Cf.bry();
            this.Cf.q(var11);
         }

         if (this.ZU) {
            net.badlion.clientcommon.util.cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
         }

         if (this.Cf.brv() != aNH.SPRAY
            && this.Cf.brv() != aNH.EMOTE
            && this.Cf.brv() != aNH.INSIDER_NAMETAG_ICON
            && this.Cf.brv() != aNH.BLC_NAMETAG_ICON
            && this.Cf.brv() != aNH.SUPPORTER_PASS_ICON) {
            db.iW.aev();
            this.ZQ
               .a(
                  Collections.singletonList(this.Cf),
                  var4,
                  this.ZS,
                  false,
                  false,
                  true,
                  false,
                  this.x + this.width * var6,
                  this.y + this.height * var7,
                  this.width * var8,
                  this.height * var8,
                  var3,
                  var5,
                  false
               );
            db.iW.aew();
            if (this.Cf.isLocked() && !this.ZT) {
               JM.anp.r(this.x, this.y, this.width, this.height);
            }
         } else {
            if (db.getInstance().eY().Q(this.Cf)) {
               aNM var13 = db.getInstance().eY().a(this.Cf.bru(), this.Cf.brv());
               db.iW.adZ();
               aCN var14 = this.Cf.getModColor();
               if (var13.bHM() && var14 != null && var14.brj()) {
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.dg(7425);
                  gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.width, var14);
                  db.iW.dg(7424);
               } else {
                  gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.width);
               }
            }

            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (this.ZU) {
            net.badlion.clientcommon.util.cc.bCY();
         }

         if (var11 != null && this.Cf.bry() == var11) {
            this.Cf.q(var10);
         }
      }
   }

   @Override
   public void tick() {
      super.tick();
      this.ZQ.tick();
   }

   @Override
   protected void nR() {
      super.nR();
      if (!this.ZV) {
         this.ZV = true;
         db.jp.b(() -> {
            this.ZV = false;
            if (this.tO) {
               this.CG();
            }
         }, 50L);
      }
   }

   @Override
   public void nQ() {
      super.nQ();
      this.CG();
   }

   private void CG() {
      if (!this.Cf.isActive()) {
         db.getInstance().eY().T(this.Cf);
      }
   }

   public void C(aCU var1) {
      this.Cf = var1;
   }

   public aCU CH() {
      return this.Cf;
   }

   public void a(aFw.a var1) {
      this.ZR = var1;
   }

   public void g(WJ var1) {
      this.ZS = var1;
   }

   private float aM(int var1) {
      switch (var1) {
         case 9:
         case 12:
         case 17:
         case 21:
         case 24:
         case 25:
         case 36:
         case 43:
         case 45:
         case 52:
         case 68:
         case 76:
         case 77:
         case 85:
         case 86:
         case 93:
         case 96:
         case 110:
         case 114:
         case 119:
         case 121:
         case 122:
         case 130:
         case 147:
         case 159:
         case 167:
         case 170:
         case 172:
         case 174:
         case 175:
         case 188:
         case 189:
         case 190:
         case 196:
         case 197:
         case 202:
         case 210:
         case 213:
            return 1.25F;
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 18:
         case 19:
         case 20:
         case 22:
         case 23:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 44:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 53:
         case 54:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 94:
         case 95:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 111:
         case 112:
         case 113:
         case 115:
         case 117:
         case 118:
         case 120:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 169:
         case 173:
         case 176:
         case 177:
         case 178:
         case 179:
         case 180:
         case 181:
         case 182:
         case 183:
         case 184:
         case 185:
         case 186:
         case 187:
         case 191:
         case 192:
         case 193:
         case 194:
         case 195:
         case 198:
         case 199:
         case 200:
         case 201:
         case 203:
         case 204:
         case 205:
         case 206:
         case 207:
         case 208:
         case 209:
         case 212:
         default:
            return 0.98F;
         case 55:
         case 168:
         case 171:
            return 1.35F;
         case 116:
         case 211:
            return 0.85F;
      }
   }

   public aFw CI() {
      return this.ZQ;
   }

   public Bx bM(boolean var1) {
      this.ZT = var1;
      return this;
   }

   public Bx bN(boolean var1) {
      this.ZU = var1;
      return this;
   }
}
