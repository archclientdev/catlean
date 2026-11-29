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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.api.event.events.render.EquipArmEvent;
import su.catlean.api.event.events.render.SwingArmEvent;
import su.catlean.api.event.events.render.SwingDurationEvent;
import su.catlean.EnumHolder32;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;

public final class SwingAnimations
extends ModuleBase {
    @NotNull
    public static final SwingAnimations L;
    static final KProperty[] T;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final LambdaFn29 q;
    private static float c;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private SwingAnimations(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x45FA4AB7B211L;
        long cfr_ignored_0 = 0x2DD03662DF5AD5DFL ^ l10;
        super(l11, "swing-animations", CategoryRegistry.g(), null, 4, null);
    }

    private final EnumHolder32 s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x43EBEECAC3A1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder32)((Object)W.k((short)n10, this, T[0], (short)n11, n12));
    }

    private final void n(long l10, EnumHolder32 dy2) {
        long l11 = (l10 = b ^ l10) ^ 0x58C6AD327A28L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        W.P(this, n10, T[0], (short)n11, (Object)dy2, (short)n12);
    }

    private final int V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x74E5FBD7C268L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)q.k((short)n10, this, T[1], (short)n11, n12)).intValue();
    }

    private final void T(long l10, int n10) {
        long l11 = (l10 = b ^ l10) ^ 0x53846050D097L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        q.P(this, n11, T[1], (short)n12, n10, (short)n13);
    }

    @Flow
    private final void v(SwingDurationEvent swingDurationEvent) {
        long l10 = b ^ 0x11A77D14BAADL;
        long l11 = l10 ^ 0x57B2ABF58A18L;
        swingDurationEvent.setValue(this.V(l11));
        swingDurationEvent.cancel();
    }

    @Flow
    private final void D(EquipArmEvent equipArmEvent) {
        block5: {
            EquipArmEvent equipArmEvent2;
            block4: {
                long l10 = b ^ 0x5C564F5C7EDL;
                boolean bl2 = true;
                try {
                    try {
                        equipArmEvent2 = equipArmEvent;
                        if (!bl2) break block4;
                        if (equipArmEvent2.getArm() != Arm.RIGHT) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    equipArmEvent2 = equipArmEvent;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            c = equipArmEvent2.getProgress();
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void p(SwingArmEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 10[SWITCH]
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

    private final void C(MatrixStack matrixStack, Arm arm, long l10, float f10) {
        int n10;
        l10 = b ^ l10;
        try {
            n10 = arm == Arm.RIGHT ? 1 : -1;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        int n11 = n10;
        float f11 = (float)Math.sin(f10 * f10 * (float)Math.PI);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n11 * (45.0f + f11 * -20.0f)));
        float f12 = (float)Math.sin(MathHelper.sqrt((float)f10) * (float)Math.PI);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n11 * f12 * -20.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f12 * -80.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n11 * -45.0f));
    }

    private final void Y(long l10, MatrixStack matrixStack, Arm arm, float f10) {
        int n10;
        MatrixStack matrixStack2;
        l10 = b ^ l10;
        try {
            matrixStack2 = matrixStack;
            n10 = arm == Arm.RIGHT ? 1 : -1;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        matrixStack2.translate((float)n10 * 0.56f, -0.52f + f10 * -0.6f, -0.72f);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SwingAnimations.b = KeyCombiner.a(-315649115872835855L, 1297011129744490556L, MethodHandles.lookup().lookupClass()).a(29154550466270L);
                        EnumHolder135 = var20 = SwingAnimations.b ^ 16510354854461L;
                        var22Fixall = EnumHolder135 ^ 128660025016982L;
                        var24_2 = EnumHolder135 ^ 105870471121827L;
                        var26_3 = EnumHolder135 ^ 30932344945488L;
                        SwingAnimations.f = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[7];
                        var16_7 = 0;
                        var15_8 = "\u0083\u00ee\u000f\u00can\u00a1\u00fd\u0098\u000f\u00e0\u00cf3\u00d8\u00fdc](\u00b2\u00d5\u0015\u00d9\u0094\u00bdA\u0086\u00a7L\u0012\u00f3\u0092\b\u00dcjd\u0088U1\u00c2\u00cc\u00ee\t\u00ba\u00f70\u00e8\u00ef\u00da\u0087\u00d4\u00b8\u00aa\u00fek\u00a2\nm\u00958P\u00ad\u00ff$\u009fF\u00d8\u0083\u00be\u0003\u00f8\u0097\u0005\u00b8\u00d6\u00a0\u00aa(\u00f0r \u00a0\u00b1\u00d1\u0093\u00bd\u008a\u00e0\u00f5\u00d9!O\u00a0\u00e9\u00c0ch\u008a\u001e&\u0007\u008a\u00b1\u001dJ\u00ab\u00d0BAe\u001a.\u0085zK\u00de\u0010\u00b1=\u00da-\u00c3\u00c2\u00cd\u00f8.&^j\u00bf\u0013\u00f1S\u0010\u00bc\u00fe\u00c2h\u0083y\u00acV\u00f4\u00e7\u00ec\u00bf\u00ff\u00de\u0094\u00ed";
                        var17_9 = "\u0083\u00ee\u000f\u00can\u00a1\u00fd\u0098\u000f\u00e0\u00cf3\u00d8\u00fdc](\u00b2\u00d5\u0015\u00d9\u0094\u00bdA\u0086\u00a7L\u0012\u00f3\u0092\b\u00dcjd\u0088U1\u00c2\u00cc\u00ee\t\u00ba\u00f70\u00e8\u00ef\u00da\u0087\u00d4\u00b8\u00aa\u00fek\u00a2\nm\u00958P\u00ad\u00ff$\u009fF\u00d8\u0083\u00be\u0003\u00f8\u0097\u0005\u00b8\u00d6\u00a0\u00aa(\u00f0r \u00a0\u00b1\u00d1\u0093\u00bd\u008a\u00e0\u00f5\u00d9!O\u00a0\u00e9\u00c0ch\u008a\u001e&\u0007\u008a\u00b1\u001dJ\u00ab\u00d0BAe\u001a.\u0085zK\u00de\u0010\u00b1=\u00da-\u00c3\u00c2\u00cd\u00f8.&^j\u00bf\u0013\u00f1S\u0010\u00bc\u00fe\u00c2h\u0083y\u00acV\u00f4\u00e7\u00ec\u00bf\u00ff\u00de\u0094\u00ed".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = SwingAnimations.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "s#\u00cf\u00a7#\u00fb\u0083p\u0097;\u00ed\u00d3\f\u00f1\u008a\u00c1 M\u00eb\u00d0\b\u00f4C\u0007\u0092\u00e7\u00bf\u008eb\u0095\u00e0(\u00d3#\u00f5}\u00b4O\u0010\u0016\u00c2\u00ac\u0006\u0082\u00aa8\u0092Yt";
                            var17_9 = "s#\u00cf\u00a7#\u00fb\u0083p\u0097;\u00ed\u00d3\f\u00f1\u008a\u00c1 M\u00eb\u00d0\b\u00f4C\u0007\u0092\u00e7\u00bf\u008eb\u0095\u00e0(\u00d3#\u00f5}\u00b4O\u0010\u0016\u00c2\u00ac\u0006\u0082\u00aa8\u0092Yt".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = SwingAnimations.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                SwingAnimations.d = var18_6;
                SwingAnimations.e = new String[7];
                SwingAnimations.k = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[5];
                var3_16 = 0;
                var4_17 = "A\u0089\u000e\u0092\u00bb\u00b1H}X\u0080\r\u00cb\u00d6Z\u00a5\u00a2\u0090\u00c9\u00bdM\u0012\u00eb\u0004\u00df";
                var5_18 = "A\u0089\u000e\u0092\u00bb\u00b1H}X\u0080\r\u00cb\u00d6Z\u00a5\u00a2\u0090\u00c9\u00bdM\u0012\u00eb\u0004\u00df".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = ":\u00eb\u00b8e0V\u00caM\u00bc\u00f9\u00e4OG\u00da\u00b3\u0083";
                    var5_18 = ":\u00eb\u00b8e0V\u00caM\u00bc\u00f9\u00e4OG\u00da\u00b3\u0083".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        SwingAnimations.g = var6_15;
        SwingAnimations.i = new Integer[5];
        var28_23 = new KProperty[WatermarkWidget];
        4408188740208797613L ^ var20;
        8048227416130122797L ^ var20;
        var28_23[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(SwingAnimations.class, "mode", "getMode()Lsu/catlean/EnumHolder32;", 0));
        8187350819126658622L ^ var20;
        4413602532711739542L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(SwingAnimations.class, "speed", "getSpeed()I", 0));
        SwingAnimations.T = var28_23;
        SwingAnimations.L = new SwingAnimations(var26_3);
        4128295315948536054L ^ var20;
        6270903811400392163L ^ var20;
        SwingAnimations.W = SettingFactory.M((ModuleApi)SwingAnimations.L, "mode", EnumHolder32.Default, null, null, 12, null, var24_2);
        7832748807757968356L ^ var20;
        8504660540539941089L ^ var20;
        4741158702049052290L ^ var20;
        5890075202773626955L ^ var20;
        SwingAnimations.q = SettingFactory.o(SwingAnimations.L, "speed", 12, new IntRange(0, 64), var22Fixall, null, null, 24, null);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E5D;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SwingAnimations", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            SwingAnimations.e[n11] = SwingAnimations.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SwingAnimations.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/SwingAnimations" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2AF5;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SwingAnimations", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SwingAnimations.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SwingAnimations.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/SwingAnimations" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SwingAnimations.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SwingAnimations.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

