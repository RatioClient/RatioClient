package net.minecraft.client.model;
import mc.*;

public class ModelBed extends bbo {
   private final bct headPiece;
   private final bct footPiece;
   private final bct[] legs = new bct[4];

   public ModelBed() {
      this.t = 64;
      this.u = 64;
      this.headPiece = new bct(this, 0, 0);
      this.headPiece.a(0.0F, 0.0F, 0.0F, 16, 16, 6, 0.0F);
      this.footPiece = new bct(this, 0, 22);
      this.footPiece.a(0.0F, 0.0F, 0.0F, 16, 16, 6, 0.0F);
      this.legs[0] = new bct(this, 50, 0);
      this.legs[1] = new bct(this, 50, 6);
      this.legs[2] = new bct(this, 50, 12);
      this.legs[3] = new bct(this, 50, 18);
      this.legs[0].a(0.0F, 6.0F, -16.0F, 3, 3, 3);
      this.legs[1].a(0.0F, 6.0F, 0.0F, 3, 3, 3);
      this.legs[2].a(-16.0F, 6.0F, -16.0F, 3, 3, 3);
      this.legs[3].a(-16.0F, 6.0F, 0.0F, 3, 3, 3);
      this.legs[0].f = (float) (Math.PI / 2);
      this.legs[1].f = (float) (Math.PI / 2);
      this.legs[2].f = (float) (Math.PI / 2);
      this.legs[3].f = (float) (Math.PI / 2);
      this.legs[0].h = 0.0F;
      this.legs[1].h = (float) (Math.PI / 2);
      this.legs[2].h = (float) (Math.PI * 3.0 / 2.0);
      this.legs[3].h = (float) Math.PI;
   }

   public int getModelVersion() {
      return 51;
   }

   public void render() {
      this.headPiece.a(0.0625F);
      this.footPiece.a(0.0625F);
      this.legs[0].a(0.0625F);
      this.legs[1].a(0.0625F);
      this.legs[2].a(0.0625F);
      this.legs[3].a(0.0625F);
   }

   public void preparePiece(boolean var1) {
      this.headPiece.j = var1;
      this.footPiece.j = !var1;
      this.legs[0].j = !var1;
      this.legs[1].j = var1;
      this.legs[2].j = !var1;
      this.legs[3].j = var1;
   }
}
