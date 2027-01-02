/*
 * Linux compatibility JNI surface for com.mlomb.freetypejni (the
 * "freetype-jni" native library: FreeType + Utils).
 *
 * Category 3 compatibility code (AGENTS.md section 6): the reference
 * artifact is the Windows freetype-jni.dll; this library re-implements the
 * same JNI surface against the system FreeType (libfreetype6). The Java
 * declarations are the recovered originals (com.mlomb.freetypejni, 14
 * classes); handle semantics follow the recovered usage: native pointers
 * travel as Java longs, FT objects are read through the FreeType structs.
 *
 * Built by scripts/build_native_linux.sh against the JDK JNI headers and
 * the system FreeType headers.
 */
#include <jni.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
#include <math.h>
#include <ft2build.h>
#include FT_FREETYPE_H
#include FT_GLYPH_H
#include FT_OUTLINE_H
#include FT_TYPES_H

#define OK(env) (1)
#define IS_OK(err) ((err) == 0)

static JNIEnv *g_env;

static void ftj_log(const char *fmt, ...) {
    (void)fmt;
}

/* ---------------- Library / global ---------------- */

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Init_1FreeType(JNIEnv *env, jclass cls) {
    FT_Library lib = NULL;
    FT_Error err = FT_Init_FreeType(&lib);
    (void)env; (void)cls;
    return err == 0 ? (jlong)(intptr_t)lib : 0;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Done_1FreeType(JNIEnv *env, jclass cls, jlong lib) {
    (void)env; (void)cls;
    return FT_Done_FreeType((FT_Library)(intptr_t)lib) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jobject JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Library_1Version(JNIEnv *env, jclass cls, jlong lib) {
    FT_Int major = 0, minor = 0, patch = 0;
    jclass kls;
    jmethodID ctor;
    (void)cls;
    FT_Library_Version((FT_Library)(intptr_t)lib, &major, &minor, &patch);
    kls = (*env)->FindClass(env, "com/mlomb/freetypejni/LibraryVersion");
    if (kls == NULL) return NULL;
    ctor = (*env)->GetMethodID(env, kls, "<init>", "(III)V");
    if (ctor == NULL) return NULL;
    return (*env)->NewObject(env, kls, ctor, (jint)major, (jint)minor, (jint)patch);
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1New_1Memory_1Face(JNIEnv *env, jclass cls,
                                                          jlong lib, jobject data,
                                                          jint size, jlong index) {
    FT_Byte *buf;
    FT_Face face = NULL;
    FT_Error err;
    (void)cls;
    if (data == NULL) return 0;
    buf = (FT_Byte *)(*env)->GetDirectBufferAddress(env, data);
    if (buf == NULL) return 0;
    err = FT_New_Memory_Face((FT_Library)(intptr_t)lib, buf, (FT_Long)size,
                             (FT_Long)index, &face);
    return err == 0 ? (jlong)(intptr_t)face : 0;
}

/* ---------------- Face property getters ---------------- */

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1ascender(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->ascender;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1descender(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->descender;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1face_1flags(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return (jlong)((FT_Face)(intptr_t)face)->face_flags;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1face_1index(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->face_index;
}

JNIEXPORT jstring JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1family_1name(JNIEnv *env, jclass cls, jlong face) {
    const char *n = ((FT_Face)(intptr_t)face)->family_name;
    (void)cls;
    return n ? (*env)->NewStringUTF(env, n) : NULL;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1heigth(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->height;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1max_1advance_1height(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->max_advance_height;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1max_1advance_1width(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->max_advance_width;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1num_1faces(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->num_faces;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1num_1glyphs(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->num_glyphs;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1style_1flags(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return (jlong)((FT_Face)(intptr_t)face)->style_flags;
}

JNIEXPORT jstring JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1style_1name(JNIEnv *env, jclass cls, jlong face) {
    const char *n = ((FT_Face)(intptr_t)face)->style_name;
    (void)cls;
    return n ? (*env)->NewStringUTF(env, n) : NULL;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1underline_1position(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->underline_position;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1underline_1thickness(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->underline_thickness;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1units_1per_1EM(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return ((FT_Face)(intptr_t)face)->units_per_EM;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1glyph(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return (jlong)(intptr_t)((FT_Face)(intptr_t)face)->glyph;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1size(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return (jlong)(intptr_t)((FT_Face)(intptr_t)face)->size;
}

/* ---------------- Face operations ---------------- */

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Track_1Kerning(JNIEnv *env, jclass cls,
                                                            jlong face, jlong degree, jint op) {
    FT_Fixed result = 0;
    (void)env; (void)cls;
    FT_Get_Track_Kerning((FT_Face)(intptr_t)face, (FT_Fixed)degree, (FT_Int)op, &result);
    return (jlong)result;
}

JNIEXPORT jobject JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Get_1Kerning(JNIEnv *env, jclass cls,
                                                           jlong face, jchar left, jchar right,
                                                           jint kern_mode) {
    FT_Vector kern;
    FT_Error err;
    jclass kls;
    jmethodID ctor;
    (void)cls;
    err = FT_Get_Kerning((FT_Face)(intptr_t)face,
                         (FT_UShort)left, (FT_UShort)right,
                         (FT_UInt)kern_mode, &kern);
    if (err != 0) return NULL;
    kls = (*env)->FindClass(env, "com/mlomb/freetypejni/Kerning");
    if (kls == NULL) return NULL;
    ctor = (*env)->GetMethodID(env, kls, "<init>", "(II)V");
    if (ctor == NULL) return NULL;
    return (*env)->NewObject(env, kls, ctor, (jint)kern.x, (jint)kern.y);
}

JNIEXPORT void JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1Rotate(JNIEnv *env, jclass cls,
                                                     jlong face, jdouble angle) {
    /* Rotation through FT_Set_Transform (the only face-level transform the
       FreeType API offers); matrix is 16.16 fixed point. */
    FT_Face f = (FT_Face)(intptr_t)face;
    FT_Matrix m;
    double c, s;
    (void)env; (void)cls;
    c = cos(angle);
    s = sin(angle);
    m.xx = (FT_Fixed)(c * 65536.0);
    m.xy = (FT_Fixed)(-s * 65536.0);
    m.yx = (FT_Fixed)(s * 65536.0);
    m.yy = (FT_Fixed)(c * 65536.0);
    FT_Set_Transform(f, &m, NULL);
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Done_1Face(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return FT_Done_Face((FT_Face)(intptr_t)face) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Reference_1Face(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return FT_Reference_Face((FT_Face)(intptr_t)face) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1HAS_1KERNING(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return FT_HAS_KERNING((FT_Face)(intptr_t)face) ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jstring JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Postscript_1Name(JNIEnv *env, jclass cls, jlong face) {
    const char *n = FT_Get_Postscript_Name((FT_Face)(intptr_t)face);
    (void)cls;
    return n ? (*env)->NewStringUTF(env, n) : NULL;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Select_1Charmap(JNIEnv *env, jclass cls,
                                                        jlong face, jint encoding) {
    (void)env; (void)cls;
    return FT_Select_Charmap((FT_Face)(intptr_t)face, (FT_Encoding)encoding) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Set_1Charmap(JNIEnv *env, jclass cls,
                                                     jlong face, jlong charmap) {
    (void)env; (void)cls;
    return FT_Set_Charmap((FT_Face)(intptr_t)face, (FT_CharMap)(intptr_t)charmap) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1CheckTrueTypePatents(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    /* FreeType 2.13: the patent machinery expired; the API reports no
       unpatented-hinting restriction. */
    return FT_Face_CheckTrueTypePatents((FT_Face)(intptr_t)face) ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Face_1SetUnpatentedHinting(JNIEnv *env, jclass cls,
                                                                   jlong face, jboolean value) {
    (void)env; (void)cls;
    return FT_Face_SetUnpatentedHinting((FT_Face)(intptr_t)face, value ? 1 : 0) ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jintArray JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1First_1Char(JNIEnv *env, jclass cls, jlong face) {
    FT_ULong charcode;
    FT_UInt gindex;
    jintArray arr;
    jint pair[2];
    (void)cls;
    charcode = FT_Get_First_Char((FT_Face)(intptr_t)face, &gindex);
    pair[0] = (jint)charcode;
    pair[1] = (jint)gindex;
    arr = (*env)->NewIntArray(env, 2);
    if (arr == NULL) return NULL;
    (*env)->SetIntArrayRegion(env, arr, 0, 2, pair);
    return arr;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Next_1Char(JNIEnv *env, jclass cls,
                                                        jlong face, jlong agindex) {
    FT_ULong charcode;
    FT_UInt gindex;
    (void)env; (void)cls;
    charcode = FT_Get_Next_Char((FT_Face)(intptr_t)face, (FT_ULong)agindex, &gindex);
    return (jint)(gindex == 0 ? 0 : charcode);
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Char_1Index(JNIEnv *env, jclass cls,
                                                         jlong face, jint charcode) {
    (void)env; (void)cls;
    return (jint)FT_Get_Char_Index((FT_Face)(intptr_t)face, (FT_ULong)charcode);
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Name_1Index(JNIEnv *env, jclass cls,
                                                         jlong face, jstring name) {
    const char *n;
    jint r;
    (void)cls;
    if (name == NULL) return 0;
    n = (*env)->GetStringUTFChars(env, name, NULL);
    if (n == NULL) return 0;
    r = (jint)FT_Get_Name_Index((FT_Face)(intptr_t)face, (FT_String *)n);
    (*env)->ReleaseStringUTFChars(env, name, n);
    return r;
}

JNIEXPORT jstring JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Glyph_1Name(JNIEnv *env, jclass cls,
                                                         jlong face, jint glyph_index) {
    char buf[256];
    FT_Error err;
    (void)cls;
    err = FT_Get_Glyph_Name((FT_Face)(intptr_t)face, (FT_UInt)glyph_index, buf, sizeof(buf));
    if (err != 0) return NULL;
    return (*env)->NewStringUTF(env, buf);
}

JNIEXPORT jshort JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1FSType_1Flags(JNIEnv *env, jclass cls, jlong face) {
    (void)env; (void)cls;
    return (jshort)FT_Get_FSType_Flags((FT_Face)(intptr_t)face);
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Select_1Size(JNIEnv *env, jclass cls,
                                                     jlong face, jint strike_index) {
    (void)env; (void)cls;
    return FT_Select_Size((FT_Face)(intptr_t)face, (FT_Int)strike_index) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Load_1Char(JNIEnv *env, jclass cls,
                                                   jlong face, jchar ch, jint flags) {
    (void)env; (void)cls;
    return FT_Load_Char((FT_Face)(intptr_t)face, (FT_ULong)ch, (FT_Int32)flags) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Request_1Size(JNIEnv *env, jclass cls,
                                                      jlong face, jobject req) {
    jclass kls;
    FT_Size_RequestRec r;
    jfieldID f;
    (void)cls;
    if (req == NULL) return JNI_FALSE;
    kls = (*env)->GetObjectClass(env, req);
    if (kls == NULL) return JNI_FALSE;
    f = (*env)->GetFieldID(env, kls, "type", "I");
    if (f == NULL) return JNI_FALSE;
    r.type = (FT_Size_Request_Type)(*env)->GetIntField(env, req, f);
    f = (*env)->GetFieldID(env, kls, "width", "J");
    r.width = (FT_Long)(*env)->GetLongField(env, req, f);
    f = (*env)->GetFieldID(env, kls, "height", "J");
    r.height = (FT_Long)(*env)->GetLongField(env, req, f);
    f = (*env)->GetFieldID(env, kls, "horiResolution", "I");
    r.horiResolution = (FT_UInt)(*env)->GetIntField(env, req, f);
    f = (*env)->GetFieldID(env, kls, "vertResolution", "I");
    r.vertResolution = (FT_UInt)(*env)->GetIntField(env, req, f);
    return FT_Request_Size((FT_Face)(intptr_t)face, &r) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Set_1Pixel_1Sizes(JNIEnv *env, jclass cls,
                                                          jlong face, jfloat w, jfloat h) {
    (void)env; (void)cls;
    return FT_Set_Pixel_Sizes((FT_Face)(intptr_t)face,
                              (FT_UInt)(w < 0 ? 0 : w), (FT_UInt)(h < 0 ? 0 : h)) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Load_1Glyph(JNIEnv *env, jclass cls,
                                                    jlong face, jint index, jint flags) {
    (void)env; (void)cls;
    return FT_Load_Glyph((FT_Face)(intptr_t)face, (FT_UInt)index, (FT_Int32)flags) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Set_1Char_1Size(JNIEnv *env, jclass cls,
                                                        jlong face, jint w, jint h,
                                                        jint hres, jint vres) {
    (void)env; (void)cls;
    return FT_Set_Char_Size((FT_Face)(intptr_t)face, (FT_F26Dot6)w, (FT_F26Dot6)h,
                            (FT_UInt)hres, (FT_UInt)vres) == 0 ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Render_1Glyph(JNIEnv *env, jclass cls,
                                                      jlong slot, jint mode) {
    (void)env; (void)cls;
    return FT_Render_Glyph((FT_GlyphSlot)(intptr_t)slot, (FT_Render_Mode)mode) == 0 ? JNI_TRUE : JNI_FALSE;
}

/* ---------------- Size / SizeMetrics ---------------- */

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Get_1metrics(JNIEnv *env, jclass cls, jlong size) {
    (void)env; (void)cls;
    return (jlong)(intptr_t)&((FT_Size)(intptr_t)size)->metrics;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1ascender(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->ascender;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1descender(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->descender;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1height(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->height;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1max_1advance(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->max_advance;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1x_1ppem(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->x_ppem;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1x_1scale(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->x_scale;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1y_1ppem(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->y_ppem;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Size_1Metrics_1Get_1y_1scale(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Size_Metrics *)(intptr_t)m)->y_scale;
}

/* ---------------- GlyphSlot / GlyphMetrics / Bitmap ---------------- */

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1linearHoriAdvance(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jlong)((FT_GlyphSlot)(intptr_t)slot)->linearHoriAdvance;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1linearVertAdvance(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jlong)((FT_GlyphSlot)(intptr_t)slot)->linearVertAdvance;
}

JNIEXPORT jobject JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1advance(JNIEnv *env, jclass cls, jlong slot) {
    FT_GlyphSlot s = (FT_GlyphSlot)(intptr_t)slot;
    jclass kls;
    jmethodID ctor;
    (void)cls;
    kls = (*env)->FindClass(env, "com/mlomb/freetypejni/GlyphSlot$Advance");
    if (kls == NULL) return NULL;
    ctor = (*env)->GetMethodID(env, kls, "<init>", "(II)V");
    if (ctor == NULL) return NULL;
    return (*env)->NewObject(env, kls, ctor, (jint)s->advance.x, (jint)s->advance.y);
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1format(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jint)((FT_GlyphSlot)(intptr_t)slot)->format;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1bitmap_1left(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jint)((FT_GlyphSlot)(intptr_t)slot)->bitmap_left;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1bitmap_1top(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jint)((FT_GlyphSlot)(intptr_t)slot)->bitmap_top;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1bitmap(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jlong)(intptr_t)&((FT_GlyphSlot)(intptr_t)slot)->bitmap;
}

JNIEXPORT jlong JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1GlyphSlot_1Get_1metrics(JNIEnv *env, jclass cls, jlong slot) {
    (void)env; (void)cls;
    return (jlong)(intptr_t)&((FT_GlyphSlot)(intptr_t)slot)->metrics;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1width(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->width;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1height(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->height;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1horiAdvance(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->horiAdvance;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1vertAdvance(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->vertAdvance;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1horiBearingX(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->horiBearingX;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1horiBearingY(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->horiBearingY;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1vertBearingX(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->vertBearingX;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Glyph_1Metrics_1Get_1vertBearingY(JNIEnv *env, jclass cls, jlong m) {
    (void)env; (void)cls;
    return (jint)((FT_Glyph_Metrics *)(intptr_t)m)->vertBearingY;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1width(JNIEnv *env, jclass cls, jlong b) {
    (void)env; (void)cls;
    return (jint)((FT_Bitmap *)(intptr_t)b)->width;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1rows(JNIEnv *env, jclass cls, jlong b) {
    (void)env; (void)cls;
    return (jint)((FT_Bitmap *)(intptr_t)b)->rows;
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1pitch(JNIEnv *env, jclass cls, jlong b) {
    (void)env; (void)cls;
    return (jint)((FT_Bitmap *)(intptr_t)b)->pitch;
}

JNIEXPORT jshort JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1num_1grays(JNIEnv *env, jclass cls, jlong b) {
    (void)env; (void)cls;
    return (jshort)((FT_Bitmap *)(intptr_t)b)->num_grays;
}

JNIEXPORT jchar JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1palette_1mode(JNIEnv *env, jclass cls, jlong b) {
    (void)env; (void)cls;
    return (jchar)((FT_Bitmap *)(intptr_t)b)->palette_mode;
}

JNIEXPORT jchar JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1pixel_1mode(JNIEnv *env, jclass cls, jlong b) {
    (void)env; (void)cls;
    return (jchar)((FT_Bitmap *)(intptr_t)b)->pixel_mode;
}

JNIEXPORT jobject JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Bitmap_1Get_1buffer(JNIEnv *env, jclass cls, jlong b) {
    FT_Bitmap *bm = (FT_Bitmap *)(intptr_t)b;
    (void)cls;
    if (bm->buffer == NULL || bm->rows == 0 || bm->pitch == 0) return NULL;
    return (*env)->NewDirectByteBuffer(env, bm->buffer,
                                       (jlong)(bm->rows * (long)labs((long)bm->pitch)));
}

JNIEXPORT jint JNICALL
Java_com_mlomb_freetypejni_FreeType_FT_1Get_1Charmap_1Index(JNIEnv *env, jclass cls, jlong charmap) {
    (void)env; (void)cls;
    return (jint)FT_Get_Charmap_Index((FT_CharMap)(intptr_t)charmap);
}

/* ---------------- Utils (direct buffers) ---------------- */

JNIEXPORT jobject JNICALL
Java_com_mlomb_freetypejni_Utils_newBuffer(JNIEnv *env, jclass cls, jint size) {
    void *mem;
    (void)cls;
    if (size < 0) return NULL;
    mem = malloc((size_t)size);
    if (mem == NULL) return NULL;
    memset(mem, 0, (size_t)size);
    return (*env)->NewDirectByteBuffer(env, mem, (jlong)size);
}

JNIEXPORT void JNICALL
Java_com_mlomb_freetypejni_Utils_fillBuffer(JNIEnv *env, jclass cls,
                                            jbyteArray src, jobject dst, jint size) {
    jbyte *elems;
    void *mem;
    (void)cls;
    if (src == NULL || dst == NULL || size <= 0) return;
    mem = (*env)->GetDirectBufferAddress(env, dst);
    if (mem == NULL) return;
    elems = (*env)->GetByteArrayElements(env, src, NULL);
    if (elems == NULL) return;
    if ((jlong)size <= (*env)->GetDirectBufferCapacity(env, dst)) {
        memcpy(mem, elems, (size_t)size);
    }
    (*env)->ReleaseByteArrayElements(env, src, elems, JNI_ABORT);
}

JNIEXPORT void JNICALL
Java_com_mlomb_freetypejni_Utils_deleteBuffer(JNIEnv *env, jclass cls, jobject buf) {
    void *mem;
    (void)cls;
    if (buf == NULL) return;
    mem = (*env)->GetDirectBufferAddress(env, buf);
    free(mem);
}
