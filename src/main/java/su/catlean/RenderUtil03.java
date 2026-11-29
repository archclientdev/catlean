/*
 * CatLean — open-source Minecraft 1.21.11 client (deobfuscated reconstruction)
 * https://github.com/archclientdev/catlean
 * Copyright (C) 2026 archclientdev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Decompiled with CFR 0.152 from catlean_1.21.11-v0.1.2; obfuscated class
 * names have been restored to readable names (see docs/CLASS-MAPPING.md).
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package su.catlean;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class RenderUtil03 {
    @NotNull
    public static final RenderUtil03 M;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private RenderUtil03() {
    }

    /*
     * Exception decompiling
     */
    public final void Y(@NotNull MatrixStack stack, @NotNull Color lineColor, @NotNull Color friendLineColor, boolean extraPart, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [96[UNCONDITIONALDOLOOP], 97[DOLOOP]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final void X(ModelPart modelPart, float f10, MatrixStack matrixStack, Color color, long l10, PolygonRenderPass ib2) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x19FB19DBB8DDL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x2761CA978FA5L;
        long l14 = l11 ^ 0x79E8F8C928CDL;
        this.K(matrixStack, modelPart, l14);
        Matrix4f matrix4f = matrixStack.peek().getPositionMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix4f, (String)((Object)RenderUtil03.a("x", (int)13388, (long)(0x1F20B7DC34DCF057L ^ l10))));
        PolygonRenderPass ib3 = ib2.A(matrix4f, n10, 0.0f, (char)n11, 0.0f, n12, 0.0f).N(color, l13);
        Matrix4f matrix4f2 = matrixStack.peek().getPositionMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix4f2, (String)((Object)RenderUtil03.a("x", (int)480, (long)(0x40FAA857904C45F1L ^ l10))));
        ib3.A(matrix4f2, n10, 0.0f, (char)n11, f10, n12, 0.0f).N(color, l13);
        matrixStack.pop();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void K(MatrixStack var1Fixall, ModelPart var2_2, long var3_3) {
        block21: {
            block22: {
                block19: {
                    block20: {
                        block17: {
                            block18: {
                                var3_3 = RenderUtil03.a ^ var3_3;
                                var5_4 = ReflectionInterop.a("A", (long)813837259761339031L, (long)var3_3);
                                try {
                                    cfr_temp_0 = var2_2.roll - 0.0f;
                                    EnumHolder135 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                    if (var5_4 == null) break block17;
                                    if (EnumHolder135 != false) break block18;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = (float)true;
                                break block17;
                            }
                            EnumHolder135 = (float)false;
                        }
                        try {
                            if (var3_3 > 0L) {
                                if (EnumHolder135 == false) {
                                    var1Fixall.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotation(var2_2.roll));
                                }
                            }
                            ** GOTO lbl31
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw new NumberFormatException();
                        }
                        try {
                            cfr_tempFixall = var2_2.yaw - 0.0f;
                            EnumHolder135 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
lbl31:
                            // WatermarkWidget sources

                            if (var5_4 == null) break block19;
                            if (EnumHolder135 != false) break block20;
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        EnumHolder135 = (float)true;
                        break block19;
                    }
                    EnumHolder135 = (float)false;
                }
                try {
                    if (var3_3 >= 0L) {
                        if (EnumHolder135 == false) {
                            var1Fixall.multiply((Quaternionfc)RotationAxis.NEGATIVE_Y.rotation(var2_2.yaw));
                        }
                    }
                    ** GOTO lbl56
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                try {
                    cfr_temp_2 = var2_2.pitch - 0.0f;
                    EnumHolder135 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
lbl56:
                    // WatermarkWidget sources

                    if (var5_4 == null) break block21;
                    if (EnumHolder135 != false) break block22;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = (float)true;
                break block21;
            }
            EnumHolder135 = (float)false;
        }
        try {
            if (EnumHolder135 == false) {
                var1Fixall.multiply((Quaternionfc)RotationAxis.NEGATIVE_X.rotation(var2_2.pitch));
            }
        }
        catch (NumberFormatException EnumHolder137) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        RenderUtil03.a = KeyCombiner.a(1677406518844421422L, 5770326426699885206L, MethodHandles.lookup().lookupClass()).a(131490104010998L);
                        RenderUtil03.d = new HashMap<K, V>(13);
                        var11 = RenderUtil03.a ^ 100610017049572L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[16];
                        var18_4 = 0;
                        var17_5 = "\u00ca\u00e6~\u00be\u00d8\u0012\u008c\u009f\u00dav(\u00fb\u0087\u000e\u001d\u000b\u001c\u00fbC(\u0000\u00a46^\u00f3x\u008f\u00a1\u0013\u00f6\u00faU\u0010*\u00b4\"\u00c6.j\u00f7b\u00c7\u009d\u0090.@\u008f\u00f4\u0002 3kyI\u00b8\u00f5\u00a3\u0096\u00ca\u00f6\u00d6\u00c8*i\u00ff75\u001a-\u00cd\u0011\u00f0\u00e3\u0001\u0013\u00e1\u00a2\u0096[\u00fd\u00a7\u00a1\u0110H$fN62\u00e9^L\u009e\u0000\u00b9\u009dfb!\u00f9\u00b5#\u001d\u00e9\u00a5\t\u0090\u00af\u0087\u0001.\u00d9\u00feI\u00167\u00b8\u00d9\u0003^I\u00ab\u0005\u00cb\u00f16\u00fba*\u00ce\u00b3\u00aa\u0000@u\u009f\u00cb\u0096\u00c5\u00ef\u001b\u009c\u0003\u00c2\u008a=\u001aQ>)\u0005m\u00b5\u00e66\u000e\u0010\u00f2\u007f\u00fdc=\u00b9\u001a\u00af\u00cd\u00e7\u00cdc(\u008c<\u00ae\u00ea\u00a1Q\u00dc\u00fb\u0081\u009c\u0093\u00f4\u00e2\u00da}\u00ad\u00ea\u0097\u00ed\u00f4\\w-WatermarkWidget[&\u00b9\u00afnY\u0085-\u00f8\u0006\u00ee\u00826W\u00c6\u00e8\u001fVgi\u00d3T\u00eaU\\\u0012\u00e2\u00e0I\b\u00dd|\u00b0\u0007h<\u0096\u00f0\u001f\u00f8\u0000HR\u001f\u00d1\u00e3\u007f\u00a4b\u0089\u00da\u00fc\u007fz\u0010\u0083\u001a7\u001a\u00a4\u00e6\u0001\u00e1\u00c9\n\u0012\u00ae`\u00d6\u0019w\u00e74\"Z\u00bf\u00a1\u0017\u00c4\u0099\u0084e\u00a2\u00f4\u001bPJ[\u00a3_\u00a1$\u0089\u0094\u0087e\u0086\u00de\u008e\u00f3\f\u00962V l\u00b2\u009f\u00e1Ny\u00bf\u0012s\u00f4\u00e4\u00f6\u00d0\u00cdw\u0094\u00c0_\u00f2\u00ce\u00ea\u00f9=\u00b3\u00d0E?\u00f5E\u00b3\u00calQ<*\u0091\u00aeH\u00ac\u0016z\u00f5\u00d5\u00f9\u008fi\u0011\u00cc.\u0016\u00d1\u008a\u00e7y\u0091\u00e2(\u0086V\u001b\u00e4*\u00a62\u0006\u0001\u009f\u00db\u00f0m\u00d9\u00c1S\u00a6\u00c6\u0089\u001e\"o\u009b\u0090\u00bbY\u00fbI6[\u000f\u009b\u00e5~&lA\u00c67f\u0018\u0007\u00df}d\u001c\\\u00cb^\u009f8\u00f0\u00a3.\u0086\u0006\u00a0\u0094\u00fc2\u00eac\u00ea%\u00c2\u0010g\u00147\u008e\u009d\u00b8+\u008c\u0014\b'&1\u0005Q>\u00180\u0096eg\u00b4].\u00e2\u00b5\u00d4:\u0085yj\u001f\u00b0\u00efX:-\u00d3\u00e1G\u00ac \u00c2G\u00d2Sdn\u00da\u00ccP\u00ee\u0082\u00aeO\u00d3m\u00e1\u00dbA\u001d\u00b2\u00d2#\u00a1\u00d2+\u0013\u00c5\u00cb\u001e\u0012gH\u00109\u00d3\u001fC\u00aa\u00effj@\u00b4+\u00f2\u00d3\b\u0002m\u0010\u00ee y\u00b9\u00f1\u0081\u00f9\u00c5\u0015\u00fd<q\u00bd\u00d1\u00f1k\u00a8\u0014\u00af/\u00d3\u00b4\u00833\u001b\u00c7\u00f2\u00d8%}\u00c8\u00b8j\u00e7\u00ea\u00c7\u008e\u00c0\u001a\u001b\u001e#\u00d1\u00a1v\u00be\fu\u00bf\u001a\u00bbG\u00c5\u00bc\u00dde\u00bf\u00a9\u00ea\u000e\u00fbs\u00a7\u00b4I\u0081\u0098\u00c4\u00eft\u00b5)\u0017\u00aa\u00f4\u00d1K\u00e5%\u00d0Ky2]\u0097\u00f7m#r\u00d8\u00b4}U\u0014K\u00af\u0082\u0089\u00af\u00e2\u00ea\u0097\u000eZy\u0083\u00a9\n\u00e1\u00a0\u007f\u0092\u0015|\u00ba9\u00b3\u00ed\u00aa\u00ef\u00f6\u008b\u001e\u00bc\u0091d\u000b\u0098m-Ch\u0097Mz\u00f4\u00cf~\u001c\u00b7\u00d1\u00e4I\u00c66\u0083\u00e9#\u00e1v*~A+\u00b7\u00ac\u00880\u00bf:\u0098.\u0096\u00ae\u001c\u00ab\u0093\u00aai\u00e2b\u00ca;\u00f2\u0093\u00ac\u00c2\u0095\u0097/0\u00d4\u00a5\u00b4\u00af \u00d3\u00dbl\u00db|,\u00aa\u00e3\u00bc\u00ee2\u0082\u00d8\u0002??#\u00c7\f,7 9=\u008eF\u0001.\u00ee\u0098j\\\u0018\u00d0\u008c\u0006\u00dd\u001e\u009b\u00e8\u00f7\"\u00cd\u00e9\u00bcy\u00c6t\u00b6\u00fc\u00e4\u008e\u00f0\u00d0<\u00cf\u0015";
                        var19_6 = "\u00ca\u00e6~\u00be\u00d8\u0012\u008c\u009f\u00dav(\u00fb\u0087\u000e\u001d\u000b\u001c\u00fbC(\u0000\u00a46^\u00f3x\u008f\u00a1\u0013\u00f6\u00faU\u0010*\u00b4\"\u00c6.j\u00f7b\u00c7\u009d\u0090.@\u008f\u00f4\u0002 3kyI\u00b8\u00f5\u00a3\u0096\u00ca\u00f6\u00d6\u00c8*i\u00ff75\u001a-\u00cd\u0011\u00f0\u00e3\u0001\u0013\u00e1\u00a2\u0096[\u00fd\u00a7\u00a1\u0110H$fN62\u00e9^L\u009e\u0000\u00b9\u009dfb!\u00f9\u00b5#\u001d\u00e9\u00a5\t\u0090\u00af\u0087\u0001.\u00d9\u00feI\u00167\u00b8\u00d9\u0003^I\u00ab\u0005\u00cb\u00f16\u00fba*\u00ce\u00b3\u00aa\u0000@u\u009f\u00cb\u0096\u00c5\u00ef\u001b\u009c\u0003\u00c2\u008a=\u001aQ>)\u0005m\u00b5\u00e66\u000e\u0010\u00f2\u007f\u00fdc=\u00b9\u001a\u00af\u00cd\u00e7\u00cdc(\u008c<\u00ae\u00ea\u00a1Q\u00dc\u00fb\u0081\u009c\u0093\u00f4\u00e2\u00da}\u00ad\u00ea\u0097\u00ed\u00f4\\w-WatermarkWidget[&\u00b9\u00afnY\u0085-\u00f8\u0006\u00ee\u00826W\u00c6\u00e8\u001fVgi\u00d3T\u00eaU\\\u0012\u00e2\u00e0I\b\u00dd|\u00b0\u0007h<\u0096\u00f0\u001f\u00f8\u0000HR\u001f\u00d1\u00e3\u007f\u00a4b\u0089\u00da\u00fc\u007fz\u0010\u0083\u001a7\u001a\u00a4\u00e6\u0001\u00e1\u00c9\n\u0012\u00ae`\u00d6\u0019w\u00e74\"Z\u00bf\u00a1\u0017\u00c4\u0099\u0084e\u00a2\u00f4\u001bPJ[\u00a3_\u00a1$\u0089\u0094\u0087e\u0086\u00de\u008e\u00f3\f\u00962V l\u00b2\u009f\u00e1Ny\u00bf\u0012s\u00f4\u00e4\u00f6\u00d0\u00cdw\u0094\u00c0_\u00f2\u00ce\u00ea\u00f9=\u00b3\u00d0E?\u00f5E\u00b3\u00calQ<*\u0091\u00aeH\u00ac\u0016z\u00f5\u00d5\u00f9\u008fi\u0011\u00cc.\u0016\u00d1\u008a\u00e7y\u0091\u00e2(\u0086V\u001b\u00e4*\u00a62\u0006\u0001\u009f\u00db\u00f0m\u00d9\u00c1S\u00a6\u00c6\u0089\u001e\"o\u009b\u0090\u00bbY\u00fbI6[\u000f\u009b\u00e5~&lA\u00c67f\u0018\u0007\u00df}d\u001c\\\u00cb^\u009f8\u00f0\u00a3.\u0086\u0006\u00a0\u0094\u00fc2\u00eac\u00ea%\u00c2\u0010g\u00147\u008e\u009d\u00b8+\u008c\u0014\b'&1\u0005Q>\u00180\u0096eg\u00b4].\u00e2\u00b5\u00d4:\u0085yj\u001f\u00b0\u00efX:-\u00d3\u00e1G\u00ac \u00c2G\u00d2Sdn\u00da\u00ccP\u00ee\u0082\u00aeO\u00d3m\u00e1\u00dbA\u001d\u00b2\u00d2#\u00a1\u00d2+\u0013\u00c5\u00cb\u001e\u0012gH\u00109\u00d3\u001fC\u00aa\u00effj@\u00b4+\u00f2\u00d3\b\u0002m\u0010\u00ee y\u00b9\u00f1\u0081\u00f9\u00c5\u0015\u00fd<q\u00bd\u00d1\u00f1k\u00a8\u0014\u00af/\u00d3\u00b4\u00833\u001b\u00c7\u00f2\u00d8%}\u00c8\u00b8j\u00e7\u00ea\u00c7\u008e\u00c0\u001a\u001b\u001e#\u00d1\u00a1v\u00be\fu\u00bf\u001a\u00bbG\u00c5\u00bc\u00dde\u00bf\u00a9\u00ea\u000e\u00fbs\u00a7\u00b4I\u0081\u0098\u00c4\u00eft\u00b5)\u0017\u00aa\u00f4\u00d1K\u00e5%\u00d0Ky2]\u0097\u00f7m#r\u00d8\u00b4}U\u0014K\u00af\u0082\u0089\u00af\u00e2\u00ea\u0097\u000eZy\u0083\u00a9\n\u00e1\u00a0\u007f\u0092\u0015|\u00ba9\u00b3\u00ed\u00aa\u00ef\u00f6\u008b\u001e\u00bc\u0091d\u000b\u0098m-Ch\u0097Mz\u00f4\u00cf~\u001c\u00b7\u00d1\u00e4I\u00c66\u0083\u00e9#\u00e1v*~A+\u00b7\u00ac\u00880\u00bf:\u0098.\u0096\u00ae\u001c\u00ab\u0093\u00aai\u00e2b\u00ca;\u00f2\u0093\u00ac\u00c2\u0095\u0097/0\u00d4\u00a5\u00b4\u00af \u00d3\u00dbl\u00db|,\u00aa\u00e3\u00bc\u00ee2\u0082\u00d8\u0002??#\u00c7\f,7 9=\u008eF\u0001.\u00ee\u0098j\\\u0018\u00d0\u008c\u0006\u00dd\u001e\u009b\u00e8\u00f7\"\u00cd\u00e9\u00bcy\u00c6t\u00b6\u00fc\u00e4\u008e\u00f0\u00d0<\u00cf\u0015".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = RenderUtil03.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00c1\u00c3\u001a\u009fI{k#\u00ea\u00ea\u00a4\u00a8\u00c2\u00ffd\u00a3Q\u00aa_s1\u0001S\u00acGc\u00fa\u00f71\u0084\u00be\u001c8r\u00a3\b\u0017_L\u0017\u00e1\u00d3.z\u00ffsJa\u00bc\u0082\u00e2\u00d9h\u001f\u001f\u0019\u00ed\u00dc\u00a2\u00dd\u00c3sE%\u0011\u00baG \u00bez\u00e5d\u00d2\n\u0081r\u0013\u00da5\u00a4\u00e8\u00a1\u00b9\u00eb\u00ae)\u00e9\u00c9\u00c6";
                            var19_6 = "\u00c1\u00c3\u001a\u009fI{k#\u00ea\u00ea\u00a4\u00a8\u00c2\u00ffd\u00a3Q\u00aa_s1\u0001S\u00acGc\u00fa\u00f71\u0084\u00be\u001c8r\u00a3\b\u0017_L\u0017\u00e1\u00d3.z\u00ffsJa\u00bc\u0082\u00e2\u00d9h\u001f\u001f\u0019\u00ed\u00dc\u00a2\u00dd\u00c3sE%\u0011\u00baG \u00bez\u00e5d\u00d2\n\u0081r\u0013\u00da5\u00a4\u00e8\u00a1\u00b9\u00eb\u00ae)\u00e9\u00c9\u00c6".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = RenderUtil03.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                RenderUtil03.b = var20_3;
                RenderUtil03.c = new String[16];
                RenderUtil03.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u00d8\b.\u001c\u0007P\u00a3]\u00f8\\\u00f4\u00f9\u0017a\u00ed\u0004X\u00aa\u00a5@\\\u00e3}\u00d4\u00e18\u00ef\u00dc\u0094\u00ac\u00e1\u00ce\u00d3\u00a0\u00d5\u00eb\u00ed\u009d\u00f1\u00d8\u009df$\u00c1\u00b5\u00ef\u0014\u000bH\u00d3\u00d1\u00c9\rH\u00d1\u0090\u00d8\u0080G\u0092i\u00f5w,";
                var5_15 = "\u00d8\b.\u001c\u0007P\u00a3]\u00f8\\\u00f4\u00f9\u0017a\u00ed\u0004X\u00aa\u00a5@\\\u00e3}\u00d4\u00e18\u00ef\u00dc\u0094\u00ac\u00e1\u00ce\u00d3\u00a0\u00d5\u00eb\u00ed\u009d\u00f1\u00d8\u009df$\u00c1\u00b5\u00ef\u0014\u000bH\u00d3\u00d1\u00c9\rH\u00d1\u0090\u00d8\u0080G\u0092i\u00f5w,".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "%\u00bd\u00fct\u0013\u00ed\u00c1H\u00bf7,\u001fr\u00c8\u0014\u0019";
                    var5_15 = "%\u00bd\u00fct\u0013\u00ed\u00c1H\u00bf7,\u001fr\u00c8\u0014\u0019".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        RenderUtil03.e = var6_12;
        RenderUtil03.f = new Integer[10];
        RenderUtil03.M = new RenderUtil03();
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n10 = 0;
        int n11 = byArray.length;
        char[] cArray = new char[n11];
        for (int i10 = 0; i10 < n11; ++i10) {
            char c10;
            int n12 = 0xFF & byArray[i10];
            if (n12 < 192) {
                cArray[n10++] = (char)n12;
                continue;
            }
            if (n12 < 224) {
                c10 = (char)((char)(n12 & 0x1F) << 6);
                n12 = byArray[++i10];
                c10 = (char)(c10 | (char)(n12 & 0x3F));
                cArray[n10++] = c10;
                continue;
            }
            if (i10 >= n11 - WatermarkWidget) continue;
            c10 = (char)((char)(n12 & 0xF) << 12);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F) << 6);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F));
            cArray[n10++] = c10;
        }
        return new String(cArray, 0, n10);
    }

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2D4D;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/RenderUtil03", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            RenderUtil03.c[n11] = RenderUtil03.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderUtil03.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/RenderUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7D82;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/RenderUtil03", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderUtil03.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RenderUtil03.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/RenderUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderUtil03.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(RenderUtil03.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

