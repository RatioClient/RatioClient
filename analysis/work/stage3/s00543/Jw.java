package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Jw extends IR {
   public Jw() {
      super("Classic");
      this.inputQuad = new Jh(new aCN(Integer.MIN_VALUE));
      this.elementQuad = new Jh(new aCN(1291845632));
      this.containerQuad = new Jh(new aCN(Integer.MIN_VALUE));
      this.footerQuad = new Jh(new aCN(1711276032));
      this.headerQuad = new Jh(new aCN(-1308622848));
      this.backgroundQuad = new Jh(new aCN(-1));
      this.bannerQuad = new Jh(new aCN(-1308622848));
      this.bannerDividerQuad = new Jh(new aCN(-1304609475));
      this.horizontalDividerQuad = new Jh(new aCN(-5592406));
      this.sectionQuad = new Jh(new aCN(-1308622848));
      this.innerHeaderQuad = new Jh(new aCN(Integer.MIN_VALUE));
      this.borderColorQuad = new Jh(new aCN(-1));
      this.outlineData = new Jg(false);
      this.roundingData = new Ji(3.0F);
      this.shadowData = new Jk();
      this.selectedPillsData = new Jh(new aCN(-13948117));
      this.hoverPillsData = new Jh(new aCN(1714105131));
      this.placeholderTextData = new Jm(new aCN(871823094));
      this.textData = new Jm(new aCN(-1), MT.MINECRAFT);
      this.headerTextData = new Jm(new aCN(-1), MT.FJALLA_ONE);
      this.unselectedTextData = new Jm(new aCN(-2130706433));
      this.scrollbarData = new Jj(new aCN(-14671840), new aCN(-4144960), Jj.a.CLASSIC, false);
      WJ var1 = db.jd.dY("blc/textures/gui/icon/classic-background.png");
      this.toggleSwitchData = new Jo(Aw.a.SQUARE, null, var1, new aCN(-1), new aCN(-2130706433), new aCN(-9145228), new aCN(-14826497));
      this.sliderData = new Jl(Iq.b.SQUARE, var1, new aCN(-9145228), new aCN(-1));
      this.dropdownData = new Jb(new aCN(-15461356), new aCN(855638016), new MutableBoolean(true), new aCN(858467115), new Jg());
      this.buttonRenderer = Ja.a.CLASSIC;
      this.primaryButtonData = new Ja(new aCN(-9342607), new aCN(-8023860), new aCN(-1));
      this.keybindData = new Jf(new aCN(-1241513984), new aCN(-592138));
      this.rightClickData = new Ju(new aCN(-1090519040), new aCN(435615478), new aCN(-7368817));
   }
}
