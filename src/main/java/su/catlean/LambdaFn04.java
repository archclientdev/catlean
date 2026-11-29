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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.GuiUtil25;
import su.catlean.ColorPalette;

public final class LambdaFn04
implements GuiUtil25 {
    @NotNull
    private final Function1 K;
    @NotNull
    private String z;
    private int u;
    private boolean p;
    private static int[] d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public LambdaFn04(@NotNull Function1 action, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(action, (String)((Object)LambdaFn04.a("y", (int)29512, (long)(0x147823FC45459180L ^ a10))));
        this.K = action;
        this.z = "";
    }

    @NotNull
    public final Function1 d() {
        return this.K;
    }

    @NotNull
    public final String l() {
        return this.z;
    }

    public final void E(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)LambdaFn04.a("y", (int)11398, (long)(0x6BC66EE810BD10D2L ^ a10))));
        this.z = string;
    }

    public final int t() {
        return this.u;
    }

    public final void e(int n10) {
        this.u = n10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void A(@NotNull DrawContext context, float x, float y, float mouseX, float mouseY, long a) {
        block43: {
            block40: {
                block41: {
                    block42: {
                        block38: {
                            block39: {
                                block36: {
                                    block35: {
                                        block37: {
                                            block34: {
                                                block32: {
                                                    block31: {
                                                        block33: {
                                                            block30: {
                                                                EnumHolder135 = a;
                                                                Proxy = EnumHolder135 ^ 122597894190800L;
                                                                var8_7 = (int)(Proxy >>> 32);
                                                                var9_8 = (int)(Proxy << 32 >>> 48);
                                                                var10_9 = (int)(Proxy << 48 >>> 48);
                                                                var11_10 = EnumHolder135 ^ 123931301148002L;
                                                                var13_11 = EnumHolder135 ^ 25102608181808L;
                                                                var15_12 = EnumHolder135 ^ 59949858000701L;
                                                                var17_13 = EnumHolder135 ^ 37341938728051L;
                                                                ShaderManager = EnumHolder135 ^ 92225268019507L;
                                                                var19_14 = (int)(ShaderManager >>> 48);
                                                                var20_15 = (int)(ShaderManager << 16 >>> 32);
                                                                var21_16 = (int)(ShaderManager << 48 >>> 48);
                                                                Internal36 = ReflectionInterop.a("A", (long)-5162330053183395857L, (long)a);
                                                                Intrinsics.checkNotNullParameter(context, (String)LambdaFn04.a("y", (int)12620, (long)(5914346154042152657L ^ a)));
                                                                var27_17 = Internal36;
                                                                var28_18 = x + 43.0f;
                                                                try {
                                                                    try {
                                                                        cfr_temp_0 = mouseX - (x + 77.0f);
                                                                        ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                        if (var27_17 != null) break block30;
                                                                        if (ReflectionUtil156 > 0) break block31;
                                                                    }
                                                                    catch (NumberFormatException EnumHolder136) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ReflectionUtil156 = var28_18 == mouseX ? 0 : (var28_18 < mouseX ? -1 : 1);
                                                                }
                                                                catch (NumberFormatException EnumHolder137) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (var27_17 != null) break block32;
                                                                    if (ReflectionUtil156 > 0) break block33;
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil156 = (float)true;
                                                                break block32;
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        ReflectionUtil156 = (float)false;
                                                        break block32;
                                                    }
                                                    ReflectionUtil156 = (float)false;
                                                }
                                                if (ReflectionUtil156 == false) break block39;
                                                var28_18 = y + 25.0f;
                                                try {
                                                    try {
                                                        cfr_tempFixall = mouseY - (y + 38.0f);
                                                        ItemUtil10 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                        v10 = var27_17;
                                                        if (a >= 0L) {
                                                            if (v10 != null) break block34;
                                                            if (ItemUtil10 > 0) break block35;
                                                        }
                                                        ** GOTO lbl86
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ItemUtil10 = var28_18 == mouseY ? 0 : (var28_18 < mouseY ? -1 : 1);
                                                }
                                                catch (NumberFormatException v12) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v10 = var27_17;
lbl86:
                                                    // WatermarkWidget sources

                                                    if (v10 != null) break block36;
                                                    if (ItemUtil10 > 0) break block37;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                ItemUtil10 = 1;
                                                break block36;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        ItemUtil10 = 0;
                                        break block36;
                                    }
                                    ItemUtil10 = 0;
                                }
                                try {
                                    if (a <= 0L) break block38;
                                    if (ItemUtil10 == 0) break block39;
                                    ItemUtil10 = 1;
                                    break block38;
                                }
                                catch (NumberFormatException v15) {
                                    throw new NumberFormatException();
                                }
                            }
                            ItemUtil10 = 0;
                        }
                        try {
                            try {
                                this.p = ItemUtil10;
                                v16 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v16, (String)LambdaFn04.a("y", (int)8586, (long)(291581289109210653L ^ a)));
                                ReflectionUtil02.M(v16, x, y, 120.0f, 60.0f, 4.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)LambdaFn04.b("d", (int)10280, (long)(3961790504210224682L ^ a)), null);
                                v17 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v17, (String)LambdaFn04.a("y", (int)9973, (long)(1629626055941112164L ^ a)));
                                ReflectionUtil02.M(v17, x + 43.0f, y + 25.0f, 34.0f, 13.0f, 4.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)LambdaFn04.b("d", (int)32193, (long)(4284617200876127173L ^ a)), null);
                                v18 = ReflectionUtil61.D(var17_13);
                                v19 = context;
                                v20 /* !! */  = this.z;
                                if (a >= 0L) {
                                    if (var27_17 != null) break block40;
                                    v20 /* !! */  = v20 /* !! */ ;
                                }
                                v21 = StringsKt.isBlank(v20 /* !! */ );
                                if (a < 0L) break block41;
                                if (v21 == 0) break block42;
                            }
                            catch (NumberFormatException v22) {
                                throw new NumberFormatException();
                            }
                            v23 = LambdaFn04.a("y", (int)8705, (long)(4724256823501047191L ^ a));
                            break block40;
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                    }
                    v21 = 17374;
                }
                v23 = LambdaFn04.a("y", (int)v21, (long)(4460322696716166221L ^ a));
            }
            v25 = x + (float)LambdaFn04.b("d", (int)9018, (long)(1752381850935090490L ^ a));
            v26 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v26, (String)LambdaFn04.a("y", (int)17390, (long)(1450802185752028274L ^ a)));
            var22_20 = v26;
            var23_21 = y + 26.0f;
            var24_22 = v25;
            var25_23 = v23;
            var26_24 = v19;
            v18.o(var11_10, var26_24, (String)var25_23, var24_22, var23_21, var22_20);
            v27 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v27, (String)LambdaFn04.a("y", (int)9973, (long)(1629626055941112164L ^ a)));
            ReflectionUtil02.M(v27, x + 5.0f, y + 5.0f, 110.0f, 13.0f, 3.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)LambdaFn04.b("d", (int)32193, (long)(4284617200876127173L ^ a)), null);
            v28 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v28, (String)LambdaFn04.a("y", (int)9973, (long)(1629626055941112164L ^ a)));
            var28_19 = new Color[1];
            try {
                var28_19[0] = new Color((int)LambdaFn04.b("d", (int)32206, (long)(2796069681553703883L ^ a)), true);
                RenderUtil.E.r(v28, (short)var19_14, x + 33.0f, y + 9.0f, var20_15, 0.5f, var21_16, 7.0f, var28_19);
                v29 = ReflectionUtil61.D(var17_13);
                v30 = LambdaFn04.a("y", (int)19229, (long)(9077681359711677576L ^ a));
                v31 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(v31, (String)LambdaFn04.a("y", (int)8788, (long)(510780043382572490L ^ a)));
                v29.o(var11_10, context, (String)v30, x + 8.0f, y + 6.0f, v31);
                v32 = ReflectionUtil61.D(var17_13);
                v33 = context;
                v34 = this.z;
                v35 = System.currentTimeMillis() % (long)LambdaFn04.b("d", (int)5270, (long)(7465595481267202704L ^ a)) > LambdaFn04.i ? "" : "|";
            }
            catch (NumberFormatException v36) {
                throw new NumberFormatException();
            }
            v37 = v34 + v35;
            v38 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v38, (String)LambdaFn04.a("y", (int)8788, (long)(510780043382572490L ^ a)));
            var22_20 = RenderUtil.E.e(var13_11, v38, 0.8f);
            var23_21 = y + 6.0f;
            var24_22 = x + 37.0f;
            var25_23 = v37;
            var26_24 = v33;
            try {
                v32.o(var11_10, var26_24, (String)var25_23, var24_22, var23_21, var22_20);
                v39 = ReflectionUtil61.D(var17_13);
                v40 = LambdaFn04.a("y", (int)23570, (long)(3613690026138352514L ^ a));
                v41 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(v41, (String)LambdaFn04.a("y", (int)8788, (long)(510780043382572490L ^ a)));
                v39.R(context, (String)v40, x + 60.0f, y + 46.0f, var15_12, RenderUtil.E.e(var13_11, v41, 0.4f));
                v42 = ReflectionInterop.a("A", (long)-5155808236006818536L, (long)a);
                if (a > 0L) {
                    if (v42 != null) break block43;
                    v42 = new int[3];
                }
                ReflectionInterop.a("A", (Object)v42, (long)-5144793298076792355L, (long)a);
            }
            catch (NumberFormatException v43) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void C(long a10, char chr) {
        block5: {
            block4: {
                CallSite callSite = ReflectionInterop.a("A", (long)607033814602979288L, (long)a10);
                try {
                    LambdaFn04 db2;
                    try {
                        db2 = this;
                        if (callSite != null) break block4;
                        if (db2.z.length() >= LambdaFn04.b("d", (int)26312, (long)(0x6E0E7F1084C0A8FCL ^ a10))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    db2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            db2.z = this.z + chr;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void x(int key, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 6[SWITCH]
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

    @Override
    public boolean H(long a10, float x10, float y10, int button) {
        boolean bl2;
        block4: {
            block5: {
                long l10 = a10 ^ 0x3F4039895D38L;
                CallSite callSite = ReflectionInterop.a("A", (long)5482746825007027106L, (long)a10);
                try {
                    try {
                        bl2 = this.p;
                        if (callSite != null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.b(l10);
                    return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private final void b(long l10) {
        boolean bl2;
        block5: {
            block6: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)4668203083520073596L, (long)l10);
                try {
                    bl2 = StringsKt.isBlank(this.z);
                    if (callSite != null) break block5;
                    if (bl2) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block5;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                this.K.invoke(this.z);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void o(int[] nArray) {
        d = nArray;
    }

    public static int[] T() {
        return d;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            LambdaFn04.a = KeyCombiner.a(6507683104718304877L, 1545965620682814392L, MethodHandles.lookup().lookupClass()).a(120781844089449L);
                            var25 = LambdaFn04.a ^ 51124241873483L;
                            LambdaFn04.e = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)-1544057906524005419L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[11];
                            var21_4 = 0;
                            var20_5 = "\u00f2\u00ef~B'S\u0092#EJ\u000e\u00e0R\u00d3\u00c8}\u0010\u0099\u00a9\u0081\u00dc\n\u00f3\u00fc\u000f\u00c8\u000fFY\u001d\u00de\u00d6J\u0010\u00b7\u00d3\u00b9#\u00e4\u00ad\u008e\u009cc\u00ea\u0080\u0099\u00bf+f\u0015\u0018j\u008f\u0083\u0098\u008c<=mH ~\u00e9\u00de\u00c1\u00c6\u008e=b8\u00e31\u00c3\u0013\u00ca(U\u009b\u00b1sd\u0002P\u00cc\u008f\u00d5\u00df\u00e0 \u00ac\u000en\u00fb\u00ed\u00e6\u00bd\u00d45\u008eWhv\u00f1\u00cd\u008a\u00ea\u0010\u008d[\u00fax\u00f7:?dK\u0018\u0088\u0086Y<\u008aC\u0091\u00fd\u001dy\u00edB\u00a8\u0007\u0098]\u0087p\u00a7L\u0093\u00c7\u0018\u008b\u0010yT]I\u009d\u0090\u00df\u0097\u0010\u0095Q^\r\u00ccu\u0084\u0010\u0088\u00b22\u00e5\u0006\u00e05U\u00aa\u00e6\u00c7\u001d\u00e4N\u0004\u00d4\u0010\u00bc\u00dc\u0081'\u0095\u00c2@\u00bcL\u00cc\u00f7\u00ee\u00a9{\u00da\u00af";
                            var22_6 = "\u00f2\u00ef~B'S\u0092#EJ\u000e\u00e0R\u00d3\u00c8}\u0010\u0099\u00a9\u0081\u00dc\n\u00f3\u00fc\u000f\u00c8\u000fFY\u001d\u00de\u00d6J\u0010\u00b7\u00d3\u00b9#\u00e4\u00ad\u008e\u009cc\u00ea\u0080\u0099\u00bf+f\u0015\u0018j\u008f\u0083\u0098\u008c<=mH ~\u00e9\u00de\u00c1\u00c6\u008e=b8\u00e31\u00c3\u0013\u00ca(U\u009b\u00b1sd\u0002P\u00cc\u008f\u00d5\u00df\u00e0 \u00ac\u000en\u00fb\u00ed\u00e6\u00bd\u00d45\u008eWhv\u00f1\u00cd\u008a\u00ea\u0010\u008d[\u00fax\u00f7:?dK\u0018\u0088\u0086Y<\u008aC\u0091\u00fd\u001dy\u00edB\u00a8\u0007\u0098]\u0087p\u00a7L\u0093\u00c7\u0018\u008b\u0010yT]I\u009d\u0090\u00df\u0097\u0010\u0095Q^\r\u00ccu\u0084\u0010\u0088\u00b22\u00e5\u0006\u00e05U\u00aa\u00e6\u00c7\u001d\u00e4N\u0004\u00d4\u0010\u00bc\u00dc\u0081'\u0095\u00c2@\u00bcL\u00cc\u00f7\u00ee\u00a9{\u00da\u00af".length();
                            var19_7 = 16;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = LambdaFn04.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "Qw\u00d3\u0095x'-Q\u008d\u0091\u00f9a\u00e6\u00f2\u00da\u000e\u0010\u0092 Q\u00f0ir\u00d6\u00f4\u0089\u00eem\u001c\u00fe\u0082\u00d5j";
                                var22_6 = "Qw\u00d3\u0095x'-Q\u008d\u0091\u00f9a\u00e6\u00f2\u00da\u000e\u0010\u0092 Q\u00f0ir\u00d6\u00f4\u0089\u00eem\u001c\u00fe\u0082\u00d5j".length();
                                var19_7 = 16;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = LambdaFn04.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                        switch (EnumHolder136) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl52:
                            // 1 sources

                            ** continue;
                        }
                    }
                    LambdaFn04.b = var23_3;
                    LambdaFn04.c = new String[11];
                    LambdaFn04.h = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[7];
                    var8_13 = 0;
                    var9_14 = "\u0010;\u00a0B\u000e\u00ef\u00a0\u0000\u0086,\u001b\u0088x\u0097TU\u008fmr\u0014\u00e3\u00d5 \u00b6\u00b6 \u00ea\u00d6p_E\u00cc\u0015\u0006\u00c2\u00b1\u00a4\u00f8\u0096\u00eb";
                    var10_15 = "\u0010;\u00a0B\u000e\u00ef\u00a0\u0000\u0086,\u001b\u0088x\u0097TU\u008fmr\u0014\u00e3\u00d5 \u00b6\u00b6 \u00ea\u00d6p_E\u00cc\u0015\u0006\u00c2\u00b1\u00a4\u00f8\u0096\u00eb".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl79:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u00a4\u001d\u00cd\r\u00a9\u00db\u00e3\u00e1\u00a81\u0087\u008b\u0015z(\u007f";
                        var10_15 = "\u00a4\u001d\u00cd\r\u00a9\u00db\u00e3\u00e1\u00a81\u0087\u008b\u0015z(\u007f".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl92:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                switch (v13) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl105:
                    // 1 sources

                    ** continue;
                }
            }
            LambdaFn04.f = var11_12;
            LambdaFn04.g = new Integer[7];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl119:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -6008695554966495249L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LambdaFn04.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E31;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn04", exception);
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
            LambdaFn04.c[n11] = LambdaFn04.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn04.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x47A3;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn04", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn04.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn04.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn04.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn04.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

