package com.mlomb.freetypejni;
import mc.*;


import java.nio.ByteBuffer;

public class Face extends Utils.Pointer {
   private ByteBuffer data;

   public Face(long var1) {
      super(var1);
   }

   public Face(long var1, ByteBuffer var3) {
      super(var1);
      this.data = var3;
   }

   public boolean delete() {
      if (this.data != null) {
         Utils.deleteBuffer(this.data);
      }

      return FreeType.FT_Done_Face(this.pointer);
   }

   public int getAscender() {
      return FreeType.FT_Face_Get_ascender(this.pointer);
   }

   public int getDescender() {
      return FreeType.FT_Face_Get_descender(this.pointer);
   }

   public long getFaceFlags() {
      return FreeType.FT_Face_Get_face_flags(this.pointer);
   }

   public int getFaceIndex() {
      return FreeType.FT_Face_Get_face_index(this.pointer);
   }

   public String getFamilyName() {
      return FreeType.FT_Face_Get_family_name(this.pointer);
   }

   public int getHeight() {
      return FreeType.FT_Face_Get_heigth(this.pointer);
   }

   public int getMaxAdvanceHeight() {
      return FreeType.FT_Face_Get_max_advance_height(this.pointer);
   }

   public int getMaxAdvanceWidth() {
      return FreeType.FT_Face_Get_max_advance_width(this.pointer);
   }

   public int getNumFaces() {
      return FreeType.FT_Face_Get_num_faces(this.pointer);
   }

   public int getNumGlyphs() {
      return FreeType.FT_Face_Get_num_glyphs(this.pointer);
   }

   public long getStyleFlags() {
      return FreeType.FT_Face_Get_style_flags(this.pointer);
   }

   public String getStyleName() {
      return FreeType.FT_Face_Get_style_name(this.pointer);
   }

   public int getUnderlinePosition() {
      return FreeType.FT_Face_Get_underline_position(this.pointer);
   }

   public int getUnderlineThickness() {
      return FreeType.FT_Face_Get_underline_thickness(this.pointer);
   }

   public int getUnitsPerEM() {
      return FreeType.FT_Face_Get_units_per_EM(this.pointer);
   }

   public int getCharIndex(int var1) {
      return FreeType.FT_Get_Char_Index(this.pointer, var1);
   }

   public boolean hasKerning() {
      return FreeType.FT_HAS_KERNING(this.pointer);
   }

   public boolean selectSize(int var1) {
      return FreeType.FT_Select_Size(this.pointer, var1);
   }

   public boolean setCharSize(int var1, int var2, int var3, int var4) {
      return FreeType.FT_Set_Char_Size(this.pointer, var1, var2, var3, var4);
   }

   public boolean loadGlyph(int var1, int var2) {
      return FreeType.FT_Load_Glyph(this.pointer, var1, var2);
   }

   public boolean loadChar(char var1, int var2) {
      return FreeType.FT_Load_Char(this.pointer, var1, var2);
   }

   public Kerning getKerning(char var1, char var2) {
      return this.getKerning(var1, var2, FreeTypeConstants.FT_Kerning_Mode.FT_KERNING_DEFAULT);
   }

   public Kerning getKerning(char var1, char var2, FreeTypeConstants.FT_Kerning_Mode var3) {
      return FreeType.FT_Face_Get_Kerning(this.pointer, var1, var2, var3.ordinal());
   }

   public boolean setPixelSizes(float var1, float var2) {
      return FreeType.FT_Set_Pixel_Sizes(this.pointer, var1, var2);
   }

   public GlyphSlot getGlyphSlot() {
      long var1 = FreeType.FT_Face_Get_glyph(this.pointer);
      return var1 <= 0L ? null : new GlyphSlot(var1);
   }

   public Size getSize() {
      long var1 = FreeType.FT_Face_Get_size(this.pointer);
      return var1 <= 0L ? null : new Size(var1);
   }

   public boolean checkTrueTypePatents() {
      return FreeType.FT_Face_CheckTrueTypePatents(this.pointer);
   }

   public boolean setUnpatentedHinting(boolean var1) {
      return FreeType.FT_Face_SetUnpatentedHinting(this.pointer, var1);
   }

   public boolean referenceFace() {
      return FreeType.FT_Reference_Face(this.pointer);
   }

   public boolean requestSize(SizeRequest var1) {
      return FreeType.FT_Request_Size(this.pointer, var1);
   }

   public int[] getFirstChar() {
      return FreeType.FT_Get_First_Char(this.pointer);
   }

   public int getFirstCharAsCharcode() {
      return this.getFirstChar()[0];
   }

   public int getFirstCharAsGlyphIndex() {
      return this.getFirstChar()[1];
   }

   public int getNextChar(long var1) {
      return FreeType.FT_Get_Next_Char(this.pointer, var1);
   }

   public int getGlyphIndexByName(String var1) {
      return FreeType.FT_Get_Name_Index(this.pointer, var1);
   }

   public long getTrackKerning(int var1, int var2) {
      return FreeType.FT_Get_Track_Kerning(this.pointer, var1, var2);
   }

   public String getGlyphName(int var1) {
      return FreeType.FT_Get_Glyph_Name(this.pointer, var1);
   }

   public String getPostscriptName() {
      return FreeType.FT_Get_Postscript_Name(this.pointer);
   }

   public boolean selectCharmap(int var1) {
      return FreeType.FT_Select_Charmap(this.pointer, var1);
   }

   public boolean setCharmap(CharMap var1) {
      return FreeType.FT_Set_Charmap(this.pointer, var1.getPointer());
   }

   public short getFSTypeFlags() {
      return FreeType.FT_Get_FSType_Flags(this.pointer);
   }

   public void rotate(double var1) {
      FreeType.FT_Face_Rotate(this.pointer, var1);
   }
}
