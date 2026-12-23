package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public abstract class IR {
   private static final gM<?> DEFAULT_STYLE = new gM();
   public static int CURRENT_STYLE_VERSION = 2;
   protected String name;
   protected int version;
   protected String baseName;
   protected boolean createdOnLite;
   protected transient boolean allowEdit = true;
   protected Jh inputQuad;
   protected Jh elementQuad;
   protected Jh containerQuad;
   protected Jh footerQuad;
   protected Jh headerQuad;
   protected Jh backgroundQuad;
   protected Jh bannerQuad;
   protected Jh bannerDividerQuad;
   protected Jh horizontalDividerQuad;
   protected Jh sectionQuad;
   protected Jh innerHeaderQuad;
   protected Jh borderColorQuad;
   protected Jh subContainerQuad;
   public Jm textData;
   public Jm fancyFont;
   public Jm headerTextData;
   public Jm subHeaderTextData;
   public Jm oldFont;
   public Jm boldFont;
   public Jm placeholderTextData;
   public Jm unselectedTextData;
   public Jm successTextData;
   protected Ja.a buttonRenderer;
   protected Ja primaryButtonData;
   protected Ja secondaryButtonData;
   protected Ja specialButtonData;
   protected Ja deleteButtonData;
   protected Ja downloadButtonData;
   protected Ja insiderButtonData;
   protected Jh selectedPillsData;
   protected Jh hoverPillsData;
   protected Jh incrementData;
   protected Jh decrementData;
   protected Jg outlineData;
   protected Ji roundingData;
   protected Jk shadowData;
   protected Jk dropdownShadowData;
   protected Jk rightClickShadowData;
   protected Jk bannerShadowData;
   protected Jk containerShadowData;
   protected Jk elementShadowData;
   protected Jk headerShadowData1;
   protected Jk headerShadowData2;
   protected Jk footerShadowData1;
   protected Jk footerShadowData2;
   protected Jk footerShadowData3;
   protected Jk footerExtraShadowData;
   protected Jj scrollbarData;
   protected Jn toggleData;
   protected Jo toggleSwitchData;
   protected Jl sliderData;
   protected Jl replaySliderData;
   protected Jb dropdownData;
   protected Jb titleDropDownData;
   protected Jf keybindData;
   protected Je iconData;
   protected aCN chatHoverColor;
   protected Jg chatHoverOutline;
   protected Jp checkboxData;
   protected Jq colorPickerData;
   protected Jr inputFieldData;
   protected Jr titleInputFieldData;
   protected Jt paginationData;
   protected Ju rightClickData;
   public Jv tooltipData;
   protected aCN textSelection;
   protected aCN folderColor;
   protected MutableBoolean enableBackdrop;
   protected aCN backdropColor;
   protected aCN popupBackdropColor;
   protected aCN headerOneColor;
   protected aCN newItemsColor;
   protected aCN dividerColor;
   protected aCN mainHeaderColor;
   protected aCN subHeaderColor;
   protected aCN bulletColor;
   protected Jh altQuad;
   protected Jh altHover;
   protected Ji altRounding;
   protected Jg altOutline;
   protected Jk altShadow;
   protected Ja altSpecialButton;
   protected Ja altButton;
   protected aCN backgroundColor;
   protected aCN titleColor;
   protected aCN subTitleColor;
   protected aCN subTitle2Color;
   protected Jr inputColor;
   protected Jj newScrollbar;
   protected aCN defaultDividerColor;
   protected transient Map<String, gM<?>> classes = new HashMap<>();
   protected transient aCN noColor = new aCN(0);
   public transient Jm subTitleLogoTextData;
   public transient Jm logoTextData;
   public transient Jm logoLargeTextData;
   public transient Jm logoXLargeTextData;
   public transient Jm logoXXLargeTextData;
   public transient Jm xxSmallTextData;
   public transient Jm xSmallTextData;
   public transient Jm smallTextData;
   public transient Jm defaultTextData;
   public transient Jm subTitleTextData;
   public transient Jm titleTextData;
   public transient Jm invertedTextData;
   public transient Jm minecraftTextData;
   public transient Jm descriptionTextData;
   protected transient aCN secondaryFontColor;
   public transient aCN backgroundLightColor;
   public transient aCN backgroundMediumColor;
   public transient aCN backgroundDarkColor;
   public transient aCN backgroundSuperDarkColor;
   public transient aCN backgroundExtremeDarkColor;
   public transient aCN notificationColor;
   protected transient aCN backgroundOpacityColor;
   protected transient aCN insiderColor;
   protected transient aCN containerLightColor;
   protected transient aCN normalTextColor;
   protected transient aCN secondaryTextColor;
   protected transient aCN secondaryHoverTextColor;
   protected transient aCN warningTextColor;
   protected aCN activeTabColor = new aCN(-14826497);
   protected aCN activeTabHoverColor = new aCN(-13580033);
   protected transient aCN normalTabColor;
   protected transient aCN normalTabHoverColor;
   protected transient aCN normalButtonColor;
   protected transient aCN normalButtonHoverColor;
   protected transient aCN mediumButtonColor;
   protected transient aCN mediumButtonHoverColor;
   protected transient aCN disabledButtonColor;
   protected transient aCN disabledButtonHoverColor;
   protected transient aCN grayButtonColor;
   protected transient aCN grayButtonHoverColor;
   protected transient aCN popupBackgroundColor;
   protected transient aCN popupHeaderColor;
   protected transient aCN favoriteColor;
   protected aCN scrollbarColor = new aCN(-14826497);
   protected aCN selectedOutlineColor = new aCN(-14826497);
   protected aCN switchColor = new aCN(-14826497);
   protected aCN toggleElementColor = new aCN(-14826497);
   protected aCN toggleElementHoverColor = new aCN(-1877097473);
   protected aCN sliderColor = new aCN(-14826497);
   protected transient Ji normalRoundingData;
   protected transient Ji noRoundingData;
   protected transient Ji topRoundingData;
   protected transient Ji bottomRoundingData;
   protected transient Ji leftRoundingData;
   protected transient Ji rightRoundingData;
   public transient aCN outlineColor;
   public transient aCN darkOutlineColor;
   public transient Jg squareOutline;
   public transient Jg normalOutline;
   public transient Jg thickOutline;
   public transient Jg darkOutline;
   public transient Jg selectedOutline;
   public transient Jg disabledOutline;
   public transient Jg mediumOutline;
   public transient Jg topOutline;
   public transient Jg bottomOutline;
   public transient Jg leftOutline;
   public transient Jg rightOutline;
   public transient Jg headerOutline;
   public transient Jg noOutline;
   public transient aCN dropdownColor;
   public transient aCN dropdownSubColor;
   public transient aCN dropdownHoverColor;
   protected transient aCN h1Color;
   protected transient aCN h2Color;
   protected transient Jk normalShadowData;

   public IR(String var1) {
      this.name = var1;
      this.version = CURRENT_STYLE_VERSION;
      this.Hy().GH();
   }

   public void GH() {
      this.h(this);
   }

   public void h(IR var1) {
      var1.inputQuad = new Jh();
      var1.elementQuad = new Jh();
      var1.containerQuad = new Jh();
      var1.footerQuad = new Jh();
      var1.subContainerQuad = new Jh();
      var1.textData = new Jm(new aCN(-16777216));
      var1.headerTextData = new Jm(new aCN(-1), MT.FJALLA_ONE);
      var1.fancyFont = new Jm(new aCN(-1), MT.OPEN_SANS_SEMIBOLD);
      var1.oldFont = new Jm(new aCN(-1), MT.MINECRAFT);
      var1.boldFont = new Jm(new aCN(-1), MT.OPEN_SANS_BOLD);
      var1.headerTextData = new Jm(new aCN(-57312), MT.FJALLA_ONE);
      var1.placeholderTextData = new Jm(new aCN(855638016));
      var1.unselectedTextData = new Jm(new aCN(Integer.MIN_VALUE));
      var1.successTextData = new Jm(new aCN(-16725194));
      var1.buttonRenderer = Ja.a.DEFAULT;
      var1.primaryButtonData = new Ja(new aCN(-5853767), new aCN(-4668458), new aCN(-1));
      var1.secondaryButtonData = new Ja(new aCN(-5853767), new aCN(-4668458), new aCN(-1));
      var1.specialButtonData = new Ja(new aCN(-14826497), new aCN(-12400906), new aCN(-1));
      var1.deleteButtonData = new Ja(new aCN(-50373), new aCN(-45233), new aCN(-1));
      var1.downloadButtonData = new Ja(new aCN(-80570), new aCN(-12183), new aCN(-1));
      var1.insiderButtonData = new Ja(new aCN(-741078), new aCN(-16051), new aCN(-1));
      var1.incrementData = new Jh(new aCN(-10986655));
      var1.decrementData = new Jh(new aCN(-5853767));
      var1.outlineData = new Jg();
      var1.roundingData = new Ji();
      var1.shadowData = new Jk();
      var1.rightClickShadowData = new Jk();
      var1.dropdownShadowData = new Jk();
      var1.bannerShadowData = new Jk();
      var1.containerShadowData = new Jk();
      var1.elementShadowData = new Jk();
      var1.headerShadowData1 = new Jk();
      var1.headerShadowData2 = new Jk();
      var1.footerShadowData1 = new Jk();
      var1.footerShadowData2 = new Jk();
      var1.footerShadowData3 = new Jk();
      var1.footerExtraShadowData = new Jk();
      var1.toggleData = new Jn(
         new aCN(),
         new aCN(1627389951),
         var1.toggleElementColor,
         var1.toggleElementHoverColor,
         new aCN(0),
         var1.toggleElementColor,
         new aCN(-12526528),
         new aCN(-2342848)
      );
      var1.toggleSwitchData = new Jo(Aw.a.ROUNDED, null, null, new aCN(-1), new aCN(-2130706433), new aCN(-12039603), var1.switchColor);
      var1.scrollbarData = new Jj(new aCN(-4999748), new aCN(-1578773), Jj.a.DEFAULT);
      var1.sliderData = new Jl(Iq.b.ROUNDED, null, new aCN(-9275779), new aCN(-1), var1.sliderColor);
      var1.replaySliderData = new Jl(Iq.b.ROUNDED, null, new aCN(-14737633), new aCN(-1));
      var1.dropdownData = new Jb(new aCN(-10066330), new aCN(-5853767), new MutableBoolean(true), new aCN(-6710887), new Jg());
      var1.titleDropDownData = new Jb(new aCN(-10066330), new aCN(-5853767), new MutableBoolean(true), new aCN(-6710887), new Jg(true, 1.0F, new aCN(-1), 5.0F));
      var1.iconData = new Je(new aCN(-1), new aCN(-14826497));
      var1.chatHoverColor = new aCN(-16777216);
      var1.chatHoverOutline = new Jg(1.0F, new aCN(-1));
      var1.textSelection = new aCN(-2147450881);
      var1.folderColor = new aCN(-9136);
      var1.enableBackdrop = new MutableBoolean(false);
      var1.backdropColor = new aCN(Integer.MIN_VALUE);
      var1.popupBackdropColor = new aCN(-1728053248);
      var1.headerOneColor = new aCN(-14826497);
      var1.newItemsColor = new aCN(-6998539);
      var1.dividerColor = new aCN(-8552311);
      var1.checkboxData = new Jp();
      var1.colorPickerData = new Jq();
      var1.inputFieldData = new Jr();
      var1.titleInputFieldData = new Jr();
      var1.paginationData = new Jt();
      var1.tooltipData = new Jv(new aCN(-15790321), new Ji(4.0F), new Jg(1.0F, new aCN(-9275779), 4.0F));
      var1.mainHeaderColor = new aCN(-741078);
      var1.subTitleColor = new aCN(-14826497);
      var1.bulletColor = new aCN(-14826497);
      var1.altQuad = new Jh(new aCN(1342177280));
      var1.altHover = new Jh(new aCN(1358954495));
      var1.altRounding = new Ji(false, 0.0F);
      var1.altOutline = new Jg(true, 1.0F, new aCN(1090519039));
      var1.altShadow = new Jk(true, 1.0F, 1.0F, new aCN(1610612736), 10.0F);
      var1.altSpecialButton = new Ja(new aCN(1344127999), new aCN(1346553590), new aCN(-1));
      var1.altButton = new Ja(new aCN(1353100729), new aCN(1354286038), new aCN(-1));
      var1.backgroundColor = new aCN(856624911);
      var1.titleColor = new aCN(1712262927);
      var1.subTitleColor = new aCN(1292832527);
      var1.subTitle2Color = new aCN(856624911);
      var1.inputColor = new Jr(new aCN(856624911), new aCN(-1), new aCN(-855638017), new aCN(-1), new Jg(1.0F, new aCN(872415231), 5.0F));
      var1.newScrollbar = new Jj(new aCN(856624911), new aCN(-14826497), Jj.a.DEFAULT, new Jg(1.0F, new aCN(872415231), 5.0F));
      var1.defaultDividerColor = new aCN(872415231);
      var1.subTitleLogoTextData = new Jm(new aCN(-1), MT.FJALLA_ONE, IR.a.alN);
      var1.logoTextData = new Jm(new aCN(-1), MT.FJALLA_ONE, IR.a.TITLE);
      var1.logoLargeTextData = new Jm(new aCN(-1), MT.FJALLA_ONE, IR.a.alO);
      var1.logoXLargeTextData = new Jm(new aCN(-1), MT.FJALLA_ONE, IR.a.alP);
      var1.logoXXLargeTextData = new Jm(new aCN(-1), MT.FJALLA_ONE, IR.a.alQ);
      var1.xxSmallTextData = new Jm(IR.a.alK);
      var1.xSmallTextData = new Jm(IR.a.alL);
      var1.smallTextData = new Jm(IR.a.SMALL);
      var1.defaultTextData = new Jm(IR.a.NORMAL);
      var1.subTitleTextData = new Jm(IR.a.alN);
      var1.titleTextData = new Jm(IR.a.TITLE);
      var1.invertedTextData = new Jm(IR.a.NORMAL, new aCN(-16777216));
      var1.minecraftTextData = new Jm(IR.a.alL).Jk();
      var1.descriptionTextData = new Jm(new aCN(1895825407), IR.a.alL);
      var1.subHeaderTextData = new Jm(IR.a.SMALL, MT.OPEN_SANS_REGULAR);
      var1.secondaryFontColor = new aCN(-2131298570);
      var1.backgroundLightColor = new aCN(856624911);
      var1.backgroundMediumColor = new aCN(1292832527);
      var1.backgroundDarkColor = new aCN(1712262927);
      var1.backgroundSuperDarkColor = new aCN(-2146496753);
      var1.backgroundExtremeDarkColor = new aCN(-435220721);
      var1.notificationColor = new aCN(-15790321);
      var1.backgroundOpacityColor = new aCN(-15790321);
      var1.insiderColor = new aCN(-741078);
      var1.containerLightColor = new aCN(856624911);
      var1.normalTextColor = new aCN(-1);
      var1.secondaryTextColor = new aCN(-2130706433);
      var1.secondaryHoverTextColor = new aCN(-2136298838);
      var1.warningTextColor = new aCN(-52429);
      var1.normalTabColor = new aCN(856624911);
      var1.normalTabHoverColor = new aCN(872415231);
      var1.normalButtonColor = new aCN(856624911);
      var1.normalButtonHoverColor = new aCN(872415231);
      var1.mediumButtonColor = new aCN(1712262927);
      var1.mediumButtonHoverColor = new aCN(1728053247);
      var1.disabledButtonColor = new aCN(-2342848);
      var1.disabledButtonHoverColor = new aCN(-39065);
      var1.grayButtonColor = new aCN(864059520);
      var1.grayButtonHoverColor = new aCN(865112208);
      var1.popupBackgroundColor = new aCN(-14737633);
      var1.popupHeaderColor = new aCN(-15461356);
      var1.favoriteColor = new aCN(-1);
      var1.normalRoundingData = new Ji(5.0F);
      var1.noRoundingData = new Ji();
      var1.topRoundingData = new Ji(5.0F, true, true, false, false);
      var1.bottomRoundingData = new Ji(5.0F, false, false, true, true);
      var1.leftRoundingData = new Ji(5.0F, true, false, true, false);
      var1.rightRoundingData = new Ji(5.0F, false, true, false, true);
      var1.outlineColor = new aCN(872415231);
      var1.darkOutlineColor = new aCN(855638016);
      var1.squareOutline = new Jg(1.0F, var1.outlineColor, 0.0F);
      var1.normalOutline = new Jg(1.0F, var1.outlineColor, 5.0F);
      var1.darkOutline = new Jg(1.0F, var1.darkOutlineColor, 5.0F);
      var1.thickOutline = new Jg(2.0F, var1.outlineColor, 5.0F);
      var1.selectedOutline = new Jg(3.0F, var1.selectedOutlineColor, 5.0F);
      var1.disabledOutline = new Jg(1.0F, new aCN(-2342848), 5.0F);
      var1.mediumOutline = new Jg(1.0F, new aCN(1728053247), 5.0F);
      var1.topOutline = new Jg(true, 1.0F, var1.outlineColor, new aCN(0), new aCN(0), new aCN(0));
      var1.bottomOutline = new Jg(true, 1.0F, new aCN(0), new aCN(0), var1.outlineColor, new aCN(0));
      var1.leftOutline = new Jg(true, 1.0F, new aCN(0), new aCN(0), new aCN(0), var1.outlineColor);
      var1.rightOutline = new Jg(true, 1.0F, new aCN(0), var1.outlineColor, new aCN(0), new aCN(0));
      var1.headerOutline = new Jg(true, 1.0F, new aCN(0), var1.outlineColor, new aCN(0), new aCN(0));
      var1.noOutline = new Jg();
      var1.dropdownColor = new aCN(-2146496753);
      var1.dropdownSubColor = new aCN(-15790321);
      var1.dropdownHoverColor = new aCN(-14408668);
      var1.h1Color = new aCN(-14826497);
      var1.h2Color = new aCN(-741078);
      var1.normalShadowData = new Jk(true, 0.0F, 5.0F, new aCN(1342177280), 7.0F);
      var1.noColor = new aCN(0);
   }

   public IR GI() {
      if (this.classes == null) {
         this.classes = new HashMap<>();
      }

      this.classes.put("button", new gM<gM<gM<?>>>().a(this.normalButtonColor).b(this.normalButtonHoverColor));
      this.classes.put("confirm-button", new gM<gM<gM<gM<?>>>>().a(this.noColor).b(this.noColor).a(this.noOutline));
      this.classes
         .put("confirm-icon", new gM<gM<gM<gM<gM<?>>>>>().a(new aCN(-1)).b(new aCN(-1862270977)).c(this.disabledButtonColor).d(this.disabledButtonHoverColor));
      this.classes.put("tab", new gM<gM<gM<gM<gM<?>>>>>().a(this.normalTabColor).b(this.normalTabHoverColor).a(this.normalOutline).a(this.normalRoundingData));
      this.classes.put("tab-active", new gM<gM<gM<gM<?>>>>().a(this.activeTabColor).b(this.activeTabHoverColor).a(new Jm(this.normalTextColor)));
      this.classes.put("default-outline", new gM<gM<?>>().a(this.normalOutline));
      this.classes.put("no-outline", new gM<gM<?>>().a(this.noOutline));
      this.classes.put("white-color", new gM<gM<?>>().a(new aCN(-1)));
      this.classes.put("red-color", new gM<gM<?>>().a(new aCN(-65536)));
      this.classes.put("default-rounding", new gM<gM<?>>().a(this.normalRoundingData));
      this.classes.put("no-rounding", new gM<gM<?>>().a(this.noRoundingData));
      this.classes.put("hover-only", new gM<gM<?>>().b(this.normalButtonHoverColor));
      this.classes.put("checkbox", new gM<gM<?>>().a(new aCN(1712262927)));
      this.classes.put("unfocused-text", new gM<gM<?>>().b(new Jm(IR.a.NORMAL, new aCN(-2130706433))));
      this.classes
         .put(
            "keybind", new gM<gM<gM<gM<gM<?>>>>>().a(this.backgroundDarkColor).b(this.normalButtonHoverColor).a(this.normalOutline).a(this.normalRoundingData)
         );
      this.classes
         .put(
            "input-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new aCN(1611599631))
               .a(this.normalOutline)
               .a(this.roundingData)
         );
      this.classes
         .put(
            "input-field",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(IR.b.DOUBLE)).L(0.8F).a(new Kg()).oc().R(IR.b.alR).P(IR.b.alR).a(Ah.a.ZERO, Ah.a.HALF)
         );
      this.classes.put("toggle-switch", new gM<gM<?>>().a(this.toggleSwitchData));
      this.classes.put("transparent-text-button-btn", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes.put("transparent-text-button-text", new gM<gM<gM<gM<?>>>>().a(Ah.a.HALF, Ah.a.HALF).oA().oc());
      this.classes
         .put(
            "transparent-icon-button-btn",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(this.normalRoundingData).p(30.0F, 30.0F)
         );
      this.classes.put("transparent-icon-button-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("transparent-icon-text-button-btn-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().P(IR.b.NORMAL));
      this.classes.put("transparent-input-field", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline));
      this.classes
         .put(
            "transparent-input-field-input",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Kg(), new Ko(1.0F)).t(IR.b.NONE, IR.b.NORMAL).a(Ah.a.ZERO, Ah.a.HALF).a(this.defaultTextData)
         );
      this.classes
         .put(
            "transparent-count-field-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ONE, Ah.a.HALF).p(IR.d.b.alO, IR.d.b.alO).P(IR.b.alR).oc()
         );
      this.classes
         .put(
            "transparent-password-field-menu-eye", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).P(IR.b.NORMAL).oc().b(this.activeTabHoverColor)
         );
      this.classes.put("transparent-browse-file-field", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("transparent-browse-file-field-input", new gM<gM<gM<gM<?>>>>().a(new Kg()).L(1.0F).P(IR.b.NORMAL));
      this.classes.put("transparent-browse-file-field-browse", new gM<gM<gM<?>>>().M(100.0F).L(1.0F));
      this.classes
         .put(
            "transparent-search-field",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Ji(4.0F)).a(this.normalOutline)
         );
      this.classes
         .put(
            "transparent-search-field-input",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Kg(), new Ko(1.0F)).t(IR.b.NONE, IR.b.NORMAL).a(Ah.a.ZERO, Ah.a.HALF).a(this.defaultTextData)
         );
      this.classes.put("transparent-search-field-icon", new gM<gM<gM<gM<gM<?>>>>>().p(18.0F, 18.0F).nX().R(IR.b.NORMAL).a(new aCN(-2130772226)));
      this.classes
         .put(
            "lite-transparent-search-field-input",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Kg(), new Ko(1.0F)).t(IR.b.NONE, IR.b.NORMAL).a(Ah.a.ZERO, Ah.a.HALF).a(new Jm(IR.a.NORMAL, MT.ROBOTO_LIGHT))
         );
      this.classes
         .put(
            "transparent-text-keybind-element",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.alR, IR.c.alR)
               .p(100.0F, IR.d.a.alW)
         );
      this.classes.put("transparent-text-keybind-element-text", new gM<gM<gM<?>>>().i(IR.b.alR, IR.b.alR, IR.b.NONE, IR.b.NONE).oA());
      this.classes
         .put(
            "transparent-text-keybind-element-input",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().M(62.0F).L(1.0F).ob().a(this.backgroundDarkColor).b(this.mediumButtonHoverColor)
         );
      this.classes.put("transparent-select-button-selected", new gM<gM<?>>().a(this.selectedOutline));
      this.classes.put("transparent-slider", new gM<gM<?>>().a(this.normalOutline));
      this.classes
         .put(
            "lite-transparent-slider",
            new gM<gM<gM<gM<?>>>>()
               .a(new Jl(Iq.b.ROUNDED, null, this.backgroundDarkColor, new aCN(), this.sliderColor))
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("logo", new gM<gM<gM<gM<?>>>>().p(250.0F, 50.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).oc());
      this.classes.put("logo-icon", new gM<gM<gM<gM<?>>>>().o(0.2F, 1.0F).P(IR.b.NORMAL).oc());
      this.classes.put("logo-text", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.logoTextData).a(Ah.a.HALF).a(new Kg()).L(1.0F).oA().oc());
      this.classes
         .put("exit-btn", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(this.normalOutline).a(this.normalRoundingData));
      this.classes.put("hover-tooltip", new gM<gM<gM<gM<gM<?>>>>>().v(4.0F, 8.0F).a(this.tooltipData.Ic()).a(this.tooltipData.oe()).a(this.tooltipData.op()));
      this.classes.put("hover-tooltip-icon", new gM<gM<?>>().p(20.0F, 20.0F));
      this.classes
         .put(
            "hover-text-tooltip",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "modoption-hover-text-tooltip",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 1.0F, 460.0F, Float.MAX_VALUE)
         );
      this.classes.put("hover-text-tooltip-text", new gM<gM<gM<?>>>().a(Ah.a.HALF).oA());
      this.classes.put("modoption-hover-text-tooltip-text", new gM<gM<gM<?>>>().a(Ah.a.HALF).aa(460.0F));
      this.classes.put("page-element", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("page-element-content", new gM<gM<?>>().o(1.0F, 0.9F));
      this.classes.put("page-element-navigation", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 0.1F));
      this.classes.put("page-element-navigation-element", new gM<gM<gM<?>>>().p(200.0F, 28.0F).oc());
      this.classes.put("page-navigation", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("page-button-element-page", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("page-button-element-icon", new gM<gM<gM<?>>>().o(0.8F, 0.8F).nX());
      this.classes.put("page-button-element-unclickable", new gM<gM<?>>().a(new aCN(-8355712)));
      this.classes.put("page-button-element-clickable", new gM<gM<?>>().a(new aCN(-1)));
      this.classes.put("page-button-element-prev", new gM<gM<gM<gM<gM<?>>>>>().a(this.normalOutline).a(new Ji(true, false, true, false)).L(1.0F).a(new Kg()));
      this.classes.put("page-button-element-next", new gM<gM<gM<gM<gM<?>>>>>().a(this.normalOutline).a(new Ji(false, true, false, true)).L(1.0F).a(new Kg()));
      this.classes.put("page-button-element", new gM<gM<gM<gM<gM<?>>>>>().a(this.squareOutline).a(new Ji(false)).L(1.0F).a(new Kg()));
      this.classes.put("page-button-element-selected", new gM<gM<?>>().a(new Jm(this.activeTabColor)));
      this.classes.put("page-button-element-blocked", new gM<gM<?>>().a(new Jm(this.secondaryTextColor)));
      this.classes.put("image-carousel", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("image-carousel-top", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 0.25F));
      this.classes.put("image-carousel-middle", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).o(1.0F, 0.5F));
      this.classes.put("image-carousel-middle-navigation", new gM<gM<gM<gM<?>>>>().p(35.0F, 35.0F).oc().R(20.0F));
      this.classes.put("image-carousel-middle-navigation-left", new gM<gM<?>>().R(20.0F));
      this.classes.put("image-carousel-middle-navigation-right", new gM<gM<?>>().P(20.0F));
      this.classes.put("image-carousel-bottom", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 0.25F));
      this.classes
         .put(
            "image-carousel-bottom-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(47.0F, 28.0F)
               .nY()
               .Q(15.0F)
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("image-carousel-bottom-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).p(47.0F, 28.0F).a(Ah.a.HALF).oc());
      this.classes.put("exit-btn-icon", new gM<gM<gM<gM<gM<?>>>>>().p(18.0F, 18.0F).R(3.0F).P(2.0F).oc());
      this.classes
         .put(
            "dropdown",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.dropdownColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "lite-dropdown-open",
            new gM<gM<gM<?>>>()
               .a(new Ji(5.0F, true, true, false, false))
               .a(new Jg(true, 1.0F, 0.0F, this.outlineColor, this.outlineColor, this.noColor, this.outlineColor, 5.0F, 5.0F, 0.0F, 0.0F))
         );
      this.classes
         .put(
            "dropdown-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg(), new Kg()).t(0.0F, IR.b.NORMAL).a(this.xxSmallTextData).a(Ah.a.ZERO, Ah.a.HALF).P(true)
         );
      this.classes.put("lite-dropdown-title", new gM<gM<?>>().a(this.xSmallTextData));
      this.classes.put("dropdown-icon", new gM<gM<gM<gM<?>>>>().p(14.0F, 8.0F).t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put(
            "dropdown-sub",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(this.dropdownSubColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .K(false)
               .L(false)
         );
      this.classes
         .put(
            "lite-dropdown-sub",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F, false, false, true, true))
               .a(new Jg(true, 1.0F, 0.0F, this.noColor, this.outlineColor, this.outlineColor, this.outlineColor, 0.0F, 0.0F, 5.0F, 5.0F))
               .K(false)
               .L(false)
         );
      this.classes
         .put(
            "dropdown-segment",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new aCN(0))
               .b(this.dropdownHoverColor)
               .M(true)
               .a(new Ji(false))
               .a(new Jg(true, 1.0F, new aCN(0), new aCN(0), new aCN(452984831), new aCN(0)))
         );
      this.classes
         .put(
            "lite-dropdown-segment",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new aCN(2105376))
               .b(this.backgroundDarkColor)
               .a(this.noRoundingData)
               .a(this.noOutline)
         );
      this.classes.put("lite-select-dropdown-segment", new gM<gM<?>>().c(this.selectedOutlineColor));
      this.classes.put("dropdown-segment-top", new gM<gM<?>>().a(this.topRoundingData));
      this.classes.put("dropdown-segment-bottom", new gM<gM<gM<?>>>().a(this.bottomRoundingData).a(new Jg(false)));
      this.classes.put("lite-dropdown-segment-bottom", new gM<gM<?>>().a(this.bottomRoundingData));
      this.classes.put("dropdown-segment-icon", new gM<gM<gM<gM<?>>>>().p(20.0F, 20.0F).oc().R(8.0F));
      this.classes.put("lite-dropdown-segment-icon", new gM<gM<gM<gM<?>>>>().p(20.0F, 20.0F).oc().R(8.0F));
      this.classes.put("dropdown-segment-text", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put("lite-dropdown-segment-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.xSmallTextData).a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put(
            "dropdown-segment-text-highlight",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.NORMAL).oc().a(this.descriptionTextData)
         );
      this.classes.put("dropdown-segment-btn", new gM<gM<gM<gM<gM<?>>>>>().p(50.0F, 20.0F).ob().P(IR.b.NORMAL).oc());
      this.classes.put("account-dropdown-segment", new gM<gM<?>>().b(this.normalButtonHoverColor));
      this.classes.put("account-dropdown-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes.put("account-dropdown-head", new gM<gM<gM<gM<?>>>>().p(48.0F, 48.0F).a(this.normalRoundingData).oc());
      this.classes.put("account-dropdown-small-head", new gM<gM<gM<gM<gM<?>>>>>().p(32.0F, 32.0F).R(IR.b.NORMAL).a(this.normalRoundingData).oc());
      this.classes.put("account-dropdown-delete-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("account-dropdown-delete-btn-icon", new gM<gM<?>>().p(12.0F, 12.0F));
      this.classes
         .put(
            "account-dropdown-add",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(new Ji(false))
               .a(this.normalOutline)
               .R(10.0F)
               .P(IR.b.NORMAL)
               .oc()
               .p(30.0F, 30.0F)
         );
      this.classes.put("account-dropdown-add-plus", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).a(Ah.a.HALF, Ah.a.HALF).o(1.0F, 1.0F));
      this.classes
         .put(
            "account-dropdown-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg(), new Kg()).t(0.0F, IR.b.NORMAL).a(this.xSmallTextData).a(Ah.a.ZERO, Ah.a.HALF).P(true)
         );
      this.classes.put("account-dropdown-add-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(this.activeTabColor)).a(Ah.a.ZERO, Ah.a.HALF).nX().oA());
      this.classes.put("account-dropdown-segment-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(Ah.a.ZERO, Ah.a.HALF).P(true).a(new Kg()).t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put(
            "lite-account-dropdown-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg(), new Kg()).t(0.0F, IR.b.NORMAL).a(this.subHeaderTextData).a(Ah.a.ZERO, Ah.a.HALF).P(true)
         );
      this.classes
         .put(
            "lite-account-dropdown-add-text",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(this.activeTabColor, MT.ROBOTO_REGULAR, IR.a.SMALL)).a(Ah.a.ZERO, Ah.a.HALF).oc().oA()
         );
      this.classes
         .put(
            "lite-account-dropdown-segment-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.subHeaderTextData).a(Ah.a.ZERO, Ah.a.HALF).P(true).a(new Kg()).t(0.0F, IR.b.NORMAL).oc()
         );
      this.classes.put("lite-swipe", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(240.0F, IR.d.c.NORMAL));
      this.classes.put("lite-swipe-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).a(this.noColor).a(this.noOutline));
      this.classes.put("lite-swipe-btn-icon", new gM<gM<?>>().p(IR.d.b.alL, IR.d.b.alL));
      this.classes
         .put(
            "lite-swipe-content-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)).a(new Kg()).N(IR.d.c.NORMAL)
         );
      this.classes
         .put("lite-swipe-content-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.xSmallTextData).a(Ah.a.HALF, Ah.a.ONE).a(new Kg()).N(IR.d.c.SMALL).od());
      this.classes
         .put("lite-swipe-index-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).N(IR.d.b.alL));
      this.classes.put("lite-swipe-index-tab", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(4.0F).t(0.0F, 2.0F).a(new Ji(2.0F)));
      this.classes
         .put(
            "file-navigation-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(568.0F, 36.0F, 568.0F, 500.0F)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("file-navigation-folder-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).P(IR.b.alR).oc());
      this.classes
         .put(
            "file-navigation-folder-entry-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 28.0F, 550.0F, 28.0F).t(IR.b.NONE, IR.b.alR)
         );
      this.classes.put("file-navigation-folder-entry-name", new gM<gM<gM<gM<?>>>>().a(Ah.a.ZERO, Ah.a.HALF).oc().oA());
      this.classes.put("lite-file-navigation-folder-entry-name", new gM<gM<gM<gM<gM<?>>>>>().a(this.subHeaderTextData).a(Ah.a.ZERO, Ah.a.HALF).oc().oA());
      this.classes.put("file-navigation-folder-entry-right-arrow", new gM<gM<gM<gM<?>>>>().p(14.0F, 8.0F).oc().R(IR.b.NORMAL));
      this.classes.put("file-navigation-folder-right-click-icon", new gM<gM<gM<?>>>().p(IR.d.b.SMALL, IR.d.b.SMALL).oc());
      this.classes.put("file-navigation-folder-right-click-text", new gM<gM<gM<gM<gM<?>>>>>().R(IR.b.alR).aa(420.0F).P(true).oc());
      this.classes.put("color-picker", new gM<gM<?>>().a(new Jg(true, 1.0F, new aCN(-1), 2.0F)));
      this.classes.put("color-picker-sb", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(410.0F, 330.0F));
      this.classes.put("color-picker-sb-extra", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(410.0F, 365.0F));
      this.classes.put("color-picker-sb-gradient", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(410.0F, 410.0F));
      this.classes
         .put("color-picker-sb-gradient-extra", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(410.0F, 450.0F));
      this.classes
         .put(
            "color-picker-popup",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new aCN(-435220721))
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .o(1.0F, 1.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("color-picker-popup-top", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes
         .put(
            "color-picker-popup-color-gradient-buttons",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(394.0F).N(40.0F).Q(IR.b.NORMAL)
         );
      this.classes
         .put("color-picker-gradient-button", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.normalTabColor).b(this.normalTabHoverColor).K(0.485F).L(0.9F).nX());
      this.classes.put("color-picker-gradient-button-active", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes.put("color-picker-popup-color-square", new gM<gM<?>>().p(200.0F, 200.0F));
      this.classes.put("color-picker-popup-color-slider", new gM<gM<gM<?>>>().p(50.0F, 200.0F).R(IR.b.NORMAL));
      this.classes
         .put(
            "color-picker-popup-color-presets",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(50.0F, 200.0F).R(IR.b.NORMAL)
         );
      this.classes
         .put("color-picker-popup-presets-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL)).p(20.0F, 20.0F).t(2.0F, 2.0F).a(Ah.a.HALF, Ah.a.ZERO));
      this.classes.put("color-picker-popup-presets-divider", new gM<gM<gM<gM<?>>>>().p(20.0F, 1.0F).a(new Ji(false)).t(2.0F, 2.0F));
      this.classes.put("color-picker-popup-presets-color", new gM<gM<gM<gM<gM<?>>>>>().p(19.0F, 19.0F).t(2.0F, 2.0F).a(new aCN(-1)).a(this.normalRoundingData));
      this.classes
         .put(
            "color-picker-popup-effect", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(260.0F, 100.0F).O(18.0F)
         );
      this.classes
         .put(
            "color-picker-popup-effect-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(70.0F, 40.0F).Q(IR.b.NORMAL).a(new Jm(IR.a.SMALL)).R(IR.b.NORMAL).a(Ah.a.ZERO, Ah.a.HALF)
         );
      this.classes
         .put("color-picker-popup-effect-flip", new gM<gM<gM<gM<gM<gM<?>>>>>>().p(70.0F, 26.0F).a(new Jm(IR.a.SMALL)).nX().R(0.0F).a(Ah.a.ZERO, Ah.a.HALF));
      this.classes.put("color-picker-popup-effect-title-speed", new gM<gM<gM<?>>>().P(IR.b.NORMAL).N(30.0F));
      this.classes.put("color-picker-popup-effect-dropdown", new gM<gM<?>>().p(175.0F, 40.0F));
      this.classes.put("color-picker-popup-effect-swipe", new gM<gM<?>>().p(194.0F, 40.0F));
      this.classes
         .put(
            "color-picker-popup-effect-input-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(new aCN(1611599631))
               .a(this.normalOutline)
               .a(this.roundingData)
               .p(175.0F, 40.0F)
         );
      this.classes.put("color-picker-popup-effect-input", new gM<gM<gM<gM<?>>>>().o(0.9F, 0.8F).oc().a(Ah.a.ZERO, Ah.a.HALF));
      this.classes.put("color-picker-popup-effect-input-max", new gM<gM<?>>().a(new Jm(20, new aCN(-48060))));
      this.classes
         .put(
            "color-picker-popup-info",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(100.0F, 110.0F).O(IR.b.NORMAL).ob()
         );
      this.classes.put("color-picker-popup-info-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.SMALL)).oA());
      this.classes
         .put(
            "color-picker-popup-slider-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(30.0F).O(0.0F).Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "color-picker-popup-flip-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(100.0F, 32.0F).R(2.0F).O(0.0F).Q(IR.b.NORMAL)
         );
      this.classes.put("color-picker-popup-checkbox", new gM<gM<gM<?>>>().p(16.0F, 16.0F).nX());
      this.classes.put("color-picker-popup-slider-container", new gM<gM<gM<gM<gM<?>>>>>().p(175.0F, 8.0F).nX().O(12.0F).R(0.0F));
      this.classes.put("color-picker-popup-slider", new gM<gM<gM<?>>>().p(175.0F, 8.0F).oc());
      this.classes.put("color-picker-popup-slider-speed", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ONE, Ah.a.ZERO).oA().oc());
      this.classes.put("mc-color-picker-sb", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(260.0F, 260.0F));
      this.classes
         .put(
            "mc-color-picker-popup-color",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(50.0F, 50.0F).R(IR.b.NORMAL).O(IR.b.NORMAL)
         );
      this.classes.put("right-click-screen", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "right-click-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.dropdownSubColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "right-click-search",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.NORMAL, IR.b.DOUBLE)
               .v(0.0F, IR.c.NORMAL)
               .K(1.0F)
               .N(40.0F)
               .a(this.normalOutline)
         );
      this.classes.put("right-click-search-input", new gM<gM<gM<gM<?>>>>().o(1.0F, 1.0F).t(IR.b.NONE, IR.b.NORMAL).a(Ah.a.ZERO, Ah.a.HALF));
      this.classes
         .put(
            "right-click-sub",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(false)
               .L(false)
         );
      this.classes.put("right-click-option", new gM<gM<gM<?>>>().b(this.dropdownHoverColor).v(IR.c.NONE, IR.c.NORMAL));
      this.classes.put("right-click-option-top", new gM<gM<?>>().a(this.topRoundingData));
      this.classes.put("right-click-option-bottom", new gM<gM<?>>().a(this.bottomRoundingData));
      this.classes.put("right-click-option-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.DOUBLE));
      this.classes.put("right-click-sub-option-arrow", new gM<gM<gM<gM<?>>>>().p(7.0F, 15.0F).oc().ob());
      this.classes.put("right-click-divider", new gM<gM<gM<gM<gM<?>>>>>().a(new aCN(452984831)).a(new Ji(false)).K(1.0F).N(2.0F));
      this.classes.put("right-click-right-margin", new gM<gM<?>>().P(20.0F));
      this.classes.put("mod-list-options", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("mod-list-options-search", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put("mod-list-options-option", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NORMAL));
      this.classes.put("mod-list-options-option-header", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)));
      this.classes
         .put("mod-list-options-option-header-title", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.SMALL)).N(true).oc().P(IR.b.NORMAL).a(this.xxSmallTextData));
      this.classes.put("lite-mod-list-options-option-header-title", new gM<gM<?>>().a(this.xSmallTextData));
      this.classes
         .put(
            "mod-list-options-option-header-buttons",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).h(120.0F, 25.0F, 120.0F, 50.0F).P(IR.b.alR)
         );
      this.classes.put("mod-list-options-option-header-buttons-checkbox", new gM<gM<gM<gM<?>>>>().p(44.0F, 22.0F).oc().a(this.toggleSwitchData));
      this.classes.put("mod-list-options-option-sub-checkbox", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).oc().ob().P(IR.b.alR));
      this.classes
         .put(
            "mod-list-options-option-header-buttons-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().R(IR.b.NORMAL).a(new aCN(0)).b(new aCN(0)).a(new Jg(false))
         );
      this.classes
         .put(
            "mod-list-options-option-sub",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .t(IR.b.NONE, IR.b.alR)
               .a(new Ji(true, false, true, true))
         );
      this.classes
         .put(
            "mod-list-options-option-sub-option-anchor",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NORMAL)
         );
      this.classes.put("mod-list-options-option-sub-option-label", new gM<gM<gM<gM<gM<?>>>>>().a(this.xSmallTextData).N(true).oA().oc());
      this.classes.put("mod-list-options-option-sub-option-checkbox", new gM<gM<gM<gM<?>>>>().p(30.0F, 30.0F).oc().ob());
      this.classes.put("mod-list-options-option-sub-option-toggle", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).oc().ob());
      this.classes
         .put("mod-list-options-option-sub-option-toggle-switch", new gM<gM<gM<gM<gM<?>>>>>().p(44.0F, 22.0F).oc().P(IR.b.NORMAL).a(this.toggleSwitchData));
      this.classes.put("mod-list-options-option-sub-option-toggle-lite", new gM<gM<gM<gM<gM<?>>>>>().p(20.0F, 20.0F).oc().P(IR.b.NORMAL).a(this.toggleData));
      this.classes
         .put(
            "mod-list-options-option-sub-option-color-toggle-lite", new gM<gM<gM<gM<gM<gM<?>>>>>>().p(20.0F, 20.0F).oc().ob().P(IR.b.NORMAL).a(this.toggleData)
         );
      this.classes
         .put(
            "mod-list-options-option-sub-option-color-toggle-switch",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(44.0F, 22.0F).oc().ob().P(IR.b.NORMAL).a(this.toggleSwitchData)
         );
      this.classes.put("mod-list-options-option-sub-option-dropdown", new gM<gM<gM<gM<?>>>>().p(175.0F, 35.0F).oc().ob());
      this.classes.put("mod-list-options-option-sub-option-keybind", new gM<gM<gM<gM<?>>>>().p(135.0F, 40.0F).oc().ob());
      this.classes.put("mod-list-options-option-sub-option-color-checkbox", new gM<gM<gM<gM<gM<?>>>>>().p(30.0F, 30.0F).oc().ob().P(IR.b.NORMAL));
      this.classes.put("mod-list-options-option-sub-option-color-picker", new gM<gM<gM<?>>>().p(44.0F, 22.0F).oc());
      this.classes.put("mod-list-options-option-sub-option-button-btn", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(IR.d.c.SMALL).t(IR.b.alR, IR.b.NORMAL));
      this.classes.put("mod-list-options-option-sub-option-button-btn-text", new gM<gM<?>>().a(this.xxSmallTextData));
      this.classes
         .put("mod-list-options-option-sub-option-input", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL)).o(0.9F, 0.8F).oc().a(Ah.a.ZERO, Ah.a.HALF));
      this.classes.put("mod-list-options-option-sub-option-input-container", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.SMALL).oc().ob());
      this.classes.put("mod-list-options-option-sub-option-input-container-text", new gM<gM<?>>().a(new Jm(IR.a.alK)));
      this.classes.put("mod-list-options-option-sub-option-divider", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(4.0F).t(IR.b.DOUBLE, IR.b.DOUBLE));
      this.classes
         .put(
            "mod-list-options-option-sub-option-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(this.secondaryFontColor)).b(this.secondaryHoverTextColor).oA().t(IR.b.alR, IR.b.NORMAL).O(IR.b.NORMAL)
         );
      this.classes
         .put("mod-list-options-option-description-header", new gM<gM<gM<gM<?>>>>().a(new Jm(18)).oA().i(IR.b.DOUBLE, IR.b.alR, IR.b.DOUBLE, IR.b.DOUBLE));
      this.classes
         .put("mod-list-options-option-description-header-sidebar", new gM<gM<gM<gM<?>>>>().a(new Jm(14)).oA().i(IR.b.DOUBLE, 0.0F, IR.b.DOUBLE, IR.b.DOUBLE));
      this.classes
         .put("mod-list-options-option-description-divider", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(4.0F).i(IR.b.alR, IR.b.DOUBLE, IR.b.DOUBLE, IR.b.DOUBLE));
      this.classes.put("mod-option-colorpicker", new gM<gM<gM<?>>>().p(44.0F, IR.d.c.SMALL).oc());
      this.classes.put("mod-option-switch", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).oc().P(IR.b.NORMAL));
      this.classes.put("mod-option-lite-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(20.0F, 20.0F).P(IR.b.NORMAL).oc().a(this.toggleData));
      this.classes.put("mod-option-checkbox", new gM<gM<gM<?>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).oc());
      this.classes.put("mod-option-sub-checkbox", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).oc().ob().P(IR.b.NORMAL));
      this.classes.put("mod-option-dropdown", new gM<gM<gM<?>>>().p(150.0F, IR.d.c.SMALL).oc());
      this.classes.put("mod-option-lite-dropdown", new gM<gM<gM<?>>>().p(180.0F, IR.d.c.NORMAL).oc());
      this.classes.put("mod-option-keybind", new gM<gM<gM<?>>>().p(100.0F, IR.d.c.SMALL).oc());
      this.classes.put("mod-option-lite-keybind", new gM<gM<gM<?>>>().p(120.0F, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "mod-option-double-button-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).r(0.0F, Float.MAX_VALUE)
         );
      this.classes.put("mod-option-button", new gM<gM<gM<gM<?>>>>().N(IR.d.c.NORMAL).a(new Kg()).i(IR.b.NORMAL, 24.0F, IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("mod-option-slider", new gM<gM<gM<gM<gM<?>>>>>().a(net.badlion.a.zw.a.BLOCK).N(16.0F).a(new Kg()).O(IR.b.NORMAL));
      this.classes
         .put("mod-option-lite-slider", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(net.badlion.a.zw.a.BLOCK).N(8.0F).a(new Kg()).t(4.0F, 0.0F).O(IR.b.NORMAL + 4));
      this.classes.put("mod-option-slider-value", new gM<gM<gM<gM<gM<?>>>>>().ob().oc().a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes
         .put("mod-option-slider-input-value", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().nX().P(IR.b.NORMAL).a(Ah.a.ONE, Ah.a.HALF).N(IR.d.c.SMALL).M(60.0F).oA());
      this.classes.put("mod-option-slider-input-value-has-reset", new gM<gM<gM<gM<?>>>>().N(IR.d.c.SMALL).M(60.0F).oA());
      this.classes
         .put(
            "mod-option-slider-input-value-input",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK)).b(new Jm(IR.a.alK, new aCN(-1))).a(Ah.a.HALF, Ah.a.HALF).o(1.0F, 1.0F)
         );
      this.classes.put("mod-option-slider-input-value-reset", new gM<gM<gM<gM<?>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).ob().P(5.0F));
      this.classes.put("mod-option-input-container", new gM<gM<gM<gM<?>>>>().p(175.0F, 30.0F).oc().ob());
      this.classes.put("mod-option-input-field", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.b.DOUBLE)).o(0.9F, 0.8F).oc().a(Ah.a.ZERO, Ah.a.HALF));
      this.classes.put("mod-option-parent", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NORMAL));
      this.classes.put("mod-option-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alK)).b(this.secondaryTextColor).oc().P(IR.b.NORMAL).N(true));
      this.classes.put("lite-mod-option-text", new gM<gM<gM<?>>>().a(this.xSmallTextData).a(Ah.a.ZERO, Ah.a.ONE));
      this.classes.put("lite-secondary-mod-option-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.alL, this.secondaryTextColor)).a(Ah.a.ZERO, Ah.a.ONE));
      this.classes.put("mod-option-header-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.NORMAL)).t(IR.b.NORMAL, 0.0F).oc().N(true).oA());
      this.classes.put("mod-option-divider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(4.0F).O(IR.b.NORMAL));
      this.classes.put("mod-options-transparent-btn", new gM<gM<gM<gM<?>>>>().p(40.0F, 40.0F).R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "mod-options-category",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NORMAL).X(IR.c.DOUBLE)
         );
      this.classes
         .put("mod-options-category-button", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NORMAL));
      this.classes.put("mod-options-category-button-btn", new gM<gM<gM<gM<?>>>>().p(400.0F, 30.0F).Q(IR.b.alR).R(IR.b.DOUBLE * 2));
      this.classes.put("mod-options-category-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().P(IR.b.NORMAL));
      this.classes.put("mod-options-category-label", new gM<gM<gM<gM<?>>>>().a(new Jm(this.secondaryFontColor)).b(this.secondaryHoverTextColor).oA());
      this.classes.put("mod-options-category-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(14.0F, 8.0F).P(IR.b.NORMAL).oc().a(this.activeTabColor));
      this.classes
         .put(
            "mod-options-category-options-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NONE).P(IR.b.NORMAL).X(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "mod-options-category-options-column",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).t(IR.b.alR, IR.b.NONE).P(IR.b.NORMAL)
         );
      this.classes.put("mod-options-help-hover-text-tooltip-text", new gM<gM<gM<?>>>().aa(500.0F).N(true));
      this.classes
         .put("mod-options-render-mode", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).t(IR.b.NORMAL, IR.b.DOUBLE));
      this.classes.put("mod-options-render-mode-btn", new gM<gM<gM<?>>>().a(new Kg()).N(40.0F));
      this.classes.put("mod-options-render-mode-first", new gM<gM<?>>().a(new Ji(true, false, false, true)));
      this.classes.put("mod-options-render-mode-last", new gM<gM<?>>().a(new Ji(false, true, true, false)));
      this.classes.put("mod-options-render-mode-active", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes
         .put(
            "mod-options-custom-text",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .a(new Kg())
               .N(45.0F)
               .t(IR.b.DOUBLE, IR.b.DOUBLE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put("mod-options-custom-text-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).s(1.0F, 1.0F).oc());
      this.classes.put("mod-options-custom-text-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).oc());
      this.classes.put("mod-options-custom-text-text", new gM<gM<gM<gM<?>>>>().oc().R(IR.b.NORMAL).oA());
      this.classes.put("mod-options-auto-text-info", new gM<gM<gM<gM<gM<?>>>>>().N(true).Q(50.0F).P(IR.b.DOUBLE).R(IR.b.NORMAL));
      this.classes
         .put("mod-options-sba-enchant", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("mod-options-sba-enchant-button", new gM<gM<gM<?>>>().K(0.4F).N(40.0F));
      this.classes.put("mod-options-sba-enchant-button-big", new gM<gM<gM<gM<gM<?>>>>>().K(0.6F).N(40.0F).t(IR.b.NORMAL, IR.b.NONE).od());
      this.classes
         .put(
            "mod-options-sba-enchant-compare",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("mod-options-sba-enchant-compare-button", new gM<gM<gM<gM<?>>>>().K(0.15F).N(40.0F).Q(IR.b.NORMAL));
      this.classes.put("mod-options-sba-enchant-compare-value", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ONE, Ah.a.HALF).oA().oc());
      this.classes.put("mod-options-hover-text-tooltip-text", new gM<gM<gM<?>>>().aa(350.0F).N(true));
      this.classes
         .put(
            "sidebar-mod-options-info-container",
            new gM<gM<gM<gM<gM<?>>>>>().p(120.0F, IR.d.a.alU).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).oc().ob()
         );
      this.classes
         .put(
            "mod-options-info-container",
            new gM<gM<gM<gM<gM<?>>>>>().p(100.0F, IR.d.a.alU).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).oc().ob()
         );
      this.classes.put("mod-options-info-mod-credits-text", new gM<gM<gM<?>>>().a(new Jm(this.normalTextColor)).a(net.badlion.a.zw.a.BLOCK));
      this.classes.put("mod-options-info-mod-credits-btn", new gM<gM<gM<?>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc());
      this.classes.put("mod-options-info-mod-credits-btn-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes.put("mod-options-info-mod-help-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().R(IR.b.NORMAL));
      this.classes.put("mod-options-info-mod-help-btn-icon", new gM<gM<gM<?>>>().p(17.0F, 17.0F).i(5.0F, 3.0F, 3.0F, 5.0F));
      this.classes.put("lite-mod-options-info-mod-help-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc().R(IR.b.NORMAL));
      this.classes.put("lite-mod-options-info-mod-help-btn-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put("mod-options-info-mod-credits-social-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL));
      this.classes.put("mod-options-exit-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc().R(IR.b.NORMAL));
      this.classes.put("mod-options-exit-btn-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes.put("lite-mod-options-back-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).R(IR.b.NORMAL).oc());
      this.classes.put("lite-mod-options-back-btn-icon", new gM<gM<?>>().p(IR.d.b.SMALL, IR.d.b.SMALL));
      this.classes
         .put(
            "mod-option-container-compact",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).t(IR.b.alR, IR.b.DOUBLE).T(0.0F).V(0.0F)
         );
      this.classes.put("mod-option-container-compact-side", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).R(8.0F));
      this.classes.put("mod-option-error-icon", new gM<gM<gM<gM<gM<?>>>>>().oc().N(20.0F).M(20.0F).R(8.0F));
      this.classes
         .put(
            "screen-menu-header-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(50.0F)
               .v(8.0F, 8.0F)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("screen-menu-logo", new gM());
      this.classes.put("screen-menu-exit-btn", new gM<gM<gM<?>>>().ob().P(8.0F));
      this.classes
         .put(
            "chat-hover",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
               .a(this.chatHoverColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "chat-hover-scrollable",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(false)
         );
      this.classes.put("alert", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put("alert-message", new gM<gM<gM<gM<gM<gM<?>>>>>>().aa(570.0F).N(true).a(this.defaultTextData).a(Ah.a.ZERO, Ah.a.HALF).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("alert-success", new gM<gM<?>>().a(new aCN(-16725194)));
      this.classes.put("alert-info", new gM<gM<?>>().a(new aCN(-14826497)));
      this.classes.put("alert-error", new gM<gM<?>>().a(new aCN(-2342848)));
      this.classes.put("alert-warning", new gM<gM<?>>().a(new aCN(-741078)));
      this.classes
         .put(
            "info-popup",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(400.0F)
               .b(new Kn(new Kp(100.0F), new Kp(1000.0F)))
               .a(new aCN(-14737633))
               .a(new Jg(2.0F, this.outlineColor))
               .a(this.normalRoundingData)
               .a(this.normalShadowData)
         );
      this.classes
         .put(
            "info-popup-header",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(10.0F), new Kp(200.0F)))
               .k(IR.c.DOUBLE, IR.c.DOUBLE, IR.c.NORMAL, IR.c.DOUBLE)
         );
      this.classes.put("info-popup-header-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alN)).aa(470.0F).P(true).oc());
      this.classes.put("info-popup-description", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK)).aa(350.0F).N(true).t(IR.b.NORMAL, IR.b.DOUBLE));
      this.classes
         .put(
            "info-popup-footer",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .K(1.0F)
               .N(35.0F)
               .v(IR.c.NONE, IR.c.DOUBLE)
               .Q(IR.b.DOUBLE)
         );
      this.classes.put("info-popup-footer-previous", new gM<gM<gM<gM<gM<?>>>>>().a(new aCN(0)).b(new aCN(0)).a(this.noOutline).p(100.0F, 35.0F));
      this.classes.put("info-popup-footer-next", new gM<gM<gM<?>>>().p(100.0F, 35.0F).R(IR.b.DOUBLE));
      this.classes
         .put(
            "transparent-integer-input-element",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(113.0F, 40.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .Z(IR.c.NORMAL)
         );
      this.classes
         .put("transparent-integer-input-element-label", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ZERO, Ah.a.HALF).aa(25.0F).oc().a(this.containerLightColor));
      this.classes
         .put(
            "transparent-integer-input-element-input",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(Ah.a.ZERO, Ah.a.HALF).a(new Kg()).L(1.0F).t(0.0F, IR.b.alR).oc().a(this.containerLightColor)
         );
      this.classes
         .put(
            "transparent-integer-input-element-buttons-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(25.0F).L(1.0F)
         );
      this.classes
         .put(
            "transparent-integer-input-element-button-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(25.0F).L(0.5F)
         );
      this.classes.put("transparent-integer-input-element-plus", new gM<gM<gM<?>>>().a(this.normalButtonColor).a(this.normalButtonHoverColor));
      this.classes
         .put(
            "transparent-integer-input-element-minus",
            new gM<gM<gM<gM<?>>>>().a(this.backgroundMediumColor).a(this.mediumButtonColor).a(this.mediumButtonHoverColor)
         );
      this.classes.put("transparent-integer-input-element-text", new gM<gM<gM<gM<?>>>>().a(Ah.a.HALF, Ah.a.HALF).oA().nX());
      this.classes
         .put(
            "notification-element",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(400.0F)
               .b(new Kn(new Kp(100.0F), new Kp(500.0F)))
               .a(this.notificationColor)
               .t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("lite-notification-element", new gM<gM<?>>().a(this.backgroundDarkColor));
      this.classes.put("notification-element-rounded", new gM<gM<?>>().a(this.normalRoundingData));
      this.classes.put("notification-element-outline", new gM<gM<?>>().a(this.normalOutline));
      this.classes.put("notification-element-outline-squared", new gM<gM<?>>().a(this.squareOutline));
      this.classes.put("notification-element-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.DOUBLE, IR.d.b.DOUBLE).t(IR.b.NONE, IR.b.DOUBLE).oc());
      this.classes
         .put(
            "notification-element-text",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(250.0F)
               .b(new Kn(new Kp(100.0F), new Kp(500.0F)))
               .v(IR.c.NORMAL, IR.c.NONE)
               .R(IR.b.NORMAL)
         );
      this.classes.put("notification-element-text-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).N(true).aa(250.0F));
      this.classes.put("notification-element-text-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alL)).N(true).aa(250.0F).O(IR.b.alR));
      this.classes.put("lite-notification-element-text-text", new gM<gM<?>>().a(new Jm(IR.a.alL, this.secondaryTextColor)));
      this.classes.put("notification-element-exit-btn", new gM<gM<gM<?>>>().t(IR.b.NORMAL, IR.b.NORMAL).ob());
      this.classes
         .put(
            "notification-element-buttons",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(50.0F).O(IR.b.NORMAL)
         );
      this.classes.put("notification-element-button-btn", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(40.0F).t(IR.b.NONE, IR.b.NORMAL).oc());
      this.GM();
      this.GN();
      this.GO();
      this.GP();
      this.GQ();
      this.GR();
      this.GS();
      this.GT();
      this.GU();
      this.GV();
      this.GW();
      this.GX();
      this.GY();
      this.GZ();
      this.Ha();
      this.Hb();
      this.Hc();
      this.Hd();
      this.He();
      this.Hf();
      this.Hg();
      this.Hh();
      this.Hi();
      this.Hj();
      this.Hk();
      this.Hl();
      this.Hm();
      this.Hn();
      this.Ho();
      this.Hp();
      this.GL();
      this.Hq();
      this.Hr();
      this.Hs();
      this.Ht();
      this.GK();
      this.Hu();
      this.GJ();
      return this;
   }

   private void GJ() {
      this.classes
         .put(
            "poll-menu-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new aCN(-15461356))
               .h(310.0F, 283.0F, 310.0F, 600.0F)
               .a(new Jg(1.0F, new aCN(-2130706433)))
               .a(new Ji(8.0F))
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "poll-thank-you",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new aCN(-15461356))
               .p(293.0F, 183.0F)
               .a(new Jg(1.0F, new aCN(-2130706433)))
               .a(new Ji(8.0F))
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put("poll-thank-you-texture-anchor", new gM<gM<gM<gM<?>>>>().K(1.0F).N(60.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("poll-thank-you-texture", new gM<gM<gM<gM<?>>>>().a(new aCN(-16725194)).nX().p(30.0F, 30.0F));
      this.classes.put("poll-thank-you-title", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(16, MT.ROBOTO_REGULAR)).a(Ah.a.HALF).od().oA().K(1.0F).N(40.0F));
      this.classes
         .put(
            "poll-thank-you-description",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().O(8.0F).a(new Jm(new aCN(-2130706433), MT.ROBOTO_REGULAR, 14)).a(Ah.a.HALF).N(true).od().K(0.85F).N(30.0F)
         );
      this.classes.put("poll-menu-star", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 1.0F).od());
      this.classes
         .put(
            "poll-options-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .K(1.0F)
               .L(1.0F)
               .nX()
               .O(IR.b.NORMAL)
               .K(false)
               .L(false)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
         );
      this.classes.put("feedback-options", new gM<gM<gM<gM<?>>>>().nX().p(115.0F, 30.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("poll-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(18.0F, 18.0F).oc().a(this.toggleData).R(IR.b.DOUBLE));
      this.classes
         .put("poll-confirm-button", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(40.0F).O(IR.b.alR).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("feedback-option-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(12, MT.ROBOTO_REGULAR)).R(8.0F).N(true).oA().oc());
      this.classes
         .put(
            "poll-title",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>().O(IR.b.NORMAL).Q(IR.b.alR).a(new Jm(16, MT.ROBOTO_BOLD)).a(Ah.a.HALF).od().oA().K(1.0F).N(50.0F)
         );
      this.classes
         .put("poll-description", new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().O(IR.b.alR).a(new Jm(14, MT.ROBOTO_REGULAR)).a(Ah.a.HALF).od().oA().K(1.0F).N(40.0F));
      this.classes.put("poll-selection-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(12, MT.ROBOTO_REGULAR)).R(14.0F).Q(4.0F).K(0.9F).N(14.0F));
   }

   private void GK() {
      this.classes
         .put(
            "confirm-modal-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(600.0F, 620.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new aCN(-14737633))
               .nX()
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "confirm-modal-container-small",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(600.0F, 260.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new aCN(-14737633))
               .nX()
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "confirm-modal-header",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(60.0F).a(new aCN(-15461356)).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "confirm-modal-header-title",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(26, MT.OPEN_SANS_SEMIBOLD)).L(1.0F).oA().a(Ah.a.HALF).ob().oc().P(-30.0F - IR.b.NORMAL)
         );
      this.classes.put("confirm-modal-exit-btn", new gM<gM<gM<gM<?>>>>().oc().ob().P(IR.b.NORMAL));
      this.classes.put("confirm-modal-stripe", new gM<gM<gM<?>>>().K(1.0F).N(3.0F));
      this.classes.put("confirm-modal-middle", new gM<gM<gM<gM<?>>>>().K(1.0F).N(445.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put("confirm-modal-middle-small", new gM<gM<gM<gM<?>>>>().K(1.0F).N(100.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("confirm-modal-middle-cosmetic", new gM<gM<gM<?>>>().p(222.0F, 395.0F).nX());
      this.classes
         .put(
            "confirm-modal-middle-description", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(18, MT.OPEN_SANS_REGULAR)).a(Ah.a.HALF).N(true).p(420.0F, 50.0F).nX()
         );
      this.classes.put("confirm-modal-bottom", new gM<gM<gM<gM<?>>>>().K(1.0F).b(new Kg()).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes.put("confirm-modal-bottom-small", new gM<gM<gM<gM<?>>>>().K(1.0F).N(90.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes
         .put(
            "confirm-modal-button",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new Jm(16, MT.OPEN_SANS_SEMIBOLD))
               .a(Ah.a.HALF)
               .p(200.0F, 50.0F)
               .a(new Ji(4.0F))
               .a(new aCN(-9737365))
               .b(new aCN(-8816263))
               .oc()
               .R(IR.b.NORMAL)
               .P(IR.b.NORMAL)
         );
      this.classes.put("confirm-modal-accept-button", new gM<gM<gM<?>>>().a(new aCN(-14826497)).b(new aCN(-13849089)));
   }

   private void GL() {
      this.classes
         .put(
            "insider-full-screen-menu-container",
            new gM<gM<gM<gM<?>>>>().o(1.0F, 1.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).nX()
         );
      this.classes
         .put("insider-emote-menu-title-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(50.0F));
      this.classes
         .put(
            "insider-emote-menu-title-container-month",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(78, MT.FJALLA_ONE)).K(1.0F).N(96.0F).a(Ah.a.HALF).O(5.0F).Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "insider-emote-menu-title-container-subtitle-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).od().K(1.0F).N(30.0F)
         );
      this.classes
         .put(
            "insider-emote-menu-title-container-subtitle",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(new aCN(-741078), MT.FJALLA_ONE, 30)).M(203.0F).N(40.0F).Q(IR.b.DOUBLE)
         );
      this.classes
         .put(
            "insider-emote-menu-title-container-subtitle-prem",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(new aCN(-741078), MT.FJALLA_ONE, 30)).M(166.0F).N(40.0F).Q(IR.b.DOUBLE)
         );
      this.classes
         .put(
            "insider-emote-menu-preview-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().K(1.0F).b(new Kg()).a(this.normalOutline).a(new aCN(-15790321)).t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("insider-emote-menu-stripes", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).N(6.0F).K(1.0F));
      this.classes
         .put("insider-emote-menu-emote-selection-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 1.0F));
      this.classes
         .put(
            "insider-emote-menu-icon-btn-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new Jg(5.0F, new aCN(-12961222)))
               .a(new Ji(10.0F))
               .a(new aCN(-13948117))
               .b(new aCN(-13948117).dL(0.8F))
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .L(0.8F)
               .a(new Kk())
               .oc()
               .P(IR.b.NORMAL)
         );
      this.classes.put("insider-emote-menu-emote-selected", new gM<gM<?>>().a(this.selectedOutline));
      this.classes.put("insider-emote-menu-icon-btn-icon", new gM<gM<gM<gM<?>>>>().o(0.7F, 0.7F).od().O(IR.b.NORMAL));
      this.classes.put("insider-emote-menu-icon-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.HALF).nY().K(1.0F).N(40.0F));
      this.classes.put("insider-emote-menu-emote-button", new gM<gM<gM<?>>>().p(180.0F, 100.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "insider-emote-menu-text-content-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(50.0F)
         );
      this.classes
         .put(
            "insider-emote-menu-text-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).r(74.0F, 180.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("insider-emote-menu-text-content", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.HALF).aa(364.0F).a(new Jm(18, MT.ROBOTO_REGULAR)).oc());
      this.classes
         .put(
            "insider-emote-menu-text-button",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new Jm(20, MT.OPEN_SANS_BOLD))
               .M(200.0F)
               .N(40.0F)
               .O(20.0F)
               .a(new Jg(1.0F, new aCN(872415231), 5.0F))
               .a(new aCN(-14826497))
               .b(new aCN(-13849089))
         );
      this.classes.put("insider-emote-menu-emote-preview", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes
         .put("insider-emote-menu-main-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).L(0.8F).K(1.0F));
      this.classes
         .put(
            "insider-emote-menu-main-container-text-content",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.33F, 1.0F).W(70.0F)
         );
      this.classes
         .put(
            "insider-emote-menu-main-container-text-content-icon",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "insider-emote-menu-bottom-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(0.33F).L(1.0F).nX()
         );
      this.classes
         .put(
            "insider-emote-menu-exit-btn-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).N(100.0F).K(1.0F).ob().P(40.0F)
         );
      this.classes.put("thank-you-padding-emote", new gM<gM<?>>().W(80.0F));
      this.classes
         .put(
            "insider-emote-menu-thank-you-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).N(200.0F).K(1.0F).nX()
         );
      this.classes
         .put("insider-emote-menu-thank-you-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(new aCN(-741078), MT.FJALLA_ONE, 80)).K(1.0F).N(96.0F).a(Ah.a.HALF));
      this.classes
         .put(
            "insider-cloak-menu-player-preview-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).nX()
         );
      this.classes.put("insider-cloak-menu-player-preview", new gM<gM<?>>().o(1.0F, 0.85F));
      this.classes.put("insider-cloak-menu-player-preview-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(80, MT.FJALLA_ONE)).K(1.0F).N(96.0F).a(Ah.a.HALF));
      this.classes
         .put(
            "premium-menu-search-exit-btn",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.alO, IR.d.c.alO).a(this.disabledButtonColor).b(this.disabledButtonHoverColor).oc()
         );
      this.classes.put("premium-menu-pause-play-btn", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.alO, IR.d.c.alO).P(IR.b.NORMAL).oc().a(new aCN(-14540254)));
      this.classes
         .put("premium-cloak-menu-right-side", new gM<gM<gM<gM<?>>>>().a(new Kg()).L(1.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "premium-cloak-menu-top-buttons",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(100.0F).nX()
         );
      this.classes
         .put("premium-cloak-selection-element", new gM<gM<gM<gM<?>>>>().o(0.33F, 0.7F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).nX());
      this.classes
         .put("premium-cloak-selection-container-element", new gM<gM<gM<?>>>().o(1.0F, 1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "premium-cloak-selection-container-element-selected",
            new gM<gM<gM<gM<gM<?>>>>>().a(new aCN(-1726737388)).b(new aCN(-1724829391)).a(new Ji(8.0F)).a(new Jg(2.0F, new aCN(-741078)))
         );
      this.classes.put("cloak-reward-selection-player-element", new gM<gM<gM<?>>>().o(1.0F, 0.9F).O(IR.b.NORMAL));
      this.classes
         .put(
            "cloak-reward-selection-bottom-part",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().o(1.0F, 0.1F).nY().R(2.0F).P(2.0F).Q(20.0F).a(new Ji(8.0F, false, false, true, true))
         );
      this.classes.put("cloak-reward-selection-bottom-part-color", new gM<gM<?>>().a(new aCN(-15461356)));
      this.classes.put("cloak-reward-selection-bottom-text", new gM<gM<gM<gM<?>>>>().a(new Jm(35, MT.FJALLA_ONE)).o(1.0F, 1.0F).a(Ah.a.HALF));
      this.classes
         .put(
            "premium-cloak-menu-upsell-text",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(56, MT.FJALLA_ONE)).N(true).K(1.0F).N(56.0F).a(Ah.a.HALF).nX().O(70.0F)
         );
   }

   private void GM() {
      this.classes
         .put(
            "full-screen-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "full-screen-menu-header-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kr(true))
               .N(59.0F)
               .a(this.backgroundDarkColor)
               .v(IR.c.NONE, IR.c.NORMAL)
               .a(this.bottomOutline)
         );
      this.classes
         .put("full-screen-menu-main-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes.put("full-screen-menu-logo", new gM<gM<gM<gM<?>>>>().p(250.0F, 45.0F).oc().R(2.0F));
      this.classes.put("full-screen-menu-header-divider", new gM<gM<gM<gM<?>>>>().M(3.0F).L(1.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("full-screen-menu-header-title", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oc().oA());
      this.classes.put("full-screen-menu-exit-btn", new gM<gM<gM<?>>>().ob().oc());
      this.classes
         .put(
            "lite-cosmetics-menu-root",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "lite-full-screen-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(1264.0F, 670.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .nX()
               .a(this.backgroundLightColor)
               .a(this.normalRoundingData)
         );
      this.classes.put("left-menu-logo", new gM<gM<?>>().R(IR.b.alR));
      this.classes
         .put(
            "left-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.LEFT, Ks.a.TOP)
               .M(500.0F)
               .b(new Kr(false))
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "left-menu-container-title",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).N(72.0F).a(this.backgroundDarkColor)
         );
      this.classes.put("left-menu-exit-btn", new gM<gM<gM<gM<?>>>>().P(IR.b.NORMAL).ob().oc());
      this.classes
         .put(
            "left-igm-submenu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .a(new Kg())
               .N(IR.d.a.alW)
               .a(this.backgroundMediumColor)
               .v(0.0F, IR.c.alR)
         );
      this.classes
         .put(
            "left-igm-submenu-btn",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(156.0F, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc()
         );
      this.classes.put("left-igm-submenu-btn-text", new gM<gM<gM<?>>>().oA().oc());
      this.classes
         .put(
            "left-igm-search-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes
         .put(
            "lite-left-igm-search-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes.put("left-igm-search", new gM<gM<gM<gM<gM<?>>>>>().M(196.0F).N(IR.d.c.NORMAL).oc().a(this.normalButtonColor));
      this.classes.put("lite-left-igm-search", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc().a(this.normalButtonColor));
      this.classes
         .put("left-igm-dropdown-label", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().q(1.0F, 100.0F).N(IR.d.c.NORMAL).a(Ah.a.ZERO, Ah.a.HALF).P(IR.b.NORMAL).oc().oA());
      this.classes
         .put(
            "lite-left-igm-dropdown-label",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().q(1.0F, 100.0F).N(IR.d.c.NORMAL).a(Ah.a.ZERO, Ah.a.HALF).P(IR.b.NORMAL).oc().oA()
         );
      this.classes.put("left-igm-dropdown", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc().a(this.normalButtonColor));
      this.classes.put("lite-left-igm-dropdown", new gM<gM<gM<gM<?>>>>().p(190.0F, IR.d.c.NORMAL).oc().P(IR.b.NORMAL));
      this.classes.put("left-igm-pencil-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).R(IR.b.NORMAL).oc());
      this.classes.put("lite-left-igm-pencil-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "center-igm-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(1015.0F, 664.0F)
               .a(this.backgroundLightColor)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "lite-center-igm-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(1018.0F, 574.0F)
               .a(this.backgroundLightColor)
               .a(this.normalRoundingData)
               .a(this.darkOutline)
         );
      this.classes
         .put(
            "blc4-center-igm-submenu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.containerLightColor)
               .Z(IR.c.alR)
         );
      this.classes
         .put(
            "center-igm-submenu-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alW).a(this.backgroundMediumColor)
         );
      this.classes.put("center-igm-title-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.subTitleTextData).R(IR.b.NORMAL).oc().oA());
      this.classes
         .put(
            "blc4-center-igm-submenu-btn",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(171.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, 0.0F, IR.b.NORMAL, 10.0F)
         );
      this.classes
         .put(
            "skyblock-center-igm-submenu-btn",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(194.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, 0.0F, IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes
         .put(
            "center-igm-submenu-btn",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(160.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, 0.0F, IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("center-igm-submenu-premium-btn", new gM<gM<?>>().a(this.insiderColor));
      this.classes.put("blc4-center-igm-submenu-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).P(true).aa(180.0F).oc());
      this.classes.put("skyblock-center-igm-submenu-btn-text", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).oA().oc());
      this.classes.put("center-igm-submenu-btn-text", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).oA().oc());
      this.classes.put("center-igm-pencil-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc().ob());
      this.classes
         .put(
            "skyblock-center-igm-search",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(354.0F, IR.d.c.NORMAL).oc().R(IR.b.NORMAL).P(IR.b.NORMAL).a(this.normalOutline).a(this.normalButtonColor)
         );
      this.classes
         .put(
            "blc4-center-igm-search",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(261.0F, IR.d.c.NORMAL).oc().ob().P(9.0F).a(this.normalOutline).a(this.normalButtonColor)
         );
      this.classes
         .put(
            "blc4-center-igm-search-mods",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(221.0F, IR.d.c.NORMAL).oc().ob().P(9.0F).a(this.normalOutline).a(this.normalButtonColor)
         );
      this.classes
         .put(
            "center-igm-search",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(281.0F, IR.d.c.NORMAL).oc().R(IR.b.NORMAL).P(IR.b.NORMAL).a(this.normalOutline).a(this.normalButtonColor)
         );
      this.classes.put("center-igm-search-alone", new gM<gM<?>>().ob());
      this.classes
         .put(
            "center-igm-filter-box",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(201.0F)
               .b(new Kg())
               .a(new Ji(5.0F, false, false, true, false))
         );
      this.classes.put("center-igm-filter-box-title", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).oA().O(IR.b.NORMAL).od());
      this.classes
         .put(
            "center-igm-filter-tab-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .p(187.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL)
               .a(this.noOutline)
         );
      this.classes.put("skyblock-center-igm-filter-tab-btn", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes
         .put("skyblock-center-igm-filter-tab-btn-editgui", new gM<gM<gM<?>>>().p(187.0F, IR.d.c.NORMAL).i(IR.b.NORMAL, IR.b.NORMAL, IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "skyblock-center-igm-filter-tab-btn-editgui-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END)).nY().s(0.0F, 0.0F)
         );
      this.classes
         .put(
            "skyblock-center-igm-filter-tab-btn-editgui-anchor2",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END)).nY().s(0.0F, 0.0F)
         );
      this.classes.put("center-igm-filter-tab-btn-icon", new gM<gM<gM<gM<?>>>>().p(21.0F, 21.0F).R(IR.b.NORMAL).oc());
      this.classes.put("center-igm-filter-tab-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).P(true).aa(180.0F).oc());
      this.classes.put("lite-center-igm-tab-spacing", new gM<gM<?>>().nY());
      this.classes
         .put(
            "lite-center-igm-tab-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.noColor)
               .p(187.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL)
               .a(this.noOutline)
         );
      this.classes.put("lite-center-igm-tab-btn-icon", new gM<gM<gM<gM<?>>>>().p(21.0F, 21.0F).R(IR.b.NORMAL).oc());
      this.classes.put("lite-center-igm-tab-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).P(true).aa(180.0F).oc());
      this.classes
         .put(
            "lite-center-igm-left-button",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.noColor)
               .p(187.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, 0.0F, IR.b.NORMAL, IR.b.NORMAL)
               .a(this.normalButtonColor)
               .b(this.normalButtonHoverColor)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "lite-center-igm-left-button-margin",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.noColor)
               .p(187.0F, IR.d.c.NORMAL)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .a(this.normalButtonColor)
               .b(this.normalButtonHoverColor)
               .a(this.normalOutline)
         );
      this.classes.put("lite-center-igm-left-first-button", new gM<gM<?>>().nY());
      this.classes
         .put(
            "lite-center-igm-premium-upsell",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .r(130.0F, 160.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(1.0F, 1.0F)
               .nY()
               .a(new aCN(-14408668))
               .b(new aCN(-13553359))
               .a(new Ji(5.0F))
               .a(new Jg(2.0F, new aCN(-10969)))
         );
      this.classes
         .put(
            "left-center-igm-premium-upsell",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .r(80.0F, 140.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(1.0F, 1.0F)
               .a(new aCN(-14408668))
               .b(new aCN(-13553359))
               .a(new Ji(5.0F))
               .a(new Jg(2.0F, new aCN(-10969)))
         );
      this.classes
         .put(
            "center-igm-premium-upsell",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .r(130.0F, 160.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(1.0F, 1.0F)
               .nY()
               .a(new aCN(-14408668))
               .b(new aCN(-13553359))
               .a(new Ji(5.0F))
               .a(new Jg(2.0F, new aCN(-10969)))
         );
      this.classes.put("center-igm-premium-upsell-btn-icon", new gM<gM<gM<gM<gM<?>>>>>().K(0.98F).N(128.0F).b(new aCN(-1)).a(new aCN(-554700817)));
      this.classes
         .put(
            "lite-center-igm-premium-upsell-icon-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(78.0F)
         );
      this.classes.put("premium-upsell-rounded", new gM<gM<?>>().a(new Ji(10.0F, true, true, false, false)));
      this.classes.put("lite-center-igm-premium-upsell-icon", new gM<gM<gM<gM<?>>>>().p(78.0F, 78.0F).R(IR.b.NORMAL).P(IR.b.alR));
      this.classes.put("lite-center-igm-premium-upsell-title", new gM<gM<gM<gM<?>>>>().a(new Jm(16, MT.OPEN_SANS_BOLD)).p(85.0F, 42.0F).oc());
      this.classes
         .put(
            "lite-center-igm-premium-upsell-text-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.defaultTextData)
               .K(1.0F)
               .N(50.0F)
               .a(new Ji(10.0F, false, false, true, true))
         );
      this.classes.put("left-lite-center-igm-premium-upsell-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(24)).aa(250.0F).nX().a(Ah.a.HALF));
      this.classes.put("lite-center-igm-premium-upsell-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(12)).oA().nX().a(Ah.a.HALF));
      this.classes
         .put(
            "lite-center-igm-premium-upsell-sale",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(new aCN(-54272))
               .K(1.0F)
               .N(23.0F)
               .a(new Ji(5.0F, true, true, false, false))
         );
      this.classes.put("lite-center-igm-premium-upsell-sale-icon", new gM<gM<gM<?>>>().p(23.0F, 23.0F).oc());
      this.classes.put("lite-center-igm-premium-upsell-sale-text", new gM<gM<gM<gM<?>>>>().a(new Jm(16, MT.OPEN_SANS_BOLD)).O(IR.c.alR).oA());
      this.classes
         .put(
            "center-igm-filter-tab-to-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .p(187.0F, IR.d.c.NORMAL)
               .i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL)
               .a(this.noOutline)
         );
      this.classes.put("center-igm-filter-tab-to-btn-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.defaultTextData).P(true).aa(171.0F).oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "lite-center-igm-filter-button-to-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.noColor)
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL)
               .a(this.noOutline)
         );
      this.classes.put("lite-center-igm-filter-button-to-btn-text", new gM<gM<gM<gM<?>>>>().P(true).aa(171.0F).oc());
      this.classes
         .put(
            "center-menu-container-title",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(56.0F)
               .a(this.backgroundDarkColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.topRoundingData)
         );
      this.classes
         .put(
            "lite-center-menu-container-title",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(60.0F)
               .a(this.backgroundDarkColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.topRoundingData)
         );
      this.classes.put("center-menu-logo", new gM<gM<gM<?>>>().p(200.0F, 45.0F).oc());
      this.classes.put("center-menu-logo-icon", new gM<gM<?>>().P(IR.b.alR));
      this.classes.put("center-menu-logo-text", new gM<gM<gM<?>>>().a(this.subTitleLogoTextData).oA());
      this.classes.put("center-menu-header-divider", new gM<gM<gM<gM<gM<?>>>>>().M(3.0F).L(1.0F).t(IR.b.alR, IR.b.NORMAL).R(IR.b.alR));
      this.classes.put("center-menu-header-title", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oc().oA());
      this.classes
         .put(
            "center-menu-right-container", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).a(new Kg()).L(1.0F).ob()
         );
      this.classes.put("center-menu-exit-btn", new gM<gM<?>>().oc());
      this.classes.put("center-menu-search-exit-btn", new gM<gM<gM<?>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "popup-menu",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .h(500.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
               .a(this.popupBackgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "popup-namehistory-menu",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .h(520.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
               .a(this.popupBackgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "popup-new-mods-menu",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(580.0F, 385.0F)
               .a(this.backgroundMediumColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "popup-menu-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .a(new Kg())
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.popupHeaderColor)
               .a(this.topRoundingData)
         );
      this.classes.put("popup-menu-header-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).P(IR.b.NORMAL).oc());
      this.classes.put("popup-menu-header-title", new gM<gM<gM<gM<?>>>>().a(this.titleTextData).aa(425.0F).oc());
      this.classes.put("popup-menu-header-title-small", new gM<gM<gM<gM<?>>>>().a(this.smallTextData).aa(425.0F).oc());
      this.classes.put("popup-menu-exit-btn", new gM<gM<?>>().oc());
      this.classes
         .put(
            "popup-menu-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.NORMAL)
               .h(500.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "popup-namehistory-menu-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .O(IR.b.NORMAL)
               .K(1.0F)
               .N(450.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "popup-new-mods-menu-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.NORMAL)
               .h(600.0F, 1.0F, 1200.0F, Float.MAX_VALUE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "popup-menu-anchor-spaced",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .t(0.0F, IR.b.NORMAL)
               .K(1.0F)
               .N(50.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "popup-menu-anchor-spaced-start",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(0.0F, IR.b.NORMAL)
               .K(1.0F)
               .N(50.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put("popup-menu-anchor-spaced-sub", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(0.5F).N(50.0F));
      this.classes
         .put("popup-menu-anchor-spaced-sub-small", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(0.35F).N(50.0F));
      this.classes
         .put(
            "popup-menu-anchor-no-space",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(500.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "popup-menu-footer",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .a(new Kg())
               .N(50.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.bottomRoundingData)
         );
      this.classes.put("popup-menu-footer-xl", new gM<gM<?>>().N(75.0F));
      this.classes.put("popup-menu-btn", new gM<gM<gM<?>>>().p(150.0F, IR.d.c.NORMAL).oc());
      this.classes.put("popup-full-width-button", new gM<gM<gM<gM<?>>>>().t(IR.b.NORMAL, IR.b.DOUBLE).K(1.0F).N(IR.d.a.alW));
      this.classes.put("popup-menu-label", new gM<gM<gM<gM<gM<?>>>>>().oc().a(new Jm(IR.a.NORMAL)).N(true).aa(484.0F));
      this.classes.put("popup-menu-label-long", new gM<gM<gM<gM<gM<?>>>>>().oc().a(new Jm(IR.a.NORMAL)).K(1.0F).L(1.0F));
      this.classes.put("popup-menu-vertical-label", new gM<gM<gM<gM<gM<?>>>>>().Q(IR.b.alR).a(new Jm(IR.a.alK)).N(true).aa(484.0F));
      this.classes.put("popup-menu-dropdown", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).oc().ob());
      this.classes.put("popup-menu-label-right", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().oc().ob().P(10.0F).a(new Jm(IR.a.NORMAL)).N(true).aa(484.0F));
      this.classes.put("lite-popup-menu-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(44.0F, 22.0F).oc().ob().a(this.toggleSwitchData));
      this.classes.put("lite-popup-menu-toggle-spaced", new gM<gM<gM<gM<gM<gM<?>>>>>>().p(44.0F, 22.0F).oc().ob().P(IR.b.NORMAL).a(this.toggleSwitchData));
      this.classes.put("popup-menu-toggle", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).oc().ob());
      this.classes.put("popup-menu-right-text", new gM<gM<gM<gM<gM<?>>>>>().oA().a(Ah.a.HALF, Ah.a.HALF).oc().ob());
      this.classes.put("popup-menu-slider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.c.SMALL).oc());
      this.classes.put("lite-popup-menu-slider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(8.0F).oc());
      this.classes.put("lite-popup-menu-input-field-inner", new gM<gM<?>>().a(this.xSmallTextData));
      this.classes.put("popup-menu-input-field", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).N(IR.d.c.NORMAL).R(IR.b.NORMAL).P(IR.b.NORMAL).oc());
      this.classes
         .put(
            "pet-popup-menu-reload-anchor",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .a(new Kg())
               .N(IR.d.c.NORMAL)
               .R(IR.b.NORMAL)
               .P(IR.b.NORMAL)
               .oc()
         );
      this.classes.put("lite-popup-menu-color-picker", new gM<gM<gM<?>>>().p(40.0F, IR.d.c.NORMAL).oc());
      this.classes.put("popup-menu-color-picker", new gM<gM<gM<?>>>().p(75.0F, 30.0F).oc());
      this.classes.put("popup-menu-checkbox", new gM<gM<gM<gM<?>>>>().p(30.0F, 30.0F).oc().ob());
      this.classes.put("popup-confirm", new gM<gM<gM<gM<?>>>>().a(this.activeTabColor).b(this.activeTabHoverColor).a(new Jm(this.normalTextColor)));
      this.classes.put("popup-delete", new gM<gM<gM<gM<?>>>>().a(this.disabledButtonColor).b(this.disabledButtonHoverColor).a(new Jm(this.normalTextColor)));
      this.classes.put("popup-insider-anchor", new gM<gM<?>>().v(IR.c.NONE, IR.c.NONE));
      this.classes.put("popup-insider-image", new gM<gM<gM<?>>>().p(433.0F, 125.0F).od());
      this.classes.put("popup-account-anchor", new gM<gM<gM<?>>>().h(600.0F, 1.0F, 600.0F, Float.MAX_VALUE).v(IR.c.NONE, IR.c.NORMAL));
      this.classes.put("popup-account-input-field", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.c.NORMAL).t(IR.b.NONE, IR.b.NONE));
      this.classes.put("popup-microsoft-button-btn-icon", new gM<gM<?>>().p(IR.d.b.alO, IR.d.b.alO));
      this.classes.put("popup-microsoft-button-btn-text", new gM<gM<?>>().a(this.subTitleTextData));
      this.classes.put("popup-divider-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(20.0F));
      this.classes.put("popup-or-divider", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(3.0F).t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("popup-or-text", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.HALF, Ah.a.HALF).R(IR.b.alR).P(IR.b.alR).oA());
      this.classes.put("login-popup-button-disabled", new gM<gM<gM<?>>>().a(new aCN(-15177081)).b(new aCN(-15177081)));
      this.classes.put("login-popup-alert", new gM<gM<gM<?>>>().K(1.0F).b(new Kn(new Kp(20.0F), new Kp(Float.MAX_VALUE))));
      this.classes.put("premium-popup-banner", new gM<gM<gM<gM<?>>>>().p(430.0F, 120.0F).t(IR.b.DOUBLE, IR.b.DOUBLE).od());
      this.classes
         .put(
            "save-discard-body",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_EVENLY))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .h(300.0F, 200.0F, 1000.0F, Float.MAX_VALUE)
               .v(0.0F, 16.0F)
               .a(this.popupBackgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("flex-row-start", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("center-text", new gM<gM<?>>().a(Ah.a.HALF));
      this.classes.put("parent-size", new gM<gM<?>>().a(new Ko(1.0F), new Ko(1.0F)));
      this.classes.put("parent-width", new gM<gM<?>>().a(new Ko(1.0F)));
      this.classes
         .put("notification-menu", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false)));
      this.classes
         .put(
            "notification-menu-column",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.FORCE))
               .L(1.0F)
               .M(416.0F)
         );
      this.classes
         .put(
            "notification-menu-bottom",
            new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.FORCE))
         );
      this.classes.put("notification-menu-right", new gM<gM<?>>().ob());
      this.classes
         .put(
            "upgrade-alert-alert",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(new Kr(true))
               .b(new Kn(new Kp(20.0F), new Kp(Float.MAX_VALUE)))
         );
      this.classes.put("upgrade-alert-alert-message", new gM<gM<?>>().a(new Jm(IR.a.alL)));
   }

   private void GN() {
      this.classes
         .put(
            "amm-alt", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).O(IR.b.DOUBLE).P(IR.b.DOUBLE).p(300.0F, 48.0F)
         );
      this.classes.put("amm-client-version", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.defaultTextData).oA().nY().R(IR.b.DOUBLE).Q(IR.b.DOUBLE));
      this.classes
         .put(
            "blc4-optimise-fps-popup-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "blc4-optimise-fps-popup-image-wrapper",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(new Kn(new Kp(800.0F), new Kp(900.0F)))
               .L(0.5F)
               .oc()
               .od()
         );
      this.classes.put("blc4-optimise-fps-popup-image", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes
         .put(
            "blc4-optimise-fps-popup-loading-bar",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .K(0.75F)
               .N(12.0F)
               .b(this.activeTabColor)
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(new Ji(6.0F))
               .O(70.0F)
               .od()
         );
      this.classes.put("blc4-optimise-fps-popup-text", new gM<gM<gM<gM<?>>>>().a(new Jm(32)).od().oA());
      this.classes.put("blc4-optimise-fps-popup-blc-icon", new gM<gM<gM<gM<gM<?>>>>>().o(0.15F, 0.3F).od().O(50.0F).Q(20.0F));
      this.classes
         .put(
            "amm-advent-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(40.0F, 40.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .nY()
               .a(this.backgroundDarkColor)
         );
      this.classes.put("amm-advent-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).oc());
      this.classes
         .put(
            "amm-store",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).t(IR.b.DOUBLE, IR.b.DOUBLE).nY().p(200.0F, 150.0F)
         );
      this.classes.put("amm-store-btn", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes.put("amm-store-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL)).oA().O(IR.b.NORMAL).od());
      this.classes.put("amm-store-btn-icon", new gM<gM<gM<?>>>().o(0.5F, 0.5F).nX());
      this.classes.put("amm-logo", new gM<gM<gM<gM<?>>>>().od().S(0.09F).p(170.0F, 170.0F));
      this.classes.put("amm-logo-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.logoXLargeTextData).oA().O(IR.b.DOUBLE).Q(60.0F).od());
      this.classes
         .put(
            "lite-amm-logo-text-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .r(1.0F, Float.MAX_VALUE)
               .O(IR.b.DOUBLE)
               .Q(60.0F)
               .od()
         );
      this.classes.put("lite-amm-logo-text", new gM<gM<gM<gM<?>>>>().a(this.logoXLargeTextData).oA().od());
      this.classes
         .put("lite-amm-logo-text-sub", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.SMALL, this.secondaryTextColor)).oA().N(IR.d.a.alW).O(IR.b.NORMAL).od());
      this.classes
         .put(
            "amm-big-btn", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).t(IR.b.NORMAL, 0.0F).od().p(500.0F, 50.0F)
         );
      this.classes.put("amm-big-btn-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.alN)).oc());
      this.classes
         .put(
            "lite-amm-big-btn",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).t(IR.b.NORMAL, 0.0F).od().p(500.0F, 50.0F)
         );
      this.classes.put("lite-amm-big-btn-text", new gM<gM<gM<?>>>().a(this.subTitleTextData).oc());
      this.classes
         .put(
            "amm-small-btn-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.VISIBLE))
               .h(500.0F, 1.0F, 500.0F, 200.0F)
               .od()
         );
      this.classes
         .put("amm-small-btn", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).t(IR.b.NORMAL, 0.0F).p(242.0F, 50.0F));
      this.classes.put("amm-small-btn-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.alN)).oc());
      this.classes
         .put("lite-amm-small-btn", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).t(IR.b.NORMAL, 0.0F).p(242.0F, 50.0F));
      this.classes.put("lite-amm-small-btn-text", new gM<gM<gM<?>>>().a(this.subTitleTextData).oc());
      this.classes.put("amm-slider-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).p(270.0F, 140.0F).nY());
      this.classes
         .put(
            "amm-image-ad",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .p(250.0F, 108.0F)
               .nY()
               .Q(24.0F)
               .P(IR.b.DOUBLE)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .b(new Jk(true, 0.0F, 0.0F, new aCN(Integer.MIN_VALUE), 20.0F, 10.0F, 10.0F))
         );
      this.classes
         .put(
            "lite-amm-image-ad",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .p(250.0F, 108.0F)
               .nY()
               .Q(24.0F)
               .P(IR.b.DOUBLE)
               .a(this.normalRoundingData)
               .a(this.thickOutline)
               .b(new Jk(true, 0.0F, 0.0F, new aCN(Integer.MIN_VALUE), 20.0F, 10.0F, 10.0F))
         );
      this.classes
         .put(
            "lite-amm-alt",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).O(IR.b.DOUBLE).P(IR.b.DOUBLE).p(250.0F, 48.0F)
         );
      this.classes
         .put(
            "advertisement-popup-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(855.0F, 580.0F)
               .a(this.backgroundLightColor)
         );
      this.classes.put("advertisement-popup-image-carousel", new gM<gM<gM<?>>>().nX().p(800.0F, 450.0F));
      this.classes
         .put(
            "patchnotes-popup-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(1080.0F, 720.0F)
               .a(this.backgroundLightColor)
               .a(new Ji(13.0F))
               .a(new Jg(true, 1.0F, new aCN(-10395295)))
         );
      this.classes.put("patchnotes-popup-container-header", new gM<gM<gM<gM<?>>>>().a(new Ji(13.0F, true, true, false, false)).a(new aCN(-14671840)).N(60.0F));
      this.classes
         .put(
            "patchnotes-popup-container-content",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 0.83F)
               .a(new aCN(-15461356))
               .v(30.0F, 30.0F)
         );
      this.classes
         .put(
            "patchnotes-popup-container-footer",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(60.0F)
               .a(new Ji(13.0F, false, false, true, true))
               .a(new aCN(-14671840))
         );
      this.classes.put("patchnotes-popup-container-footer-button", new gM<gM<gM<?>>>().p(187.0F, 34.0F).oc());
      this.classes
         .put("full-screen-anchor-corners", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false)));
      this.classes
         .put(
            "full-screen-topleft-anchor",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE)).o(0.5F, 0.5F)
         );
      this.classes
         .put(
            "full-screen-anchor-center-top",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(new Kr(true, 0.5F), new Kr(false))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "full-screen-anchor-center-center",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).o(0.5F, 1.0F).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes.put("full-screen-left-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.5F, 1.0F));
      this.classes.put("full-screen-right-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).o(0.5F, 0.5F));
      this.classes.put("full-screen-right-anchor-full", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).o(0.5F, 1.0F));
      this.classes.put("full-screen-left-anchor-top", new gM<gM<gM<gM<?>>>>().O(8.0F).R(8.0F).o(1.0F, 0.5F));
      this.classes.put("full-screen-left-bottom-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.5F, 0.5F));
      this.classes
         .put(
            "full-screen-left-top-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(0.0F, 0.0F, Float.MAX_VALUE, Float.MAX_VALUE)
         );
      this.classes.put("full-screen-bottomleft-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.5F, 0.5F));
      this.classes
         .put(
            "top-left-icon-btn",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(40.0F, 40.0F).i(IR.b.DOUBLE, 0.0F, 0.0F, IR.b.DOUBLE)
         );
      this.classes.put("top-left-icon-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "lite-top-left-icon-btn",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(40.0F, 40.0F)
               .i(IR.b.NORMAL, 0.0F, 0.0F, IR.b.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("lite-top-left-icon-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "patch-notes-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .M(600.0F)
               .b(new Kr(false, 0.8F))
               .a(this.popupBackgroundColor)
         );
      this.classes.put("patch-notes-menu-header-container", new gM<gM<?>>().a(this.popupHeaderColor));
      this.classes.put("patch-notes-menu-badlion-divider", new gM<gM<gM<?>>>().K(1.0F).N(3.0F));
      this.classes
         .put(
            "patch-notes-menu-main-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .X(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "patch-notes-menu-title-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alW)
         );
      this.classes.put("patch-notes-menu-title-left-container", new gM<gM<gM<?>>>().a(new Kg()).L(1.0F));
      this.classes.put("patch-notes-menu-title-text", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oc().oA());
      this.classes
         .put(
            "patch-notes-menu-title-right-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).ob().M(200.0F).L(1.0F).P(IR.b.NORMAL)
         );
      this.classes.put("patch-notes-menu-title-date", new gM<gM<gM<gM<gM<?>>>>>().a(this.xxSmallTextData).oc().oA().P(IR.b.alR));
      this.classes.put("patch-notes-menu-title-link-icon", new gM<gM<gM<?>>>().p(IR.d.b.SMALL, IR.d.b.SMALL).oc());
      this.classes.put("patch-notes-menu-title-divider", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(3.0F).P(IR.b.NORMAL).Q(IR.b.alR));
      this.classes.put("patch-notes-menu-h1", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alP, this.h1Color)).aa(570.0F).t(IR.b.NORMAL, IR.b.NONE));
      this.classes.put("patch-notes-menu-h2", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alN, this.h2Color)).aa(570.0F).t(IR.b.alR, IR.b.NONE));
      this.classes.put("patch-notes-menu-h3", new gM<gM<gM<?>>>().a(this.defaultTextData).aa(570.0F));
      this.classes.put("patch-notes-menu-h4", new gM<gM<gM<?>>>().a(this.smallTextData).aa(570.0F));
      this.classes.put("patch-notes-menu-h5", new gM<gM<gM<?>>>().a(this.xxSmallTextData).aa(570.0F));
      this.classes.put("patch-notes-menu-h6", new gM<gM<gM<?>>>().a(this.xxSmallTextData).aa(570.0F));
      this.classes.put("patch-notes-menu-i", new gM<gM<gM<?>>>().a(this.xxSmallTextData).aa(570.0F));
      this.classes.put("patch-notes-menu-b", new gM<gM<gM<?>>>().a(this.xxSmallTextData).aa(570.0F));
      this.classes.put("patch-notes-menu-u", new gM<gM<gM<?>>>().a(this.xxSmallTextData).aa(570.0F));
      this.classes
         .put(
            "patch-notes-menu-ul-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(580.0F, 1.0F, 580.0F, Float.MAX_VALUE).O(IR.b.alR)
         );
      this.classes
         .put(
            "patch-notes-menu-ul-bullet-point", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.activeTabColor).p(6.0F, 6.0F).a(new Ji(true, 3.0F)).O(6.0F).P(IR.b.alR)
         );
      this.classes.put("patch-notes-menu-ul-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.xxSmallTextData).oc().R(IR.b.alR).aa(540.0F).N(true));
      this.classes.put("patch-notes-menu-line", new gM<gM<gM<gM<gM<?>>>>>().a(this.xxSmallTextData).N(true).aa(1020.0F).O(IR.b.alR));
      this.classes
         .put(
            "patch-notes-menu-footer-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(this.popupHeaderColor).K(1.0F).N(IR.d.a.alX)
         );
      this.classes
         .put(
            "patch-notes-menu-footer-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().M(200.0F).N(IR.d.c.NORMAL).a(this.activeTabColor).b(this.activeTabHoverColor).od()
         );
      this.classes
         .put("patch-notes-menu-footer-link", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alK, this.activeTabColor)).a(Ah.a.HALF).oA().od().O(IR.b.alR));
      this.classes
         .put(
            "tutorial-menu-main-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put("tutorial-menu-content-wrapper", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).K(1.0F).b(new Kg()));
      this.classes
         .put(
            "tutorial-menu-content-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(new Kg())
               .L(1.0F)
               .nX()
               .a(this.backgroundLightColor)
               .Y(IR.b.DOUBLE)
         );
      this.classes.put("tutorial-menu-button", new gM<gM<gM<gM<gM<?>>>>>().p(250.0F, 50.0F).O(IR.b.DOUBLE).Q(IR.b.NORMAL).od());
      this.classes.put("tutorial-menu-button-small", new gM<gM<gM<gM<gM<?>>>>>().p(150.0F, IR.d.c.SMALL).O(IR.b.NORMAL).Q(IR.b.NORMAL).od());
      this.classes
         .put(
            "tutorial-menu-step-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(530.0F).W(IR.c.NORMAL)
         );
      this.classes
         .put(
            "tutorial-menu-step-content-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).h(1.0F, 1.0F, 1300.0F, 460.0F).nX()
         );
      this.classes
         .put(
            "tutorial-menu-step-content-column-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(300.0F, 450.0F).t(IR.b.NONE, IR.b.NORMAL)
         );
      this.classes.put("tutorial-menu-step-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alO)).a(Ah.a.HALF, Ah.a.HALF).oA().od());
      this.classes.put("tutorial-menu-step-image-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes
         .put(
            "tutorial-menu-step-description-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.descriptionTextData).a(Ah.a.HALF, Ah.a.HALF).aa(1000.0F).N(true).t(IR.b.NORMAL, 0.0F).od()
         );
      this.classes
         .put(
            "tutorial-menu-step-image-text-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
               .t(IR.b.NORMAL, IR.b.NONE)
               .od()
               .v(IR.b.NORMAL, IR.b.NORMAL)
               .a(this.backgroundSuperDarkColor)
               .a(new Ji(true, 5.0F))
               .a(this.normalOutline)
         );
      this.classes
         .put("tutorial-menu-step-1-image", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(300.0F, 380.0F).oc());
      this.classes
         .put(
            "tutorial-menu-step-2-selector",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_AROUND))
               .p(380.0F, 420.0F)
               .a(this.backgroundLightColor)
               .oc()
               .t(IR.b.NONE, IR.b.NORMAL)
         );
      this.classes
         .put(
            "tutorial-menu-step-2-selector-line",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(IR.d.a.alW)
         );
      this.classes
         .put("tutorial-menu-step-2-selector-icon", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.a.alU, IR.d.a.alU).oc().a(new Ji(true, 5.0F)).a(this.normalOutline));
      this.classes.put("tutorial-menu-step-2-selector-image", new gM<gM<gM<?>>>().p(340.0F, 345.0F).od());
      this.classes.put("tutorial-menu-step-2-selector-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes
         .put(
            "tutorial-menu-step-3-menu-selector",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(380.0F, 260.0F)
               .a(this.backgroundLightColor)
               .t(IR.b.NONE, IR.b.NORMAL)
         );
      this.classes
         .put("tutorial-menu-step-3-menu-selector-image", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(300.0F, 189.0F));
      this.classes
         .put(
            "tutorial-menu-step-4-profile-selector",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(400.0F, 110.0F)
               .a(this.backgroundLightColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("tutorial-menu-step-4-profile-selector-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).od().N(true).aa(250.0F));
      this.classes
         .put(
            "tutorial-menu-step-4-profile-selector-subtext",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.descriptionTextData).a(Ah.a.HALF, Ah.a.HALF).od().N(true).aa(250.0F)
         );
      this.classes
         .put(
            "tutorial-menu-step-4-profile-selector-image",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(90.0F, 90.0F).P(IR.b.NORMAL).oc()
         );
      this.classes
         .put(
            "tutorial-menu-step-7-menu-selector",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(800.0F, 450.0F).a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "loading-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundOpacityColor)
         );
      this.classes.put("loading-menu-logo-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(700.0F, 200.0F).od());
      this.classes.put("loading-menu-logo-icon", new gM<gM<gM<?>>>().p(150.0F, 150.0F).oc());
      this.classes.put("loading-menu-logo-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.logoXXLargeTextData).R(IR.b.DOUBLE).oc().oA());
      this.classes
         .put(
            "loading-menu-loading-bar",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(500.0F, 25.0F).b(this.activeTabColor).a(this.normalOutline).a(new Ji(12.0F)).O(IR.b.DOUBLE).od()
         );
      this.classes.put("loading-menu-text", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.defaultTextData).O(IR.b.DOUBLE).Q(IR.b.DOUBLE).od().a(Ah.a.HALF).oA());
      this.classes.put("loading-menu-btn", new gM<gM<gM<gM<?>>>>().O(IR.b.DOUBLE).od().p(250.0F, IR.d.c.NORMAL));
      this.classes.put("loading-menu-btn-text", new gM<gM<?>>().a(this.defaultTextData));
      this.classes.put("unsupported-menu", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(new Kr(true), new Kr(false)));
      this.classes
         .put(
            "unsupported-menu-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .s(1.0F, 1.0F)
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
               .oc()
               .a(this.backgroundExtremeDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("unsupported-menu-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).oA().t(IR.b.NORMAL, IR.b.NONE).od());
      this.classes.put("unsupported-menu-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).oA().t(IR.b.NORMAL, IR.b.NONE).od());
      this.classes.put("unsupported-menu-button", new gM<gM<gM<gM<?>>>>().p(300.0F, 50.0F).t(IR.b.NORMAL, IR.b.NONE).od());
   }

   private void GO() {
      this.classes
         .put(
            "friends-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.LEFT, Ks.a.TOP)
               .M(400.0F)
               .b(new Kr(false))
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "friends-menu-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).N(70.0F).a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "friends-menu-avatar-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("friends-menu-avatar-player-head", new gM<gM<gM<gM<gM<?>>>>>().p(48.0F, 48.0F).oc().a(new Jg(2.0F, new aCN(-1), 5.0F)).a(new Ji(4.0F)));
      this.classes
         .put(
            "friends-menu-avatar-container-info",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(new Kg()).L(1.0F).Z(IR.c.NORMAL)
         );
      this.classes.put("friends-menu-avatar-username", new gM<gM<gM<?>>>().N(20.0F).oA());
      this.classes.put("friends-menu-avatar-status", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(22.0F));
      this.classes.put("friends-menu-avatar-online-status", new gM<gM<gM<?>>>().oA().oc());
      this.classes.put("friends-menu-avatar-online-btn", new gM<gM<gM<gM<?>>>>().p(20.0F, 20.0F).R(IR.b.NORMAL).oc());
      this.classes.put("friends-menu-avatar-online-btn-icon", new gM<gM<?>>().p(20.0F, 20.0F));
      this.classes.put("friends-menu-exit-btn", new gM<gM<gM<gM<gM<?>>>>>().O(IR.b.NORMAL).P(IR.b.NORMAL).oa().ob());
      this.classes
         .put(
            "friends-menu-search-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.alR)
               .a(this.containerLightColor)
         );
      this.classes
         .put("friends-menu-search-container-search", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.alR).a(this.normalButtonColor));
      this.classes.put("friends-menu-search-container-button-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc());
      this.classes
         .put(
            "friends-menu-submenu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.backgroundMediumColor)
               .a(new Kg())
               .N(IR.d.a.alW)
               .v(6.0F, IR.c.alR)
         );
      this.classes
         .put(
            "friends-menu-submenu-btn",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(188.0F, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc()
         );
      this.classes.put("friends-menu-submenu-btn-text", new gM<gM<?>>().oc());
      this.classes
         .put(
            "friends-menu-friends-parent-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
               .M(400.0F)
               .b(new Kg())
         );
      this.classes
         .put(
            "friends-menu-friends-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).r(25.0F, Float.MAX_VALUE).K(1.0F).t(6.0F, 0.0F)
         );
      this.classes
         .put("friends-menu-friends-container-divider", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(5.0F).i(IR.b.NORMAL, IR.b.DOUBLE, IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "friends-menu-friends-container-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(25.0F).v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("friends-menu-friends-container-header-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.SMALL)).p(340.0F, 20.0F).v(0.0F, IR.c.NORMAL));
      this.classes.put("friends-menu-friends-container-header-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put(
            "friends-menu-friends-search-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).r(1.0F, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "friends-menu-friends-request-search-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .r(1.0F, Float.MAX_VALUE)
               .v(IR.c.alR, IR.c.NONE)
         );
      this.classes
         .put(
            "friends-menu-friends-container-entry",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .b(this.normalButtonHoverColor)
               .K(1.0F)
               .N(60.0F)
               .v(IR.c.alR, IR.c.NORMAL)
         );
      this.classes
         .put(
            "friends-menu-friends-container-entry-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F)
         );
      this.classes.put("friends-menu-friends-container-entry-head", new gM<gM<gM<gM<?>>>>().p(48.0F, 48.0F).a(new Jg(2.0F, new aCN(-1), 5.0F)).a(new Ji(4.0F)));
      this.classes
         .put("friends-menu-friends-container-entry-insider", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().R(IR.b.NORMAL).a(new aCN(-741078)));
      this.classes
         .put(
            "friends-menu-friends-container-text-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(new Kg()).L(1.0F).R(IR.b.NORMAL)
         );
      this.classes.put("friends-menu-friends-container-entry-name", new gM<gM<?>>().oA());
      this.classes.put("lite-friends-menu-friends-container-entry-name", new gM<gM<?>>().a(this.xSmallTextData));
      this.classes
         .put(
            "friends-menu-friends-container-entry-status-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(20.0F).O(IR.b.alR)
         );
      this.classes
         .put("friends-menu-friends-container-entry-status", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK, new aCN(-8026747))).P(true).aa(280.0F).oc());
      this.classes
         .put("lite-friends-menu-friends-container-entry-status", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alL, new aCN(-8026747))).P(true).aa(280.0F).oc());
      this.classes
         .put(
            "friends-menu-friends-container-entry-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().R(IR.b.NORMAL).a(new aCN(0)).b(new aCN(0)).a(new Jg(false))
         );
      this.classes
         .put(
            "friends-menu-friends-container-entry-favorite",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).a(this.favoriteColor).b(this.activeTabHoverColor).oc().R(IR.b.NORMAL)
         );
      this.classes.put("friends-menu-friends-container-entry-accept-friend", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().R(IR.b.NORMAL));
      this.classes.put("friends-menu-friends-container-entry-deny-friend", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "friends-menu-friends-rc-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, 250.0F, Float.MAX_VALUE)
               .v(0.0F, IR.c.NORMAL)
         );
      this.classes
         .put("friends-menu-friends-rc-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("friends-menu-friends-rc-send", new gM<gM<gM<?>>>().p(22.0F, 19.0F).oc());
      this.classes.put("friends-menu-friends-rc-fav", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("friends-menu-friends-rc-connect", new gM<gM<gM<?>>>().p(13.0F, 21.0F).oc());
      this.classes.put("friends-menu-friends-rc-remove", new gM<gM<gM<?>>>().p(21.0F, 22.0F).oc());
      this.classes
         .put(
            "party-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.LEFT, Ks.a.TOP)
               .M(400.0F)
               .b(new Kr(false))
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "party-menu-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).N(50.0F).a(this.backgroundDarkColor)
         );
      this.classes.put("party-menu-header-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).oA().t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes.put("party-menu-exit-btn", new gM<gM<gM<gM<?>>>>().oc().ob().P(IR.b.NORMAL));
      this.classes
         .put(
            "party-menu-search-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.alR)
               .a(this.containerLightColor)
         );
      this.classes
         .put("party-menu-search-container-search", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.alR).a(this.normalButtonColor));
      this.classes.put("party-menu-search-container-button-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc());
      this.classes
         .put(
            "party-menu-parent-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
               .K(true)
               .K(1.0F)
               .b(new Kg())
         );
      this.classes.put("party-menu-no-party", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alN)).N(true).a(Ah.a.HALF, Ah.a.ZERO).aa(350.0F).nX());
      this.classes.put("party-menu-role-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alN)).N(true).aa(350.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "party-menu-member-container-entry",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .b(this.normalButtonHoverColor)
               .a(new Kg())
               .N(60.0F)
               .v(IR.c.alR, IR.c.NORMAL)
         );
      this.classes
         .put(
            "party-menu-member-container-entry-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).N(IR.d.a.alW)
         );
      this.classes.put("party-menu-member-container-entry-head", new gM<gM<gM<?>>>().p(48.0F, 48.0F).a(this.normalOutline));
      this.classes
         .put(
            "party-menu-member-container-text-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).M(190.0F).b(new Kg()).R(IR.b.NORMAL)
         );
      this.classes.put("party-menu-member-container-entry-name", new gM<gM<?>>().oA());
      this.classes.put("party-menu-invite-accept", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().ob());
      this.classes.put("party-menu-invite-deny", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "party-menu-member-rc-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, 250.0F, Float.MAX_VALUE)
               .v(0.0F, IR.c.NORMAL)
         );
      this.classes
         .put("party-menu-member-rc-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("party-menu-member-rc-icon", new gM<gM<gM<?>>>().p(25.0F, 25.0F).oc());
      this.classes
         .put(
            "party-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .N(IR.d.a.alW)
               .a(this.containerLightColor)
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes.put("party-menu-button-btn", new gM<gM<gM<gM<?>>>>().K(1.0F).N(40.0F).oc());
      this.classes.put("party-menu-button-btn-icon", new gM<gM<?>>().p(25.0F, 25.0F));
      aCN var1 = new aCN(-1089203180);
      aCN var2 = new aCN(-14737633);
      aCN var3 = new aCN(-13290187);
      aCN var4 = new aCN(-13290187);
      this.classes.put("voice-main-container", new gM<gM<gM<gM<gM<?>>>>>().a(Ks.a.CENTER, Ks.a.CENTER).a(new Jg(true, 3.0F, var3)).a(new Ji(12.0F)).a(var1));
      this.classes.put("voice-header-style", new gM<gM<gM<?>>>().a(new Ji(12.0F, true, true, false, false)).a(var2));
      this.classes.put("voice-footer-style", new gM<gM<gM<?>>>().a(new Ji(12.0F, false, false, true, true)).a(var2));
      this.classes.put("voice-rounded-element-style", new gM<gM<gM<gM<gM<?>>>>>().a(var2).b(var4).a(new Ji(4.0F)).oq());
      this.classes.put("voice-rounded-element-dark-style", new gM<gM<gM<gM<gM<?>>>>>().a(var1).b(var4).a(new Ji(4.0F)).oq());
      this.classes.put("voice-text-title-style", new gM<gM<gM<?>>>().a(new Jm(21, MT.ROBOTO_BOLD)).oA());
      this.classes.put("voice-text-content-style", new gM<gM<gM<?>>>().a(new Jm(19, MT.ROBOTO_REGULAR)).oA());
      this.classes.put("voice-text-content-dim-style", new gM<gM<gM<?>>>().a(new Jm(yx.Tp, MT.ROBOTO_REGULAR, 19)).oA());
      this.classes
         .put("hosted-world-progress-bar", new gM<gM<gM<gM<gM<?>>>>>().b(this.activeTabColor).a(this.backgroundColor).a(this.normalOutline).a(new Ji(6.0F)));
   }

   private void GP() {
      this.classes
         .put(
            "chat-dm-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(800.0F, 600.0F)
               .a(this.backgroundLightColor)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "chat-dm-menu-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(60.0F)
               .a(this.backgroundColor)
               .a(this.topRoundingData)
               .a(this.bottomOutline)
         );
      this.classes.put("chat-dm-menu-buttons", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F));
      this.classes
         .put(
            "chat-dm-menu-header-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .N(IR.d.a.alV)
               .a(new Kg())
               .t(IR.b.NONE, IR.b.NORMAL)
               .oc()
         );
      this.classes.put("chat-dm-menu-header-button-txt", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alL)).a(Ah.a.HALF).oA().oc());
      this.classes
         .put(
            "chat-dm-menu-sub-header",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(40.0F)
               .a(this.backgroundColor)
               .a(this.noRoundingData)
               .a(this.bottomOutline)
               .X(IR.c.alR)
         );
      this.classes
         .put(
            "chat-dm-menu-chats",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.HIDDEN))
               .a(new Kg())
               .L(1.0F)
               .P(IR.b.alR)
         );
      this.classes
         .put(
            "chat-dm-menu-open-chat",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .b(this.backgroundLightColor)
               .q(10.0F, Float.MAX_VALUE)
               .N(40.0F)
               .v(IR.c.NONE, IR.c.NORMAL)
               .nY()
               .a(this.noRoundingData)
               .a(new Jg(true, 1.0F, gM.DEFAULT_COLOR, this.outlineColor, gM.DEFAULT_COLOR, gM.DEFAULT_COLOR))
         );
      this.classes.put("chat-dm-menu-open-selected", new gM<gM<?>>().a(new aCN(-2145532929)));
      this.classes.put("chat-dm-menu-open-unread", new gM<gM<?>>().a(new aCN(-2130920957)));
      this.classes.put("chat-dm-menu-open-chat-flag", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alP, IR.d.b.alO).oc().a(this.noOutline).a(this.normalRoundingData));
      this.classes.put("chat-dm-menu-open-chat-insider", new gM<gM<?>>().p(IR.d.b.alP, IR.d.b.alP));
      this.classes.put("chat-dm-menu-chat-add", new gM<gM<gM<gM<?>>>>().p(34.0F, 34.0F).t(IR.b.NONE, IR.b.alR).oc());
      this.classes.put("chat-dm-menu-chat-add-icon", new gM<gM<gM<?>>>().p(30.0F, 30.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("chat-dm-menu-chat-add-icon-insider", new gM<gM<?>>().p(IR.d.b.alP, IR.d.b.alP));
      this.classes.put("chat-dm-menu-chat-add-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.NORMAL)).oA());
      this.classes.put("chat-dm-menu-chat-add-head", new gM<gM<gM<?>>>().p(IR.d.b.alP, IR.d.b.alP).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "chat-dm-menu-open-chat-head",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().a(new Jg(2.0F, new aCN(-1), 5.0F)).a(this.normalRoundingData)
         );
      this.classes.put("chat-dm-menu-open-chat-user", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).oA().t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes.put("chat-dm-menu-open-chat-exit-btn", new gM<gM<?>>().oc());
      this.classes.put("chat-dm-menu-exit-btn", new gM<gM<gM<?>>>().t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes.put("chat-dm-menu-chat-option", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().t(IR.b.NONE, IR.b.NORMAL));
      this.classes.put("chat-dm-menu-center-non-flex", new gM<gM<gM<?>>>().K(1.0F).b(new Kg()));
      this.classes
         .put(
            "chat-dm-menu-center",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .v(IR.c.alR, IR.c.NONE)
         );
      this.classes
         .put(
            "chat-dm-menu-history",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(300.0F, 40.0F)
               .m(250.0F, 10.0F)
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("chat-dm-menu-history-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes
         .put(
            "chat-dm-menu-chat-user-line",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(26.0F)
               .i(IR.b.DOUBLE, IR.b.NONE, IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "chat-dm-menu-chat-head",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).t(IR.b.NONE, IR.b.NORMAL).a(new Jg(2.0F, new aCN(-1), 5.0F)).a(this.normalRoundingData)
         );
      this.classes.put("chat-dm-menu-chat-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).t(IR.b.NONE, IR.b.NORMAL));
      this.classes.put("chat-dm-menu-chat-icon-insider", new gM<gM<?>>().a(new aCN(-741078)));
      this.classes.put("chat-dm-menu-chat-user", new gM<gM<gM<?>>>().a(new Jm(IR.a.NORMAL)).oA());
      this.classes.put("chat-dm-menu-chat-date", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.SMALL, new aCN(-6710887))).oA().R(IR.b.NORMAL).oc());
      this.classes
         .put("chat-dm-menu-chat-line", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).i(IR.b.NONE, IR.b.NORMAL, IR.b.alR, 42.0F).N(true).aa(700.0F));
      this.classes
         .put(
            "chat-dm-menu-chat-new",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(26.0F)
               .t(IR.b.alR, IR.b.NONE)
               .v(IR.c.NONE, IR.c.DOUBLE)
         );
      this.classes.put("chat-dm-menu-chat-new-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL, new aCN(-65536))).oA().t(IR.b.NONE, IR.b.DOUBLE).oc());
      this.classes.put("chat-dm-menu-chat-new-line", new gM<gM<gM<gM<gM<?>>>>>().a(new aCN(-1275133952)).N(2.0F).a(new Kg()).oc());
      this.classes.put("chat-dm-menu-chat-line-language", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).t(IR.b.alR, IR.b.NORMAL).N(true).aa(750.0F));
      this.classes
         .put(
            "chat-dm-menu-footer",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(70.0F)
               .a(this.backgroundColor)
               .a(this.bottomRoundingData)
         );
      this.classes.put("chat-dm-menu-input", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(54.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("chat-dm-menu-send", new gM<gM<gM<?>>>().p(54.0F, 54.0F).t(IR.b.NORMAL, IR.b.NORMAL));
   }

   private void GQ() {
      this.classes
         .put(
            "mod-category-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .N(IR.d.a.alT)
               .a(new Ko(1.0F))
               .t(IR.b.alR, IR.b.NONE)
               .v(0.0F, IR.c.NORMAL)
               .a(new Ji(false))
         );
      this.classes.put("mod-category-header-icon", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.activeTabColor).p(15.0F, 7.0F).oc().P(IR.b.NORMAL).a(new aCN()));
      this.classes.put("mod-category-header-text", new gM<gM<gM<?>>>().oc().oA());
      this.classes
         .put(
            "mods-container-mod-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new Jm(new aCN(-1), false, IR.a.alK, MT.OPEN_SANS_SEMIBOLD))
               .N(true)
               .a(Ah.a.HALF)
               .p(140.0F, 22.0F)
               .Q(true)
               .od()
         );
      this.classes
         .put("blc4-compact-mods-container-mod-text", new gM<gM<gM<gM<?>>>>().a(new Jm(new aCN(-1), false, 13, MT.OPEN_SANS_SEMIBOLD)).o(1.0F, 1.0F).Q(true));
      this.classes.put("mods-container-mod-icon", new gM<gM<gM<?>>>().p(44.0F, 44.0F).od());
      this.classes.put("blc4-compact-mods-container-mod-icon", new gM<gM<gM<?>>>().p(33.0F, 33.0F).od());
      this.classes
         .put("mods-container-new-features-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(new aCN(-1), false, IR.a.SMALL, MT.OPEN_SANS_SEMIBOLD)).oa().od().oA());
      this.classes
         .put("mods-container-new-features-text-subcat", new gM<gM<gM<gM<?>>>>().a(new Jm(new aCN(-1), false, IR.a.SMALL, MT.OPEN_SANS_SEMIBOLD)).ob().oA());
      this.classes.put("mods-container-mod-favorite", new gM<gM<gM<gM<?>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).a(this.favoriteColor).b(this.activeTabHoverColor));
      this.classes
         .put(
            "mods-container-section-mod-favorite",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).a(this.favoriteColor).b(this.activeTabHoverColor).ob()
         );
      this.classes
         .put(
            "blc4-mods-container-mod-favorite",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).a(this.favoriteColor).b(this.activeTabHoverColor).ob()
         );
      this.classes
         .put(
            "blc4-compact-mods-container-mod-favorite",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).a(this.favoriteColor).b(this.activeTabHoverColor).ob()
         );
      this.classes.put("mods-container-mod-delete", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).b(this.activeTabHoverColor));
      this.classes
         .put(
            "mods-container-new-toggle-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.c.SMALL).od()
         );
      this.classes
         .put(
            "lite-mods-container-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(IR.d.c.SMALL)
               .od()
         );
      this.classes
         .put(
            "blc4-mods-container-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(IR.d.c.SMALL)
               .od()
         );
      this.classes
         .put(
            "blc4-compact-mods-container-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(18.0F)
               .od()
               .O(IR.b.DOUBLE)
         );
      this.classes.put("mods-container-mod-toggle", new gM<gM<gM<?>>>().p(44.0F, IR.d.c.SMALL).R(24.0F));
      this.classes.put("lite-mods-container-mod-toggle", new gM<gM<?>>().p(44.0F, IR.d.c.SMALL));
      this.classes.put("blc4-mods-container-mod-toggle", new gM<gM<gM<?>>>().p(44.0F, IR.d.c.SMALL).R(55.0F));
      this.classes.put("blc4-compact-mods-container-mod-toggle", new gM<gM<gM<?>>>().p(44.0F, IR.d.c.SMALL).R(32.0F));
      this.classes
         .put(
            "mods-container-mod-text-new-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(30.0F, 15.0F, 200.0F, 20.0F)
               .k(0.0F, 5.0F, 0.0F, 5.0F)
               .a(new aCN(-1101768))
               .a(new Ji(5.0F))
               .a(new Jg(1.0F, new aCN(-1239007)))
               .O(-15.0F)
               .od()
         );
      this.classes
         .put(
            "mods-container-mod-text-new-container-row",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(30.0F, 15.0F, 200.0F, 20.0F)
               .k(0.0F, 5.0F, 0.0F, 5.0F)
               .a(new aCN(-1101768))
               .a(new Ji(5.0F))
               .a(new Jg(1.0F, new aCN(-1239007)))
               .oc()
         );
      this.classes
         .put(
            "mods-container-mod-text-new", new gM<gM<gM<gM<?>>>>().a(new Jm(new aCN(-1), false, IR.a.alJ, MT.OPEN_SANS_SEMIBOLD)).a(Ah.a.ZERO, Ah.a.HALF).oA()
         );
      this.classes.put("smm-mods-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "smm-mods-container-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()).k(1.0F, 0.0F, 6.0F, 1.0F)
         );
      this.classes
         .put(
            "smm-mods-container-main",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Kg(), new Kg())
         );
      this.classes
         .put(
            "smm-mods-container-dragdrop-row",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.alR, IR.c.alR)
               .h(500.0F, 1.0F, 500.0F, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "smm-mods-container-dragdrop-column",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).h(500.0F, 1.0F, 500.0F, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "smm-settings-container-mod",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(150.0F, 150.0F)
               .t(IR.b.alR, IR.b.alR)
               .v(IR.c.alO, IR.c.alO)
               .b(this.normalButtonHoverColor)
         );
      this.classes
         .put(
            "settings-container-settingscategory",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_EVENLY))
               .p(150.0F, 150.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
               .b(this.normalButtonHoverColor)
         );
      this.classes
         .put(
            "skyblock-center-igm-container-settingscategory",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_EVENLY))
               .p(190.0F, 190.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
               .b(this.normalButtonHoverColor)
         );
      this.classes.put("settings-container-text", new gM<gM<?>>().Q(IR.b.DOUBLE));
      this.classes
         .put(
            "smm-mods-container-mod",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(150.0F, 150.0F)
               .t(IR.b.alR, IR.b.alR)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .b(this.normalButtonHoverColor)
         );
      this.classes
         .put(
            "smm-row-mods-container-mod",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .N(41.0F)
               .M(228.0F)
               .t(IR.b.alR, IR.b.alR)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("row-mods-container-mod-outline", new gM<gM<?>>().a(new Jg(1.0F, new aCN(-1101768), 5.0F)));
      this.classes.put("smm-row-mods-container-mod-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.xxSmallTextData).P(true).aa(120.0F).oc());
      this.classes.put("smm-row-mods-container-mod-text-with-new", new gM<gM<?>>().aa(80.0F));
      this.classes.put("smm-row-mods-container-mod-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).oc());
      this.classes.put("smm-row-mods-container-mod-toggle", new gM<gM<gM<?>>>().p(44.0F, IR.d.c.SMALL).oc());
      this.classes.put("smm-mod-options", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "smm-mod-options-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(40.0F).v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("smm-mod-options-header-title", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).oA().oc());
      this.classes.put("smm-mod-options-info-container", new gM<gM<gM<?>>>().p(200.0F, 40.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)));
      this.classes.put("smm-mod-options-info-mod-credits-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).oc());
      this.classes
         .put("smm-mod-options-info-mod-credits-social-icon", new gM<gM<gM<?>>>().p(IR.d.b.alO, IR.d.b.alO).i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL));
      this.classes.put("smm-mod-options-exit-btn", new gM<gM<?>>().R(IR.b.NORMAL));
      this.classes.put("smm-mod-options-exit-icon", new gM<gM<gM<?>>>().ob().P(IR.b.NORMAL));
      this.classes
         .put("smm-mod-options-desc", new gM<gM<gM<gM<gM<?>>>>>().t(0.0F, IR.b.NORMAL).a(new Jm(IR.a.alL, this.secondaryTextColor)).aa(480.0F).P(true));
      this.classes.put("smm-mod-options-div", new gM<gM<gM<gM<?>>>>().a(new Ko(1.0F)).N(3.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "smm-mod-options-search",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Ko(1.0F), new Kg())
         );
      this.classes
         .put(
            "smm-mod-options-footer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes
         .put("smm-mod-options-footer-enable-btn", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).L(1.0F).oc().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes.put("smm-mod-options-footer-enable-btn-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes
         .put(
            "smm-mod-options-footer-disable-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).L(1.0F).oc().a(this.disabledButtonColor).b(this.disabledButtonHoverColor)
         );
      this.classes.put("smm-mod-options-footer-disable-btn-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes
         .put(
            "smm-mod-options-footer-reset-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Kg()).L(1.0F).P(IR.b.NORMAL).oc().a(this.normalButtonColor).b(this.normalButtonHoverColor)
         );
      this.classes.put("smm-mod-options-footer-reset-btn-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes
         .put(
            "smm-new-mod-tag-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(30.0F, 20.0F, 200.0F, 25.0F)
               .k(0.0F, 5.0F, 0.0F, 5.0F)
               .a(new aCN(-1101768))
               .a(new Ji(5.0F))
               .a(new Jg(1.0F, new aCN(-1239007)))
               .R(10.0F)
               .oc()
               .oA()
         );
      this.classes
         .put(
            "smm-new-mod-tag-container-text",
            new gM<gM<gM<gM<?>>>>().a(new Jm(new aCN(-1), false, IR.a.alK, MT.OPEN_SANS_SEMIBOLD)).a(Ah.a.ZERO, Ah.a.HALF).oA()
         );
      this.classes.put("cmm-mods-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put("lite-cmm-mods-container-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes.put("cmm-mods-container-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "new-mods-container-main",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Kg(), new Kg())
               .v(IR.c.NORMAL, 0.0F)
               .E(IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-cmm-mods-header-main",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .N(IR.d.a.alW)
               .v(0.0F, IR.c.NORMAL)
               .E(IR.b.NORMAL)
               .a(this.backgroundColor)
         );
      this.classes.put("lite-cmm-mods-header-dropdown", new gM<gM<gM<gM<gM<gM<?>>>>>>().oc().ob().K(0.2F).N(IR.d.c.NORMAL).a(new aCN(856624911)));
      this.classes.put("lite-cmm-mods-header-text", new gM<gM<gM<gM<?>>>>().a(new Jm(this.secondaryFontColor)).oA().oc());
      this.classes
         .put("lite-cmm-mods-header-btn", new gM<gM<gM<gM<gM<gM<?>>>>>>().q(1.0F, Float.MAX_VALUE).N(IR.d.c.NORMAL).oc().R(IR.b.NORMAL).v(0.0F, IR.c.DOUBLE));
      this.classes.put("lite-cmm-mods-header-btn-text", new gM<gM<?>>().a(new Jm(this.normalTextColor)));
      this.classes
         .put(
            "blc4-cmm-mods-container-main",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Kg(), new Kg())
               .v(IR.c.alR, 0.0F)
               .E(IR.b.DOUBLE)
               .B(24.0F)
         );
      this.classes
         .put(
            "cmm-mods-container-main",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Kg(), new Kg())
               .v(IR.c.alR, 0.0F)
               .E(IR.b.NORMAL)
         );
      this.classes
         .put(
            "cmm-mods-container-dragdrop",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(814.0F, 1.0F, 814.0F, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "cmm-compact-mods-container-dragdrop",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(814.0F, 1.0F, 814.0F, Float.MAX_VALUE).Z(6.0F)
         );
      this.classes
         .put(
            "cmm-mods-container-mod",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(150.0F, 150.0F)
               .i(IR.b.alR, 0.0F, IR.b.alR, IR.b.NORMAL)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "blc4-compact-mods-container-mod",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(118.0F, 118.0F)
               .i(8.0F, 0.0F, IR.b.alR, 10.0F)
               .v(IR.c.NORMAL, IR.c.alR)
         );
      this.classes
         .put(
            "blc4-compact-mods-container-mod-section",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(116.0F, 116.0F)
               .i(8.0F, 0.0F, IR.b.alR, 10.0F)
               .k(IR.c.NORMAL, IR.c.alR, 12.0F, IR.c.alR)
         );
      this.classes
         .put(
            "blc4-mods-container-mod",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(175.0F, 175.0F)
               .i(IR.b.NORMAL, 0.0F, IR.b.NORMAL, IR.b.DOUBLE)
               .v(IR.c.DOUBLE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "blc4-mods-container-mod-section",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(175.0F, 175.0F)
               .i(IR.b.NORMAL, 0.0F, IR.b.NORMAL, IR.b.DOUBLE)
               .k(IR.c.DOUBLE, IR.c.NORMAL, 32.0F, IR.c.NORMAL)
         );
      this.classes
         .put(
            "lite-mods-container-mod",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(190.0F, 190.0F)
               .i(IR.b.alR, 0.0F, IR.b.alR, IR.b.NORMAL)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "side-lite-mods-container-mod",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(148.0F, 148.0F)
               .i(IR.b.alR, 0.0F, IR.b.alR, IR.b.NORMAL)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("skyblock-all-mods-container-mod", new gM<gM<gM<?>>>().t(IR.b.alR, IR.b.alR).v(IR.c.NORMAL, IR.c.NORMAL));
      this.classes.put("skyblock-all-mods-divider", new gM<gM<gM<gM<?>>>>().N(5.0F).K(1.0F).i(IR.b.alR, IR.b.NORMAL, IR.b.alR, IR.b.alR));
      this.classes.put("lite-mods-container-mod-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.headerTextData).N(true).a(Ah.a.HALF).aa(160.0F).od());
      this.classes
         .put("side-lite-mods-container-mod-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.headerTextData.Jo().by(16)).N(true).a(Ah.a.HALF).aa(140.0F).od());
      this.classes.put("lite-mods-container-mod-icon", new gM<gM<gM<?>>>().p(54.0F, 54.0F).od());
      this.classes.put("side-lite-mods-container-mod-icon", new gM<gM<gM<?>>>().p(44.0F, 44.0F).od());
      this.classes
         .put(
            "lite-mods-container-setting",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(190.0F, 190.0F)
               .i(IR.b.alR, 0.0F, IR.b.alR, IR.b.NORMAL)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "lite-mods-container-setting-spacer",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.c.NORMAL)
         );
      this.classes.put("lite-mods-container-setting-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.headerTextData).N(true).a(Ah.a.HALF).aa(160.0F).od());
      this.classes.put("lite-mods-container-setting-icon", new gM<gM<gM<gM<?>>>>().p(80.0F, 80.0F).od().O(IR.b.NORMAL));
      this.classes.put("cmm-mod-options", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "cmm-mod-options-header-main",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Ko(1.0F)).r(1.0F, Float.MAX_VALUE)
         );
      this.classes.put("lite-cmm-mod-options-header-main", new gM<gM<?>>().a(this.backgroundColor));
      this.classes.put("lite-cmm-mod-options-header-back-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc().P(IR.b.NORMAL));
      this.classes.put("lite-cmm-mod-options-header-back-btn-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put(
            "cmm-mod-options-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Ko(1.0F)).N(40.0F).v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-cmm-mod-options-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Ko(1.0F)).N(IR.d.a.alW).v(0.0F, IR.b.NORMAL)
         );
      this.classes.put("cmm-mod-options-header-title", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).oA().oc());
      this.classes.put("lite-cmm-mod-options-header-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL, MT.ROBOTO_LIGHT)).oA().oc());
      this.classes.put("cmm-mod-options-header-title-secondary", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL, this.secondaryTextColor)).oA().oc());
      this.classes.put("cmm-mod-options-desc", new gM<gM<gM<gM<gM<?>>>>>().t(0.0F, IR.b.NORMAL).a(new Jm(IR.a.alL, this.secondaryTextColor)).oA().oc());
      this.classes.put("cmm-mod-options-div", new gM<gM<gM<gM<?>>>>().a(new Ko(1.0F)).N(3.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "cmm-mod-options-search",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Ko(1.0F), new Kg())
               .k(IR.c.alR, IR.c.DOUBLE, IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "cmm-mod-category-squares-options-search",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Ko(1.0F), new Kg())
               .k(IR.c.alR, IR.c.NONE, IR.c.alR, IR.c.alR)
         );
      this.classes
         .put("cmm-mod-options-footer-container", new gM<gM<gM<gM<?>>>>().K(1.0F).N(50.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND)));
      this.classes
         .put(
            "lite-cmm-mod-options-footer-container",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(50.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND)).a(this.backgroundColor)
         );
      this.classes
         .put("cmm-mod-options-footer-enable-btn", new gM<gM<gM<gM<gM<?>>>>>().p(225.0F, IR.d.c.NORMAL).oc().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes.put("cmm-mod-options-footer-enable-btn-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes
         .put(
            "cmm-mod-options-footer-disable-btn",
            new gM<gM<gM<gM<gM<?>>>>>().p(225.0F, IR.d.c.NORMAL).oc().a(this.disabledButtonColor).b(this.disabledButtonHoverColor)
         );
      this.classes.put("cmm-mod-options-footer-disable-btn-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes
         .put(
            "cmm-mod-options-footer-reset-btn",
            new gM<gM<gM<gM<gM<?>>>>>().p(225.0F, IR.d.c.NORMAL).oc().a(this.normalButtonColor).b(this.normalButtonHoverColor)
         );
      this.classes.put("cmm-mod-options-footer-reset-btn-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes.put("cmm-mod-options-category-button-btn", new gM<gM<?>>().od());
      this.classes
         .put(
            "cmm-new-mod-tag-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(30.0F, 20.0F, 200.0F, 25.0F)
               .k(0.0F, 5.0F, 0.0F, 5.0F)
               .a(new aCN(-1101768))
               .a(new Ji(5.0F))
               .a(new Jg(1.0F, new aCN(-1239007)))
               .R(10.0F)
               .oc()
               .oA()
         );
      this.classes
         .put(
            "cmm-new-mod-tag-container-text",
            new gM<gM<gM<gM<?>>>>().a(new Jm(new aCN(-1), false, IR.a.alK, MT.OPEN_SANS_SEMIBOLD)).a(Ah.a.ZERO, Ah.a.HALF).oA()
         );
      this.classes
         .put(
            "editing-tutorial",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
               .a(this.backgroundSuperDarkColor)
               .a(this.normalOutline)
               .a(this.roundingData)
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
         );
      this.classes.put("editing-tutorial-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).t(IR.b.NORMAL, IR.b.NONE).od().oA());
      this.classes.put("editing-tutorial-info", new gM<gM<gM<?>>>().od().oA());
      this.classes.put("editing-tutorial-info-bottom", new gM<gM<gM<gM<?>>>>().O(IR.b.NORMAL).od().oA());
      this.classes
         .put(
            "editing-full-screen-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "editing-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(new JX().f(new Kg()).e(new Kg()).d(new Ko(0.1F)))
               .p(500.0F, 600.0F)
         );
      this.classes.put("editing-anchor-popup", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(438.0F, 292.0F).od());
      this.classes
         .put(
            "editing-anchor-popup-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .o(1.0F, 1.0F)
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(this.roundingData)
         );
      this.classes.put("editing-anchor-popup-button-btn", new gM<gM<gM<gM<?>>>>().p(130.0F, 130.0F).a(this.backgroundColor).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("editing-anchor-popup-button-btn-icon", new gM<gM<?>>().o(0.6F, 0.6F));
      this.classes
         .put(
            "editing-anchor-button",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(280.0F, 280.0F).O(20.0F).od()
         );
      this.classes.put("editing-anchor-button-btn", new gM<gM<gM<?>>>().p(65.0F, 65.0F).od());
      this.classes.put("editing-anchor-button-below", new gM<gM<?>>().O(IR.b.NORMAL));
      this.classes.put("editing-sub-anchor-button", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).o(1.0F, 1.0F));
      this.classes
         .put("editing-align-anchor", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(150.0F, 150.0F).O(10.0F).od());
      this.classes.put("editing-align-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.NORMAL)).oA());
      this.classes.put("editing-align-element", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(60.0F, 60.0F).O(20.0F));
      this.classes.put("editing-align-button", new gM<gM<gM<gM<gM<?>>>>>().p(10.0F, 10.0F).t(5.0F, 5.0F).a(this.noRoundingData).a(this.squareOutline));
      this.classes.put("lite-addmod-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "lite-addmod-sub",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.alR, IR.c.NORMAL)
         );
      this.classes.put("lite-addmod-back", new gM<gM<?>>().p(42.0F, 42.0F));
      this.classes.put("lite-addmod-subtitle", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).oA().t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes.put("lite-addmod-filter", new gM<gM<gM<?>>>().p(42.0F, 42.0F).ob());
      this.classes
         .put(
            "lite-addmod-content",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "lite-addmod-mod",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(388.0F, 150.0F)
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("lite-addmod-mod-icon", new gM<gM<gM<gM<?>>>>().p(80.0F, 80.0F).t(0.0F, IR.b.DOUBLE).oc());
      this.classes
         .put(
            "lite-addmod-mod-text-wrapper",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).L(1.0F).a(new Kg()).W(IR.c.NORMAL)
         );
      this.classes.put("lite-addmod-mod-name", new gM<gM<gM<gM<gM<?>>>>>().a(this.headerTextData).P(true).aa(270.0F).Q(IR.b.alR));
      this.classes.put("lite-addmod-mod-description", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alL, this.secondaryTextColor)).N(true).aa(270.0F).Q(IR.b.alR));
      this.classes
         .put("lite-addmod-mod-bottom", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(40.0F).nY());
      this.classes.put("lite-addmod-mod-tags", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK, this.secondaryTextColor)).P(true).aa(270.0F).oc());
      this.classes
         .put(
            "lite-addmod-mod-add",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .q(1.0F, Float.MAX_VALUE)
               .N(IR.d.a.alU)
               .v(0.0F, IR.b.DOUBLE)
               .nY()
               .ob()
               .Q(IR.b.NORMAL)
               .P(IR.b.NORMAL)
               .a(this.activeTabColor)
               .b(this.activeTabHoverColor)
         );
   }

   private void GR() {
      this.classes
         .put(
            "insider-customize-text-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(1000.0F, 720.0F)
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundLightColor)
               .a(this.roundingData)
         );
      this.classes
         .put(
            "insider-customize-text-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "insider-customize-text-menu-title-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT)
         );
      this.classes.put("insider-customize-text-menu-title", new gM<gM<gM<?>>>().oc().oA());
      this.classes
         .put(
            "insider-customize-text-menu-building-block-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .N(370.0F)
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .v(IR.c.alR, IR.c.NORMAL)
               .X(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "insider-customize-text-menu-building-block-row-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.HIDDEN))
               .K(1.0F)
               .N(88.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("insider-customize-text-menu-building-block-row-delete-icon", new gM<gM<gM<?>>>().ob().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put(
            "insider-customize-text-menu-building-block-row-dnd-element",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 72.0F, Float.MAX_VALUE, 72.0F)
         );
      this.classes.put("insider-customize-text-menu-building-block-divider", new gM<gM<gM<?>>>().K(1.0F).N(3.0F));
      this.classes
         .put(
            "insider-customize-text-menu-building-block-options-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alX).v(IR.c.NORMAL, IR.c.NONE)
         );
      this.classes
         .put(
            "insider-customize-text-menu-background-width-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(400.0F).L(1.0F)
         );
      this.classes.put("insider-customize-text-menu-background-width-text", new gM<gM<gM<?>>>().a(Ah.a.ZERO, Ah.a.HALF).oA());
      this.classes.put("insider-customize-text-menu-background-width-slider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.c.SMALL).O(IR.b.NORMAL));
      this.classes.put("insider-customize-text-menu-building-blocks-options-button-btn", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).oc().R(IR.b.NORMAL));
      this.classes.put("insider-customize-text-menu-building-blocks-options-button-first", new gM<gM<?>>().ob());
      this.classes.put("insider-customize-text-menu-building-blocks-options-button-disabled", new gM<gM<?>>().a(this.disabledOutline));
      this.classes.put("insider-customize-text-menu-divider", new gM<gM<gM<?>>>().K(1.0F).N(3.0F));
      this.classes
         .put(
            "insider-customize-text-menu-variable-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.HIDDEN))
               .K(1.0F)
               .N(IR.d.a.alX)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .v(IR.c.NORMAL, IR.c.alR)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "insider-customize-text-menu-variable-dnd-element",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 54.0F, Float.MAX_VALUE, 54.0F)
         );
      this.classes
         .put(
            "insider-customize-text-menu-mod-text-element-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(150.0F, 40.0F, 150.0F, 72.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.NONE, IR.b.alR)
               .oc()
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "insider-customize-text-menu-mod-text-element-row-1-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(124.0F, 24.0F).od()
         );
      this.classes.put("insider-customize-text-menu-mod-text-element-input-field", new gM<gM<gM<?>>>().p(124.0F, 24.0F).oc());
      this.classes.put("insider-customize-text-menu-mod-text-element-input-field-input", new gM<gM<?>>().a(this.xxSmallTextData));
      this.classes
         .put(
            "insider-customize-text-menu-mod-text-element-variable-text",
            new gM<gM<gM<gM<gM<?>>>>>().a(this.xxSmallTextData).a(Ah.a.HALF, Ah.a.HALF).oc().aa(124.0F)
         );
      this.classes
         .put(
            "insider-customize-text-menu-mod-text-element-row-2-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT).O(IR.b.NORMAL)
         );
      this.classes
         .put("insider-customize-text-menu-mod-text-element-color-picker", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).P(IR.b.NORMAL).oc());
      this.classes.put("insider-customize-text-menu-mod-text-element-delete-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).ob().oc());
      this.classes
         .put(
            "insider-customize-text-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.containerLightColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .O(IR.b.NORMAL)
         );
      this.classes.put("insider-customize-text-menu-footer-button-btn", new gM<gM<?>>().p(250.0F, IR.d.c.NORMAL));
      this.classes.put("insider-customize-text-menu-reset-button", new gM<gM<gM<?>>>().a(this.disabledButtonColor).b(this.disabledButtonHoverColor));
      this.classes.put("insider-customize-text-menu-save-button", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes.put("insider-customize-text-menu-", new gM());
      this.classes
         .put("sidebar-insider-menu-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "sidebar-insider-menu-container-search",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "sidebar-insider-menu-remaining-time-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(64.0F)
               .v(IR.c.NORMAL, IR.b.NORMAL)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .a(this.normalRoundingData)
               .a(new Jg(1.0F, this.insiderColor))
               .a(this.containerLightColor)
         );
      this.classes.put("sidebar-insider-menu-insider-icon", new gM<gM<gM<?>>>().p(50.0F, 50.0F).P(IR.b.NORMAL));
      this.classes.put("sidebar-insider-menu-remaining-time-text", new gM<gM<gM<gM<?>>>>().aa(230.0F).P(true).oc());
      this.classes.put("sidebar-insider-menu-icon-info-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().N(true).a(Ah.a.HALF, Ah.a.ZERO).aa(450.0F).oc().od());
      this.classes
         .put(
            "sidebar-insider-menu-insider-setting",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).b(new Kn(new Kp(30.0F), new Kp(Float.MAX_VALUE))).X(IR.c.NONE).Z(IR.c.NONE)
         );
      this.classes.put("sidebar-insider-menu-insider-setting-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("sidebar-insider-menu-insider-setting-toggle", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("sidebar-insider-menu-insider-setting-color-picker", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("sidebar-insider-menu-insider-setting-input-field", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).ob().oc());
      this.classes.put("sidebar-insider-menu-insider-setting-input-field-input", new gM<gM<?>>().a(this.smallTextData));
      this.classes.put("sidebar-insider-menu-insider-setting-button-btn", new gM<gM<gM<gM<?>>>>().p(150.0F, IR.d.c.NORMAL).ob().oc());
      this.classes.put("sidebar-insider-menu-insider-setting-button-btn-text", new gM<gM<?>>().a(this.xxSmallTextData));
      this.classes.put("sidebar-insider-menu-insider-setting-text-info", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ONE, Ah.a.HALF).ob().oc().oA());
      this.classes
         .put("center-insider-menu-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes
         .put("lite-center-insider-menu-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes.put("skyblock-lite-center-insider-menu-container", new gM<gM<?>>().K(1.0F));
      this.classes
         .put(
            "center-insider-menu-container-search",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "center-insider-menu-remaining-time-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(64.0F)
               .v(IR.c.NORMAL, IR.b.NORMAL)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .a(this.normalRoundingData)
               .a(new Jg(1.0F, this.insiderColor))
               .a(this.containerLightColor)
         );
      this.classes.put("center-insider-menu-insider-icon", new gM<gM<gM<?>>>().p(50.0F, 50.0F).P(IR.b.NORMAL));
      this.classes.put("center-insider-menu-remaining-time-text", new gM<gM<gM<gM<?>>>>().aa(550.0F).P(true).oc());
      this.classes.put("center-insider-menu-icon-info-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alL, this.secondaryTextColor)).oA().oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "center-insider-menu-insider-setting",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).b(new Kn(new Kp(30.0F), new Kp(Float.MAX_VALUE))).X(IR.c.NONE).Z(IR.c.NONE)
         );
      this.classes.put("center-insider-menu-insider-setting-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("center-insider-menu-insider-setting-toggle", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("center-insider-menu-insider-setting-color-picker", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("center-insider-menu-insider-setting-input-field", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).ob().oc());
      this.classes.put("center-insider-menu-insider-setting-input-field-input", new gM<gM<?>>().a(this.smallTextData));
      this.classes.put("center-insider-menu-insider-setting-button-btn", new gM<gM<gM<gM<?>>>>().p(150.0F, IR.d.c.NORMAL).ob().oc());
      this.classes.put("center-insider-menu-insider-setting-button-btn-text", new gM<gM<?>>().a(this.xxSmallTextData));
      this.classes.put("center-insider-menu-insider-setting-text-info", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ONE, Ah.a.HALF).ob().oc().oA());
      this.classes
         .put(
            "nametag-border-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(600.0F, 720.0F)
               .a(this.normalRoundingData)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "nametag-border-menu-main-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "nametag-border-menu-preview-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).v(IR.c.NORMAL, IR.c.NORMAL).K(1.0F).N(IR.d.a.alX)
         );
      this.classes
         .put(
            "nametag-border-menu-preview-element",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .q(1.0F, 400.0F)
               .N(IR.d.a.alU)
               .oc()
               .a(this.containerLightColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("nametag-border-menu-preview-username", new gM<gM<gM<gM<gM<?>>>>>().a(this.minecraftTextData).a(Ah.a.HALF).oA().oc());
      this.classes
         .put(
            "nametag-border-menu-options-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU * 4)
         );
      this.classes
         .put(
            "nametag-border-menu-option-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU).v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes.put("nametag-border-menu-option-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("nametag-border-menu-option-dropdown", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("nametag-border-menu-option-slider-value", new gM<gM<gM<gM<gM<gM<?>>>>>>().ob().oc().P(IR.b.NORMAL).a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("nametag-border-menu-option-slider", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.SMALL).oc());
      this.classes.put("nametag-border-menu-divider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(3.0F).t(IR.b.alR, IR.b.NORMAL));
      this.classes
         .put(
            "nametag-border-menu-colors-title-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(30.0F).v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes.put("nametag-border-menu-colors-title", new gM<gM<gM<gM<gM<?>>>>>().a(this.subTitleTextData).oA().oc().a(Ah.a.ZERO, Ah.a.HALF));
      this.classes
         .put(
            "nametag-border-menu-colors-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .X(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "nametag-border-menu-color-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.c.SMALL).t(IR.b.alR, IR.b.NONE)
         );
      this.classes.put("nametag-border-menu-color-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("nametag-border-menu-color-picker", new gM<gM<gM<gM<gM<?>>>>>().p(44.0F, IR.d.c.SMALL).oc().ob().P(IR.b.NORMAL));
      this.classes.put("nametag-border-menu-delete-btn", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "nametag-border-menu-colors-add-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.c.NORMAL).X(IR.c.DOUBLE).O(IR.b.NORMAL)
         );
      this.classes.put("nametag-border-menu-colors-add-btn", new gM<gM<?>>().p(200.0F, IR.d.c.NORMAL));
      this.classes
         .put(
            "nametag-border-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
               .O(IR.b.NORMAL)
         );
      this.classes.put("nametag-border-menu-footer-button-btn", new gM<gM<?>>().p(150.0F, IR.d.c.NORMAL));
      this.classes.put("nametag-border-menu-save-button", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes
         .put(
            "hd-skin-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(910.0F, 600.0F)
               .a(this.backgroundLightColor)
         );
      this.classes.put("hd-skin-menu-help-btn", new gM<gM<gM<?>>>().oc().P(IR.b.NORMAL));
      this.classes.put("hd-skin-menu-help-btn-icon", new gM());
      this.classes
         .put("hd-skin-menu-main-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(550.0F));
      this.classes
         .put(
            "hd-skin-menu-left-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(500.0F)
               .L(1.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes
         .put("hd-skin-menu-inputs-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(130.0F));
      this.classes
         .put(
            "hd-skin-menu-input-line",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.c.NORMAL).t(IR.b.alR, IR.b.NONE)
         );
      this.classes.put("hd-skin-menu-name-label", new gM<gM<gM<?>>>().oA().oc());
      this.classes
         .put("hd-skin-menu-name-input", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(400.0F).L(1.0F).ob());
      this.classes.put("hd-skin-menu-name-button", new gM<gM<?>>().p(196.0F, IR.d.c.NORMAL));
      this.classes.put("hd-skin-menu-name-upload-button", new gM<gM<gM<gM<?>>>>().a(this.activeTabColor).b(this.activeTabHoverColor).R(IR.b.NORMAL));
      this.classes
         .put(
            "hd-skin-menu-available-skins-label-row",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU)
         );
      this.classes.put("hd-skin-menu-available-skins-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes
         .put(
            "hd-skin-menu-available-skins-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .B(0.0F)
               .E(6.0F)
               .K(1.0F)
               .b(new Kg())
         );
      this.classes
         .put(
            "hd-skin-menu-skin-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.alR, IR.b.NONE)
               .P(IR.b.NORMAL)
               .K(1.0F)
               .N(100 + IR.c.DOUBLE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put("hd-skin-menu-skin-labels-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(100.0F).L(1.0F));
      this.classes.put("hd-skin-menu-skin-label", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ONE, Ah.a.HALF).a(this.xxSmallTextData).K(1.0F).L(0.25F));
      this.classes
         .put(
            "hd-skin-menu-skin-info-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(200.0F).L(1.0F).Z(IR.c.NORMAL)
         );
      this.classes.put("hd-skin-menu-skin-info-text", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ZERO, Ah.a.HALF).a(this.xxSmallTextData).K(1.0F).L(0.25F));
      this.classes.put("hd-skin-menu-skin-info-approved", new gM<gM<?>>().a(new Jm(this.activeTabColor, IR.a.alK)));
      this.classes.put("hd-skin-menu-skin-info-denied", new gM<gM<?>>().a(new Jm(this.disabledButtonColor, IR.a.alK)));
      this.classes
         .put("hd-skin-menu-skin-info-line", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).L(0.25F));
      this.classes.put("hd-skin-menu-skin-info-toggle", new gM<gM<gM<?>>>().nY().p(40.0F, 20.0F));
      this.classes
         .put("hd-skin-menu-skin-skin-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(150.0F).L(1.0F));
      this.classes.put("hd-skin-menu-skin-skin", new gM<gM<gM<gM<?>>>>().a(new Kg()).L(1.0F).P(IR.b.NORMAL));
      this.classes.put("hd-skin-menu-skin-delete-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put("hd-skin-menu-right-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F));
      this.classes
         .put("hd-skin-menu-player-preview-header", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alW));
      this.classes.put("hd-skin-menu-player-preview-text", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("hd-skin-menu-player-preview-element", new gM<gM<gM<?>>>().K(1.0F).b(new Kg()));
   }

   private void GS() {
      this.classes.put("cosmetics-menu-header-container", new gM<gM<?>>().a(this.noOutline));
      this.classes
         .put(
            "cosmetics-menu-left-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(300.0F)
               .L(1.0F)
               .a(this.containerLightColor)
               .a(new Jg(true, 1.0F, this.outlineColor, this.outlineColor, new aCN(0), new aCN(0)))
         );
      this.classes
         .put(
            "lite-cosmetics-menu-left-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(210.0F)
               .L(1.0F)
               .a(this.containerLightColor)
               .a(new Jg(true, 1.0F, this.outlineColor, this.outlineColor, new aCN(0), new aCN(0)))
         );
      this.classes
         .put(
            "cosmetics-menu-outfits-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("cosmetics-menu-outfits-button-btn", new gM<gM<gM<?>>>().K(1.0F).N(IR.d.c.NORMAL));
      this.classes.put("cosmetics-menu-outfits-button-btn-text", new gM());
      this.classes
         .put(
            "cosmetics-menu-category-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "cosmetics-menu-category-tab-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .t(IR.b.alR, 0.0F)
               .a(this.noOutline)
         );
      this.classes.put("cosmetics-menu-category-tab-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("cosmetics-menu-category-tab-btn-text", new gM<gM<gM<?>>>().a(this.subTitleTextData).oA());
      this.classes
         .put(
            "lite-cosmetics-menu-category-tab-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .t(IR.b.alR, 0.0F)
               .a(this.noOutline)
         );
      this.classes.put("lite-cosmetics-menu-category-tab-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("lite-cosmetics-menu-category-tab-btn-text", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).aa(150.0F).P(true));
      this.classes
         .put(
            "cosmetics-menu-center-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F).a(this.topOutline)
         );
      this.classes
         .put(
            "cosmetics-menu-submenu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(50.0F)
               .v(IR.c.NORMAL, IR.c.alR)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("cosmetics-menu-submenu-btn", new gM<gM<gM<gM<?>>>>().t(0.0F, IR.b.alR).M(150.0F).L(1.0F));
      this.classes.put("cosmetics-menu-cosmetics-search", new gM<gM<gM<gM<gM<gM<?>>>>>>().K(0.25F).L(1.0F).oc().ob().P(IR.b.alR));
      this.classes.put("lite-cosmetics-menu-cosmetics-search", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).L(1.0F).t(0.0F, IR.b.alR).oc());
      this.classes
         .put(
            "cosmetics-menu-cosmetics-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
               .X(IR.c.alO)
         );
      this.classes
         .put(
            "cosmetics-menu-cosmetic-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(230.0F, 270.0F).t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "cosmetics-menu-cosmetic-title-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU)
         );
      this.classes.put("cosmetics-menu-cosmetic-title", new gM<gM<gM<gM<gM<gM<?>>>>>>().P(true).aa(186.0F).R(IR.b.NORMAL).oc().P(true));
      this.classes.put("cosmetics-menu-cosmetic-favorite-icon", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).ob().oc().P(IR.b.NORMAL));
      this.classes
         .put(
            "cosmetics-menu-cosmetic-image-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "cosmetics-menu-cosmetic-image-side-buttons-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(155.0F)
         );
      this.classes.put("cosmetics-menu-cosmetic-image", new gM<gM<gM<?>>>().p(135.0F, 155.0F).od());
      this.classes.put("cosmetics-menu-cosmetic-image-preview", new gM<gM<gM<?>>>().p(135.0F, 155.0F).nX());
      this.classes
         .put("cosmetics-menu-cosmetic-image-side-buttons-left", new gM<gM<gM<gM<gM<?>>>>>().p(30.0F, 155.0F).a(this.noOutline).a(this.noColor).b(this.noColor));
      this.classes
         .put(
            "cosmetics-menu-cosmetic-image-side-buttons-right", new gM<gM<gM<gM<gM<?>>>>>().p(30.0F, 155.0F).a(this.noOutline).a(this.noColor).b(this.noColor)
         );
      this.classes
         .put(
            "cosmetics-menu-cosmetic-bottom-row",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alU)
               .v(IR.c.NONE, IR.c.NORMAL)
               .nY()
         );
      this.classes
         .put(
            "lite-cosmetics-menu-cosmetic-bottom-row",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NONE, IR.c.NORMAL)
               .nY()
         );
      this.classes
         .put("cosmetics-menu-cosmetic-bottom-left", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.333F, 1.0F));
      this.classes
         .put("cosmetics-menu-cosmetic-bottom-middle", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(0.333F, 1.0F));
      this.classes
         .put("cosmetics-menu-cosmetic-bottom-right", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).o(0.333F, 1.0F));
      this.classes.put("cosmetics-menu-cosmetic-bottom-premium-icon", new gM<gM<gM<gM<?>>>>().p(30.0F, 30.0F).t(0.0F, IR.b.alR).oc());
      this.classes.put("cosmetics-menu-cosmetic-bottom-premium-hover-text-tooltip-text", new gM<gM<gM<gM<?>>>>().aa(400.0F).N(true).a(Ah.a.ZERO, Ah.a.HALF));
      this.classes.put("cosmetics-menu-cosmetic-color-picker", new gM<gM<gM<?>>>().p(30.0F, 30.0F).oc());
      this.classes.put("cosmetics-menu-cosmetic-color-picker-fake", new gM<gM<?>>().p(30.0F, IR.d.a.alU));
      this.classes
         .put(
            "cosmetics-menu-cosmetic-settings-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().a(this.noColor).b(this.noColor).a(this.noOutline)
         );
      this.classes
         .put(
            "cosmetics-menu-cosmetic-settings-btn-icon",
            new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).a(this.iconData.getColor()).b(this.iconData.oh())
         );
      this.classes.put("cosmetics-menu-cosmetic-buy-btn", new gM<gM<gM<?>>>().p(107.0F, 30.0F).oc());
      this.classes.put("cosmetics-menu-cosmetic-toggle", new gM<gM<gM<?>>>().p(45.0F, 25.0F).oc());
      this.classes
         .put(
            "cosmetics-menu-right-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(500.0F)
               .L(1.0F)
               .a(new aCN(0))
               .a(new Jg(true, 1.0F, this.outlineColor, new aCN(0), new aCN(0), this.outlineColor))
         );
      this.classes
         .put(
            "cosmetics-menu-player-preview-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("cosmetics-menu-player-preview-text", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oA().oc());
      this.classes.put("cosmetics-menu-player-preview", new gM<gM<gM<?>>>().K(1.0F).b(new Kg()));
      this.classes
         .put(
            "cosmetics-outfit-menu-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(600.0F, 750.0F)
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .a(this.popupBackgroundColor)
         );
      this.classes
         .put(
            "cosmetics-outfit-menu-header-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.popupHeaderColor)
               .a(this.topRoundingData)
         );
      this.classes.put("cosmetics-outfit-menu-title", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oA().oc());
      this.classes.put("cosmetics-outfit-menu-exit-btn", new gM<gM<gM<?>>>().ob().oc());
      this.classes
         .put(
            "cosmetics-outfit-menu-outfits-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(650.0F)
         );
      this.classes
         .put(
            "cosmetics-outfit-menu-outfits-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "cosmetics-outfit-menu-outfit-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(279.0F, 279.0F)
               .t(IR.b.alR, IR.b.alR)
               .a(this.normalOutline)
         );
      this.classes.put("cosmetics-outfit-menu-outfit-container-active", new gM<gM<?>>().a(new Jg(this.selectedOutlineColor)));
      this.classes
         .put(
            "cosmetics-outfit-menu-outfit-header-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alW).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("cosmetics-outfit-menu-outfit-header-title-input", new gM<gM<gM<gM<gM<?>>>>>().oc().a(Ah.a.ZERO, Ah.a.HALF).M(235.0F).L(1.0F));
      this.classes.put("cosmetics-outfit-menu-outfit-header-delete-icon", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).ob().oc().P(-IR.b.alR));
      this.classes
         .put(
            "cosmetics-outfit-menu-outfit-listing-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.NORMAL)
               .K(false)
         );
      this.classes
         .put(
            "cosmetics-outfit-menu-outfit-listing-row",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(30.0F)
         );
      this.classes.put("cosmetics-outfit-menu-outfit-listing", new gM<gM<gM<gM<?>>>>().a(Ah.a.ZERO, Ah.a.HALF).t(IR.b.alR, 0.0F).oA());
      this.classes
         .put("cosmetics-outfit-menu-add-outfit-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 1.0F));
      this.classes.put("cosmetics-outfit-menu-add-outfit-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("cosmetics-outfit-menu-add-outfit-label", new gM<gM<gM<gM<gM<?>>>>>().R(IR.b.alR).oc().a(Ah.a.HALF).oA());
      this.classes
         .put(
            "cosmetics-outfit-menu-footer-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).v(IR.c.NORMAL, IR.c.NORMAL).K(1.0F).N(IR.d.a.alW)
         );
      this.classes.put("cosmetics-outfit-menu-footer-cancel-btn", new gM<gM<?>>().p(200.0F, IR.d.c.NORMAL));
      this.classes.put("cosmetics-outfit-menu-footer-apply-btn", new gM<gM<?>>().p(200.0F, IR.d.c.NORMAL));
      this.classes
         .put(
            "lite-cosmetics-menu-cosmetic-title",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.subHeaderTextData).a(Ah.a.HALF, Ah.a.HALF).aa(186.0F).P(true).O(IR.b.NORMAL).oa()
         );
      this.classes
         .put(
            "lite-cosmetics-menu-cosmetic-title-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(IR.d.a.alU)
               .v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("lite-cosmetics-menu-cosmetic-favorite-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "lite-cosmetics-menu-cosmetic-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(256.0F, 270.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "lite-cosmetics-menu-cosmetics-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes.put("cosmetic-wheel", new gM());
      this.classes.put("cosmetic-wheel-bg", new gM<gM<?>>().a(this.containerLightColor));
      this.classes.put("cosmetic-wheel-lines", new gM<gM<?>>().a(this.backgroundDarkColor));
      this.classes.put("cosmetic-wheel-center", new gM<gM<?>>().a(this.backgroundDarkColor));
      this.classes.put("cosmetic-wheel-outline", new gM<gM<?>>().a(this.activeTabColor));
      this.classes
         .put(
            "cosmetic-wheel-element",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
               .nX()
               .o(0.52174F, 0.52174F)
         );
      this.classes.put("cosmetic-wheel-icon", new gM<gM<gM<?>>>().od().o(0.85F, 0.85F));
      this.classes.put("cosmetic-wheel-name", new gM<gM<gM<gM<?>>>>().od().a(Ah.a.HALF, Ah.a.ZERO).o(1.0F, 0.1F));
      this.classes.put("cosmetic-wheel-hovered", new gM<gM<gM<?>>>().a(this.activeTabHoverColor).a(new Jm(this.activeTabColor)));
      this.classes.put("cosmetic-wheel-button", new gM<gM<?>>().p(30.0F, 30.0F));
      this.classes.put("abstract-cosmetic-wheel-wheel", new gM<gM<gM<?>>>().a(Ks.a.CENTER, Ks.a.CENTER).p(575.0F, 575.0F));
      this.classes.put("abstract-cosmetic-wheel-center", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "abstract-cosmetic-wheel-logo-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).O(30.0F).o(1.0F, 0.3F)
         );
      this.classes.put("abstract-cosmetic-wheel-logo", new gM<gM<gM<?>>>().p(175.0F, 50.0F).oc());
      this.classes.put("abstract-cosmetic-wheel-logo-text", new gM<gM<?>>().a(new Jm(new aCN(-1), MT.FJALLA_ONE, IR.a.NORMAL)));
      this.classes
         .put("abstract-cosmetic-wheel-keybinds-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 0.25F));
      this.classes
         .put(
            "abstract-cosmetic-wheel-menu-button",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(82.0F, 30.0F).nX()
         );
      this.classes
         .put("abstract-cosmetic-wheel-menu-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.xxSmallTextData).a(Ah.a.ZERO, Ah.a.HALF).R(IR.b.alR).oc().oA());
      this.classes.put("abstract-cosmetic-wheel-menu-keybind", new gM<gM<gM<gM<gM<?>>>>>().p(20.0F, 20.0F).ob().P(IR.b.alR).oc());
      this.classes.put("abstract-cosmetic-wheel-navigation", new gM<gM<gM<gM<?>>>>().od().O(IR.b.NORMAL).p(140.0F, 28.0F));
      this.classes.put("abstract-cosmetic-wheel-", new gM());
      this.classes
         .put(
            "abstract-cosmetic-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(993.0F, 720.0F)
               .a(this.normalRoundingData)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-header-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alW).a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-left-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(400.0F)
               .L(1.0F)
               .a(new Ji(5.0F, false, false, true, false))
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-left-icon-keybinds",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(400.0F)
               .L(0.2F)
               .a(new Ji(5.0F, false, false, true, false))
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-left-title-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alU)
               .X(IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("abstract-cosmetic-menu-left-title", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oc().oA());
      this.classes.put("abstract-cosmetic-menu-divider", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(5.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "abstract-cosmetic-menu-current-cosmetic-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).v(IR.c.NONE, IR.c.NORMAL).K(0.4F).N(130.0F)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-current-cosmetic-icon-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(100.0F)
         );
      this.classes.put("abstract-cosmetic-menu-current-cosmetic-icon", new gM<gM<?>>().p(100.0F, 100.0F));
      this.classes.put("abstract-cosmetic-menu-current-cosmetic-name", new gM<gM<gM<gM<?>>>>().a(Ah.a.HALF).od().oA());
      this.classes
         .put(
            "abstract-cosmetic-menu-current-cosmetic-manage-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(0.6F).N(130.0F).v(IR.c.alR, IR.c.NORMAL)
         );
      this.classes.put("abstract-cosmetic-menu-current-cosmetic-remove-btn", new gM<gM<gM<gM<?>>>>().p(95.0F, IR.d.c.NORMAL).P(IR.b.NORMAL).Q(IR.b.NORMAL));
      this.classes.put("abstract-cosmetic-menu-current-cosmetic-keybind-element", new gM<gM<gM<gM<?>>>>().K(0.98F).N(IR.d.c.NORMAL).Q(IR.b.NORMAL));
      this.classes.put("abstract-cosmetic-menu-current-auto-cosmetic-keybind", new gM<gM<gM<?>>>().K(0.98F).N(IR.d.c.NORMAL));
      this.classes
         .put(
            "abstract-cosmetic-menu-wheel-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(375.0F).O(IR.b.alR)
         );
      this.classes.put("abstract-cosmetic-menu-wheel", new gM<gM<?>>().p(375.0F, 375.0F));
      this.classes.put("abstract-cosmetic-menu-wheel-navigation", new gM<gM<gM<?>>>().p(125.0F, 30.0F).nX());
      this.classes
         .put(
            "abstract-cosmetic-menu-buy-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).nY().N(IR.d.a.alW).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("abstract-cosmetic-menu-buy-btn", new gM<gM<gM<?>>>().p(150.0F, IR.d.c.NORMAL).t(IR.b.NONE, IR.b.NORMAL));
      this.classes
         .put(
            "abstract-cosmetic-menu-right-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()).Z(IR.c.NORMAL)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-right-header-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU)
         );
      this.classes.put("abstract-cosmetic-menu-right-header-title", new gM<gM<gM<gM<gM<?>>>>>().a(this.subTitleTextData).R(IR.b.NORMAL).oc().oA());
      this.classes.put("abstract-cosmetic-menu-right-header-search", new gM<gM<gM<gM<?>>>>().ob().oc().p(300.0F, IR.d.c.NORMAL));
      this.classes
         .put(
            "abstract-cosmetic-menu-right-elements-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(540.0F)
               .a(this.containerLightColor)
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-right-elements-search-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .E(IR.b.alR)
               .B(IR.b.alR)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-emote-list-element-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.alR, IR.b.alR)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .p(174.0F, 174.0F)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-emote-list-element-header-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(20.0F)
         );
      this.classes.put("abstract-cosmetic-menu-emote-list-element-favorite", new gM<gM<gM<?>>>().a(this.favoriteColor).p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put("abstract-cosmetic-menu-emote-list-element-repeat", new gM<gM<gM<gM<?>>>>().b(this.normalButtonHoverColor).ob().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put(
            "abstract-cosmetic-menu-emote-list-element-locked",
            new gM<gM<gM<gM<?>>>>().b(this.normalButtonHoverColor).R(IR.b.alR).p(IR.d.b.NORMAL, IR.d.b.NORMAL)
         );
      this.classes
         .put(
            "abstract-cosmetic-menu-emote-list-element-image-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(100.0F).od()
         );
      this.classes.put("abstract-cosmetic-menu-emote-list-element-image", new gM<gM<?>>().p(100.0F, 100.0F));
      this.classes
         .put(
            "abstract-cosmetic-menu-emote-list-footer-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alW)
         );
      this.classes.put("abstract-cosmetic-menu-emote-list-element-name", new gM<gM<gM<gM<gM<?>>>>>().oc().a(Ah.a.HALF).aa(140.0F).P(true));
      this.classes
         .put(
            "abstract-cosmetic-menu-right-footer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).nY().N(IR.d.a.alW).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("abstract-cosmetic-menu-right-wheel-keybind", new gM<gM<gM<?>>>().p(205.0F, IR.d.c.NORMAL).oc());
      this.classes.put("abstract-cosmetic-menu-right-emote-menu-keybind", new gM<gM<gM<gM<?>>>>().p(262.0F, IR.d.c.NORMAL).oc().R(8.0F));
      this.classes
         .put(
            "new-cosmetics-menu-left-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(false)
               .L(1.0F)
               .M(172.0F)
               .a(this.backgroundColor)
               .P(IR.b.DOUBLE)
         );
      this.classes
         .put(
            "new-cosmetics-menu-category-tab-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .K(0.9F)
               .N(IR.d.c.NORMAL)
               .od()
               .O(IR.b.DOUBLE)
               .a(this.noOutline)
         );
      this.classes.put("new-cosmetics-menu-category-tab-centered", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes.put("new-cosmetics-menu-category-tab-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("new-cosmetics-menu-category-tab-btn-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alL, MT.ROBOTO_REGULAR)).aa(150.0F).P(true));
      this.classes
         .put(
            "new-cosmetics-menu-middle-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).L(1.0F).a(new Kg()).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "new-cosmetics-menu-right-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .o(0.3F, 1.0F)
               .t(IR.b.DOUBLE, IR.b.DOUBLE)
               .a(this.backgroundDarkColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "new-cosmetics-menu-cosmetics-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(0.0F, IR.c.alR)
         );
      this.classes
         .put(
            "new-cosmetics-element",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(247.0F, 247.0F)
               .a(this.backgroundDarkColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("new-cosmetics-store-menu-element-preview", new gM<gM<gM<?>>>().p(120.0F, 120.0F).nX());
      this.classes
         .put(
            "new-cosmetic-element-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(60.0F).v(0.0F, IR.b.NORMAL)
         );
      this.classes.put("new-cosmetic-element-toggle", new gM<gM<gM<?>>>().p(58.0F, 29.0F).nX());
      this.classes
         .put(
            "new-cosmetics-menu-element-header-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alL, MT.ROBOTO_REGULAR)).a(new Kg()).L(1.0F).P(true).a(Ah.a.HALF)
         );
   }

   private void GT() {
      this.classes.put("left-blcs-menu-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "left-blcs-menu-container-search",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Ko(1.0F), new Kg())
         );
      this.classes
         .put("left-blcs-menu-mod-option-parent", new gM<gM<gM<gM<?>>>>().R(IR.b.DOUBLE).h(480.0F, 0.0F, 480.0F, Float.MAX_VALUE).X(IR.b.DOUBLE + IR.b.NORMAL));
      this.classes.put("left-blcs-menu-mod-option-big-parent", new gM<gM<gM<?>>>().K(1.0F).N(60.0F));
      this.classes.put("left-blcs-menu-mod-option-label", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK)).oc().N(true).aa(250.0F));
      this.classes.put("left-blcs-menu-mod-option-reset-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).ob().oc());
      this.classes.put("left-blcs-menu-mod-option-reset-btn-icon", new gM<gM<?>>().p(IR.d.b.SMALL, IR.d.b.SMALL));
      this.classes.put("left-blcs-menu-mod-option-keybind", new gM<gM<gM<?>>>().oc().R(IR.b.NORMAL));
      this.classes.put("left-blcs-menu-mod-option-slider", new gM<gM<gM<gM<gM<?>>>>>().a(net.badlion.a.zw.a.BLOCK).N(16.0F).a(new Kg()).O(IR.b.NORMAL));
      this.classes.put("left-blcs-menu-mod-option-slider-value", new gM<gM<gM<gM<gM<?>>>>>().ob().oc().a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("left-blcs-menu-mod-option-dropdown", new gM<gM<gM<gM<?>>>>().p(180.0F, IR.d.c.SMALL).oc().ob());
      this.classes.put("left-blcs-menu-mod-option-toggle", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("left-blcs-menu-mod-option-btn", new gM<gM<gM<gM<?>>>>().p(100.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("left-blcs-menu-mod-option-btn-text", new gM());
      this.classes
         .put(
            "left-blcs-menu-category-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "left-blcs-menu-category-container-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().oc().R(IR.b.NORMAL).a(new Jm(this.secondaryFontColor)).a(Ah.a.HALF, Ah.a.HALF).N(true).aa(400.0F)
         );
      this.classes
         .put("center-blcs-menu-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "center-blcs-menu-container-out-game", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "center-blcs-menu-container-search",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "lite-settings-center-blcs-menu-container-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(0.0F, IR.c.NORMAL)
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundColor)
         );
      this.classes
         .put(
            "lite-settings-center-blcs-menu-container-profiles-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundColor)
               .v(0.0F, IR.c.alR)
         );
      this.classes.put("lite-settings-center-blcs-menu-container-header-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).ob().oc());
      this.classes.put("lite-settings-center-blcs-menu-container-header-btn-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes
         .put(
            "lite-settings-center-blcs-menu-container-search",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .v(IR.c.alR, 0.0F)
               .K(1.0F)
               .b(new Kg())
         );
      this.classes.put("center-blcs-menu-mod-option-parent", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).r(1.0F, Float.MAX_VALUE).R(IR.b.DOUBLE).X(IR.b.DOUBLE));
      this.classes.put("center-blcs-menu-mod-option-big-parent", new gM<gM<gM<?>>>().K(1.0F).N(60.0F));
      this.classes.put("center-blcs-menu-mod-option-label", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK)).oc().N(true).aa(500.0F));
      this.classes.put("center-blcs-menu-mod-option-reset-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).ob().oc());
      this.classes.put("center-blcs-menu-mod-option-reset-btn-icon", new gM<gM<?>>().p(IR.d.b.SMALL, IR.d.b.SMALL));
      this.classes.put("center-blcs-menu-mod-option-keybind", new gM<gM<gM<?>>>().oc().R(IR.b.NORMAL));
      this.classes.put("center-blcs-menu-mod-option-slider", new gM<gM<gM<gM<gM<?>>>>>().a(net.badlion.a.zw.a.BLOCK).N(16.0F).a(new Kg()).O(IR.b.NORMAL));
      this.classes.put("lite-blcs-menu-mod-option-slider", new gM<gM<gM<gM<gM<?>>>>>().a(net.badlion.a.zw.a.BLOCK).N(8.0F).a(new Kg()).O(IR.b.alR));
      this.classes.put("center-blcs-menu-mod-option-slider-value", new gM<gM<gM<gM<gM<?>>>>>().ob().oc().a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("lite-blcs-menu-mod-option-slider-value", new gM<gM<gM<gM<gM<gM<?>>>>>>().ob().oc().a(this.xSmallTextData).a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("center-blcs-menu-mod-option-dropdown", new gM<gM<gM<gM<?>>>>().p(180.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("lite-blcs-menu-mod-option-dropdown", new gM<gM<gM<gM<?>>>>().a(net.badlion.a.zw.a.BLOCK).p(300.0F, IR.d.c.NORMAL).oc());
      this.classes.put("center-blcs-menu-mod-option-toggle", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("lite-blcs-menu-mod-option-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(44.0F, 22.0F).oc().P(IR.b.NORMAL).a(this.toggleSwitchData));
      this.classes
         .put("lite-blcs-menu-mod-option-label", new gM<gM<gM<gM<gM<gM<?>>>>>>().aa(300.0F).N(IR.d.c.SMALL).oc().a(this.xSmallTextData).a(Ah.a.ZERO, Ah.a.ONE));
      this.classes.put("lite-blcs-menu-mod-option-swipe", new gM<gM<?>>().ob());
      this.classes.put("lite-blcs-menu-mod-option-tab-first", new gM<gM<?>>().ob());
      this.classes
         .put("lite-blcs-menu-mod-option-tab", new gM<gM<gM<gM<gM<gM<?>>>>>>().q(1.0F, Float.MAX_VALUE).N(IR.d.c.NORMAL).v(0.0F, IR.c.alR).oc().P(IR.b.NORMAL));
      this.classes.put("center-blcs-menu-mod-option-btn", new gM<gM<gM<gM<?>>>>().p(100.0F, IR.d.c.SMALL).ob().oc());
      this.classes.put("center-blcs-menu-mod-option-btn-text", new gM());
      this.classes
         .put(
            "center-blcs-menu-category-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-center-blcs-menu-category-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "center-blcs-menu-category-container-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().oc().R(IR.b.NORMAL).a(new Jm(this.secondaryFontColor)).a(Ah.a.HALF, Ah.a.HALF).N(true).aa(400.0F)
         );
      this.classes
         .put(
            "controls-menu-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.DOUBLE)
               .M(800.0F)
               .b(new Kr(false))
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "controls-menu-top-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(92.0F)
               .v(IR.c.alR, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes
         .put(
            "controls-menu-setting-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(0.5F).t(IR.b.alR, IR.b.NONE).N(IR.d.a.alU)
         );
      this.classes.put("controls-menu-setting-button", new gM<gM<gM<?>>>().p(300.0F, IR.d.c.NORMAL).oc());
      this.classes.put("controls-menu-setting-slider-label", new gM<gM<gM<gM<?>>>>().a(Ah.a.ONE, Ah.a.HALF).oc().oA());
      this.classes.put("controls-menu-setting-slider", new gM<gM<gM<gM<?>>>>().p(150.0F, 16.0F).oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "controls-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .X(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "controls-menu-button-category",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alV).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("controls-menu-button-category-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes
         .put(
            "controls-menu-button-row",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alU)
               .Z(IR.c.NORMAL)
               .X(IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put("controls-menu-button-row-left-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.6F, 1.0F));
      this.classes.put("controls-menu-button-row-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes
         .put("controls-menu-button-row-right-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).o(0.4F, 1.0F));
      this.classes
         .put(
            "controls-menu-button-row-keybind",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).p(200.0F, IR.d.c.NORMAL).P(IR.b.NORMAL).oc()
         );
      this.classes.put("controls-menu-button-row-reset-btn", new gM<gM<gM<?>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "controls-menu-bottom-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("controls-menu-bottom-button", new gM<gM<gM<?>>>().oc().p(200.0F, IR.d.c.NORMAL));
   }

   private void GU() {
      this.classes
         .put(
            "multiplayer-menu-server-wrapper", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(700.0F)
               .L(1.0F)
               .a(this.backgroundLightColor)
               .t(IR.b.DOUBLE, 0.0F)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-title-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alW).a(this.backgroundDarkColor)
         );
      this.classes.put("multiplayer-menu-server-listing-title", new gM<gM<gM<gM<gM<?>>>>>().a(this.titleTextData).oc().a(Ah.a.HALF).oA());
      this.classes
         .put(
            "multiplayer-menu-server-listing-header-buttons-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("multiplayer-menu-server-listing-header-btn", new gM<gM<gM<gM<?>>>>().t(0.0F, IR.b.alR).M(150.0F).L(1.0F));
      this.classes.put("lite-multiplayer-menu-server-listing-header-btn", new gM<gM<gM<gM<?>>>>().t(0.0F, IR.b.alR).M(150.0F).L(1.0F));
      this.classes.put("lite-multiplayer-menu-server-listing-header-btn-text", new gM<gM<?>>().a(this.smallTextData));
      this.classes
         .put(
            "multiplayer-menu-server-listing-search-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("multiplayer-menu-server-listing-search", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes
         .put(
            "multiplayer-menu-server-listing-servers-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-servers-container-sub",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .v(IR.c.alR, IR.c.NORMAL)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-buttons-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(100.0F)
               .nY()
               .v(IR.c.alR, IR.c.alR)
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-buttons-container-extra",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(150.0F)
               .nY()
               .v(IR.c.alR, IR.c.alR)
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-buttons-row-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(46.0F)
         );
      this.classes.put("multiplayer-menu-server-listing-manage-button-btn", new gM<gM<gM<gM<?>>>>().a(new Kg()).L(1.0F).t(IR.b.alR, IR.b.alR));
      this.classes
         .put(
            "multiplayer-menu-server-listing-manage-button-extra-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).a(this.activeTabColor).b(this.activeTabHoverColor).L(1.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("lite-multiplayer-menu-server-listing-manage-button-btn", new gM<gM<gM<gM<?>>>>().a(new Kg()).L(1.0F).t(IR.b.alR, IR.b.alR));
      this.classes.put("lite-multiplayer-menu-server-listing-manage-button-btn-text", new gM<gM<?>>().a(this.smallTextData));
      this.classes
         .put(
            "lite-multiplayer-menu-server-listing-manage-button-extra-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).a(this.activeTabColor).b(this.activeTabHoverColor).L(1.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("lite-multiplayer-menu-server-listing-manage-button-extra-btn-text", new gM<gM<?>>().a(this.smallTextData));
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, 0.0F)
               .K(1.0F)
               .N(90.0F)
         );
      this.classes.put("multiplayer-menu-server-listing-server-icon", new gM<gM<gM<?>>>().p(75.0F, 75.0F).oc());
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-lines",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F).Z(IR.c.NORMAL)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-line-1",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(22.0F).Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.minecraftTextData).a(Ah.a.ZERO, Ah.a.HALF).oc().aa(320.0F).P(true)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-player-count",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(Ah.a.ONE, Ah.a.HALF).a(this.minecraftTextData).ob().oc().p(200.0F, 22.0F)
         );
      this.classes.put("multiplayer-menu-server-listing-server-ping", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).R(IR.b.alR).P(IR.b.alR).oc());
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-line-2",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(43.0F)
         );
      this.classes.put("multiplayer-menu-server-listing-server-description", new gM<gM<gM<gM<?>>>>().a(this.minecraftTextData).p(510.0F, 40.0F).N(true));
      this.classes
         .put(
            "multiplayer-menu-server-listing-server-bac-info",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).ob().M(50.0F).L(1.0F)
         );
      this.classes
         .put("multiplayer-menu-server-listing-server-bac-count", new gM<gM<gM<gM<gM<?>>>>>().a(this.minecraftTextData).a(Ah.a.ONE, Ah.a.HALF).oA().oc());
      this.classes.put("multiplayer-menu-server-listing-server-bac-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().R(IR.b.alR));
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, 0.0F)
               .K(1.0F)
               .N(165.0F)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-header",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(35.0F)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-favicon",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).a(this.favoriteColor).b(this.activeTabHoverColor).oc()
         );
      this.classes
         .put("multiplayer-menu-server-listing-bac-server-name", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alN)).a(Ah.a.ZERO, Ah.a.HALF).oA().R(10.0F).oc());
      this.classes.put("multiplayer-menu-server-listing-bac-server-ping", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).P(IR.b.alR).ob().oc());
      this.classes.put("multiplayer-menu-server-listing-bac-server-connect", new gM<gM<gM<?>>>().p(100.0F, 30.0F).oc());
      this.classes.put("multiplayer-menu-server-listing-bac-server-divider", new gM<gM<gM<gM<?>>>>().a(new Kg()).N(2.0F).t(IR.b.alR, 0.0F));
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-info",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes.put("multiplayer-menu-server-listing-bac-server-icon", new gM<gM<?>>().p(105.0F, 105.0F));
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-info-side",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()).R(IR.b.NORMAL)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-info-players",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).N(30.0F)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-info-count",
            new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ONE, Ah.a.HALF).a(this.minecraftTextData).oc().p(200.0F, 22.0F)
         );
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-info-bac-count",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(Ah.a.ONE, Ah.a.HALF).a(this.minecraftTextData).a(new aCN(-476107)).oc().ob().oA()
         );
      this.classes
         .put("multiplayer-menu-server-listing-bac-server-info-bac-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put(
            "multiplayer-menu-server-listing-bac-server-description",
            new gM<gM<gM<gM<gM<?>>>>>().a(this.minecraftTextData).a(Ah.a.ZERO, Ah.a.HALF).aa(500.0F).N(true)
         );
      this.classes
         .put(
            "direct-connect-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(720.0F, 370.0F)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "direct-connect-menu-header-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alV)
               .a(this.backgroundMediumColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("direct-connect-menu-header-text", new gM<gM<gM<?>>>().a(Ah.a.HALF, Ah.a.HALF).oA());
      this.classes
         .put(
            "direct-connect-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "direct-connect-menu-preview-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(130.0F)
         );
      this.classes
         .put(
            "direct-connect-menu-server-address-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alX).O(IR.b.NORMAL)
         );
      this.classes.put("direct-connect-menu-text-label", new gM<gM<gM<?>>>().a(Ah.a.ZERO, Ah.a.ONE).oA());
      this.classes.put("direct-connect-menu-server-address-input-field", new gM<gM<gM<?>>>().K(1.0F).N(IR.d.c.NORMAL));
      this.classes
         .put(
            "direct-connect-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.containerLightColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("direct-connect-menu-footer-button", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.NORMAL).oc());
      this.classes.put("direct-connect-menu-footer-join-button", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes
         .put(
            "add-edit-server-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(720.0F, 400.0F)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "add-edit-server-menu-header-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alV)
               .a(this.backgroundMediumColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("add-edit-server-menu-header-text", new gM<gM<gM<?>>>().a(Ah.a.HALF, Ah.a.HALF).oA());
      this.classes
         .put(
            "add-edit-server-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "add-edit-server-menu-input-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alX).O(IR.b.NORMAL)
         );
      this.classes.put("add-edit-server-menu-text-label", new gM<gM<gM<?>>>().a(Ah.a.ZERO, Ah.a.ONE).oA());
      this.classes.put("add-edit-server-menu-input-field", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.c.NORMAL).O(IR.b.alR));
      this.classes.put("add-edit-server-menu-list-button", new gM<gM<gM<?>>>().K(1.0F).N(IR.d.c.NORMAL));
      this.classes
         .put(
            "add-edit-server-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.containerLightColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("add-edit-server-menu-footer-button", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.NORMAL).oc());
      this.classes.put("add-edit-server-menu-footer-join-button", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
   }

   private void GV() {
      this.classes
         .put(
            "esc-menu-container",
            new gM<gM<gM<gM<?>>>>().h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).od()
         );
      this.classes
         .put("esc-menu-header", new gM<gM<gM<gM<gM<?>>>>>().p(420.0F, 100.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).od().O(155.0F));
      this.classes
         .put(
            "esc-overlay-menu-header", new gM<gM<gM<gM<gM<?>>>>>().p(420.0F, 100.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).od().O(50.0F)
         );
      this.classes.put("esc-menu-logo", new gM<gM<gM<?>>>().o(0.8F, 1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes.put("esc-menu-logo-text", new gM<gM<?>>().a(this.logoLargeTextData));
      this.classes
         .put(
            "esc-menu-buttons-container",
            new gM<gM<gM<gM<?>>>>().h(420.0F, 1.0F, 420.0F, Float.MAX_VALUE).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).od()
         );
      this.classes
         .put(
            "esc-menu-button-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(206.0F, IR.d.a.alV)
               .t(IR.b.alR, 0.0F)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes.put("esc-menu-button-btn-text", new gM());
      this.classes.put("esc-menu-button-insider", new gM<gM<?>>().a(this.insiderColor));
      this.classes
         .put(
            "esc-menu-large-button-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(420.0F, IR.d.a.alV)
               .t(IR.b.alR, 0.0F)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes.put("esc-menu-large-button-btn-text", new gM());
      this.classes
         .put(
            "lite-esc-menu-button-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(206.0F, IR.d.a.alV)
               .t(IR.b.alR, 0.0F)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes.put("lite-esc-menu-button-btn-text", new gM<gM<?>>().a(this.subHeaderTextData));
      this.classes
         .put(
            "lite-esc-menu-large-button-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(420.0F, IR.d.a.alV)
               .t(IR.b.alR, 0.0F)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes.put("lite-esc-menu-large-button-btn-text", new gM<gM<?>>().a(this.subHeaderTextData));
      this.classes
         .put(
            "esc-menu-reload-resources-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .p(275.0F, IR.d.a.alV)
               .nY()
               .Q(IR.b.DOUBLE)
               .R(IR.b.DOUBLE)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes
         .put(
            "esc-menu-cosmetics-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .p(275.0F, IR.d.a.alV)
               .nY()
               .Q(IR.b.DOUBLE)
               .P(IR.b.DOUBLE)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes.put("esc-menu-reload-resources-btn-text", new gM());
      this.classes
         .put(
            "lite-esc-menu-reload-resources-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .p(275.0F, IR.d.a.alV)
               .nY()
               .Q(IR.b.DOUBLE)
               .R(IR.b.DOUBLE)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes
         .put(
            "lite-esc-menu-cosmetics-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .p(275.0F, IR.d.a.alV)
               .nY()
               .Q(IR.b.DOUBLE)
               .P(IR.b.DOUBLE)
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
         );
      this.classes.put("lite-esc-menu-cosmetics-btn-text", new gM<gM<?>>().a(this.subHeaderTextData));
      this.classes.put("lite-esc-menu-reload-resources-btn-text", new gM<gM<?>>().a(this.subHeaderTextData));
      this.classes
         .put(
            "escape-menu-search-field",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .P(IR.b.DOUBLE)
               .Q(IR.b.DOUBLE)
               .nY()
               .h(0.0F, 0.0F, Float.MAX_VALUE, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "escape-menu-search-container-mc",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .P(0.0F)
               .Q(0.0F)
               .nY()
               .h(0.0F, 0.0F, Float.MAX_VALUE, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "escape-menu-search-field-input",
            new gM<gM<gM<gM<gM<?>>>>>().p(275.0F, 40.0F).a(this.mediumButtonColor).b(this.normalButtonHoverColor).a(this.mediumOutline)
         );
      this.classes
         .put(
            "escape-menu-search-field-input-full",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().N(40.0F).K(1.0F).a(this.mediumButtonColor).b(this.mediumButtonHoverColor).a(this.mediumOutline)
         );
      this.classes
         .put(
            "escape-menu-search-field-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Ji(4.0F))
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
               .a(net.badlion.a.zw.a.BLOCK)
               .p(470.0F, 450.0F)
               .Q(IR.b.alR)
         );
      this.classes
         .put(
            "escape-menu-search-field-container-mc",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Ji(4.0F))
               .a(this.mediumButtonColor)
               .b(this.mediumButtonHoverColor)
               .a(this.mediumOutline)
               .i(0.0F, 0.0F, 0.0F, 0.0F)
               .g(0.0F, 0.0F, 0.0F, 0.0F)
               .a(net.badlion.a.zw.a.BLOCK)
         );
      this.classes
         .put(
            "gsm-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(500.0F, 500.0F)
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundLightColor)
         );
      this.classes.put("gsm-search", new gM<gM<gM<?>>>().p(480.0F, 40.0F).a(this.containerLightColor));
      this.classes
         .put(
            "gsm-results",
            new gM<gM<gM<gM<gM<?>>>>>()
               .p(480.0F, 430.0F)
               .Y(IR.c.NORMAL)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .B(0.0F)
         );
      this.classes.put("gsm-no-results", new gM<gM<gM<gM<gM<?>>>>>().p(480.0F, 50.0F).O(IR.b.NORMAL).od().oA());
      this.classes
         .put(
            "gsm-result-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(460.0F, 50.0F)
               .t(IR.b.alR, 0.0F)
               .v(IR.c.alR, IR.c.alR)
               .a(this.noColor)
               .a(this.noOutline)
         );
      this.classes.put("gsm-result-icon", new gM<gM<gM<gM<?>>>>().p(35.0F, 35.0F).P(IR.b.NORMAL).oc());
      this.classes.put("gsm-result-text", new gM<gM<gM<gM<?>>>>().N(true).aa(400.0F).oc());
      this.classes.put("gsm-result-desc", new gM<gM<gM<gM<?>>>>().p(20.0F, 20.0F).R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "gsm-result-more-info",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().N(true).oA().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL).oc().a(this.secondaryTextColor)
         );
      this.classes.put("gsm-hover-tooltip-help-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL).oc());
      this.classes.put("resource-pack-element-hover", new gM<gM<?>>().b(this.normalButtonHoverColor));
      this.classes
         .put(
            "resource-pack-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(1200.0F)
               .b(new Kr(false))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "lite-resource-pack-menu-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(new Kr(true), new Kr(false))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "lite-resource-pack-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(1200.0F).b(new Kg()).t(20.0F, 0.0F).od()
         );
      this.classes
         .put(
            "resource-pack-menu-main-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.alR)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "resource-pack-menu-column-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(588.0F)
               .L(1.0F)
               .t(0.0F, IR.b.alR)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "resource-pack-menu-column-header-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundMediumColor)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.topRoundingData)
         );
      this.classes.put("resource-pack-menu-column-header-title", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oA().oc());
      this.classes.put("resource-pack-menu-column-header-search", new gM<gM<gM<gM<?>>>>().p(250.0F, IR.d.c.NORMAL).oc().ob());
      this.classes.put("resource-pack-menu-column-header-sort-dropdown", new gM<gM<gM<gM<?>>>>().p(150.0F, IR.d.c.NORMAL).R(IR.b.NORMAL).oc());
      this.classes.put("resource-pack-menu-column-header-add-profile-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).ob().oc());
      this.classes.put("resource-pack-menu-column-header-add-profile-btn-icon", new gM<gM<?>>().p(IR.d.b.alO, IR.d.b.alO));
      this.classes.put("resource-pack-menu-column-header-profiles-dropdown", new gM<gM<gM<gM<?>>>>().p(300.0F, IR.d.c.NORMAL).R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "resource-pack-menu-column-body-anchor",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
               .a(this.bottomRoundingData)
         );
      this.classes
         .put(
            "resource-pack-menu-column-body-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .M(568.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .E(6.0F)
               .B(0.0F)
         );
      this.classes
         .put(
            "resource-pack-menu-column-folder-entry-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(42.0F).t(IR.b.alR, 0.0F)
         );
      this.classes.put("lite-resource-pack-menu-column-folder-entry-container", new gM<gM<gM<?>>>().a(this.normalRoundingData).a(this.normalOutline));
      this.classes
         .put(
            "resource-pack-menu-column-folder-entry-toggle",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.activeTabColor).p(20.0F, 9.0F).oc().P(IR.b.NORMAL).a(new aCN())
         );
      this.classes.put("lite-resource-pack-menu-column-folder-entry-toggle", new gM<gM<gM<?>>>().R(IR.b.NORMAL).p(18.0F, 10.0F));
      this.classes.put("resource-pack-menu-column-folder-entry-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).P(IR.b.NORMAL).oc());
      this.classes.put("lite-resource-pack-menu-column-folder-entry-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
      this.classes.put("resource-pack-menu-column-folder-entry-name", new gM<gM<gM<gM<?>>>>().oc().aa(476.0F).P(true));
      this.classes.put("lite-resource-pack-menu-column-folder-entry-name", new gM<gM<gM<gM<gM<?>>>>>().a(this.subHeaderTextData).oc().aa(476.0F).P(true));
      this.classes.put("resource-pack-menu-column-resource-folder-packs-divider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(3.0F).t(IR.b.alR, IR.b.NONE));
      this.classes
         .put(
            "resource-pack-menu-column-resource-pack-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(80.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("resource-pack-menu-column-resource-pack-container-incompatible", new gM<gM<?>>().a(this.disabledOutline));
      this.classes.put("resource-pack-menu-column-resource-pack-image", new gM<gM<gM<?>>>().p(66.0F, 66.0F).P(IR.b.NORMAL));
      this.classes
         .put(
            "resource-pack-menu-column-resource-pack-info",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(420.0F).L(1.0F)
         );
      this.classes.put("resource-pack-menu-column-resource-pack-title", new gM<gM<gM<?>>>().aa(420.0F).P(true));
      this.classes.put("lite-resource-pack-menu-column-resource-pack-title", new gM<gM<gM<?>>>().a(this.minecraftTextData).a(Ah.a.ZERO, Ah.a.HALF));
      this.classes.put("resource-pack-menu-column-resource-pack-description", new gM<gM<gM<?>>>().aa(400.0F).N(true));
      this.classes
         .put(
            "resource-pack-menu-column-resource-pack-right-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F)
         );
      this.classes
         .put(
            "resource-pack-menu-column-resource-pack-favorite",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).a(this.favoriteColor).b(this.activeTabHoverColor).ob()
         );
      this.classes
         .put(
            "resource-pack-menu-column-resource-pack-warning",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).a(this.disabledButtonColor).ob().nY()
         );
      this.classes.put("resource-pack-menu-column-resource-pack-warning-hover-text-tooltip-text", new gM<gM<gM<?>>>().aa(250.0F).N(true));
      this.classes
         .put(
            "resource-pack-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("lite-resource-pack-menu-footer-container", new gM<gM<?>>().a(this.bottomRoundingData));
      this.classes.put("resource-pack-menu-footer-button", new gM<gM<gM<?>>>().p(250.0F, IR.d.c.NORMAL).t(IR.b.NONE, IR.b.alR));
      this.classes.put("lite-resource-pack-menu-footer-btn", new gM<gM<gM<?>>>().p(250.0F, IR.d.c.NORMAL).t(IR.b.NONE, IR.b.alR));
      this.classes.put("lite-resource-pack-menu-footer-btn-text", new gM<gM<?>>().a(this.smallTextData));
      this.classes.put("resource-pack-menu-background-toggle-btn", new gM<gM<gM<?>>>().t(IR.b.NONE, IR.b.alR).p(34.0F, 34.0F));
      this.classes
         .put(
            "lite-resource-pack-menu-background-toggle",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).t(IR.b.NONE, IR.b.alR).p(34.0F, 34.0F)
         );
      this.classes.put("lite-resource-pack-menu-background-toggle-icon", new gM<gM<gM<?>>>().oc().p(20.0F, 20.0F));
      this.classes
         .put(
            "resource-pack-search-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "resource-pack-search-menu-header-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundMediumColor)
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("resource-pack-search-menu-header-title", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("resource-pack-search-menu-search", new gM<gM<gM<gM<?>>>>().p(150.0F, IR.d.c.NORMAL).ob().oc());
      this.classes.put("resource-pack-search-menu-category-dropdown", new gM<gM<gM<gM<?>>>>().R(IR.b.NORMAL).p(150.0F, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "resource-pack-search-menu-bottom-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "resource-pack-search-menu-left-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .M(250.0F)
               .L(1.0F)
               .a(this.containerLightColor)
               .v(IR.c.alR, IR.c.NORMAL)
         );
      this.classes.put("resource-pack-search-menu-left-button-btn", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.a.alU).t(IR.b.alR, IR.b.NONE));
      this.classes
         .put(
            "resource-pack-search-menu-page-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F)
         );
      this.classes.put("resource-pack-search-menu-page-navigation", new gM<gM<?>>().M(400.0F));
      this.classes
         .put("resource-pack-search-menu-blank-page", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes.put("resource-pack-search-menu-blank-page-text", new gM<gM<gM<?>>>().nX().oA());
      this.classes
         .put(
            "resource-pack-search-menu-entries-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(500.0F, 250.0F)
               .t(IR.b.NORMAL, IR.b.NONE)
               .od()
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-top-section",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(160.0F)
         );
      this.classes.put("resource-pack-search-menu-pack-search-element-icon", new gM<gM<gM<gM<?>>>>().p(150.0F, 150.0F).P(IR.b.NORMAL).oc());
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-text-section",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(320.0F).N(160.0F)
         );
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-text-section-header",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(30.0F)
         );
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-text-section-header-text",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.NORMAL)).P(true).aa(240.0F).P(IR.b.NORMAL).oc()
         );
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-text-section-description-text",
            new gM<gM<gM<gM<gM<?>>>>>().a(this.descriptionTextData).P(true).O(true).aa(250.0F)
         );
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-button-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).b(new Kg()).O(IR.b.NORMAL)
         );
      this.classes.put("resource-pack-search-menu-pack-search-element-button", new gM<gM<gM<?>>>().oc().p(150.0F, 35.0F));
      this.classes
         .put(
            "resource-pack-search-menu-pack-search-element-bar",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().od().p(300.0F, 10.0F).b(this.activeTabColor).a(this.normalOutline).a(new Ji(5.0F))
         );
      this.classes.put("resource-pack-search-menu-pack-search-element-bar-done", new gM<gM<?>>().b(new aCN(-16725194)));
      this.classes.put("resource-pack-search-menu-pack-search-element-star", new gM<gM<gM<gM<?>>>>().t(0.0F, 2.0F).oc().p(10.0F, 10.0F));
      this.classes
         .put(
            "resource-pack-search-menu-page-footer-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alU).a(this.containerLightColor)
         );
      this.classes.put("resource-pack-search-menu-page-footer-text", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("resource-pack-search-menu-page-footer-text-link", new gM<gM<?>>().a(new Jm(this.activeTabColor, IR.a.SMALL)));
      this.classes
         .put(
            "resource-pack-preview-menu",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(Ks.a.CENTER, Ks.a.CENTER).p(960.0F, 540.0F).a(this.popupBackgroundColor).a(this.noOutline).a(this.noRoundingData)
         );
      this.classes.put("resource-pack-preview-menu-image", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes.put("resource-pack-preview-menu-exit-btn", new gM<gM<gM<?>>>().t(IR.b.NORMAL, IR.b.NORMAL).ob());
   }

   private void GW() {
      this.classes
         .put(
            "replay-loading-menu-main-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "replay-loading-menu-center-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "replay-loading-menu-bottom-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(100.0F).a(this.containerLightColor)
         );
      this.classes.put("replay-loading-menu-button", new gM<gM<gM<gM<?>>>>().M(200.0F).N(IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "replay-loading-menu-replay",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(420.0F, 100.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("replay-loading-menu-replay-font", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.SMALL)).aa(255.0F).P(true));
      this.classes.put("replay-loading-menu-replay-icon", new gM<gM<gM<gM<?>>>>().P(IR.b.NORMAL).oc().p(60.0F, 60.0F));
      this.classes
         .put(
            "replay-loading-menu-replay-inner",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, 255.0F, Float.MAX_VALUE)
               .R(IR.b.DOUBLE)
               .oc()
         );
      this.classes.put("replay-loading-menu-replay-font-alert", new gM<gM<gM<?>>>().a(new Jm(new aCN(-57312), IR.a.SMALL)).aa(425.0F));
      this.classes
         .put("replay-keyframe-menu-main-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).b(new Kg()));
      this.classes
         .put(
            "replay-keyframe-menu-wrapper-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(0.6F).b(new Kg())
         );
      this.classes
         .put(
            "replay-keyframe-menu-center-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-keyframe-menu-bottom-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(100.0F).a(this.backgroundDarkColor)
         );
      this.classes.put("replay-keyframe-menu-button", new gM<gM<gM<gM<?>>>>().K(0.15F).N(IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "replay-keyframe-menu-keyframe",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(new Jm(new aCN(-1), IR.a.TITLE))
               .t(IR.b.DOUBLE, 0.0F)
               .od()
               .K(0.9F)
               .N(50.0F)
         );
      this.classes
         .put(
            "replay-players-menu-container",
            new gM<gM<gM<gM<?>>>>().a(new Kr(true), new Kr(false)).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "replay-players-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(800.0F, 1.0F, 800.0F, 720.0F)
               .od()
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-players-menu-top-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(0.0F, IR.c.DOUBLE)
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "replay-players-menu-center-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .N(300.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-players-menu-bottom-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .K(1.0F)
               .N(100.0F)
               .a(this.backgroundDarkColor)
               .a(new Ji(false, false, true, true))
         );
      this.classes
         .put(
            "replay-players-menu-option",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE).oc()
         );
      this.classes.put("replay-players-menu-checkbox", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).P(IR.b.DOUBLE).oc());
      this.classes.put("replay-players-menu-font", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.SMALL)).oc().aa(425.0F));
      this.classes
         .put(
            "replay-players-menu-player-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.alR, 0.0F)
               .P(IR.b.DOUBLE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .K(1.0F)
               .N(IR.d.a.alW)
         );
      this.classes.put("replay-players-menu-player-head", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.TITLE)).oc().p(32.0F, 32.0F));
      this.classes.put("replay-players-menu-player-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).t(0.0F, IR.b.NORMAL).oc().aa(425.0F));
      this.classes.put("replay-players-menu-player-toggle", new gM<gM<gM<gM<?>>>>().ob().oc().p(30.0F, 30.0F));
      this.classes
         .put(
            "replay-timeline-menu-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put("replay-timeline-menu-bar-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(84.0F));
      this.classes
         .put(
            "replay-timeline-menu-keyframe-bar-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.c.NORMAL).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "replay-timeline-menu-bar-left-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).M(300.0F).L(1.0F)
         );
      this.classes
         .put(
            "replay-timeline-menu-bar-right-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(300.0F).L(1.0F)
         );
      this.classes
         .put(
            "replay-timeline-menu-bar-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F).v(0.0F, IR.c.DOUBLE)
         );
      this.classes
         .put("replay-timeline-menu-bar", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Kg()).N(IR.d.c.NORMAL).oc().a(this.backgroundDarkColor).a(new Jm(IR.a.SMALL)));
      this.classes
         .put("replay-timeline-menu-speed", new gM<gM<gM<gM<gM<?>>>>>().p(134.0F, IR.d.c.NORMAL).t(0.0F, IR.b.NORMAL).oc().a(this.backgroundDarkColor));
      this.classes
         .put(
            "replay-timeline-menu-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(IR.d.c.NORMAL, IR.d.c.NORMAL)
               .t(0.0F, IR.b.NORMAL)
               .oc()
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "replay-timeline-menu-dropdown",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(160.0F, IR.d.c.NORMAL)
               .R(IR.b.DOUBLE)
               .P(IR.b.NORMAL)
               .oc()
         );
      this.classes.put("replay-timeline-save-button-btn-icon", new gM<gM<?>>().p(IR.d.b.SMALL, IR.d.b.SMALL));
      this.classes.put("replay-timeline-menu-button-icon", new gM<gM<gM<?>>>().p(30.0F, 30.0F).nX());
      this.classes.put("replay-timeline-menu-slide-container", new gM<gM<gM<gM<?>>>>().b(new Kv(1.0F)).a(new Kr(true)).N(160.0F));
      this.classes
         .put(
            "replay-timeline-menu-slide",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).H(-20.0F).K(1.0F).N(220.0F)
         );
      this.classes
         .put(
            "replay-timeline-menu-slide-slider",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(20.0F)
               .Q(1.0F)
               .a(new Ji(false))
               .a(this.backgroundDarkColor)
               .a(this.squareOutline)
         );
      this.classes
         .put("replay-timeline-menu-slide-slider-divider", new gM<gM<gM<gM<gM<?>>>>>().p(100.0F, 2.0F).oc().a(new Ji(false)).a(this.defaultDividerColor));
      this.classes
         .put(
            "replay-timeline-menu-slide-content",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .b(new Kg())
               .a(new Ji(false))
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "replay-timeline-menu-slide-content-wrapper",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 1.0F, Float.MAX_VALUE, 180.0F).nX()
         );
      this.classes
         .put(
            "replay-timeline-menu-slide-entry", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(280.0F, 40.0F).od()
         );
      this.classes.put("replay-timeline-menu-slide-keybind", new gM<gM<gM<gM<?>>>>().p(80.0F, 30.0F).oc().a(this.backgroundDarkColor));
      this.classes.put("replay-timeline-menu-slide-text", new gM<gM<gM<gM<gM<?>>>>>().aa(170.0F).a(new Jm(IR.a.alK)).R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "replay-video-menu-container",
            new gM<gM<gM<gM<?>>>>().a(new Kr(true), new Kr(false)).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "replay-video-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(800.0F, 1.0F, 800.0F, 1000.0F)
               .od()
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-video-menu-center-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .h(800.0F, 1.0F, 800.0F, 600.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-video-menu-bottom-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundDarkColor)
               .a(new Ji(4.0F, false, false, true, true))
         );
      this.classes
         .put(
            "replay-video-menu-entry",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(IR.d.c.NORMAL).t(IR.b.NORMAL, 0.0F)
         );
      this.classes.put("replay-video-menu-entry-text", new gM<gM<gM<gM<?>>>>().oA().a(new Jm(IR.a.NORMAL)).oc());
      this.classes
         .put("replay-video-menu-entry-element", new gM<gM<gM<gM<gM<gM<?>>>>>>().K(0.5F).N(IR.d.c.NORMAL).P(IR.b.NORMAL).oc().a(this.backgroundDarkColor));
      this.classes
         .put(
            "replay-video-menu-entry-partial-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(0.5F).N(IR.d.c.NORMAL).P(IR.b.NORMAL).oc()
         );
      this.classes
         .put(
            "replay-video-menu-entry-partial", new gM<gM<gM<gM<gM<gM<?>>>>>>().K(0.45F).N(IR.d.c.NORMAL).t(IR.b.NORMAL, 0.0F).oc().a(this.backgroundDarkColor)
         );
      this.classes
         .put("replay-video-menu-entry-full", new gM<gM<gM<gM<gM<gM<?>>>>>>().K(1.0F).N(IR.d.c.NORMAL).t(IR.b.NORMAL, 0.0F).oc().a(this.backgroundDarkColor));
      this.classes.put("replay-video-menu-entry-checkbox", new gM<gM<gM<?>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc());
      this.classes.put("replay-video-menu-button", new gM<gM<gM<?>>>().p(100.0F, IR.d.c.NORMAL).oc());
      this.classes.put("replay-video-menu-font", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.SMALL)).oc().aa(425.0F));
      this.classes
         .put(
            "replay-edit-popup-container",
            new gM<gM<gM<gM<?>>>>().a(new Kr(true), new Kr(false)).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "replay-edit-popup-container-corner",
            new gM<gM<gM<gM<?>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "replay-edit-popup-main-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(800.0F, 1.0F, 800.0F, 720.0F)
               .od()
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-edit-popup-main-container-corner",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(800.0F, 1.0F, 800.0F, 720.0F)
               .ob()
               .Q(40.0F)
               .P(20.0F)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-edit-popup-center-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .h(800.0F, 1.0F, 800.0F, 620.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-edit-popup-bottom-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundDarkColor)
               .a(new Ji(4.0F, false, false, true, true))
         );
      this.classes
         .put(
            "replay-edit-popup-entry",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(IR.d.c.NORMAL).t(IR.b.NORMAL, 0.0F)
         );
      this.classes.put("replay-edit-popup-entry-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).oA().t(IR.b.NORMAL, 0.0F).oc());
      this.classes.put("replay-edit-popup-entry-partial", new gM<gM<gM<?>>>().K(0.5F).N(IR.d.c.NORMAL));
      this.classes.put("replay-edit-popup-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.alO, IR.d.b.alO).t(IR.b.NORMAL, 0.0F).oc());
      this.classes.put("replay-edit-popup-button", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "replay-common-menu-container",
            new gM<gM<gM<gM<?>>>>().a(new Kr(true), new Kr(false)).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "replay-common-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().p(800.0F, 800.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).oc().a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-common-menu-content-container",
            new gM<gM<gM<gM<?>>>>().K(1.0F).b(new Kg()).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes.put("replay-common-menu-content-container-entry", new gM<gM<gM<gM<?>>>>().p(780.0F, IR.d.a.alW).t(IR.b.NORMAL, 0.0F).od());
      this.classes
         .put(
            "replay-effects-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .p(640.0F, 400.0F)
               .Q(40.0F)
               .R(20.0F)
               .a(Ks.a.LEFT, Ks.a.BOTTOM)
         );
      this.classes
         .put(
            "replay-effects-menu-center-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .M(640.0F)
               .N(320.0F)
               .v(IR.c.NORMAL, IR.c.DOUBLE)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-effects-menu-center-mod-settings",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .M(640.0F)
               .N(320.0F)
               .v(IR.c.NORMAL, 14.0F)
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "replay-effects-menu-entry",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)).p(138.0F, 138.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "replay-effects-menu-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(new aCN(-1), false, IR.a.alK, MT.OPEN_SANS_SEMIBOLD)).N(true).a(Ah.a.HALF).aa(132.0F).od().O(20.0F)
         );
      this.classes.put("replay-effects-menu-icon", new gM<gM<gM<gM<?>>>>().p(44.0F, 44.0F).od().Q(42.0F));
      this.classes
         .put(
            "replay-effects-effect-entry",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new Kg())
               .N(135.0F)
               .a(net.badlion.a.zw.a.BLOCK)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.alR, IR.b.NONE)
               .P(IR.b.NORMAL)
               .X(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "replay-effects-effect-element",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).b(new Kg()).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).oA()
         );
      this.classes
         .put("replay-effects-effect-text-title", new gM<gM<gM<gM<gM<gM<?>>>>>>().R(IR.b.NORMAL).a(new Jm(IR.a.TITLE)).a(Ah.a.HALF, Ah.a.HALF).N(true).oA());
      this.classes.put("replay-effects-effect-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().R(IR.b.NORMAL).a(new Jm(IR.a.SMALL)).a(Ah.a.HALF, Ah.a.HALF).N(true).oA());
      this.classes.put("replay-effects-effect-input", new gM<gM<gM<gM<gM<?>>>>>().M(80.0F).N(IR.d.c.SMALL).R(IR.b.alR).P(IR.b.alR));
      this.classes
         .put(
            "replay-effects-effect-slider-container", new gM<gM<gM<gM<?>>>>().K(1.0F).N(60.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "replay-effects-effect-slider-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().R(IR.b.NORMAL).O(IR.b.NORMAL).a(new Jm(IR.a.SMALL)).a(Ah.a.HALF, Ah.a.HALF).N(true).oA()
         );
      this.classes
         .put(
            "replay-effects-effect-slider-value-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().ob().O(IR.b.NORMAL).a(new Jm(IR.a.SMALL)).a(Ah.a.HALF, Ah.a.HALF).N(false).oA()
         );
      this.classes
         .put("replay-effects-effect-slider", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(net.badlion.a.zw.a.BLOCK).a(new Kg()).N(20.0F).O(IR.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("replay-effects-effect-button", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(20.0F).O(IR.b.alR).R(IR.b.NORMAL));
      this.classes
         .put(
            "replay-effects-mod-options",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Kg(), new Kg())
         );
      this.classes
         .put(
            "replay-effects-row-mods-container-mod",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .N(41.0F)
               .M(600.0F)
               .t(IR.b.alR, IR.b.alR)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("replay-effects-mods-container-mod-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.xxSmallTextData).P(false).aa(120.0F).oc());
      this.classes.put("replay-effects-open-mod-button", new gM<gM<gM<gM<gM<?>>>>>().O(IR.b.NORMAL).Q(IR.b.NORMAL).M(590.0F).N(IR.d.c.NORMAL));
      this.classes
         .put(
            "replay-render-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundOpacityColor)
         );
      this.classes
         .put(
            "replay-render-menu-main-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "replay-render-menu-wrapper-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).M(1280.0F).b(new Kg()).od()
         );
      this.classes.put("replay-render-menu-preview", new gM<gM<gM<gM<?>>>>().K(1.0F).N(720.0F).od());
      this.classes
         .put(
            "replay-render-menu-preview-top",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(30.0F).t(IR.b.DOUBLE, 0.0F)
         );
      this.classes
         .put(
            "replay-render-menu-preview-middle",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(30.0F).t(IR.b.DOUBLE, 0.0F)
         );
      this.classes
         .put(
            "replay-render-menu-preview-bar",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(30.0F).t(IR.b.DOUBLE, 0.0F)
         );
      this.classes
         .put(
            "replay-render-menu-preview-bottom",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .K(1.0F)
               .N(IR.d.a.alW)
               .t(IR.b.DOUBLE, 0.0F)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("replay-render-menu-button", new gM<gM<gM<gM<?>>>>().p(180.0F, 50.0F).t(IR.b.NORMAL, 0.0F).oc());
      this.classes.put("replay-render-menu-checkbox", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).t(IR.b.NORMAL, 0.0F).oc());
      this.classes.put("replay-render-menu-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes.put("replay-render-menu-text-inverted", new gM<gM<gM<gM<?>>>>().a(this.invertedTextData).oA().oc());
   }

   private void GX() {
      this.classes
         .put(
            "profile-menu-settings-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(390.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "profile-menu-settings-sub-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.containerLightColor)
         );
      this.classes.put("profile-menu-settings-sub-container-first", new gM<gM<?>>().P(IR.b.NORMAL));
      this.classes
         .put(
            "profile-menu-settings-sub-container-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alV).a(this.containerLightColor)
         );
      this.classes
         .put(
            "profile-menu-settings-sub-container-main",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "profile-menu-settings-line",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alU)
               .t(IR.b.NORMAL, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-profile-menu-settings-line",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alU)
               .t(IR.b.alR, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "profile-menu-settings-line-3",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alU)
               .t(IR.b.NORMAL, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "profile-options-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes
         .put(
            "profile-menu-line",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alV)
               .t(IR.b.alR, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "profile-menu-line-side",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(100.0F)
               .t(IR.b.alR, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes.put("profile-menu-button-side", new gM<gM<gM<gM<?>>>>().p(140.0F, IR.d.a.alV).t(IR.b.NONE, IR.b.alR).oc());
      this.classes
         .put(
            "profile-menu-divider",
            new gM<gM<gM<gM<gM<?>>>>>().O(IR.b.NORMAL).K(1.0F).N(3.0F).i(IR.b.NORMAL, IR.b.DOUBLE + IR.b.NORMAL, IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("profile-menu-button", new gM<gM<gM<gM<gM<?>>>>>().K(0.175F).N(IR.d.a.alV).t(IR.b.NONE, IR.b.alR).oc());
      this.classes.put("lite-profile-menu-button-btn", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(IR.b.NONE, IR.b.alR).oc());
      this.classes.put("lite-profile-menu-button-btn-text", new gM());
      this.classes
         .put(
            "profile-menu-select-button",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(100.0F, IR.d.a.alV).R(IR.b.NORMAL)
         );
      this.classes
         .put("profile-menu-select-button-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).p(250.0F, IR.d.a.alV));
      this.classes
         .put(
            "profile-menu-profile",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_EVENLY)).p(150.0F, 150.0F).t(IR.b.NORMAL, 0.0F).od()
         );
      this.classes
         .put(
            "lite-profile-menu-profile",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(190.0F, 190.0F)
               .i(IR.b.alR, 0.0F, IR.b.alR, IR.b.NORMAL)
               .v(IR.c.NORMAL, 0.0F)
         );
      this.classes.put("profile-menu-profile-text", new gM<gM<gM<gM<?>>>>().od().aa(136.0F).P(true));
      this.classes.put("lite-profile-menu-profile-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.headerTextData).aa(178.0F).od().P(true));
      this.classes.put("profile-menu-profile-icon", new gM<gM<gM<?>>>().p(75.0F, 75.0F).od());
      this.classes
         .put("profile-menu-profile-line", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(IR.d.a.alU));
      this.classes
         .put("lite-profile-menu-profile-line", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU));
      this.classes
         .put("profile-menu-profile-btn", new gM<gM<gM<gM<gM<gM<?>>>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().a(this.noColor).b(this.noColor).a(this.noOutline));
      this.classes
         .put(
            "profile-menu-profile-btn-icon", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc().a(this.iconData.getColor()).b(this.iconData.oh())
         );
      this.classes.put("profile-menu-text", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("profile-menu-switch", new gM<gM<gM<?>>>().p(44.0F, IR.d.c.SMALL).oc());
      this.classes.put("lite-profile-menu-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(44.0F, 22.0F).oc().P(IR.b.alR).a(this.toggleSwitchData));
      this.classes.put("lite-profile-menu-text", new gM<gM<gM<gM<?>>>>().R(IR.b.NORMAL).oc().oA());
      this.classes.put("lite-profile-menu-checkbox", new gM<gM<gM<gM<?>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).oc().P(IR.b.alR));
      this.classes.put("profile-menu-checkbox", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).oc().ob().P(10.0F));
      this.classes.put("lite-profile-menu-color-picker", new gM<gM<gM<gM<gM<?>>>>>().M(44.0F).N(IR.d.c.SMALL).oc().P(IR.b.alR));
      this.classes.put("profile-menu-color-picker", new gM<gM<gM<gM<gM<?>>>>>().M(44.0F).N(IR.d.c.SMALL).t(IR.b.NORMAL, 0.0F).oc());
      this.classes.put("lite-profile-menu-dropdown", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.NORMAL).oc());
      this.classes.put("profile-menu-dropdown", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(IR.d.c.SMALL).t(IR.b.NORMAL, 0.0F).oc());
      this.classes
         .put(
            "profile-center-menu-main-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .o(1.0F, 1.0F)
               .k(IR.c.alR, IR.c.NONE, IR.c.NONE, IR.c.NONE)
         );
      this.classes
         .put(
            "profile-center-menu-left-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundLightColor)
               .M(201.0F)
               .b(new Kg())
               .a(new Ji(5.0F, false, false, true, false))
         );
      this.classes
         .put(
            "profile-center-menu-left-scrollable",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .v(IR.b.NORMAL, 0.0F)
               .B(IR.b.alR)
               .E(IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-profile-center-menu-center-main", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg())
         );
      this.classes
         .put(
            "skyblock-lite-profile-center-menu-center-main",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Ko(1.0F), new Kg())
         );
      this.classes
         .put(
            "lite-profile-center-menu-center-scrollable",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, 0.0F)
         );
      this.classes.put("profile-center-menu-sub-container", new gM<gM<gM<?>>>().M(386.0F).L(1.0F));
      this.classes
         .put(
            "profile-side-menu-scrollable",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes.put("profile-side-menu-profile", new gM<gM<?>>().t(IR.b.alR, IR.b.alR));
      this.classes.put("profile-side-menu-sub-container", new gM<gM<gM<?>>>().M(228.0F).L(1.0F));
      this.classes
         .put(
            "profile-side-menu-main-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes.put("profile-side-menu-line", new gM<gM<?>>().h(228.0F, IR.d.a.alU, 228.0F, IR.d.a.alX));
      this.classes.put("profile-side-menu-line-3", new gM<gM<?>>().h(228.0F, IR.d.a.alU, 228.0F, IR.d.a.alX));
      this.classes.put("profile-side-menu-label", new gM<gM<gM<?>>>().aa(135.0F).N(true));
      this.classes
         .put(
            "profile-modal-container",
            new gM<gM<gM<gM<?>>>>().a(new Kr(true), new Kr(false)).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "profile-modal-main-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(800.0F, 1.0F, 800.0F, 720.0F)
               .od()
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "profile-modal-content-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).h(800.0F, 1.0F, 800.0F, 620.0F)
         );
      this.classes.put("lite-profile-modal-header", new gM<gM<?>>().a(this.topRoundingData));
      this.classes.put("lite-profile-modal-main-container", new gM<gM<?>>().a(this.normalRoundingData));
      this.classes
         .put(
            "profile-preset-modal-center-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .h(800.0F, 1.0F, 800.0F, 480.0F)
               .od()
               .v(IR.b.DOUBLE, 0.0F)
         );
      this.classes
         .put(
            "profile-preset-modal-bottom-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(IR.d.a.alW).a(this.backgroundColor)
         );
      this.classes.put("profile-preset-modal-button", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "profile-preset-modal-preset",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(200.0F, 200.0F).t(IR.b.DOUBLE, IR.b.DOUBLE)
         );
      this.classes.put("profile-preset-modal-preset-icon", new gM<gM<gM<gM<?>>>>().p(120.0F, 120.0F).t(IR.b.NORMAL, 0.0F).od());
      this.classes.put("profile-preset-modal-preset-text", new gM<gM<gM<gM<?>>>>().t(IR.b.NORMAL, 0.0F).od().oA());
      this.classes
         .put(
            "profile-search-modal-top-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).N(150.0F)
         );
      this.classes
         .put(
            "profile-search-modal-center-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(415.0F).od()
         );
      this.classes
         .put(
            "profile-search-modal-line",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alU)
               .t(IR.b.NORMAL, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes.put("profile-search-modal-search", new gM<gM<gM<?>>>().K(0.5F).N(IR.d.c.NORMAL));
      this.classes
         .put(
            "profile-search-modal-button-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(92.0F).v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "profile-search-modal-button",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(150.0F, IR.d.c.NORMAL).t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("profile-search-modal-text", new gM<gM<gM<?>>>().nX().oA());
      this.classes.put("profile-search-modal-dropdown", new gM<gM<gM<?>>>().K(0.3F).N(IR.d.c.NORMAL));
      this.classes
         .put(
            "profile-search-modal-page-element", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(415.0F)
         );
      this.classes
         .put(
            "profile-search-modal-page",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .N(370.0F)
         );
      this.classes
         .put(
            "profile-search-modal-profile",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .N(126.0F)
               .K(1.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundLightColor)
               .a(this.normalOutline)
         );
      this.classes.put("profile-search-modal-profile-icon", new gM<gM<?>>().p(110.0F, 110.0F));
      this.classes
         .put(
            "profile-search-modal-profile-line",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(640.0F, IR.d.a.alT).v(0.0F, IR.b.DOUBLE)
         );
      this.classes
         .put(
            "profile-search-modal-profile-subline",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(200.0F).L(1.0F).nX().R(0.0F).P(2.0F)
         );
      this.classes
         .put(
            "profile-search-modal-profile-download",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(100.0F, 20.0F).b(this.activeTabColor).a(this.normalOutline).a(new Ji(10.0F)).oc()
         );
      this.classes.put("profile-search-modal-profile-text-info", new gM<gM<gM<gM<?>>>>().a(new Jm(new aCN(-1426063361), IR.a.alK)).oc().oA());
      this.classes.put("profile-search-modal-profile-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alK)).oc().aa(110.0F).N(false).P(true));
      this.classes.put("profile-search-modal-profile-small-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alK)).oc().aa(145.0F).P(true).N(false));
      this.classes
         .put(
            "profile-search-modal-profile-button-line",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).p(640.0F, IR.d.a.alU).v(0.0F, IR.b.alR).nY()
         );
      this.classes.put("profile-search-modal-profile-button", new gM<gM<?>>().p(100.0F, IR.d.a.alU));
      this.classes
         .put(
            "profile-upload-modal-center-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .N(500.0F)
               .od()
         );
      this.classes
         .put(
            "profile-edit-modal-center-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .N(500.0F)
               .od()
         );
      this.classes
         .put(
            "profile-edit-modal-line",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alW)
               .t(IR.b.NORMAL, IR.b.NONE)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes.put("profile-edit-modal-input", new gM<gM<gM<?>>>().K(0.7F).N(IR.d.a.alW));
      this.classes
         .put(
            "profile-edit-modal-tag-button-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(100.0F)
               .t(IR.b.DOUBLE, IR.b.NORMAL)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "profile-edit-modal-tag-button",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(150.0F, IR.d.a.alV).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "profile-edit-modal-button",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(170.0F, IR.d.a.alV).t(0.0F, IR.b.NORMAL).oc()
         );
      this.classes
         .put(
            "profile-edit-modal-icon-line",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(60.0F)
               .t(IR.b.NORMAL, 0.0F)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put("profile-edit-modal-icon-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(0.7F).N(60.0F));
      this.classes.put("profile-edit-modal-icon", new gM<gM<?>>().p(60.0F, 60.0F));
      this.classes
         .put(
            "profile-edit-modal-bottom-button-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .K(1.0F)
               .N(100.0F)
               .t(IR.b.DOUBLE, IR.b.NORMAL)
               .v(0.0F, IR.b.NORMAL)
         );
      this.classes
         .put(
            "profile-edit-modal-bottom-button",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(170.0F, IR.d.a.alV).t(IR.b.DOUBLE, IR.b.NORMAL).nY()
         );
      this.classes.put("profile-edit-modal-update-button", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes.put("profile-edit-modal-text", new gM<gM<gM<?>>>().oc().oA());
   }

   private void GY() {
      this.classes
         .put(
            "theme-manager-main-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "theme-manager-content-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "theme-manager-left-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(500.0F).L(1.0F).a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "theme-manager-lite-left-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(400.0F).L(1.0F).a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "theme-manager-lite-header-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).s(0.0F, 0.0F).K(1.0F)
         );
      this.classes.put("theme-manager-left-header", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).aa(500.0F).O(IR.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("theme-manager-left-sub-header", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).aa(500.0F).O(IR.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("theme-manager-lite-left-header", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).aa(400.0F).O(IR.b.NORMAL).R(0.0F));
      this.classes.put("theme-manager-lite-left-sub-header", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).aa(400.0F).O(IR.b.NORMAL).R(0.0F));
      this.classes.put("theme-manager-insider-container", new gM<gM<gM<?>>>().K(1.0F).b(new Kg()));
      this.classes
         .put(
            "theme-manager-insider-overlay",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(new aCN(-1879048192)).o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "theme-manager-insider-overlay-box",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_EVENLY)).a(new aCN(-1879048192)).K(1.0F).N(400.0F)
         );
      this.classes.put("theme-manager-insider-overlay-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alN)).aa(300.0F).N(true).a(Ah.a.HALF).od());
      this.classes.put("theme-manager-insider-overlay-button-btn", new gM<gM<gM<gM<gM<?>>>>>().p(300.0F, 50.0F).a(new aCN(-741078)).b(new aCN(-741078)).od());
      this.classes.put("theme-manager-insider-overlay-button-btn-icon", new gM<gM<?>>().p(30.0F, 30.0F));
      this.classes.put("theme-manager-insider-overlay-button-btn-text", new gM<gM<?>>().a(new Jm(new aCN(-16777216), MT.FJALLA_ONE, IR.a.alN)));
      this.classes
         .put(
            "theme-manager-left-container-scrollable",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .K(false)
         );
      this.classes
         .put(
            "theme-manager-lite-left-container-scrollable",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .K(true)
               .B(0.0F)
         );
      this.classes.put("theme-manager-left-container-color-reset", new gM<gM<?>>().P(IR.b.alR));
      this.classes
         .put(
            "theme-manager-left-container-header",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundDarkColor)
               .p(500.0F, 50.0F)
               .O(IR.b.NORMAL)
         );
      this.classes.put("theme-manager-left-container-header-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).oA().oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "theme-manager-left-container-header-button",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(IR.d.c.NORMAL, IR.d.c.NORMAL).nX().P(IR.b.NORMAL)
         );
      this.classes.put("theme-manager-lite-left-container-header-button", new gM<gM<gM<gM<?>>>>().K(1.0F).N(50.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("theme-manager-lite-divider", new gM<gM<gM<gM<gM<gM<?>>>>>>().N(2.0F).K(1.0F).t(IR.b.NORMAL, IR.b.NORMAL).Q(IR.b.alR).O(IR.b.NORMAL));
      this.classes.put("theme-manager-style-dropdown-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.NORMAL)).aa(300.0F).P(true).oc().R(IR.b.NORMAL));
      this.classes.put("theme-manager-style-dropdown", new gM<gM<gM<gM<?>>>>().K(1.0F).N(50.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("menu-style-dropdown-text", new gM<gM<?>>().a(new Jm(IR.a.alN)));
      this.classes.put("theme-manager-style-dropdown-button", new gM<gM<gM<gM<gM<?>>>>>().nY().oa().P(IR.b.NORMAL).p(40.0F, 40.0F));
      this.classes
         .put(
            "theme-manager-left-container-line",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(40.0F)
               .v(0.0F, IR.b.NORMAL)
               .X(0.0F)
               .R(0.0F)
               .P(0.0F)
         );
      this.classes.put("theme-manager-left-container-line-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).aa(350.0F).oc().nZ());
      this.classes
         .put(
            "theme-manager-left-container-line-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).p(100.0F, 40.0F).ob().oc()
         );
      this.classes
         .put(
            "theme-manager-lite-left-container-line-anchor",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .K(1.0F)
               .N(40.0F)
               .R(IR.b.alR)
               .P(0.0F)
               .oc()
               .W(IR.c.NORMAL)
         );
      this.classes
         .put(
            "theme-manager-left-container-line-color", new gM<gM<gM<gM<gM<?>>>>>().p(50.0F, 25.0F).R(IR.b.NORMAL).oc().a(new Jg(true, 1.0F, new aCN(-1), 2.0F))
         );
      this.classes
         .put(
            "theme-manager-lite-left-container-line-color",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(50.0F, 25.0F).R(0.0F).P(IR.b.DOUBLE).oc().a(new Jg(true, 1.0F, new aCN(-1), 2.0F))
         );
      this.classes.put("theme-manager-left-container-line-reset", new gM<gM<gM<gM<?>>>>().p(25.0F, 25.0F).R(IR.b.NORMAL).oc());
      this.classes
         .put("theme-manager-center-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(new Kg()).L(1.0F));
      this.classes
         .put(
            "theme-manager-example-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(800.0F, 500.0F)
               .a(this.backgroundMediumColor)
               .a(this.normalRoundingData)
               .oc()
         );
      this.classes
         .put(
            "theme-manager-lite-example-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(800.0F, 535.0F)
               .a(this.backgroundMediumColor)
               .a(this.normalRoundingData)
               .oc()
         );
      this.classes.put("theme-manager-example-header", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).oA().od().O(IR.b.NORMAL));
      this.classes
         .put(
            "theme-manager-example-row",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(20.0F), new Kp(Float.MAX_VALUE)))
               .t(IR.b.DOUBLE, IR.b.NORMAL)
               .v(IR.c.NONE, IR.c.DOUBLE)
         );
      this.classes
         .put(
            "theme-manager-lite-example-row",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .b(new Kn(new Kp(20.0F), new Kp(Float.MAX_VALUE)))
               .O(IR.b.NORMAL)
               .Q(IR.b.NORMAL)
               .R(IR.b.NORMAL)
               .P(IR.b.NORMAL)
         );
      this.classes.put("theme-manager-lite-example-double-row", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).s(0.0F, 0.0F));
      this.classes
         .put(
            "theme-manager-lite-example-row-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.NONE, IR.c.DOUBLE)
               .R(IR.b.DOUBLE)
               .P(IR.b.DOUBLE)
         );
      this.classes
         .put(
            "theme-manager-lite-example-element",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).O(IR.b.NORMAL + 4).s(0.0F, 0.0F)
         );
      this.classes.put("theme-manager-example-label", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes.put("theme-manager-example-switch", new gM<gM<gM<gM<?>>>>().p(50.0F, 25.0F).oc().R(IR.b.NORMAL));
      this.classes.put("theme-manager-example-toggle", new gM<gM<gM<gM<gM<?>>>>>().p(20.0F, 20.0F).oc().R(IR.b.NORMAL).a(this.toggleData));
      this.classes.put("theme-manager-example-button", new gM<gM<gM<?>>>().p(300.0F, 50.0F).ob());
      this.classes.put("theme-manager-lite-example-button", new gM<gM<gM<gM<?>>>>().p(250.0F, 45.0F).O(0.0F).R(0.0F));
      this.classes
         .put(
            "theme-manager-example-slider",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .M(600.0F)
               .N(8.0F)
               .O(IR.b.NORMAL)
               .a(net.badlion.a.zw.a.BLOCK)
               .a(this.sliderData)
               .a(this.roundingData)
               .a(this.outlineData)
         );
      this.classes.put("theme-manager-example-tabs", new gM<gM<?>>().O(IR.b.DOUBLE));
      this.classes
         .put(
            "theme-manager-example-scroll",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(0.4F)
               .N(300.0F)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("theme-manager-example-scroll-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).t(IR.b.NORMAL, IR.b.NORMAL).oA());
      this.classes
         .put(
            "theme-manager-example-outline",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.selectedOutline)
               .a(this.normalRoundingData)
               .K(0.4F)
               .N(300.0F)
               .ob()
         );
      this.classes
         .put(
            "create-theme-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(800.0F, 1.0F, 800.0F, Float.MAX_VALUE)
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes.put("create-theme-dropdown", new gM<gM<gM<gM<?>>>>().nX().K(1.0F).N(40.0F));
      this.classes.put("create-theme-button", new gM<gM<gM<gM<?>>>>().nX().K(0.45F).N(50.0F));
      this.classes
         .put(
            "simple-theme-main-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes.put("simple-theme-title-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alO)).oA().t(IR.b.DOUBLE * 2, 0.0F).od());
      this.classes
         .put(
            "simple-theme-description-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.descriptionTextData).aa(600.0F).N(true).a(Ah.a.HALF, Ah.a.HALF).t(IR.b.DOUBLE * 2, 0.0F).od()
         );
      this.classes
         .put("simple-theme-content-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY)).K(1.0F).b(new Kg()));
      this.classes.put("simple-theme-selector", new gM<gM<?>>().oc());
   }

   private void GZ() {
      this.classes
         .put(
            "admin-render-menu",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).a(new Kr(true), new Kr(false)).a(new aCN(16777216))
         );
      this.classes
         .put(
            "admin-render-menu-left",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(750.0F, 875.0F)
               .v(25.0F, 25.0F)
               .R(25.0F)
               .oc()
               .a(this.backgroundExtremeDarkColor)
               .a(this.normalOutline)
         );
      this.classes.put("admin-render-menu-label", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes.put("admin-render-menu-skin", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(700.0F, 50.0F));
      this.classes.put("admin-render-menu-skin-input", new gM<gM<gM<?>>>().p(400.0F, 35.0F).oc());
      this.classes
         .put("admin-render-menu-skin-buttons", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(700.0F, 75.0F));
      this.classes.put("admin-render-menu-skin-buttons-button", new gM<gM<gM<?>>>().p(200.0F, 50.0F).oc());
      this.classes.put("admin-render-menu-rotation", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(700.0F, 75.0F));
      this.classes
         .put("admin-render-menu-rotation-sub", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(325.0F, 75.0F));
      this.classes.put("admin-render-menu-rotation-label", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).a(Ah.a.ONE).oA().oc());
      this.classes.put("admin-render-menu-rotation-slider", new gM<gM<gM<gM<?>>>>().p(325.0F, 20.0F).O(10.0F).od());
      this.classes.put("admin-render-menu-rotation-integer", new gM<gM<gM<?>>>().p(175.0F, 75.0F).oc());
      this.classes.put("admin-render-menu-rotation-integer-field", new gM<gM<?>>().K(1.0F));
      this.classes.put("admin-render-menu-bg", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(700.0F, 60.0F));
      this.classes.put("admin-render-menu-bg-btn", new gM<gM<gM<?>>>().p(200.0F, 50.0F).oc());
      this.classes
         .put("admin-render-menu-categories", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(700.0F, 100.0F));
      this.classes.put("admin-render-menu-categories-btn", new gM<gM<gM<?>>>().p(75.0F, 75.0F).oc());
      this.classes.put("admin-render-menu-search", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).p(700.0F, 50.0F));
      this.classes.put("admin-render-menu-search-search", new gM<gM<gM<?>>>().p(700.0F, 45.0F).oc());
      this.classes
         .put(
            "admin-render-menu-cosmetics",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .p(700.0F, 200.0F)
               .O(10.0F)
         );
      this.classes.put("admin-render-menu-save", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(700.0F, 65.0F));
      this.classes.put("admin-render-menu-save-btn", new gM<gM<gM<?>>>().p(200.0F, 50.0F).oc());
      this.classes.put("admin-render-menu-image", new gM<gM<gM<?>>>().oc().P(25.0F));
      this.classes.put("admin-render-menu-image-element", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 1.0F));
      this.classes.put("admin-render-menu-image-preview", new gM<gM<gM<?>>>().o(0.5F, 0.5F).oc());
      this.classes
         .put(
            "admin-render-menu-cosmetic",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(700.0F, 35.0F, 700.0F, Float.MAX_VALUE).t(5.0F, 0.0F)
         );
      this.classes.put("admin-render-menu-cosmetic-check", new gM<gM<gM<gM<gM<?>>>>>().p(20.0F, 20.0F).R(10.0F).oc().a(new aCN(-15790321)));
      this.classes.put("admin-render-menu-cosmetic-label", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).aa(600.0F).R(10.0F).oc());
      this.classes
         .put(
            "cosmetic-setup-menu",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).a(new Kr(true), new Kr(false)).a(new aCN(16777216))
         );
      this.classes
         .put(
            "cosmetic-setup-menu-left",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .p(750.0F, 875.0F)
               .v(25.0F, 25.0F)
               .R(25.0F)
               .oc()
               .a(this.backgroundExtremeDarkColor)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "cosmetic-setup-menu-option",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(Float.MAX_VALUE)))
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "cosmetic-setup-menu-center-option",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(Float.MAX_VALUE)))
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("cosmetic-setup-menu-option-label", new gM<gM<gM<gM<?>>>>().aa(700.0F).N(true).oc());
      this.classes.put("cosmetic-setup-menu-option-dropdown", new gM<gM<gM<?>>>().p(300.0F, 50.0F).ob());
      this.classes.put("cosmetic-setup-menu-option-input", new gM<gM<gM<?>>>().p(300.0F, 50.0F).ob());
      this.classes.put("cosmetic-setup-menu-option-toggle", new gM<gM<gM<?>>>().p(66.0F, 33.0F).ob());
      this.classes.put("cosmetic-setup-menu-option-button", new gM<gM<?>>().p(300.0F, 50.0F));
      this.classes
         .put(
            "cosmetic-setup-menu-models",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(Float.MAX_VALUE)))
               .a(this.backgroundExtremeDarkColor)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "cosmetic-setup-menu-models-model",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(Float.MAX_VALUE)))
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "cosmetic-setup-menu-models-submodel",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(Float.MAX_VALUE)))
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .R(IR.b.DOUBLE)
         );
      this.classes.put("cosmetic-setup-menu-models-edit", new gM<gM<gM<?>>>().p(IR.d.b.alP, IR.d.b.alP).ob());
      this.classes.put("cosmetic-setup-menu-models-delete", new gM<gM<gM<?>>>().p(IR.d.b.alP, IR.d.b.alP).t(IR.b.NONE, IR.b.NORMAL));
      this.classes.put("cosmetic-setup-menu-color", new gM<gM<gM<gM<?>>>>().p(44.0F, IR.d.c.SMALL).ob().oc());
      this.classes
         .put(
            "cosmetic-setup-menu-right",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .oc()
               .P(25.0F)
               .M(500.0F)
               .b(new Kr(false, 0.8F))
               .a(new aCN(0))
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("cosmetic-setup-menu-image-preview", new gM<gM<gM<?>>>().o(1.0F, 1.0F).oc());
      this.classes.put("cosmetic-setup-menu-model-vector-line", new gM<gM<?>>().p(950.0F, 90.0F));
      this.classes.put("cosmetic-setup-menu-model-vector", new gM<gM<gM<?>>>().p(150.0F, 34.0F).oc());
   }

   private void Ha() {
      this.classes
         .put(
            "ahbz-customsearch",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(500.0F, 600.0F)
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("ahbz-customsearch-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).i(IR.b.NORMAL, IR.b.NORMAL, IR.b.NONE, IR.b.NORMAL).oA());
      this.classes
         .put("ahbz-customsearch-searchbar", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(40.0F));
      this.classes.put("ahbz-customsearch-search-field", new gM<gM<gM<gM<?>>>>().K(0.9F).N(40.0F).t(IR.b.NONE, IR.b.NORMAL));
      this.classes.put("ahbz-customsearch-search-btn", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(40.0F, 40.0F));
      this.classes.put("ahbz-customsearch-search-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "ahbz-customsearch-autocompletions",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .N(298.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "ahbz-customsearch-autocompletions-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(50.0F)
               .v(IR.c.NONE, IR.c.DOUBLE)
               .i(IR.b.NORMAL, IR.b.NORMAL, IR.b.NONE, IR.b.NORMAL)
         );
      this.classes
         .put(
            "ahbz-customsearch-pastsearches",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .L(0.27F)
               .t(IR.b.NONE, IR.b.NORMAL)
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundColor)
         );
      this.classes
         .put(
            "ahbz-customsearch-pastsearches-button-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).L(0.19F).Z(IR.c.NORMAL).O(2.0F)
         );
      this.classes.put("ahbz-customsearch-pastsearches-button-text", new gM<gM<gM<gM<?>>>>().a(Ah.a.HALF, Ah.a.HALF).oA().oc());
      this.classes
         .put(
            "auction-house",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(1030.0F, 720.0F).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "auction-house-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(50.0F)
               .a(this.backgroundSuperDarkColor)
               .a(this.normalOutline)
               .a(this.topRoundingData)
         );
      this.classes.put("auction-house-header-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.TITLE)).oc().oA());
      this.classes
         .put(
            "auction-house-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kg())
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.bottomRoundingData)
         );
      this.classes
         .put(
            "auction-house-line-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .r(1.0F, Float.MAX_VALUE)
               .a(this.backgroundColor)
         );
      this.classes
         .put(
            "auction-house-line", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).r(1.0F, Float.MAX_VALUE)
         );
      this.classes.put("auction-house-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alN)).t(IR.b.NORMAL, IR.b.NORMAL).oA());
      this.classes
         .put(
            "auction-house-categories",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.HIDDEN, true))
               .K(1.0F)
               .N(75.0F)
               .K(false)
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "auction-house-category-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(65.0F, 50.0F, Float.MAX_VALUE, 50.0F)
               .v(IR.c.NONE, IR.c.DOUBLE)
               .t(IR.b.NONE, IR.b.NORMAL)
               .oc()
         );
      this.classes.put("auction-house-category-button-icon", new gM<gM<gM<?>>>().p(35.0F, 35.0F).oc());
      this.classes.put("auction-house-category-button-text", new gM<gM<gM<gM<?>>>>().oA().t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes
         .put(
            "auction-house-options",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(75.0F).v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "auction-house-option-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)).K(0.16666667F).N(65.0F)
         );
      this.classes.put("auction-house-option-text", new gM<gM<?>>().oA());
      this.classes.put("auction-house-option-text-padded", new gM<gM<gM<?>>>().oA().t(0.0F, IR.b.NORMAL));
      this.classes.put("auction-house-option-dropdown", new gM<gM<?>>().p(150.0F, 35.0F));
      this.classes.put("auction-house-option-check", new gM<gM<gM<?>>>().p(44.0F, 22.0F).Q(IR.b.alR));
      this.classes.put("auction-house-search-field", new gM<gM<gM<gM<?>>>>().K(1.0F).N(35.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "auction-house-search",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "auction-house-item",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(50.0F, 50.0F).t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("auction-house-icon", new gM<gM<gM<?>>>().p(40.0F, 40.0F).nX());
      this.classes.put("auction-house-lore", new gM<gM<?>>().oA());
      this.classes
         .put(
            "auction-popup",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(775.0F, 425.0F).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "auction-popup-header",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(50.0F)
               .a(this.backgroundSuperDarkColor)
               .a(this.normalOutline)
               .a(this.topRoundingData)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("auction-popup-header-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.TITLE)).oA().oc());
      this.classes
         .put(
            "auction-popup-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kg())
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.bottomRoundingData)
         );
      this.classes.put("auction-popup-left", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(0.6F, 1.0F));
      this.classes.put("auction-popup-item", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(70.0F));
      this.classes
         .put(
            "auction-popup-item-info",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)).L(1.0F).a(new Kg()).v(IR.c.NORMAL, IR.c.NONE)
         );
      this.classes.put("auction-popup-item-info-text", new gM<gM<?>>().oA());
      this.classes.put("auction-popup-bid-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alN)).oA().t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "auction-popup-bid-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .p(450.0F, 225.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.normalOutline)
               .a(this.backgroundSuperDarkColor)
               .E(IR.b.NORMAL)
         );
      this.classes.put("auction-popup-right", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(0.4F, 1.0F));
      this.classes.put("auction-popup-item-price", new gM<gM<gM<gM<?>>>>().oA().O(IR.b.NORMAL).R(IR.b.NORMAL));
      this.classes.put("auction-popup-bid-input", new gM<gM<gM<gM<?>>>>().N(40.0F).K(1.0F).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "auction-popup-bid-buttons",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).N(100.0F).K(1.0F).t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("auction-popup-bid-button", new gM<gM<gM<?>>>().p(100.0F, 40.0F).t(IR.b.alR, IR.b.NORMAL));
      this.classes
         .put(
            "auction-popup-buy-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(200.0F, 50.0F).t(IR.b.NORMAL, IR.b.NONE).od().a(this.activeTabColor).b(this.activeTabHoverColor)
         );
      this.classes
         .put(
            "sba-challenge-popup",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(400.0F, 475.0F)
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-challenge-popup-header",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(75.0F)
               .a(this.backgroundExtremeDarkColor)
               .a(this.topRoundingData)
               .a(this.bottomOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("sba-challenge-popup-header-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.TITLE)).oA().oc());
      this.classes
         .put(
            "sba-challenge-popup-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).K(1.0F).b(new Kg()).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("sba-challenge-popup-anchor-nosb", new gM<gM<gM<?>>>().oA().od());
      this.classes
         .put(
            "sba-challenge-popup-anchor-challenge",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(30.0F).O(IR.b.alR)
         );
      this.classes.put("sba-challenge-popup-anchor-category", new gM<gM<?>>().O(IR.b.DOUBLE));
      this.classes.put("sba-challenge-popup-anchor-challenge-text", new gM<gM<gM<?>>>().oA().oc());
      this.classes.put("sba-challenge-popup-anchor-challenge-check", new gM<gM<gM<?>>>().p(20.0F, 20.0F).oc());
      this.classes
         .put(
            "sba-profile-viewer-main-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(768.0F, 522.0F).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes.put("sba-profile-viewer-loading-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alO)).nX().oA());
      this.classes
         .put("sba-profile-viewer-header", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alW));
      this.classes.put("sba-profile-viewer-item", new gM<gM<gM<?>>>().p(26.0F, 26.0F).nX());
      this.classes.put("sba-profile-viewer-item-header", new gM<gM<gM<?>>>().p(30.0F, 30.0F).nX());
      this.classes.put("sba-profile-viewer-item-lore", new gM<gM<?>>().oA());
      this.classes.put("sba-profile-viewer-item-category", new gM<gM<gM<?>>>().p(28.0F, 28.0F).nX());
      this.classes
         .put(
            "sba-profile-viewer-collection-category-item",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(30.0F, 30.0F).nX()
         );
      this.classes.put("sba-profile-viewer-page", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes
         .put(
            "sba-profile-viewer-page-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alV).a(this.containerLightColor)
         );
      this.classes
         .put("sba-profile-viewer-page-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes
         .put("sba-profile-viewer-page-inventory", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(230.0F));
      this.classes
         .put("sba-profile-viewer-page-header-inventory", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(30.0F));
      this.classes
         .put(
            "sba-profile-viewer-page-container-inventory",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(200.0F)
         );
      this.classes.put("sba-profile-viewer-page-tuning", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 0.8F));
      this.classes
         .put(
            "sba-profile-viewer-page-header-tuning",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alV).a(this.containerLightColor)
         );
      this.classes
         .put(
            "sba-profile-viewer-page-container-tuning",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg())
         );
      this.classes.put("sba-profile-viewer-page-arrow", new gM<gM<gM<gM<gM<?>>>>>().p(30.0F, 30.0F).oc().R(IR.b.NORMAL).P(IR.b.NORMAL));
      this.classes.put("sba-profile-viewer-page-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alL)).a(Ah.a.HALF, Ah.a.HALF).oc().oA());
      this.classes
         .put(
            "sba-profile-viewer-navigator-wrapper",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(32.0F)
               .Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "sba-profile-viewer-page-navigator",
            new gM<gM<gM<gM<gM<?>>>>>().o(1.0F, 1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).O(IR.b.alR).Q(IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-page-navigator-container",
            new gM<gM<gM<gM<gM<?>>>>>().M(130.0F).N(IR.d.a.alT).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).oc()
         );
      this.classes
         .put(
            "sba-profile-viewer-page-navigator-container-bestiary",
            new gM<gM<gM<gM<gM<?>>>>>().M(150.0F).N(IR.d.a.alT).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).oc()
         );
      this.classes.put("sba-profile-viewer-page-navigator-arrow", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().R(IR.b.alR).P(IR.b.alR));
      this.classes
         .put(
            "sba-profile-viewer-pet-item",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(30.0F, 30.0F)
               .t(IR.b.DOUBLE, IR.b.DOUBLE)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-profile-viewer-inventory-item",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(30.0F, 30.0F)
               .t(IR.b.alR, IR.b.alR)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-profile-viewer-bingo-item",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(45.0F, 45.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(IR.c.NORMAL + 1, IR.c.NORMAL)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-profile-viewer-inventory-item-category",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(30.0F, 30.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-item-button-left",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F, true, false, false, false))
               .a(new Jg(true, 1.0F, this.outlineColor, this.outlineColor, new aCN(0), this.outlineColor))
               .p(IR.d.a.alW, IR.d.a.alW)
         );
      this.classes
         .put(
            "sba-profile-viewer-item-button-middle",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F, false, false, false, false))
               .a(new Jg(true, 1.0F, this.outlineColor, this.outlineColor, new aCN(0), new aCN(0)))
               .p(IR.d.a.alW, IR.d.a.alW)
         );
      this.classes
         .put(
            "sba-profile-viewer-item-button-right",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F, false, true, false, false))
               .a(new Jg(true, 1.0F, this.outlineColor, this.outlineColor, new aCN(0), new aCN(0)))
               .p(IR.d.a.alW, IR.d.a.alW)
         );
      this.classes
         .put(
            "sba-profile-viewer-item-button-notice",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Ji(5.0F, true, true, false, false))
               .a(new Jg(true, 1.0F, this.outlineColor, this.outlineColor, new aCN(0), this.outlineColor))
               .p(IR.d.a.alW, IR.d.a.alW)
               .R(50.0F)
         );
      this.classes.put("sba-profile-viewer-exit-btn", new gM<gM<gM<?>>>().ob().oc());
      this.classes
         .put(
            "sba-profile-viewer-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundLightColor)
               .K(1.0F)
               .N(429.0F)
               .v(IR.c.alR, IR.c.alR)
               .a(new Ji(5.0F, false, true, true, true))
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-25",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(193.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-stats-menu-container-25",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(165.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-25-wrapper",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(182.0F)
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-categories",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(182.0F)
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-25-wrapper-between",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.containerLightColor).M(190.0F).b(new Kg())
         );
      this.classes
         .put(
            "sba-profile-viewer-container-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(350.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-stats-menu-container-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(316.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NONE)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "lite-sba-profile-viewer-container-50-row",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Kg())
               .b(new Kg())
               .a(new Ji(5.0F, false, false, true, false))
               .t(IR.b.alR, IR.b.alR)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-50-row",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(false)
               .a(this.containerLightColor)
               .a(new Kg())
               .b(new Kg())
               .a(new Ji(5.0F, false, false, true, false))
               .t(IR.b.alR, IR.b.alR)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-50-row-offset",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Kg())
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .t(IR.b.alR, IR.b.alR)
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-10",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .M(IR.d.a.alW)
               .b(new Kg())
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-sub-25",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(0.5F).L(1.0F).v(IR.c.NONE, IR.c.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-sub-50",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F).v(IR.c.NONE, IR.c.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-sub-50-scroll",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .v(IR.c.NONE, IR.c.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-sub-50-sub",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(45.0F).v(IR.c.NONE, IR.c.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-33",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Kg())
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-33-wrapper",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Kg())
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-stats-menu-container-33-wrapper",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Kg())
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.NORMAL, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-slayer-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F).t(IR.b.NONE, IR.b.alR)
         );
      this.classes
         .put(
            "sba-stats-menu-slayer-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .L(1.0F)
               .t(IR.b.NONE, IR.b.alR)
               .v(IR.c.alR, IR.c.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-bestiary-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F).t(IR.b.NONE, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-bestiary-15",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(this.containerLightColor)
               .o(1.0F, 0.15F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-bestiary-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-hotm-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-slayer-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-stats-menu-slayer-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .k(IR.c.NORMAL, IR.c.NORMAL, IR.c.NONE, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-bestiary-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, 0.0F)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-slayer-half-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "sba-profile-viewer-slayer-half", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(0.48F).b(new Kg())
         );
      this.classes
         .put(
            "sba-profile-viewer-container-33-wrapper-between",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(new Kg())
               .L(1.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.alR, IR.c.alR)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-vert-33",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-overall-stats-column",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(190.0F).b(new Kg())
         );
      this.classes
         .put(
            "skyblock-mod-menu-stats-crimsonisle-scroll-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(200.0F, 460.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .i(IR.b.alR, IR.b.NONE, IR.b.alR, IR.b.alR)
               .Y(0.0F)
               .B(0.0F)
         );
      this.classes
         .put(
            "skyblock-mod-menu-stats-crimsonisle-trophyfish-container",
            new gM<gM<gM<gM<?>>>>().a(new Kg()).i(IR.b.NORMAL, IR.b.alR, IR.b.NORMAL + IR.b.alR, IR.b.NONE).Y(0.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-overall-stats-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.alR, IR.c.alR)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-vert-50",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .K(1.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-inventory-item-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(30 + IR.b.NORMAL).t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-inventory-category-label",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(Ah.a.ZERO, Ah.a.HALF).oc().a(this.xxSmallTextData).p(120.0F, IR.a.alK).Q(true).R(IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-inventory-category-label-right", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(Ah.a.ZERO, Ah.a.HALF).ob().oc().a(this.xxSmallTextData).oA()
         );
      this.classes
         .put(
            "sba-profile-viewer-container-wrapper",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .b(new Kn(new Kp(40.0F), new Kp(230.0F)))
               .a(new Ji(5.0F, false, false, true, false))
               .oA()
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(22.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-online-status-text-wrapper",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(44.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-50",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(0.5F)
               .P(IR.b.alR)
               .N(22.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-small",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(17.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-exp-small",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(10.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-exp",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(20.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-exp-50",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(0.5F)
               .P(IR.b.alR)
               .N(20.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-big",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(40.0F)
               .O(IR.b.NORMAL)
               .Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-big-cata",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(40.0F)
               .O(IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-storageoverlay-bottom-container",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).r(0.0F, Float.MAX_VALUE).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).nY()
         );
      this.classes
         .put("sba-profile-viewer-storageoverlay-button", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().K(0.6F).N(35.0F).a(Ah.a.HALF, Ah.a.ONE).ob().nZ().Q(IR.b.alR));
      this.classes
         .put("sba-profile-viewer-inputfield", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().K(1.0F).N(35.0F).a(Ah.a.HALF, Ah.a.ONE).R(IR.b.alR).P(IR.b.alR).Q(IR.b.alR));
      this.classes
         .put("sba-profile-viewer-title-wrapper", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(32.0F));
      this.classes
         .put(
            "sba-profile-viewer-title",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.HALF, Ah.a.HALF).O(IR.b.alR).Q(IR.b.alR).od().aa(170.0F)
         );
      this.classes.put("sba-profile-viewer-subtitle", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.HALF, Ah.a.HALF).od().a(net.badlion.a.zw.a.BLOCK).oA());
      this.classes.put("sba-profile-viewer-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alK)).a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("sba-profile-viewer-text-right", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK)).a(Ah.a.ONE, Ah.a.HALF).ob().oA());
      this.classes.put("sba-stats-menu-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("sba-stats-menu-text-right", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.ONE, Ah.a.HALF).ob().oA());
      this.classes
         .put("sba-profile-viewer-text-right-dojo", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK)).a(Ah.a.ONE, Ah.a.HALF).p(20.0F, 18.0F).R(IR.b.alR));
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-trophy-fish",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(20.0F)
         );
      this.classes.put("sba-profile-viewer-text-left-trophy-fish", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-right-trophy-fish",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).a(Ah.a.ONE, Ah.a.HALF).p(80.0F, 20.0F).R(IR.b.alR)
         );
      this.classes.put("sba-profile-viewer-text-middle-trophy-fish", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.ONE, Ah.a.HALF).oA().ob());
      this.classes.put("sba-profile-viewer-text-right-trophy-fish", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.ONE, Ah.a.HALF).oA());
      this.classes.put("sba-profile-viewer-text-prefix", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alK)).a(Ah.a.HALF, Ah.a.HALF).p(18.0F, 20.0F));
      this.classes.put("sba-profile-viewer-hover-text-tooltip-text", new gM<gM<gM<?>>>().a(Ah.a.ZERO).oA());
      this.classes
         .put(
            "sba-profile-viewer-thaumaturgy-powers",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .a(new Jm(IR.a.alK))
               .a(Ah.a.ONE, Ah.a.HALF)
               .o(1.0F, 0.9F)
               .R(IR.b.NONE)
               .P(IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-text-wrapper-thaumaturgy",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(new Jm(IR.a.alK))
               .a(Ah.a.ONE, Ah.a.HALF)
               .o(0.5F, 0.9F)
               .R(IR.b.NONE)
               .P(IR.b.NONE)
         );
      this.classes
         .put(
            "sba-profile-viewer-container-25-bestiarygeneral",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(this.containerLightColor)
               .M(193.0F)
               .b(new Kg())
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-exp-bar",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().K(1.0F).N(10.0F).b(this.activeTabColor).a(this.normalOutline).a(this.normalRoundingData)
         );
      this.classes
         .put(
            "lite-sba-profile-viewer-collection-wrapper",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .R(IR.b.DOUBLE)
               .Q(IR.b.alR)
               .p(45.0F, 72.0F)
         );
      this.classes.put("sba-profile-viewer-text-header", new gM<gM<gM<?>>>().N(20.0F).K(1.0F));
      this.classes.put("sba-profile-viewer-text-footer", new gM<gM<gM<?>>>().N(16.0F).K(1.0F));
      this.classes
         .put(
            "sba-profile-viewer-collection-wrapper",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .R(IR.b.DOUBLE)
               .Q(IR.b.alR)
               .p(45.0F, 80.0F)
         );
      this.classes
         .put(
            "sba-profile-viewer-collection-title",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(IR.a.alL)).a(Ah.a.HALF, Ah.a.HALF).O(IR.b.alR).Q(IR.b.alR).od().a(net.badlion.a.zw.a.BLOCK).oA()
         );
      this.classes
         .put(
            "sba-profile-viewer-collection-text",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(IR.a.alK)).a(Ah.a.HALF, Ah.a.HALF).a(Ks.a.CENTER).b(Ks.a.TOP).O(IR.b.alR).od().oA()
         );
      this.classes
         .put(
            "sba-profile-viewer-collection-item",
            new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alP, IR.d.b.alP).a(this.containerLightColor).a(Ah.a.HALF, Ah.a.HALF).od()
         );
      this.classes.put("sba-profile-viewer-item-item", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alJ)).p(26.0F, 26.0F).oc());
      this.classes
         .put(
            "sba-profile-viewer-profile-wrapper",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(35.0F)
               .O(IR.b.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes
         .put(
            "sba-profile-viewer-profile-dropdown",
            new gM<gM<gM<gM<gM<?>>>>>().p(150.0F, 35.0F).a(Ah.a.ONE, Ah.a.HALF).a(this.containerLightColor).a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-profile-viewer-profile-input",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(250.0F, 35.0F).a(Ah.a.ONE, Ah.a.HALF).ob().a(this.containerLightColor).a(this.normalRoundingData)
         );
      this.classes.put("sba-profile-viewer-pet-3d-item", new gM<gM<gM<?>>>().o(0.9F, 0.9F).nX());
      this.classes
         .put(
            "sba-profile-viewer-pet-3d-wrapper",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(250.0F)
               .nX()
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-stats-menu-profile-input",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .o(0.9F, 0.076F)
               .a(Ah.a.ONE, Ah.a.HALF)
               .O(IR.b.NORMAL)
               .Q(IR.b.NORMAL)
               .od()
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "sba-stats-menu-3d-viewer-subtitle",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(IR.a.SMALL)).p(150.0F, 24.0F).a(Ah.a.HALF, Ah.a.HALF).od().nY().Q(17.0F)
         );
      this.classes
         .put(
            "sba-stats-menu-3d-text-wrapper",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .P(IR.b.alR)
               .N(22.0F)
         );
      this.classes
         .put(
            "sba-stats-menu-main-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(517.0F).L(1.0F).i(2.0F, IR.b.NONE, 2.0F, IR.b.NONE)
         );
      this.classes
         .put(
            "sba-stats-menu-3d-player-wrapper",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE)).a(new Kg()).b(new Kg())
         );
      this.classes
         .put(
            "sba-stats-menu-3d-player-bg",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .M(284.0F)
               .N(448.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .a(this.normalRoundingData)
         );
      this.classes.put("sba-stats-menu-3d-player-item", new gM<gM<gM<?>>>().o(0.7F, 0.7F).nX());
      this.classes.put("sba-stats-menu-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.HALF, Ah.a.HALF).R(IR.b.alR).oA());
      this.classes.put("sba-stats-menu-text-right", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alJ)).a(Ah.a.ONE, Ah.a.HALF).P(IR.b.alR).ob().oA());
      this.classes
         .put(
            "sba-stats-menu-overall-stats-column",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).b(new Kg())
         );
      this.classes
         .put(
            "sba-stats-menu-overall-stats-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 1.0F)
               .B(IR.b.alR)
               .k(IR.c.NORMAL, IR.c.NONE, IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "sba-stats-menu-overall-stats-box",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(154.0F, 154.0F)
               .i(IR.b.NONE, IR.b.alR, IR.b.NORMAL, IR.b.alR)
         );
      this.classes.put("sba-profile-viewer-calculator-input", new gM<gM<?>>().a(Ah.a.ONE, Ah.a.HALF));
      this.classes.put("sba-profile-viewer-calculator-input-extra-space", new gM<gM<gM<?>>>().a(Ah.a.ONE, Ah.a.HALF).Q(IR.b.alR));
      this.classes.put("sba-profile-viewer-bestiary-button", new gM<gM<gM<?>>>().oc().p(30.0F, 23.0F));
      this.classes.put("sba-profile-viewer-dungeon-button", new gM<gM<gM<?>>>().oc().p(18.0F, 23.0F));
      this.classes.put("sba-profile-viewer-dungeon-button-large", new gM<gM<gM<gM<gM<?>>>>>().oc().R(IR.b.alR).P(IR.b.alR).p(30.0F, 23.0F));
      this.classes
         .put(
            "sba-profile-viewer-inventory-small-label-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT)
         );
      this.classes.put("sba-profile-viewer-inventory-small-label", new gM<gM<gM<?>>>().a(Ah.a.HALF, Ah.a.HALF).nX());
      this.classes
         .put(
            "sba-profile-viewer-inventory-small",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(9999.0F)))
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "sba-profile-viewer-bingo-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(310.0F, 310.0F).od().oc()
         );
      this.classes
         .put(
            "sba-col-menu",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.LEFT, Ks.a.TOP)
               .a(new Kr(true, 0.215F))
               .b(new Kr(false))
         );
      this.classes.put("sba-col-menu-toggle", new gM<gM<gM<?>>>().p(300.0F, 75.0F).t(25.0F, 25.0F));
      this.classes
         .put(
            "sba-col-menu-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .o(1.0F, 1.0F)
               .t(0.0F, 0.0F)
         );
      this.classes.put("sba-col-menu-exit-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).K(1.0F).N(50.0F));
      this.classes.put("sba-col-menu-exit-btn", new gM<gM<gM<?>>>().t(IR.b.NORMAL, IR.b.NORMAL).p(40.0F, 40.0F));
      this.classes.put("sba-col-menu-not-sba", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alO)).aa(600.0F).nX());
      this.classes.put("sba-col-menu-top", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(50.0F));
      this.classes.put("sba-col-menu-dropdown", new gM<gM<gM<gM<gM<?>>>>>().K(0.45F).N(40.0F).t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes
         .put("sba-col-menu-search", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().K(0.52F).N(40.0F).oc().P(IR.b.NORMAL).a(this.normalOutline).a(this.normalButtonColor));
      this.classes.put("sba-col-menu-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.NORMAL)).oA().oc().ob().P(IR.b.DOUBLE));
      this.classes
         .put(
            "sba-col-menu-item-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes
         .put(
            "sba-col-menu-item",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(45.0F, 45.0F)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("sba-col-menu-item-unlocked", new gM<gM<?>>().a(this.selectedOutline));
      this.classes.put("sba-col-menu-item-item", new gM<gM<gM<?>>>().o(0.8F, 0.8F).oc());
      this.classes.put("sba-col-menu-item-lore", new gM<gM<gM<?>>>().a(new Jm(IR.a.NORMAL)).oA());
      this.classes.put("sba-fw", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false)));
      this.classes.put("sba-fw-top-line", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).oA().od().O(IR.b.DOUBLE));
      this.classes.put("sba-fw-second-line", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.TITLE)).oA().od());
      this.classes
         .put("sba-fw-first-anchor", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(400.0F, 50.0F).nY().ob());
      this.classes.put("sba-fw-second-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(400.0F, 50.0F).ob());
      this.classes.put("sba-fw-toggle-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.TITLE)).oA());
      this.classes.put("sba-fw-toggle", new gM<gM<gM<gM<?>>>>().p(45.0F, 24.0F).ob().P(IR.b.DOUBLE));
      this.classes.put("sba-fw-island-anchor", new gM<gM<?>>().a(Ks.a.CENTER, Ks.a.CENTER));
      this.classes
         .put(
            "sba-sign-autofill-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.LEFT, Ks.a.TOP)
               .M(400 + IR.b.alO * 2)
               .b(new Kr(false))
         );
      this.classes.put("sba-sign-autofill-button", new gM<gM<gM<?>>>().p(400.0F, 75.0F).t(IR.b.alO, IR.b.alO));
      this.classes
         .put(
            "sba-bottom-info-bar-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(this.backdropColor).nY().K(1.0F).N(46.0F)
         );
      this.classes.put("sba-bottom-info-bar-left-text", new gM<gM<gM<gM<?>>>>().oc().R(IR.b.NORMAL).oA());
      this.classes.put("sba-bottom-info-bar-left-icon", new gM<gM<gM<?>>>().oc().R(IR.b.DOUBLE));
      this.classes.put("sba-bottom-info-bar-right-text", new gM<gM<gM<gM<gM<?>>>>>().ob().oc().P(IR.b.DOUBLE).oA());
      this.classes.put("waypoint-group-list-elm", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "waypoint-group-list-btn-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(20 + IR.b.NORMAL - 2)
               .a(new Jg())
               .a(aCN.csq)
               .b(aCN.csq)
         );
      this.classes.put("waypoint-group-list-button-elm", new gM<gM<?>>().oc());
      this.classes.put("waypoint-group-list-rendermode", new gM<gM<gM<?>>>().ob().oc());
      this.classes.put("waypoint-group-list-rendermode-sidebar", new gM<gM<gM<?>>>().ob().M(110.0F));
      this.classes.put("waypoint-element-name-input", new gM<gM<?>>().N(30.0F));
      this.classes
         .put(
            "waypoint-element-name-text",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(this.xSmallTextData).b(this.secondaryTextColor).oc().R(IR.b.NORMAL).P(IR.b.NORMAL).N(true).oA()
         );
      this.classes.put("waypoint-group-list-sort-button", new gM<gM<gM<gM<?>>>>().q(0.0F, Float.MAX_VALUE).v(IR.c.NONE, IR.c.NORMAL).t(0.1F, 0.1F));
      this.classes
         .put(
            "export-waypoints-popup-container",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .N(600.0F)
         );
      this.classes.put("waypoints-export-export-button", new gM<gM<?>>().p(200.0F, IR.d.c.NORMAL));
      this.classes
         .put(
            "bettermap-settings-nested-dropdown",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.alR, IR.b.NORMAL)
               .a(this.normalOutline)
               .a(this.normalButtonColor)
         );
      this.classes
         .put(
            "bettermap-settings-sidebar-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .G(50.0F)
               .H(50.0F)
               .M(400 + IR.b.alO * 2)
               .b(new Kr(false))
         );
      this.classes
         .put(
            "bettermap-settings-nested-dropdown-divider",
            new gM<gM<gM<gM<gM<?>>>>>().O(IR.b.NORMAL).K(1.0F).N(3.0F).i(IR.b.NONE, IR.b.NORMAL, IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("bettermap-settings-nested-dropdown-margins", new gM<gM<?>>().i(IR.b.NORMAL, IR.b.NORMAL, IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("spirit-leap-button", new gM<gM<gM<?>>>().p(342.0F, 92.0F).t(IR.b.alR, IR.b.alR));
      this.classes.put("spirit-leap-button-text", new gM<gM<gM<gM<gM<?>>>>>().G(100.0F).a(Ah.a.ZERO, Ah.a.HALF).b(Ks.a.CENTER).a(new Jm(22)));
      this.classes.put("spirit-leap-button-dead", new gM<gM<?>>().a(new Jm(new aCN(-65536), 22)));
      this.classes.put("spirit-leap-button-opener", new gM<gM<?>>().a(new Jm(new aCN(-16711936), 22)));
      this.classes
         .put(
            "spirit-leap-buttons-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(700.0F, 400.0F).a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes.put("spirit-leap-map", new gM<gM<gM<gM<?>>>>().a(Ks.a.CENTER, Ks.a.BOTTOM).b(new Kr(false, 0.5F)).a(new Kr(false, 0.5F)));
   }

   private void Hb() {
      this.classes
         .put("quickplay-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false)));
      this.classes
         .put(
            "quickplay-games",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes
         .put(
            "quickplay-game",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.DOUBLE, IR.b.DOUBLE)
               .v(0.0F, 15.0F)
               .p(310.0F, 90.0F)
         );
      this.classes.put("quickplay-game-icon", new gM<gM<gM<?>>>().p(75.0F, 75.0F).oc());
      this.classes.put("quickplay-game-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(25)).N(true).aa(190.0F).oc().R(IR.b.NORMAL));
      this.classes.put("quickplay-game-title", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(150.0F));
      this.classes.put("quickplay-game-title-icon", new gM<gM<gM<?>>>().p(125.0F, 125.0F).oc());
      this.classes.put("quickplay-game-title-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(45)).oc().R(IR.b.DOUBLE).oA());
      this.classes
         .put(
            "quickplay-game-buttons",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(0.9F, 0.715F)
               .od()
               .O(30.0F)
               .K(false)
         );
      this.classes
         .put(
            "quickplay-game-buttons-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(500.0F, 50.0F).t(IR.b.NORMAL, 20.0F)
         );
      this.classes.put("quickplay-game-buttons-btn", new gM<gM<?>>().p(300.0F, 50.0F));
      this.classes.put("quickplay-game-buttons-keybind", new gM<gM<gM<?>>>().p(100.0F, 50.0F).t(IR.b.NONE, IR.b.NORMAL));
      this.classes.put("quickplay-game-buttons-reset-btn", new gM<gM<?>>().p(50.0F, 50.0F));
      this.classes.put("quickplay-game-party-buttons", new gM<gM<gM<?>>>().p(300.0F, 50.0F).t(IR.b.NONE, IR.b.NORMAL));
      this.classes
         .put("quickplay-game-party-config-buttons", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(100.0F));
      this.classes
         .put(
            "quickplay-game-party-config-options",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(0.6F)
               .b(new Kg())
               .od()
         );
      this.classes
         .put(
            "quickplay-game-party-config-options-option",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(0.48F)
               .N(50.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .v(0.0F, IR.b.NORMAL)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes.put("quickplay-game-party-config-options-option-txt", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("quickplay-game-party-config-options-option-toggle", new gM<gM<gM<gM<?>>>>().p(45.0F, 22.0F).oc().oA());
      this.classes
         .put("quickplay-game-party-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(new Kr(true), new Kr(false)));
      this.classes
         .put(
            "quickplay-game-party-banner",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 0.15F).nX().a(this.backgroundExtremeDarkColor)
         );
      this.classes.put("quickplay-game-party-banner-txt", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(50)).a(Ah.a.HALF).oA().oc());
      this.classes
         .put(
            "schematica-menu-info-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .N(60.0F)
               .Q(IR.b.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("schematica-menu-info-container-title", new gM<gM<gM<gM<?>>>>().oA().R(IR.b.NORMAL).oc());
      this.classes
         .put("schematica-menu-info-container-desc", new gM<gM<gM<gM<gM<?>>>>>().R(IR.b.NORMAL).oc().a(new Jm(this.secondaryTextColor, IR.a.alK)).oA());
      this.classes
         .put("schematica-menu-export-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes
         .put(
            "schematica-menu-export-point-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(90.0F).Q(IR.b.NORMAL)
         );
      this.classes.put("schematica-menu-export-button", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(40.0F).R(IR.b.DOUBLE).P(IR.b.DOUBLE));
      this.classes.put("schematica-menu-export-red-point-button", new gM<gM<gM<?>>>().a(this.disabledButtonColor).b(this.disabledButtonHoverColor));
      this.classes.put("schematica-menu-export-blue-point-button", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes
         .put(
            "schematica-menu-export-point-numbers-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .O(IR.b.NORMAL)
               .v(0.0F, IR.c.DOUBLE)
               .K(1.0F)
               .N(40.0F)
         );
      this.classes
         .put(
            "schematica-menu-export-save-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(205.0F)
               .nY()
               .a(this.containerLightColor)
         );
      this.classes.put("schematica-menu-export-save-title", new gM<gM<gM<gM<?>>>>().oA().O(IR.b.NORMAL).od());
      this.classes.put("schematica-menu-export-save-button", new gM<gM<gM<gM<?>>>>().O(IR.b.NORMAL).p(370.0F, IR.d.c.NORMAL).od());
      this.classes.put("schematica-menu-export-save-input-field", new gM<gM<gM<gM<?>>>>().O(IR.b.NORMAL).p(370.0F, IR.d.c.NORMAL).od());
      this.classes.put("schematica-menu-export-save-button-save", new gM<gM<gM<?>>>().a(this.activeTabColor).a(this.activeTabHoverColor));
      this.classes
         .put(
            "schematica-menu-load-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put("blc4-igm-hamburger-btn", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(32.0F, 34.0F).oc().R(20.0F));
      this.classes.put("blc4-igm-hamburger-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("blc4-center-igm-tab-title", new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(20)).N(true).a(Ah.a.HALF).oA().od().O(10.0F));
      this.classes
         .put(
            "blc4-center-igm-tab",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(0.85F)
               .N(IR.d.c.NORMAL)
               .od()
               .O(IR.b.alR)
               .a(this.noColor)
               .a(this.noOutline)
               .a(this.normalRoundingData)
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "blc4-center-igm-tab-centered",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(0.85F)
               .N(IR.d.c.NORMAL)
               .od()
               .O(IR.b.alR)
               .a(this.noColor)
               .a(this.noOutline)
               .a(this.normalRoundingData)
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "schematica-menu-schematica-element-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .t(IR.b.alR, IR.b.alR)
               .a(this.containerLightColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes.put("schematica-menu-schematica-element-container-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "schematica-menu-schematica-element-container-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(Ah.a.ZERO, Ah.a.HALF).R(IR.b.NORMAL).oc().aa(400.0F).P(true)
         );
      this.classes
         .put(
            "schematica-menu-load-footer-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .K(1.0F)
               .nY()
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes.put("schematica-menu-load-footer-button", new gM<gM<gM<gM<?>>>>().O(IR.b.NORMAL).p(200.0F, IR.d.c.NORMAL).oc());
      this.classes.put("schematica-menu-load-footer-load-button", new gM<gM<gM<?>>>().a(this.activeTabColor).a(this.activeTabHoverColor));
      this.classes
         .put("schematica-menu-move-top", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes.put("schematica-menu-move-title", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.TITLE)).oc().oA());
      this.classes
         .put(
            "schematica-menu-move-top-section",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(50.0F).v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes.put("schematica-menu-move-top-section-label", new gM<gM<gM<?>>>().oc().oA());
      this.classes.put("schematica-menu-move-top-section-button", new gM<gM<gM<?>>>().p(150.0F, 40.0F).oc());
      this.classes
         .put(
            "schematica-menu-move-moving",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(160.0F).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "schematica-menu-move-moving-controls",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(60.0F).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("schematica-menu-move-moving-button", new gM<gM<gM<?>>>().p(110.0F, 40.0F).oc());
      this.classes
         .put(
            "schematica-menu-move-operations",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(160.0F).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "schematica-menu-move-operations-button-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).o(1.0F, 1.0F)
         );
      this.classes.put("schematica-menu-move-operations-button", new gM<gM<gM<?>>>().p(200.0F, 40.0F).t(IR.b.alR, IR.b.NONE));
      this.classes
         .put(
            "schematica-menu-move-footer-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .o(1.0F, 0.2F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes
         .put("schematica-menu-move-footer-line", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).o(1.0F, 0.33F));
      this.classes.put("schematica-menu-move-footer-label", new gM<gM<gM<?>>>().oA().oc());
      this.classes.put("schematica-menu-move-footer-keybind", new gM<gM<gM<?>>>().p(100.0F, 40.0F).oc());
      this.classes
         .put(
            "schematica-menu-material-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(50.0F).v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes.put("schematica-menu-material-label", new gM<gM<gM<?>>>().oA().oc());
      this.classes.put("schematica-menu-material-button", new gM<gM<gM<?>>>().p(200.0F, 40.0F).oc());
      this.classes
         .put(
            "schematica-menu-material-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "schematica-menu-material-element",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .t(IR.b.alR, IR.b.NONE)
               .K(1.0F)
               .N(40.0F)
         );
      this.classes.put("schematica-menu-material-element-item", new gM<gM<gM<?>>>().p(30.0F, 30.0F).oc());
      this.classes.put("schematica-menu-material-element-name", new gM<gM<gM<gM<?>>>>().oA().oc().R(IR.b.NORMAL));
      this.classes.put("schematica-menu-material-element-amount", new gM<gM<gM<gM<gM<?>>>>>().a(Ah.a.ONE, Ah.a.HALF).oA().oc().ob());
      this.classes
         .put(
            "schematica-menu-material-footer-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .o(1.0F, 0.05F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.containerLightColor)
         );
      this.classes.put("schematica-menu-material-footer-button", new gM<gM<?>>().o(0.3F, 0.8F));
      this.classes
         .put(
            "sim-main-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).a(Ks.a.RIGHT).a(new Kr(true, 0.25F)).b(new Kr(false))
         );
      this.classes
         .put(
            "sim-main-arrow-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.leftOutline)
               .a(this.backgroundDarkColor)
               .L(1.0F)
               .M(50.0F)
               .oc()
         );
      this.classes.put("sim-main-arrow-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "sim-main-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.RIGHT, Ks.a.CENTER)
               .a(new Kr(true, 0.21F))
               .b(new Kr(false))
               .a(this.backgroundDarkColor)
         );
      this.classes.put("sim-filter-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F));
      this.classes.put("sim-menu-tab", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.c.NORMAL).t(IR.b.alR, IR.b.NORMAL));
      this.classes
         .put(
            "sim-main-container-pages",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.RIGHT, Ks.a.CENTER)
               .a(new Kr(true, 0.21F))
               .b(new Kr(false))
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "sim-bottom-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alX)
               .v(IR.c.NONE, IR.c.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "sim-search-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alW).a(this.backgroundDarkColor)
         );
      this.classes.put("sim-search", new gM<gM<gM<gM<gM<?>>>>>().K(0.9F).N(IR.d.c.NORMAL).nX().a(this.normalButtonColor));
      this.classes.put("sim-menu-button-btn", new gM<gM<gM<gM<gM<?>>>>>().oc().R(5.0F).P(5.0F).p(30.0F, 30.0F));
      this.classes.put("sim-menu-button-active", new gM<gM<?>>().a(this.selectedOutline));
      this.classes.put("sim-menu-button-last-left", new gM<gM<?>>().nZ());
      this.classes.put("sim-menu-button-btn-icon", new gM<gM<gM<?>>>().p(28.0F, 28.0F).oc());
      this.classes
         .put(
            "sim-items-list",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "sim-menu-item",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(45.0F, 45.0F)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("sim-menu-item-favorite", new gM<gM<?>>().a(new Jg(1.0F, WY.GOLD.getModColor(), 5.0F)));
      this.classes.put("sim-menu-item-item", new gM<gM<gM<?>>>().o(0.8F, 0.8F).oc());
      this.classes.put("sim-menu-item-lore", new gM<gM<gM<?>>>().a(new Jm(IR.a.alL)).oA());
      this.classes
         .put(
            "sim-menu-item-rc-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, 250.0F, Float.MAX_VALUE)
               .v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("sim-menu-item-rc-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.ZERO, Ah.a.HALF).oA().t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("sim-menu-page-element", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes.put("sim-menu-page-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes
         .put(
            "sim-menu-page",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .o(1.0F, 1.0F)
         );
      this.classes.put("sim-menu-page-navigation", new gM<gM<?>>().N(50.0F));
      this.classes.put("sim-menu-page-element-content", new gM<gM<?>>().b(new Kg()));
      this.classes
         .put(
            "sib-menu-item",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("sib-menu-item-item", new gM<gM<gM<?>>>().o(0.8F, 0.8F).oc());
      this.classes
         .put(
            "sib-chat-hover",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
               .v(IR.c.alR, IR.c.alR)
               .a(this.chatHoverColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes.put("sib-edit-preview-button", new gM<gM<gM<?>>>().v(IR.c.alR, IR.c.alR).p(64.0F, 64.0F));
      this.classes
         .put(
            "sib-edit-preview-button-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER).K(1.0F).N(100.0F)
         );
      this.classes.put("sib-edit-input-box", new gM<gM<gM<gM<gM<?>>>>>().a(Ks.a.LEFT, Ks.a.TOP).K(1.0F).N(50.0F).Q(5.0F));
      this.classes
         .put(
            "sim-crafting-main-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER).h(400.0F, 250.0F, 400.0F, 800.0F)
         );
      this.classes
         .put(
            "sim-crafting-content-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .h(400.0F, 195.0F, 400.0F, 745.0F)
               .a(this.backgroundDarkColor)
               .a(new Ji(5.0F, false, false, true, true))
         );
      this.classes.put("sim-crafting-arrow", new gM<gM<gM<gM<?>>>>().t(IR.b.NONE, IR.b.DOUBLE).oc().p(65.0F, 27.0F));
      this.classes.put("sim-crafting-result", new gM<gM<gM<gM<?>>>>().p(50.0F, 50.0F).oc().a(this.backgroundDarkColor));
      this.classes
         .put(
            "sim-crafting-grid",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).h(1.0F, 1.0F, 200.0F, Float.MAX_VALUE).oc()
         );
      this.classes
         .put(
            "sim-crafting-grid-slot",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(50.0F, 50.0F)
               .t(IR.b.alR, IR.b.alR)
               .a(this.backgroundSuperDarkColor)
         );
      this.classes.put("sim-crafting-grid-slot-outline", new gM<gM<gM<?>>>().a(this.normalRoundingData).a(this.normalOutline));
      this.classes.put("sim-crafting-item", new gM<gM<?>>().oc());
      this.classes.put("sim-center-menu-header-title", new gM<gM<gM<gM<?>>>>().aa(300.0F).P(true).a(this.smallTextData));
      this.classes.put("sim-center-menu-container-title", new gM<gM<?>>().a(this.backgroundSuperDarkColor));
      this.classes
         .put(
            "sim-center-menu-bottom-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(false)
               .K(1.0F)
               .b(new Kn(new Kp(1.0F), new Kp(571.0F)))
         );
      this.classes.put("sim-center-menu-bottom-container-label", new gM<gM<gM<gM<?>>>>().t(IR.b.alR, IR.b.NORMAL).aa(350.0F).N(true));
      this.classes
         .put(
            "jei-main-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.RIGHT, Ks.a.CENTER)
               .M(400.0F)
               .b(new Kr(false))
               .a(this.backgroundLightColor)
         );
      this.classes.put("jei-center-menu-header-title", new gM<gM<gM<?>>>().aa(300.0F).P(true));
      this.classes
         .put(
            "jei-items-list",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes.put("jei-search-field", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(40.0F).a(this.backgroundDarkColor).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("jei-item-stack", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(50.0F, 50.0F));
      this.classes.put("jei-item-stack-item", new gM<gM<gM<?>>>().p(45.0F, 45.0F).oc());
      this.classes.put("jei-item-stack-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.NORMAL)).oA());
      this.classes
         .put(
            "jei-crafting-main-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(Ks.a.CENTER, Ks.a.CENTER).p(600.0F, 600.0F)
         );
      this.classes
         .put(
            "jei-crafting-content-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .b(new Kg())
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F, false, false, true, true))
         );
      this.classes.put("jei-crafting-arrow", new gM<gM<gM<gM<?>>>>().t(IR.b.NONE, IR.b.DOUBLE).oc().p(65.0F, 27.0F));
      this.classes.put("jei-crafting-result", new gM<gM<gM<gM<?>>>>().p(50.0F, 50.0F).oc().a(this.backgroundDarkColor));
      this.classes
         .put(
            "jei-crafting-grid",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).h(1.0F, 1.0F, 200.0F, Float.MAX_VALUE).oc()
         );
      this.classes
         .put(
            "jei-crafting-grid-slot",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(50.0F, 50.0F)
               .t(IR.b.alR, IR.b.alR)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("jei-crafting-item", new gM<gM<?>>().oc());
      this.classes
         .put(
            "ts-menu",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundColor)
               .a(Ks.a.LEFT, Ks.a.TOP)
               .M(500.0F)
               .b(new Kr(false))
         );
      this.classes
         .put(
            "ts-menu-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(this.backgroundSuperDarkColor).K(1.0F).N(80.0F)
         );
      this.classes.put("ts-menu-header-logo", new gM<gM<gM<?>>>().p(44.0F, 52.0F).oc());
      this.classes.put("ts-menu-header-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).oA().R(IR.b.NORMAL).oc());
      this.classes.put("ts-menu-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes
         .put(
            "ts-menu-controls",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .a(this.backgroundDarkColor)
               .K(1.0F)
               .N(80.0F)
               .Q(IR.b.DOUBLE)
         );
      this.classes.put("ts-menu-controls-icon", new gM<gM<gM<?>>>().p(60.0F, 50.0F).oc());
      this.classes.put("ts-menu-controls-icon-btn-icon", new gM<gM<?>>().p(45.0F, 37.0F));
      this.classes
         .put(
            "ts-menu-channels",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "ts-menu-channels-header",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(40.0F).Q(IR.b.DOUBLE)
         );
      this.classes.put("ts-menu-channels-header-icon", new gM<gM<gM<gM<?>>>>().p(30.0F, 30.0F).R(IR.b.NORMAL).oc());
      this.classes.put("ts-menu-channels-header-text", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.TITLE)).aa(430.0F).P(true).R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "ts-menu-channels-anchor",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .R(IR.b.NORMAL)
               .O(IR.b.NORMAL)
               .K(false)
         );
      this.classes
         .put(
            "ts-menu-chat",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.backgroundMediumColor).K(1.0F).N(200.0F)
         );
      this.classes
         .put(
            "ts-menu-chat-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundMediumColor)
               .K(1.0F)
               .N(30.0F)
               .O(IR.b.NORMAL)
               .R(IR.b.NORMAL)
         );
      this.classes.put("ts-menu-chat-header-icon", new gM<gM<gM<?>>>().p(23.0F, 20.0F).oc());
      this.classes.put("ts-menu-chat-header-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alN)).oA().R(IR.b.NORMAL).oc());
      this.classes
         .put(
            "ts-menu-chat-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .K(1.0F)
               .b(new Kg())
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .K(false)
         );
      this.classes.put("ts-menu-chat-message", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.NORMAL)).aa(400.0F).N(true).R(IR.b.NORMAL).O(IR.b.NORMAL));
      this.classes
         .put(
            "ts-menu-channel",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(30.0F), new Kp(Float.MAX_VALUE)))
         );
      this.classes
         .put(
            "ts-menu-channel-sub",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(0.0F), new Kp(Float.MAX_VALUE)))
               .R(31.0F)
         );
      this.classes.put("ts-menu-name-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).N(30.0F).K(1.0F));
      this.classes.put("ts-menu-name-channel-toggle", new gM<gM<gM<gM<?>>>>().p(15.0F, 10.0F).t(IR.b.NORMAL, IR.b.NORMAL).oc());
      this.classes.put("ts-menu-name-channel-icon", new gM<gM<gM<?>>>().p(20.0F, 20.0F).oc());
      this.classes.put("ts-menu-name-channel-name", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).R(IR.b.NORMAL).oA().oc());
      this.classes.put("ts-menu-name-channel-pass-icon", new gM<gM<gM<gM<gM<?>>>>>().p(13.0F, 19.0F).P(IR.b.NORMAL).ob().oc());
      this.classes.put("ts-menu-spacer-divider", new gM<gM<gM<gM<?>>>>().oc().N(4.0F).K(0.1F));
      this.classes.put("ts-menu-spacer-name", new gM<gM<gM<gM<?>>>>().t(IR.b.NONE, IR.b.NORMAL).nX().oA());
      this.classes
         .put(
            "ts-menu-user",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kn(new Kp(30.0F), new Kp(Float.MAX_VALUE)))
         );
      this.classes.put("ts-menu-user-icon", new gM<gM<gM<gM<?>>>>().p(25.0F, 25.0F).R(IR.b.NORMAL).oc());
      this.classes.put("ts-menu-user-name", new gM<gM<gM<gM<gM<?>>>>>().t(IR.b.NONE, IR.b.NORMAL).R(IR.b.NORMAL).oc().aa(200.0F));
      this.classes.put("ts-menu-user-mic-icon", new gM<gM<gM<gM<?>>>>().p(25.0F, 25.0F).ob().oc());
      this.classes.put("preset-container-element", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).od());
      this.classes
         .put(
            "preset-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN))
               .p(64.0F, 64.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .b(this.normalButtonHoverColor)
               .a(this.backgroundSuperDarkColor)
         );
      this.classes.put("preset-button-icon", new gM<gM<?>>().p(64.0F, 64.0F));
      this.classes.put("preset-active", new gM<gM<?>>().a(new Jg(1.0F, this.selectedOutlineColor, 1.0F)));
      this.classes.put("preset-favourite", new gM<gM<?>>().a(new Jg(1.0F, this.insiderColor, 1.0F)));
      this.classes
         .put(
            "crosshair-preview-element",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(755.0F, 128.0F).t(IR.b.NORMAL, IR.b.DOUBLE).R(18.0F)
         );
      this.classes.put("crosshair-preview-element-square", new gM<gM<gM<gM<gM<?>>>>>().p(376.0F, 300.0F).t(IR.b.alR, IR.b.DOUBLE).R(18.0F).P(0.817F));
      this.classes.put("crosshair-preview-element-small-ui", new gM<gM<?>>().K(0.9999F));
      this.classes.put("crosshair-preview-element-small-ui-square", new gM<gM<?>>().K(0.485F));
      this.classes.put("crosshair-preview-btn", new gM<gM<gM<?>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).t(IR.b.alR, IR.b.alR));
      this.classes.put("crosshair-preview-btn-icon", new gM<gM<?>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL));
   }

   private void Hc() {
      this.classes
         .put(
            "data-pack-menu",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.DOUBLE)
               .M(842.0F)
               .b(new Kr(false, 0.8F))
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "data-pack-menu-title-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("data-pack-menu-title", new gM<gM<gM<gM<gM<?>>>>>().a(this.titleTextData).oc().a(Ah.a.HALF).oA());
      this.classes.put("data-pack-menu-exit-btn", new gM<gM<?>>().oc());
      this.classes
         .put(
            "data-pack-menu-search-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("data-pack-menu-search", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes
         .put(
            "data-pack-menu-options",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.HIDDEN))
               .K(1.0F)
               .N(56.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes
         .put(
            "data-pack-menu-tag",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kn(new Kp(50.0F), new Kp(Float.MAX_VALUE)))
               .N(40.0F)
               .t(IR.b.NONE, IR.b.alR)
         );
      this.classes.put("data-pack-menu-tag-text", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes
         .put(
            "data-pack-menu-list",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes.put("data-pack-searching-text", new gM<gM<gM<?>>>().oA().nX());
      this.classes
         .put(
            "data-pack-element",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(400.0F, 420.0F)
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
               .t(IR.b.alR, IR.b.alR)
         );
      this.classes.put("data-pack-preview", new gM<gM<gM<?>>>().p(400.0F, 225.0F).a(this.topRoundingData));
      this.classes.put("data-pack-name", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alN)).aa(380.0F).P(true).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("data-pack-sub", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL, new aCN(-5526613))).aa(380.0F).P(true).t(IR.b.alR, IR.b.NORMAL));
      this.classes
         .put("data-pack-numbers", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(25.0F).O(IR.b.NORMAL));
      this.classes.put("data-pack-number-icon", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL).P(IR.b.alR).a(new aCN(-5526613)));
      this.classes.put("data-pack-number", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL, new aCN(-5526613))).oA().R(IR.b.alR).P(IR.b.NORMAL));
      this.classes.put("data-pack-middle-number-icon", new gM<gM<?>>().ob());
      this.classes.put("data-pack-middle-number", new gM<gM<?>>().nZ());
      this.classes.put("data-pack-menu-link", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL, new aCN(-14826497))).oA().t(IR.b.NORMAL, IR.b.NONE).od());
      this.classes
         .put(
            "data-pack-view-menu",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.DOUBLE)
               .M(842.0F)
               .b(new Kr(false, 0.8F))
               .a(this.backgroundLightColor)
         );
      this.classes
         .put(
            "data-pack-view-menu-title-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("data-pack-view-menu-title", new gM<gM<gM<gM<gM<?>>>>>().a(this.titleTextData).oc().a(Ah.a.HALF).aa(800.0F));
      this.classes.put("data-pack-view-menu-exit-btn", new gM<gM<?>>().oc());
      this.classes
         .put("data-pack-view-menu-top", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(337.0F));
      this.classes
         .put(
            "data-pack-view-menu-content",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
         );
      this.classes.put("data-pack-view-menu-images", new gM<gM<gM<gM<gM<?>>>>>().p(600.0F, 337.0F).a(this.topRoundingData).t(IR.b.NORMAL, IR.b.NONE).od());
      this.classes.put("data-pack-view-menu-stats", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(250.0F));
      this.classes
         .put("data-pack-view-menu-stats-side", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(0.5F).N(250.0F));
      this.classes.put("data-pack-view-menu-stat", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).aa(380.0F).P(true).t(IR.b.alR, IR.b.NORMAL));
      this.classes
         .put("data-pack-view-menu-stat-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(30.0F));
      this.classes
         .put(
            "data-pack-view-menu-stat-icon",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL).P(IR.b.alR).oc().a(new aCN(-5526613))
         );
      this.classes.put("data-pack-view-menu-preview-btn-icon", new gM<gM<?>>().a(new aCN(-65536)));
      this.classes.put("data-pack-view-menu-download", new gM<gM<gM<gM<gM<gM<?>>>>>>().O(IR.b.NORMAL).P(IR.b.NORMAL).ob().N(50.0F).K(0.8F));
      this.classes.put("data-pack-view-menu-download-success", new gM<gM<?>>().a(new Jg(new aCN(-16725194))));
      this.classes.put("data-pack-view-menu-download-error", new gM<gM<?>>().a(new Jg(new aCN(-2342848))));
      this.classes.put("data-pack-view-menu-divider", new gM<gM<gM<gM<?>>>>().K(1.0F).N(5.0F).t(IR.b.alR, IR.b.NORMAL));
      this.classes.put("data-pack-view-menu-description-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).aa(380.0F).P(true).t(IR.b.alR, IR.b.NORMAL));
      this.classes.put("data-pack-view-menu-description", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).aa(800.0F).N(true).t(IR.b.alR, IR.b.NORMAL));
      this.classes
         .put("jei-main-container-tiny", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).N(200.0F).K(1.0F));
      this.classes.put("jei-item-stack-tiny", new gM<gM<gM<?>>>().O(10.0F).R(5.0F));
      this.classes.put("survival-search-field", new gM<gM<?>>().a(new aCN(5570560)));
      this.classes.put("survival-item-stack", new gM<gM<?>>().p(40.0F, 40.0F));
      this.classes.put("survival-stack-rounded", new gM<gM<?>>().a(new Ji(10.0F)));
      this.classes.put("survival-stack-active", new gM<gM<?>>().a(new Jg(true, 1.0F, this.selectedOutlineColor, 10.0F)));
      this.classes
         .put(
            "data-pack-edit-menu",
            new gM<gM<gM<gM<?>>>>().a(Ks.a.LEFT, Ks.a.TOP).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "data-pack-edit-menu-sub",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true)).N(IR.d.a.alW).a(this.bottomOutline)
         );
      this.classes.put("data-pack-edit-menu-sub-dark", new gM<gM<?>>().a(new Jg(true, 1.0F, new aCN(0), new aCN(0), new aCN(-16777216), new aCN(0))));
      this.classes.put("data-pack-edit-menu-select-btn", new gM<gM<gM<gM<?>>>>().p(230.0F, 40.0F).t(IR.b.NONE, IR.b.NORMAL).oc());
      this.classes.put("data-pack-edit-menu-settings-btn", new gM<gM<gM<gM<gM<?>>>>>().p(40.0F, 40.0F).t(IR.b.NONE, IR.b.NORMAL).oc().ob());
      this.classes.put("data-pack-edit-menu-file-name", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.NORMAL)).a(Ah.a.ZERO, Ah.a.HALF).oA().oc().L(0.05F));
      this.classes
         .put("data-pack-edit-menu-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).b(new Kg()));
      this.classes
         .put(
            "data-pack-file-tree",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.SCROLL, true))
               .K(0.2F)
               .b(new Kg())
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.rightOutline)
         );
      this.classes.put("data-pack-file-tree-dark", new gM<gM<?>>().a(new Jg(true, 1.0F, new aCN(0), new aCN(-16777216), new aCN(0), new aCN(0))));
      this.classes
         .put(
            "data-pack-file-tree-folder",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .s(0.0F, 20.0F)
               .t(IR.b.alR, IR.b.NONE)
               .a(new aCN(-1))
               .b(new aCN(-14826497))
         );
      this.classes.put("data-pack-file-tree-folder-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("data-pack-file-tree-folder-name", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).oA().oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "data-pack-file-tree-folder-childs",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(net.badlion.a.zw.a.BLOCK)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .s(0.0F, 0.0F)
               .Z(20.0F)
               .O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "data-pack-file-tree-file",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .s(0.0F, 20.0F)
               .t(IR.b.alR, IR.b.NONE)
               .a(new aCN(-1))
               .b(new aCN(-14826497))
         );
      this.classes.put("data-pack-file-tree-file-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("data-pack-file-tree-file-name", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.NORMAL)).oA().oc().R(IR.b.NORMAL));
      this.classes
         .put(
            "data-pack-file-editor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .o(0.8F, 1.0F)
               .k(IR.c.NONE, IR.c.NORMAL, IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "data-pack-file-scroll",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .o(1.0F, 0.95F)
         );
      this.classes
         .put(
            "data-pack-file-editor-lines",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(50.0F)
               .r(0.0F, Float.MAX_VALUE)
               .a(this.rightOutline)
               .P(IR.b.NORMAL)
         );
      this.classes.put("data-pack-file-editor-lines-text", new gM<gM<gM<?>>>().a(new Jm(IR.a.NORMAL)).oA());
      this.classes
         .put(
            "data-pack-file-editor-input-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.SCROLL, net.badlion.a.zw.d.HIDDEN, true))
               .a(new Kg())
               .b(new Kn(new Ko(0.95F), new Kp(Float.MAX_VALUE)))
               .P(IR.b.DOUBLE)
               .Y(IR.c.NORMAL)
         );
      this.classes.put("data-pack-file-editor-input", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().ab(500.0F));
      this.classes
         .put(
            "data-pack-top-row-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .o(1.0F, 0.05F)
               .v(IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "data-pack-top-row-right",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .h(0.0F, 0.0F, 2.1474836E9F, 2.1474836E9F)
               .oc()
         );
      this.classes.put("data-pack-search-field", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).M(256.0F).N(IR.d.c.NORMAL).oc());
      this.classes.put("data-pack-search-nav-icon", new gM<gM<gM<?>>>().M(28.0F).R(IR.b.NORMAL));
      this.classes
         .put(
            "data-pack-menu-select-popup",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(Ks.a.LEFT, Ks.a.TOP)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .r(0.0F, 500.0F)
               .M(500.0F)
               .K(false)
         );
      this.classes.put("data-pack-menu-select-popup-btn", new gM<gM<?>>().p(484.0F, 50.0F));
      this.classes
         .put(
            "data-pack-menu-settings-popup",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(Ks.a.LEFT, Ks.a.TOP)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .r(0.0F, 500.0F)
               .M(500.0F)
               .K(false)
         );
      this.classes
         .put(
            "data-pack-menu-settings-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(Ks.a.LEFT, Ks.a.TOP)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .r(0.0F, 500.0F)
               .K(1.0F)
               .t(IR.b.alR, IR.b.NONE)
         );
      this.classes.put("data-pack-menu-settings-label", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.NORMAL)).oA().oc());
      this.classes.put("data-pack-menu-settings-dropdown", new gM<gM<?>>().p(200.0F, 50.0F));
      this.classes
         .put("data-pack-menu-settings-slider", new gM<gM<gM<gM<gM<?>>>>>().p(450.0F, 20.0F).a(net.badlion.a.zw.a.BLOCK).t(IR.b.NORMAL, IR.b.NONE).od());
      this.classes.put("data-pack-menu-settings-slider", new gM<gM<?>>().p(200.0F, 50.0F));
   }

   private void Hd() {
      this.classes
         .put(
            "side-settings-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .a(Ks.a.LEFT, Ks.a.TOP)
               .M(300.0F)
               .b(new Kr(false))
         );
      this.classes
         .put(
            "side-settings-main-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE))
               .M(200.0F)
               .b(new Kr(false))
               .a(this.backgroundDarkColor)
               .a(this.normalOutline)
               .a(new Ji(8.0F, false, true, false, true))
         );
      this.classes
         .put(
            "side-settings-tab-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .p(184.0F, IR.d.c.NORMAL)
               .Z(IR.c.alR)
               .i(IR.b.NORMAL, IR.b.NORMAL, 0.0F, IR.b.NORMAL)
               .a(this.noOutline)
         );
      this.classes.put("side-settings-tab-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).P(true).aa(150.0F).oc());
      this.classes
         .put(
            "side-settings-tab-bottom-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(this.noColor)
               .p(184.0F, IR.d.c.NORMAL)
               .Z(IR.c.alR)
               .t(IR.b.NORMAL, IR.b.NORMAL)
               .nY()
               .a(this.noOutline)
         );
      this.classes.put("side-settings-tab-bottom-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(this.defaultTextData).P(true).aa(180.0F).oc());
      this.classes
         .put(
            "side-settings-left-icon-btn",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(40.0F, 40.0F)
               .i(IR.b.NORMAL, 0.0F, 0.0F, IR.b.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("side-settings-left-icon-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
   }

   private void He() {
      this.classes
         .put(
            "lite-advertisement-popup-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "lite-advertisement-popup-image-slider-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(1.0F, 0.7F).od().nY()
         );
      this.classes
         .put(
            "lite-advertisement-popup-image-slider",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).a(new Kq(false, 1.7777778F)).L(1.0F).oc()
         );
      this.classes
         .put(
            "lite-advertisement-popup-image-sub-anchor",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(160.0F).od()
         );
      this.classes
         .put(
            "lite-advertisement-popup-image-button-anchor",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alW).od().oa()
         );
      this.classes
         .put(
            "lite-advertisement-popup-image-sub-image",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(240.0F, 135.0F).t(IR.b.alR, IR.b.alR).oc().a(this.noOutline).a(this.noRoundingData)
         );
      this.classes.put("lite-advertisement-popup-image-sub-image-icon", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes
         .put(
            "lite-advertisement-popup-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(60.0F, 60.0F).t(IR.b.NORMAL, IR.b.NORMAL).oc().a(this.noColor).b(this.noColor).a(this.noOutline)
         );
      this.classes.put("lite-advertisement-popup-btn-icon", new gM<gM<?>>().o(1.0F, 1.0F));
      this.classes.put("lite-advertisement-popup-exit-btn", new gM<gM<gM<?>>>().p(300.0F, IR.d.a.alV).oc());
      this.classes.put("lite-advertisement-popup-exit-btn-text", new gM<gM<?>>().a(this.subHeaderTextData));
      this.classes.put("lite-advertisement-popup-selected", new gM<gM<?>>().a(new Jg(5.0F, this.selectedOutlineColor)));
      this.classes.put("quicklaunch-loading-menu-main", new gM<gM<?>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "quicklaunch-loading-advert-container-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).od().K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "quicklaunch-loading-advert-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).od().o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "quicklaunch-loading-advert-image-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(new Kq(false, 1.7777778F))
               .L(1.0F)
               .ob()
               .P(IR.b.DOUBLE)
         );
      this.classes
         .put(
            "quicklaunch-loading-advert-image-list-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)).o(0.2F, 1.0F).nZ()
         );
      this.classes
         .put(
            "quicklaunch-loading-advert-image-list-container-elm-wrapper",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 0.225F)
         );
      this.classes.put("quicklaunch-loading-advert-image-list-container-elm", new gM<gM<gM<?>>>().a(new Kq(false, 1.7777778F)).L(1.0F));
   }

   private void Hf() {
      this.classes
         .put(
            "lite-editing-tutorial",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
               .a(this.backgroundSuperDarkColor)
               .a(this.normalOutline)
               .a(this.roundingData)
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
               .Q(20.0F)
         );
      this.classes
         .put(
            "lite-editing-tutorial-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE).U(0.4F)
         );
      this.classes
         .put(
            "lite-editing-full-screen-anchor",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put("lite-editing-anchor", new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).od().M(200.0F).L(0.4F));
      this.classes.put("lite-editing-tutorial-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.TITLE)).t(IR.b.NORMAL, IR.b.NONE).od().oA());
      this.classes.put("lite-editing-tutorial-info", new gM<gM<?>>().oA());
      this.classes.put("lite-editing-tutorial-info-bottom", new gM<gM<gM<gM<gM<?>>>>>().a(this.xxSmallTextData).O(IR.b.DOUBLE).od().oA());
      this.classes
         .put(
            "lite-editing-popup",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END))
               .a(Ks.a.CENTER, Ks.a.BOTTOM)
               .q(1.0F, Float.MAX_VALUE)
               .b(new Kr(false))
         );
      this.classes
         .put(
            "lite-editing-anchor-popup",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .a(Ks.a.CENTER, Ks.a.BOTTOM)
               .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE)
               .U(0.4F)
               .Y(20.0F)
         );
      this.classes.put("lite-editing-anchor-popup-btn", new gM<gM<gM<gM<?>>>>().p(180.0F, 40.0F).t(IR.b.alR, 0.0F).od());
      this.classes.put("lite-editing-anchor-popup-btn-txt", new gM<gM<gM<?>>>().a(this.xSmallTextData).oA());
      this.classes.put("lite-editing-anchor-popup-exit-btn", new gM<gM<gM<gM<gM<?>>>>>().p(180.0F, 40.0F).O(IR.b.alR).Q(IR.b.DOUBLE).od());
      this.classes.put("lite-editing-anchor-popup-exit-btn-txt", new gM<gM<gM<?>>>().a(this.xSmallTextData).oA());
      this.classes.put("lite-editing-align-button", new gM<gM<gM<gM<gM<?>>>>>().p(18.0F, 18.0F).t(1.0F, 1.0F).a(this.noRoundingData).a(this.squareOutline));
   }

   public void Hg() {
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(600.0F, 494.0F)
               .a(this.backgroundColor)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfits-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-footer-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundColor)
               .a(this.bottomRoundingData)
               .v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("lite-cosmetics-outfit-menu-footer-cancel-btn", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-footer-apply-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.NORMAL).oc().a(this.activeTabColor).b(this.activeTabHoverColor)
         );
      this.classes.put("lite-cosmetics-add-outfit-btn", new gM<gM<gM<?>>>().p(182.0F, 182.0F).t(IR.b.alR, IR.b.alR));
      this.classes.put("lite-cosmetics-add-outfit-btn-text", new gM<gM<gM<?>>>().a(this.xSmallTextData).oA());
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfit-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(182.0F, 182.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfit-header-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(0.0F, IR.b.NORMAL)
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfit-header-title-input-container",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(new Kg())
               .N(IR.d.c.NORMAL)
               .oc()
               .v(0.0F, IR.c.alR)
               .a(this.backgroundColor)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfit-header-title-input",
            new gM<gM<gM<gM<gM<?>>>>>().a(this.xSmallTextData).b(new Jm(IR.a.alL, this.secondaryTextColor)).a(Ah.a.ZERO, Ah.a.HALF).o(1.0F, 1.0F)
         );
      this.classes.put("lite-cosmetics-outfit-menu-outfit-header-delete-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).R(IR.b.alR).oc());
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfit-listing-container",
            new gM<gM<gM<?>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .a(new Kg(), new Kg())
         );
      this.classes
         .put(
            "lite-cosmetics-outfit-menu-outfit-listing-row",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alT).v(0.0F, IR.b.NORMAL)
         );
      this.classes.put("lite-cosmetics-outfit-menu-outfit-listing", new gM<gM<gM<gM<?>>>>().a(new Jm(IR.a.alL, this.secondaryTextColor)).oc().aa(200.0F));
   }

   public void Hh() {
      this.classes
         .put(
            "lite-popup-menu",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .h(500.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
               .a(this.backgroundSuperDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "lite-popup-menu-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .a(new Kg())
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.topRoundingData)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("lite-popup-menu-header-title", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).aa(425.0F).oc());
      this.classes.put("lite-popup-menu-header-title-small", new gM<gM<gM<gM<?>>>>().a(this.smallTextData).aa(425.0F).oc());
      this.classes.put("lite-popup-menu-exit-btn", new gM<gM<gM<?>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc());
      this.classes.put("lite-popup-menu-exit-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.SMALL, IR.d.b.SMALL).oc());
      this.classes
         .put(
            "lite-popup-menu-anchor",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.NORMAL)
               .h(500.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "lite-popup-menu-anchor-row",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.NORMAL)
               .h(500.0F, 1.0F, 1000.0F, Float.MAX_VALUE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "lite-popup-menu-footer",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND))
               .a(new Kg())
               .N(50.0F)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundColor)
               .a(this.bottomRoundingData)
         );
      this.classes.put("lite-popup-menu-btn", new gM<gM<gM<?>>>().p(150.0F, IR.d.c.NORMAL).oc());
      this.classes.put("lite-popup-menu-label", new gM<gM<gM<gM<gM<?>>>>>().a(this.xSmallTextData).oc().N(true).aa(484.0F));
      this.classes.put("lite-popup-menu-label-long", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.xSmallTextData).oc().N(true).K(1.0F).L(1.0F));
      this.classes.put("lite-popup-confirm", new gM<gM<gM<gM<?>>>>().a(this.activeTabColor).b(this.activeTabHoverColor).a(new Jm(this.normalTextColor)));
      this.classes
         .put("lite-popup-delete", new gM<gM<gM<gM<?>>>>().a(this.disabledButtonColor).b(this.disabledButtonHoverColor).a(new Jm(this.normalTextColor)));
   }

   private void Hi() {
      this.classes
         .put(
            "lite-profile-intro-main",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .p(1018.0F, 574.0F)
               .a(this.backgroundLightColor)
               .a(this.normalRoundingData)
               .a(this.darkOutline)
         );
      this.classes
         .put("lite-profile-intro-content", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg(), new Kg()));
      this.classes
         .put(
            "lite-profile-intro-content-left",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(200.0F).L(1.0F).v(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("lite-profile-intro-content-left-btn", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.c.NORMAL).Q(IR.b.NORMAL));
      this.classes.put("lite-profile-intro-content-left-btn-txt", new gM<gM<?>>().oA());
      this.classes
         .put(
            "lite-profile-intro-content-image",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(800.0F, 450.0F).t(0.0F, IR.b.NORMAL).oc()
         );
      this.classes
         .put(
            "lite-profile-intro-content-image-text-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END))
               .o(1.0F, 1.0F)
               .a(this.noColor)
               .a(this.noRoundingData)
               .a(new Jg(4.0F, this.darkOutlineColor))
         );
      this.classes
         .put(
            "lite-profile-intro-content-image-text-container-gradient",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).r(1.0F, Float.MAX_VALUE)
         );
      this.classes
         .put(
            "lite-profile-intro-content-image-title",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm()).P(true).aa(800 - IR.b.DOUBLE).t(0.0F, IR.b.NORMAL).O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-profile-intro-content-image-description",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(this.secondaryTextColor)).N(true).aa(800 - IR.b.DOUBLE).t(0.0F, IR.b.NORMAL).Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "lite-profile-intro-footer",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.backgroundColor)
               .a(this.bottomRoundingData)
         );
      this.classes.put("lite-profile-intro-footer-highlight", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
      this.classes.put("lite-profile-intro-footer-btn", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("lite-profile-intro-footer-btn-txt", new gM<gM<?>>().oA());
   }

   private void Hj() {
      this.classes
         .put(
            "lite-promo-popup-container",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "lite-promo-popup-image-wrapper",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kg())
               .W(IR.c.alO)
               .Z(IR.c.alO)
               .X(IR.c.alO)
         );
      this.classes.put("lite-promo-popup-image", new gM<gM<gM<gM<?>>>>().o(1.0F, 1.0F).a(this.normalRoundingData).a(new Jg(4.0F, this.darkOutlineColor, 5.0F)));
      this.classes
         .put("lite-promo-popup-button-anchor", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(100.0F));
      this.classes.put("lite-promo-popup-btn", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).t(0.0F, IR.b.NORMAL).oc());
      this.classes.put("lite-promo-popup-btn-txt", new gM<gM<?>>().oA());
      this.classes.put("lite-promo-popup-btn-highlight", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
   }

   private void Hk() {
      this.classes
         .put("store-render-setup-wrapper", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).a(new Kr(true), new Kr(false)));
      this.classes
         .put(
            "store-render-setup-main",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).M(800.0F).r(1.0F, Float.MAX_VALUE).od()
         );
      this.classes
         .put(
            "store-render-setup-line",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).K(1.0F).N(IR.d.a.alW).v(0.0F, IR.c.NORMAL)
         );
      this.classes
         .put(
            "store-render-setup-line-bottom",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_AROUND)).K(1.0F).N(IR.d.a.alW).v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("store-render-setup-line-label", new gM<gM<gM<?>>>().oA().oc());
      this.classes.put("store-render-setup-line-dropdown", new gM<gM<gM<?>>>().p(300.0F, IR.d.c.NORMAL).oc());
      this.classes.put("store-render-setup-line-input", new gM<gM<gM<?>>>().p(300.0F, IR.d.c.NORMAL).oc());
      this.classes.put("store-render-setup-line-btn", new gM<gM<gM<?>>>().p(140.0F, IR.d.c.NORMAL).oc());
      this.classes.put("store-render-setup-line-confirm", new gM<gM<gM<?>>>().a(this.activeTabColor).b(this.activeTabHoverColor));
   }

   private void Hl() {
      this.classes
         .put(
            "skin-changer-skin-menu-center-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).a(new Kg()).L(1.0F).a(this.topOutline)
         );
      this.classes
         .put(
            "skin-changer-menu-submenu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .N(50.0F)
               .v(IR.c.NORMAL, IR.c.alR)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("skin-changer-menu-submenu-btn", new gM<gM<gM<gM<?>>>>().t(0.0F, IR.b.alR).M(150.0F).L(1.0F));
      this.classes.put("skin-changer-menu-submenu-btn-sml", new gM<gM<gM<gM<?>>>>().t(0.0F, IR.b.alR).M(80.0F).L(1.0F));
      this.classes.put("skin-changer-menu-skin-search", new gM<gM<gM<gM<gM<gM<?>>>>>>().K(0.25F).L(1.0F).oc().ob().P(IR.b.alR));
      this.classes.put("lite-skin-changer-menu-skin-search", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).L(1.0F).t(0.0F, IR.b.alR).oc());
      this.classes
         .put(
            "skin-changer-menu-skin-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
               .X(IR.c.alO)
         );
      this.classes
         .put(
            "lite-skin-changer-menu-skin-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .K(1.0F)
               .b(new Kg())
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "skin-changer-menu-right-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(500.0F)
               .L(1.0F)
               .a(new aCN(0))
               .a(new Jg(true, 1.0F, this.outlineColor, new aCN(0), new aCN(0), this.outlineColor))
         );
      this.classes
         .put(
            "skin-changer-player-preview-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .K(1.0F)
               .N(IR.d.a.alW)
               .v(IR.c.NORMAL, IR.c.NORMAL)
               .a(this.backgroundMediumColor)
         );
      this.classes.put("skin-changer-menu-player-preview-text", new gM<gM<gM<gM<?>>>>().a(this.subTitleTextData).oA().oc());
      this.classes.put("skin-changer-menu-player-preview", new gM<gM<gM<?>>>().K(1.0F).b(new Kg()));
      this.classes
         .put(
            "lite-skin-changer-menu-root",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "skin-element-skin-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(230.0F, 270.0F).t(IR.b.alR, IR.b.NONE)
         );
      this.classes
         .put(
            "lite-skin-element-skin-container",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).p(256.0F, 270.0F).t(IR.b.alR, IR.b.alR)
         );
      this.classes
         .put("skin-element-title-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alU));
      this.classes
         .put(
            "lite-skin-element-title-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
               .K(1.0F)
               .N(IR.d.a.alU)
               .v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("skin-element-title", new gM<gM<gM<gM<gM<gM<?>>>>>>().P(true).aa(186.0F).R(IR.b.NORMAL).oc().P(true));
      this.classes
         .put(
            "lite-skin-element-title",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(this.subHeaderTextData).a(Ah.a.HALF, Ah.a.HALF).aa(186.0F).P(true).O(IR.b.NORMAL).oa()
         );
      this.classes
         .put("skin-element-cross-icon", new gM<gM<gM<gM<gM<gM<?>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).b(new aCN(-2342848)).ob().oc().P(IR.b.NORMAL));
      this.classes.put("lite-skin-element-cross-icon", new gM<gM<gM<gM<?>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).b(new aCN(-2342848)).oc());
      this.classes.put("lite-skin-element-favorite-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes
         .put(
            "skin-element-skin-preview-container", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER)).K(1.0F).b(new Kg())
         );
      this.classes
         .put(
            "skin-element-bottom-row",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
               .K(1.0F)
               .N(IR.d.a.alU)
               .v(IR.c.NONE, IR.c.NORMAL)
               .nY()
         );
      this.classes.put("skin-element-skin-btn", new gM<gM<gM<?>>>().p(100.0F, 25.0F).oc());
      this.classes
         .put(
            "skin-element-favorite-icon", new gM<gM<gM<gM<gM<gM<?>>>>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).R(IR.b.NORMAL).oc().a(this.noColor).a(this.noOutline)
         );
      this.classes.put("lite-skin-element-skin-btn", new gM<gM<gM<?>>>().p(100.0F, 25.0F).nX());
      this.classes.put("skin-element-active-outline", new gM<gM<?>>().a(this.selectedOutline));
   }

   private void Hm() {
      this.classes
         .put("full-map-menu-map", new gM<gM<gM<gM<?>>>>().a(new Ko(1.0F)).b(new Kg()).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)));
      this.classes
         .put(
            "full-map-menu-root",
            new gM<gM<gM<gM<?>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "full-map-full-screen-menu-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .o(1.0F, 1.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .nX()
               .a(new aCN(-16777216))
               .a(this.noRoundingData)
         );
      this.classes
         .put("full-map-menu-header-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).a(new Ko(1.0F), new Kp(120.0F)));
      this.classes
         .put(
            "full-map-menu-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .s(45.0F, 45.0F)
               .v(IR.c.alR, IR.c.alR)
               .a(this.backgroundDarkColor)
               .a(this.bottomRoundingData)
         );
      this.classes
         .put(
            "full-map-menu-sidebar-anchor",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).s(45.0F, 45.0F).a(new Kg(), new Kg())
         );
      this.classes
         .put(
            "full-map-menu-sidebar",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .s(45.0F, 45.0F)
               .v(IR.c.alR, IR.c.alR)
               .a(this.backgroundDarkColor)
               .a(this.rightRoundingData)
               .oc()
         );
      this.classes.put("full-map-menu-icon-button", new gM<gM<gM<?>>>().a(new Kp(45.0F), new Kp(45.0F)).t(IR.b.NORMAL, IR.b.NORMAL));
      this.classes.put("full-map-header-info", new gM<gM<gM<gM<?>>>>().nX().a(this.xSmallTextData).oA());
      this.classes
         .put("full-map-menu-footer-anchor", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).a(new Ko(1.0F), new Kp(45.0F)));
      this.classes
         .put(
            "full-map-menu-footer",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .s(150.0F, 45.0F)
               .a(this.backgroundDarkColor)
               .a(new Ji(5.0F, true, false, false, false))
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
   }

   private void Hn() {
      this.classes
         .put(
            "waypoints-menu-root",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(this.backgroundOpacityColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(1000.0F, 640.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "waypoints-menu-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .K(1.0F)
               .N(534.0F)
               .a(this.backgroundMediumColor)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
         );
      this.classes
         .put(
            "waypoints-menu-list",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .M(300.0F)
               .L(0.98F)
               .a(this.backgroundMediumColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .nX()
               .R(IR.b.NORMAL)
         );
      this.classes
         .put(
            "waypoints-menu-list-item",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .K(0.95F)
               .N(35.0F)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .od()
               .O(IR.b.NORMAL)
               .Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "waypoints-menu-list-item-name",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .K(0.9F)
               .N(20.0F)
               .a(this.noOutline)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .R(IR.b.alR)
               .oc()
         );
      this.classes
         .put(
            "waypoints-menu-list-item-del",
            new gM<gM<gM<gM<gM<?>>>>>().K(0.1F).N(35.0F).a(this.noOutline).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes.put("waypoints-menu-list-item-selected", new gM<gM<?>>().a(this.selectedOutline));
      this.classes
         .put(
            "waypoints-menu-setting",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .M(680.0F)
               .L(0.98F)
               .a(this.backgroundMediumColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .nX()
               .P(IR.b.NORMAL)
         );
      this.classes
         .put(
            "waypoints-menu-setting-row",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .O(IR.b.NORMAL)
               .K(1.0F)
               .r(1.0F, Float.MAX_VALUE)
               .v(IR.c.NORMAL, IR.c.NORMAL)
         );
      this.classes
         .put(
            "waypoints-menu-footer",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(50.0F).a(this.backgroundMediumColor).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "waypoints-menu-footer-content",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .K(1.0F)
               .L(1.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
               .O(IR.b.NORMAL)
               .Q(IR.b.NORMAL)
               .R(IR.b.NORMAL)
               .P(IR.b.NORMAL)
         );
   }

   private void Ho() {
      this.classes
         .put(
            "skyblock-pages-menu-root",
            new gM<gM<gM<gM<gM<?>>>>>()
               .p(1100.0F, 680.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(this.backgroundColor)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-1",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .o(1.0F, 0.7F)
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F))
               .a(this.normalOutline)
               .K(false)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-1-column",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .K(0.48F)
               .r(120.0F, 420.0F)
               .O(IR.b.DOUBLE)
               .od()
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F))
               .a(this.normalOutline)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-1-column-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .K(1.0F)
               .r(65.0F, 420.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .O(IR.b.NORMAL)
               .Q(IR.b.NORMAL)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-2",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .o(1.0F, 0.3F)
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F))
               .a(this.normalOutline)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY))
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-2-column",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .o(0.325F, 0.95F)
               .oc()
               .a(this.backgroundLightColor)
               .a(new Ji(5.0F))
               .a(this.normalOutline)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-column-title",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .K(1.0F)
               .N(35.0F)
               .a(new Jm(IR.a.NORMAL))
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .R(IR.b.NORMAL)
               .O(IR.b.NORMAL)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-column-title-small",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().K(1.0F).N(15.0F).a(new Jm(IR.a.alL)).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).R(IR.b.NORMAL)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-column-button",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(25.0F, 25.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.noColor)
               .a(this.noOutline)
               .P(IR.b.NORMAL)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-2-column-container",
            new gM<gM<gM<gM<?>>>>().K(1.0F).b(new Kg()).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-2-column-container-backpack",
            new gM<gM<gM<gM<?>>>>().K(1.0F).N(60.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put("skyblock-pages-storage-item", new gM<gM<gM<gM<?>>>>().p(45.0F, 45.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).nX());
      this.classes
         .put(
            "skyblock-pages-inventory-item-container",
            new gM<gM<gM<gM<gM<?>>>>>().K(0.11111111F).L(0.25F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline)
         );
      this.classes
         .put(
            "skyblock-pages-inventory-item-container-pages",
            new gM<gM<gM<gM<gM<?>>>>>().K(0.11111111F).N(60.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline)
         );
      this.classes
         .put(
            "skyblock-pages-inventory-item-container-echest",
            new gM<gM<gM<gM<gM<?>>>>>().K(0.11111111F).N(45.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-2-column-container-small",
            new gM<gM<gM<gM<?>>>>().K(1.0F).N(45.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "skyblock-pages-inventory-item-container-backpack",
            new gM<gM<gM<gM<gM<?>>>>>().K(0.11111111F).L(0.5F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline)
         );
      this.classes
         .put(
            "skyblock-pages-menu-row-2-column-container-normal",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(65.0F).O(IR.b.alR).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "skyblock-pages-inventory-item",
            new gM<gM<gM<gM<gM<?>>>>>().p(45.0F, 45.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline).nX()
         );
      this.classes
         .put(
            "skyblock-pages-player-inventory-item",
            new gM<gM<gM<gM<gM<?>>>>>().p(25.0F, 25.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).a(this.normalOutline).nX()
         );
      this.classes.put("skyblock-pages-inventory-item-active", new gM<gM<gM<?>>>().a(this.normalOutline).a(new aCN(1610678016)));
      this.classes
         .put(
            "skyblock-pages-menu-search",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().K(0.9F).N(35.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).od().O(IR.b.NORMAL)
         );
   }

   private void Hp() {
      this.classes
         .put(
            "escape-overlay-main",
            new gM<gM<gM<gM<?>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "escape-overlay-top", new gM<gM<gM<gM<?>>>>().o(1.0F, 0.3F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).v(IR.c.alR, IR.c.alR)
         );
      this.classes
         .put(
            "escape-overlay-bottom",
            new gM<gM<gM<gM<?>>>>().o(1.0F, 0.7F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).v(IR.c.alR, IR.c.alR)
         );
      this.classes.put("escape-overlay-bottom-left-half", new gM<gM<gM<?>>>().o(0.5F, 1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("escape-overlay-bottom-right-half", new gM<gM<gM<?>>>().o(0.5F, 1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)));
      this.classes
         .put(
            "escape-overlay-btn",
            new gM<gM<gM<gM<gM<?>>>>>()
               .p(IR.d.a.alV, IR.d.a.alV)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .t(IR.b.alR, IR.b.alR)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("escape-overlay-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.NORMAL, IR.d.b.NORMAL).oc());
      this.classes.put("escape-overlay-top-left", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).oa());
      this.classes.put("escape-overlay-bottom-left", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).nY());
      this.classes
         .put("escape-overlay-header", new gM<gM<gM<gM<gM<?>>>>>().M(420.0F).L(1.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END)).od());
      this.classes
         .put(
            "escape-overlay-header-logo",
            new gM<gM<gM<gM<gM<?>>>>>().p(420.0F, 100.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).od().U(0.1F)
         );
      this.classes.put("escape-overlay-logo", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).o(0.8F, 1.0F));
      this.classes.put("escape-overlay-logo-text", new gM<gM<?>>().a(this.logoLargeTextData));
      this.classes.put("escape-overlay-spacer", new gM<gM<gM<?>>>().p(IR.d.a.alV, IR.d.a.alV).t(IR.b.alR, IR.b.alR));
   }

   private void Hq() {
      this.classes
         .put(
            "premium-popup-main",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .p(300.0F, 200.0F)
               .a(Ks.a.RIGHT, Ks.a.BOTTOM)
               .a(new Ji(5.0F, true, true, true, false))
         );
      this.classes.put("premium-popup-exit-btn", new gM<gM<gM<?>>>().t(IR.b.NORMAL, IR.b.NORMAL).ob());
      this.classes.put("premium-popup-btn", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(IR.d.c.alO).t(IR.b.DOUBLE, IR.b.DOUBLE).nY());
      this.classes.put("premium-popup-btn-txt", new gM<gM<gM<?>>>().a(this.xSmallTextData).oA());
   }

   private void Hr() {
      this.classes
         .put(
            "preview-insider-menu-container-search",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .o(1.0F, 1.0F)
               .a(this.backgroundDarkColor)
               .v(IR.c.alR, IR.c.alR)
         );
      this.classes.put("insider-button-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(0.5F, 1.0F));
      this.classes
         .put(
            "preview-insider-player-wrapper",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F).i(0.0F, IR.b.alR, IR.b.alR, IR.b.alR)
         );
      this.classes.put("preview-insider-player", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F));
      this.classes
         .put(
            "preview-insider-player-btn",
            new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).p(IR.d.c.NORMAL, IR.d.c.NORMAL).t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes
         .put(
            "preview-insider-player-text-container",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alW).nY()
         );
      this.classes.put("preview-insider-player-text", new gM<gM<gM<gM<?>>>>().a(this.smallTextData).oA().oc());
      this.classes
         .put("preview-insider-cosmetic-container", new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(0.5F, 1.0F));
      this.classes
         .put("preview-insider-cosmetic-header", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alX));
      this.classes
         .put(
            "preview-insider-cosmetic-header-icon",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).p(IR.d.b.alP, IR.d.b.alP).P(IR.b.NORMAL).oc()
         );
      this.classes.put("preview-insider-cosmetic-header-text", new gM<gM<gM<gM<?>>>>().a(new Jm(this.insiderColor, MT.FJALLA_ONE, IR.a.alN)).oA().oc());
      this.classes
         .put(
            "preview-insider-cosmetic-content",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
               .M(408.0F)
               .b(new Kg())
               .od()
               .v(IR.c.alR, IR.c.DOUBLE)
         );
      this.classes
         .put(
            "preview-insider-cosmetic-preview-container",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
               .p(160.0F, 170.0F)
               .t(IR.b.NORMAL, IR.b.NORMAL)
         );
      this.classes.put("preview-insider-cosmetic-preview-header", new gM<gM<gM<?>>>().K(1.0F).N(IR.d.a.alV));
      this.classes
         .put(
            "preview-insider-cosmetic-preview-header-icon", new gM<gM<gM<?>>>().m(-IR.d.b.NORMAL / 2.0F, -IR.d.b.NORMAL / 2.0F).p(IR.d.b.NORMAL, IR.d.b.NORMAL)
         );
      this.classes.put("preview-insider-cosmetic-preview", new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).b(new Kg()).nY().od());
      this.classes
         .put(
            "preview-insider-cosmetic-preview-text-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .nY()
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .a(new Ji(4.0F, false, false, true, true))
         );
      this.classes.put("preview-insider-cosmetic-preview-text", new gM<gM<gM<gM<?>>>>().a(this.xSmallTextData).oA().oc());
      this.classes
         .put("preview-insider-cosmetic-footer", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).K(1.0F).N(IR.d.a.alX));
      this.classes.put("preview-insider-anchor", new gM<gM<?>>().o(1.0F, 0.85F));
      this.classes.put("lite-preview-insider-anchor", new gM<gM<?>>().o(1.0F, 0.88F));
      this.classes
         .put("preview-insider-buy-btn", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.activeTabColor).b(this.activeTabHoverColor).K(0.47F).N(IR.d.c.NORMAL).od());
      this.classes
         .put("lite-preview-insider-buy-btn", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(this.activeTabColor).b(this.activeTabHoverColor).K(0.47F).N(IR.d.c.NORMAL).od());
   }

   private void Hs() {
      this.classes
         .put(
            "product-popup-main",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .M(600.0F)
               .r(1.0F, Float.MAX_VALUE)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundExtremeDarkColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "product-popup-header",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(IR.d.a.alW).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("product-popup-header-text", new gM<gM<gM<gM<?>>>>().a(this.defaultTextData).oA().oc());
      this.classes.put("product-exit-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).oc().ob());
      this.classes.put("product-exit-btn-icon", new gM<gM<gM<?>>>().p(IR.d.b.SMALL, IR.d.b.SMALL).oc());
      this.classes
         .put(
            "product-popup-content",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .K(1.0F)
               .r(1.0F, Float.MAX_VALUE)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(0.0F, IR.c.NORMAL)
               .Y(IR.c.NORMAL)
         );
      this.classes.put("product-popup-content-text", new gM<gM<gM<gM<?>>>>().a(this.xSmallTextData).oA().t(IR.b.NORMAL, 0.0F));
      this.classes
         .put(
            "product-popup-content-entry",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(this.normalOutline)
               .v(0.0F, IR.c.NORMAL)
               .t(IR.b.alR, 0.0F)
         );
      this.classes.put("product-popup-content-entry-checkbox", new gM<gM<gM<?>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).oc());
      this.classes.put("product-popup-content-entry-text", new gM<gM<gM<gM<?>>>>().a(this.xSmallTextData).oA().oc());
      this.classes
         .put(
            "product-popup-footer",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(IR.d.a.alY).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).v(0.0F, IR.c.NORMAL)
         );
      this.classes
         .put(
            "product-submit-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .a(this.activeTabColor)
               .b(this.activeTabHoverColor)
               .e(this.grayButtonColor)
               .nY()
               .Q(IR.b.alR)
         );
      this.classes.put("product-submit-btn-text", new gM<gM<gM<gM<?>>>>().a(this.xSmallTextData).oA().oc());
      this.classes
         .put(
            "product-skip-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .oa()
               .O(IR.b.alR)
               .a(this.noColor)
               .b(this.noColor)
               .a(this.noOutline)
         );
      this.classes.put("product-skip-btn-text", new gM<gM<gM<gM<?>>>>().a(this.xxSmallTextData).oA().oc());
      this.classes
         .put(
            "sounds-mod-sound-title",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(IR.a.alL)).a(Ah.a.HALF, Ah.a.HALF).O(IR.b.alR).Q(IR.b.alR).od().p(140.0F, 24.0F).Q(true)
         );
      this.classes
         .put(
            "sounds-mod-sound-slider-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(30.0F), new Kp(Float.MAX_VALUE)))
               .t(IR.b.alR, IR.b.NORMAL)
               .nY()
         );
      this.classes
         .put("sounds-mod-sound-slider", new gM<gM<gM<gM<gM<gM<?>>>>>>().a(net.badlion.a.zw.a.INLINE).N(8.0F).a(new Kg()).t(IR.b.alR, IR.b.alR).O(12.0F));
      this.classes
         .put(
            "sounds-mod-overall-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .o(1.0F, 1.0F)
               .B(IR.b.alR)
               .k(IR.c.NORMAL, IR.c.NONE, IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "sounds-mod-nested-container",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .o(0.5F, 0.5F)
               .B(IR.b.alR)
               .k(IR.c.NORMAL, IR.c.NONE, IR.c.NONE, IR.c.NORMAL)
         );
      this.classes
         .put(
            "sounds-mod-sound-element-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(183.0F, 70.0F)
               .i(IR.b.NONE, IR.b.alR, IR.b.NORMAL, IR.b.alR)
         );
      this.classes
         .put(
            "sounds-mod-subcategory-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(145.0F, 145.0F)
               .i(IR.b.NONE, IR.b.alR, IR.b.NORMAL, IR.b.alR)
         );
      this.classes
         .put(
            "compact-sounds-mod-subcategory-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.containerLightColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .p(101.0F, 101.0F)
               .i(IR.b.NONE, IR.b.alR, IR.b.NORMAL, IR.b.alR)
         );
      this.classes.put("sounds-mod-subcategory-fav", new gM<gM<gM<gM<?>>>>().p(22.0F, 22.0F).ob().oc());
      this.classes.put("compact-sounds-mod-subcategory-fav", new gM<gM<gM<gM<?>>>>().p(IR.d.b.SMALL, IR.d.b.SMALL).ob().oc());
      this.classes
         .put(
            "sounds-mod-subcategory-fav-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .K(1.0F)
               .b(new Kn(new Kp(30.0F), new Kp(Float.MAX_VALUE)))
               .t(IR.b.NONE, IR.b.NORMAL)
               .oc()
         );
      this.classes.put("sounds-mod-subcategory-icon", new gM<gM<gM<gM<?>>>>().p(44.0F, 44.0F).od().oc());
      this.classes.put("compact-sounds-mod-subcategory-icon", new gM<gM<gM<gM<?>>>>().p(30.0F, 30.0F).od().O(5.0F));
      this.classes
         .put(
            "sounds-mod-subcategory-sound-title",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(IR.a.SMALL)).a(Ah.a.HALF, Ah.a.HALF).O(IR.b.alR).Q(IR.b.alR).od().p(100.0F, 35.0F).Q(true)
         );
      this.classes
         .put(
            "compact-sounds-mod-subcategory-sound-title",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>().a(new Jm(IR.a.alK)).a(Ah.a.HALF, Ah.a.HALF).O(IR.b.alR).Q(IR.b.alR).od().p(80.0F, 22.0F).Q(true)
         );
   }

   private void Ht() {
      this.classes
         .put(
            "escape-premium-upgrade-footer-main",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_END))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put("escape-premium-upgrade-footer", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alX));
      this.classes
         .put(
            "escape-premium-upgrade-footer-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .M(150.0F)
               .N(IR.d.c.alO)
               .oc()
               .ob()
               .P(IR.b.DOUBLE)
               .a(new aCN(-14826497))
               .b(this.activeTabHoverColor)
               .a(new Jg(true, 4.0F, new aCN(-15238241), 10.0F))
               .a(new Ji(8.0F))
         );
      this.classes.put("escape-premium-upgrade-footer-btn-icon", new gM<gM<gM<gM<gM<?>>>>>().p(IR.d.b.alO, IR.d.b.alO).oc().ob().P(IR.b.NORMAL));
      this.classes
         .put(
            "escape-premium-upgrade-footer-btn-text",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(IR.a.alK, MT.OPEN_SANS_BOLD)).a(Ah.a.HALF, Ah.a.ZERO).oA().oc().nZ()
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-main",
            new gM<gM<gM<gM<?>>>>()
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(Ks.a.CENTER, Ks.a.CENTER)
               .a(new Kr(true), new Kr(false))
         );
      this.classes
         .put(
            "escape-premium-upgrade-header", new gM<gM<gM<gM<?>>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).K(1.0F).N(IR.d.a.alX)
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body",
            new gM<gM<gM<gM<gM<?>>>>>().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).M(800.0F).N(52.0F).od()
         );
      this.classes.put("escape-premium-upgrade-header-body-icon", new gM<gM<gM<gM<gM<?>>>>>().p(130.0F, IR.d.c.NORMAL).oc().ob().P(IR.b.DOUBLE));
      this.classes
         .put(
            "escape-premium-upgrade-header-body-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(150.0F, IR.d.c.NORMAL)
               .oc()
               .nZ()
               .R(IR.b.NORMAL)
               .a(new aCN(-14826497))
               .b(this.activeTabHoverColor)
               .a(new Ji(8.0F))
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-discount-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(110.0F, IR.d.c.NORMAL)
               .oc()
               .R(IR.b.NORMAL)
               .a(new aCN(-14826497))
               .b(this.activeTabHoverColor)
               .a(new Ji(8.0F, true, false, true, false))
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-discount-side-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .p(40.0F, IR.d.c.NORMAL)
               .oc()
               .nZ()
               .a(this.disabledButtonColor)
               .b(this.disabledButtonHoverColor)
               .a(new Ji(8.0F, false, true, false, true))
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-discount-side",
            new gM<gM<gM<?>>>().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).o(1.0F, 1.0F)
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-btn-text", new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK, MT.OPEN_SANS_BOLD)).a(Ah.a.HALF, Ah.a.ZERO).oA().oc()
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-discount-btn-text",
            new gM<gM<gM<gM<gM<?>>>>>().a(new Jm(IR.a.alK, MT.OPEN_SANS_BOLD)).a(Ah.a.HALF, Ah.a.ZERO).oA().oc()
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-discount-side-btn-text",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().a(new Jm(13, MT.OPEN_SANS_BOLD)).a(Ah.a.HALF, Ah.a.ZERO).od().nY().K(1.0F).N(14.0F)
         );
      this.classes
         .put(
            "escape-premium-upgrade-header-body-discount-side-btn-text-bottom",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().a(new Jm(11, MT.OPEN_SANS_BOLD)).a(Ah.a.HALF, Ah.a.ZERO).oA().od().oa()
         );
   }

   private void Hu() {
      this.classes
         .put(
            "cosmetics-store-menu-root",
            new gM<gM<gM<gM<gM<?>>>>>()
               .a(new Kr(true), new Kr(false))
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.DOUBLE, IR.c.DOUBLE)
               .a(Ks.a.CENTER, Ks.a.CENTER)
         );
      this.classes
         .put(
            "cosmetics-store-menu-main-container",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .o(1.0F, 1.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundColor)
               .a(this.normalOutline)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "cosmetics-store-menu-header",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .K(1.0F)
               .N(60.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(0.0F, IR.c.NORMAL)
               .a(this.backgroundSuperDarkColor)
               .a(this.topRoundingData)
         );
      this.classes
         .put(
            "cosmetics-store-menu-header-left",
            new gM<gM<gM<?>>>()
               .o(0.25F, 1.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
         );
      this.classes
         .put("cosmetics-store-menu-header-center", new gM<gM<gM<gM<?>>>>().a(new Kg()).L(1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes.put("cosmetics-store-menu-header-center-btn", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc());
      this.classes
         .put("cosmetics-store-menu-header-right", new gM<gM<gM<?>>>().o(0.25F, 1.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)));
      this.classes.put("cosmetics-store-menu-header-right-search", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc());
      this.classes.put("cosmetics-store-menu-header-right-exit-btn", new gM<gM<gM<gM<?>>>>().p(IR.d.c.NORMAL, IR.d.c.NORMAL).R(IR.b.alR).oc());
      this.classes
         .put(
            "cosmetics-store-menu-sub-header",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .K(1.0F)
               .N(IR.d.a.alW)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
               .v(IR.c.NORMAL, 0.0F)
               .a(this.backgroundDarkColor)
         );
      this.classes.put("cosmetics-store-menu-sub-header-btn", new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc());
      this.classes
         .put(
            "cosmetics-store-menu-sub-header-premium-btn",
            new gM<gM<gM<gM<gM<gM<?>>>>>>().p(200.0F, IR.d.c.NORMAL).t(0.0F, IR.b.alR).oc().a(this.insiderButtonData.getColor()).b(this.insiderButtonData.oh())
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container",
            new gM<gM<gM<gM<?>>>>().K(1.0F).b(new Kg()).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-left",
            new gM<gM<gM<gM<?>>>>().o(0.4F, 1.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).v(IR.c.DOUBLE, IR.c.DOUBLE)
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-left-image-btn",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .K(1.0F)
               .b(new Kg())
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .b(this.backgroundColor)
               .a(this.normalRoundingData)
               .a(this.noOutline)
               .Q(IR.b.NORMAL)
         );
      this.classes.put("cosmetics-store-menu-content-container-left-image-btn-icon", new gM<gM<gM<?>>>().o(1.0F, 1.0F).a(this.noRoundingData));
      this.classes
         .put(
            "cosmetics-store-menu-content-container-left-hot",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .K(1.0F)
               .N(320.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.normalRoundingData)
               .a(this.normalOutline)
               .O(IR.b.NORMAL)
         );
      this.classes.put("cosmetics-store-menu-content-container-left-hot-title", new gM<gM<gM<gM<?>>>>().oA().od().nY());
      this.classes.put("cosmetics-store-menu-content-container-left-hot-time", new gM<gM<gM<gM<?>>>>().oA().od().oa());
      this.classes
         .put(
            "cosmetics-store-menu-content-container-left-hot-content",
            new gM<gM<gM<gM<gM<?>>>>>()
               .K(1.0F)
               .N(240.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
               .v(IR.c.NORMAL, 0.0F)
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-right",
            new gM<gM<gM<gM<?>>>>().o(0.6F, 1.0F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).W(IR.c.DOUBLE)
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-right-content",
            new gM<gM<gM<gM<?>>>>()
               .K(1.0F)
               .b(new Kg())
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-right-bottom",
            new gM<gM<gM<gM<?>>>>().K(1.0F).N(95.0F).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
         );
      this.classes.put("cosmetics-store-menu-content-container-right-btn", new gM<gM<gM<?>>>().p(200.0F, IR.d.c.NORMAL).oc());
      this.classes
         .put(
            "cosmetics-store-menu-element",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .p(260.0F, 260.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .Q(IR.b.DOUBLE)
               .a(this.backgroundDarkColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "cosmetics-store-menu-element-featured",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .p(220.0F, 220.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .a(this.backgroundDarkColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "cosmetics-store-menu-element-header",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(IR.d.a.alW).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).v(0.0F, IR.b.DOUBLE)
         );
      this.classes.put("cosmetics-store-menu-element-header-color", new gM<gM<gM<gM<?>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).P(IR.b.NORMAL).oc());
      this.classes.put("cosmetics-store-menu-element-header-title", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).L(1.0F).a(Ah.a.HALF, Ah.a.HALF).P(true));
      this.classes
         .put(
            "cosmetics-store-menu-element-header-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).R(IR.b.NORMAL).oc().a(this.noColor).b(this.noColor).a(this.noOutline)
         );
      this.classes.put("cosmetics-store-menu-element-header-btn-icon", new gM<gM<?>>().p(IR.d.c.SMALL, IR.d.c.SMALL));
      this.classes
         .put(
            "cosmetics-store-menu-element-saturation-btn",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>().p(IR.d.c.SMALL, IR.d.c.SMALL).nX().R(IR.b.NORMAL).a(this.noColor).b(this.noColor).a(this.noOutline)
         );
      this.classes.put("cosmetics-store-menu-element-saturation-btn-icon", new gM<gM<?>>().p(IR.d.c.SMALL, IR.d.c.SMALL));
      this.classes.put("cosmetics-store-menu-element-preview", new gM<gM<gM<?>>>().p(120.0F, 120.0F).nX());
      this.classes
         .put("cosmetics-store-menu-element-footer", new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.a.alW).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)));
      this.classes
         .put(
            "cosmetics-store-menu-element-footer-large",
            new gM<gM<gM<gM<?>>>>().K(1.0F).N(IR.d.a.alW + 30).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
         );
      this.classes
         .put("cosmetics-store-menu-element-footer-discount-price", new gM<gM<gM<gM<gM<?>>>>>().oA().a(new Jm(new aCN(-14826497), 16)).P(IR.b.alR).oc());
      this.classes
         .put(
            "cosmetics-store-menu-element-footer-button",
            new gM<gM<gM<gM<?>>>>().p(200.0F, IR.d.c.NORMAL).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER)).oc()
         );
      this.classes.put("cosmetics-store-menu-element-footer-price", new gM<gM<gM<?>>>().oA().oc());
      this.classes
         .put(
            "cosmetics-store-menu-content-container-cosmetic-selector",
            new gM<gM<gM<gM<gM<gM<?>>>>>>()
               .M(172.0F)
               .L(1.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .v(IR.c.NORMAL, 0.0F)
               .a(this.backgroundDarkColor)
         );
      this.classes
         .put(
            "cosmetics-store-menu-category-tab",
            new gM<gM<gM<gM<gM<gM<gM<gM<?>>>>>>>>()
               .K(1.0F)
               .N(IR.d.c.NORMAL)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .v(0.0F, IR.c.NORMAL)
               .t(IR.b.NORMAL, IR.b.DOUBLE)
               .a(this.noOutline)
               .a(this.noColor)
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-cosmetic-search",
            new gM<gM<gM<gM<?>>>>()
               .a(new Kg())
               .L(1.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_EVENLY, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.SCROLL))
         );
      this.classes
         .put(
            "cosmetics-store-menu-element-cosmetics",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .p(266.0F, 266.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
               .t(IR.b.NORMAL, 0.0F)
               .a(this.backgroundDarkColor)
               .a(this.normalRoundingData)
               .a(this.normalOutline)
         );
      this.classes
         .put(
            "cosmetics-store-menu-category-separator",
            new gM<gM<gM<gM<gM<?>>>>>().K(1.0F).N(IR.d.a.alX).a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).v(0.0F, IR.c.NORMAL)
         );
      this.classes.put("cosmetics-store-menu-category-separator-line", new gM<gM<gM<gM<gM<?>>>>>().a(new Kg()).N(2.0F).oc().a(this.outlineColor));
      this.classes.put("cosmetics-store-menu-category-separator-text", new gM<gM<gM<gM<?>>>>().oA().t(0.0F, IR.b.NORMAL).oc());
      this.classes
         .put(
            "cosmetics-store-menu-content-container-player-viewer-container",
            new gM<gM<gM<gM<gM<gM<gM<?>>>>>>>()
               .M(490.0F)
               .L(1.0F)
               .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.CENTER))
               .t(IR.b.DOUBLE, IR.b.DOUBLE)
               .a(this.backgroundDarkColor)
               .a(this.normalRoundingData)
         );
      this.classes.put("cosmetics-store-menu-content-container-player-viewer", new gM<gM<?>>().o(1.0F, 0.75F));
      this.classes
         .put(
            "cosmetics-store-menu-content-container-store-promo",
            new gM<gM<gM<gM<gM<?>>>>>()
               .o(1.0F, 1.0F)
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
               .t(IR.b.DOUBLE, IR.b.DOUBLE)
               .a(this.normalRoundingData)
         );
      this.classes
         .put(
            "cosmetics-store-menu-content-container-store-promo-container",
            new gM<gM<gM<gM<?>>>>().o(0.55F, 0.3F).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)).nY()
         );
      this.classes.put("cosmetics-store-menu-content-container-store-promo-btn", new gM<gM<gM<?>>>().p(300.0F, 60.0F).nX());
      this.classes.put("cosmetics-store-menu-content-container-store-promo-btn-text", new gM<gM<gM<?>>>().oA().a(this.titleTextData));
   }

   public void Hv() {
      this.HR().awq();
      this.HS().awq();
      this.HT().awq();
      this.HQ().awq();
      this.HM().awq();
      this.HN().awq();
      this.HO().awq();
      this.HP().awq();
   }

   public IR Hw() {
      for (String var2 : this.classes.keySet()) {
         if (var2.contains(" ")) {
            throw new UnsupportedOperationException("Class name (" + var2 + ") with space setup in menu style: " + this.name);
         }
      }

      return this;
   }

   public gM<?> cB(String var1) {
      gM var2 = this.classes.get(var1);
      if (var2 == null) {
         var2 = DEFAULT_STYLE;
      }

      return var2;
   }

   public gM<?> cC(String var1) {
      gM var2 = null;

      for (String var6 : var1.split(" ")) {
         gM var7 = this.classes.get(var6);
         if (var7 != null) {
            if (var2 == null) {
               var2 = var7.oH();
            } else {
               var7.b(var2);
            }
         }
      }

      return var2;
   }

   public String getName() {
      return this.name;
   }

   public boolean Hx() {
      return this instanceof Jx && this.allowEdit;
   }

   public IR Hy() {
      return this.baseName != null ? db.getInstance().fI().zX().cD(this.baseName) : this;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void i(IR var1) {
      if (var1 != null) {
         this.baseName = var1.getName();
      }
   }

   public void cJ(boolean var1) {
      this.allowEdit = var1;
   }

   public void cK(boolean var1) {
      this.createdOnLite = var1;
   }

   public boolean Hz() {
      return this.createdOnLite;
   }

   public Jh HA() {
      return this.inputQuad;
   }

   public Jh HB() {
      return this.footerQuad;
   }

   public Jm om() {
      return this.textData;
   }

   public Jm HC() {
      return this.placeholderTextData;
   }

   public aCN HD() {
      return this.textSelection;
   }

   public Ja HE() {
      return this.primaryButtonData;
   }

   public Ja HF() {
      return this.specialButtonData;
   }

   public Jf HG() {
      return this.keybindData;
   }

   public Je HH() {
      return this.iconData;
   }

   public MutableBoolean HI() {
      return this.enableBackdrop;
   }

   public aCN HJ() {
      return this.backdropColor;
   }

   public aCN HK() {
      return this.popupBackdropColor;
   }

   public aCN HL() {
      return this.defaultDividerColor;
   }

   public aCN HM() {
      return this.activeTabColor;
   }

   public aCN HN() {
      return this.activeTabHoverColor;
   }

   public aCN HO() {
      return this.scrollbarColor;
   }

   public aCN HP() {
      return this.selectedOutlineColor;
   }

   public aCN HQ() {
      return this.switchColor;
   }

   public aCN HR() {
      return this.toggleElementColor;
   }

   public aCN HS() {
      return this.toggleElementHoverColor;
   }

   public aCN HT() {
      return this.sliderColor;
   }

   public aCN HU() {
      return this.backgroundSuperDarkColor;
   }

   public aCN HV() {
      return this.backgroundExtremeDarkColor;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static class a {
      public static int alJ = 14;
      public static int alK = 16;
      public static int alL = 18;
      public static int SMALL = 20;
      public static int NORMAL = 22;
      public static int alM = 24;
      public static int alN = 26;
      public static int TITLE = 32;
      public static int alO = 40;
      public static int alP = 48;
      public static int alQ = 64;
   }

   protected static class b {
      public static int NONE = 0;
      public static int alR = 4;
      public static int NORMAL = 8;
      public static int DOUBLE = 16;
      public static int alO = 24;
   }

   protected static class c {
      public static int NONE = 0;
      public static int alR = 4;
      public static int NORMAL = 8;
      public static int DOUBLE = 16;
      public static int alO = 24;
   }

   protected static class d {
      public static int alS = 55;

      public static class a {
         public static int alT = 24;
         public static int alU = 34;
         public static int alV = 40;
         public static int alW = 50;
         public static int alX = 70;
         public static int alY = 100;
      }

      public static class b {
         public static int alL = 10;
         public static int SMALL = 16;
         public static int NORMAL = 20;
         public static int alO = 26;
         public static int alP = 34;
         public static int DOUBLE = 40;
      }

      public static class c {
         public static int SMALL = 22;
         public static int NORMAL = 34;
         public static int alO = 46;
      }
   }
}
