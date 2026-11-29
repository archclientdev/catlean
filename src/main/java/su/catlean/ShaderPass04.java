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

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ShaderPass04
implements DynamicUniformStorage.Uploadable {
    private final float z;
    private final float d;
    @NotNull
    private final Color f;
    private final float t;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public ShaderPass04(float halfTexelSizeX, float halfTexelSizeY, @NotNull Color color, long a10, float lineWidth) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ShaderPass04.a("f", (int)8077, (long)(0x7FCE6AE6AC9973C8L ^ a10))));
        this.z = halfTexelSizeX;
        this.d = halfTexelSizeY;
        this.f = color;
        this.t = lineWidth;
    }

    public final float m() {
        return this.z;
    }

    public final float C() {
        return this.d;
    }

    @NotNull
    public final Color R() {
        return this.f;
    }

    public final float k() {
        return this.t;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = a ^ 0x2DE740DE4EEFL;
        long l12 = l11 ^ 0x4FBF943FA53CL;
        long l13 = l11 ^ 0x3C8D9F67D9BCL;
        long l14 = l11 ^ 0x363298472F97L;
        long l15 = l11 ^ 0x3C82CF2AB52EL;
        long cfr_ignored_0 = 0x4C5777DDB2361346L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.z, this.d).putVec4(RenderUtil.E.H(this.f, l14), RenderUtil.E.L(l15, this.f), RenderUtil.E.M(l12, this.f), RenderUtil.E.D(l13, this.f)).putFloat(this.t);
    }

    public final float o() {
        return this.z;
    }

    public final float h() {
        return this.d;
    }

    @NotNull
    public final Color K() {
        return this.f;
    }

    public final float c() {
        return this.t;
    }

    @NotNull
    public final ShaderPass04 O(float halfTexelSizeX, float halfTexelSizeY, @NotNull Color color, long a10, float lineWidth) {
        long l10 = (a10 = a ^ a10) ^ 0x33A5DDAE1EE2L;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ShaderPass04.a("f", (int)5811, (long)(0x2E21779E84657578L ^ a10))));
        return new ShaderPass04(halfTexelSizeX, halfTexelSizeY, color, l10, lineWidth);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ShaderPass04 j(ShaderPass04 var0, float var1Fixall, float var2_2, Color var3_3, float var4_4, int var5_5, Object var6_6, long var7_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var9_8 = (var7_7 = ShaderPass04.a ^ var7_7) ^ 78261347690560L;
                                var11_9 = ReflectionInterop.a("A", (long)3459517010381594168L, (long)var7_7);
                                try {
                                    EnumHolder135 = var5_5 & 1;
                                    if (var11_9 == null) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.z;
                            }
                            EnumHolder135 = var5_5 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var7_7 >= 0L) {
                                if (ShaderManager == null) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.d;
                    }
                    EnumHolder135 = var5_5 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var3_3 = var0.f;
            }
            EnumHolder135 = var5_5 & ShaderPass04.b("b", (int)29875, (long)(754805395933978562L ^ var7_7));
        }
        if (EnumHolder135 != 0) {
            var4_4 = var0.t;
        }
        return var0.O(var1Fixall, var2_2, var3_3, var9_8, var4_4);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2AFA071E03DCL;
        float f10 = this.t;
        Color color = this.f;
        float f11 = this.d;
        float f12 = this.z;
        long cfr_ignored_0 = 0x1A2C7B0BB99B7D2FL ^ l10;
        long cfr_ignoredFixall = 0x44AEBFEAE882FFDAL ^ l10;
        long cfr_ignored_2 = 0x49A8B2F37B690EF7L ^ l10;
        long cfr_ignored_3 = 0x35A74F39CB8E737AL ^ l10;
        return "UniformData(halfTexelSizeX=" + f12 + ", halfTexelSizeY=" + f11 + ", color=" + color + ", lineWidth=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x6C5B4A8D5180L;
        int n10 = Float.hashCode(this.z);
        long cfr_ignored_0 = 0x67F4D65C25D19AEAL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.d);
        long cfr_ignoredFixall = 0x389BA4BF91ACBDC6L ^ l10;
        n10 = n10 * 31 + this.f.hashCode();
        long cfr_ignored_2 = 0x389BA4BF91ACBDC6L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.t);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block34: {
            block35: {
                CallSite callSite;
                block32: {
                    ShaderPass04 fm2;
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = a ^ 0x784CD2C1D1BDL;
                                                        callSite = ReflectionInterop.a("A", (long)4705696963527061367L, (long)l10);
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (callSite == null) break block24;
                                                                if (object != other) break block25;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            return true;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    object = other;
                                                }
                                                try {
                                                    try {
                                                        if (callSite == null) break block26;
                                                        if (object instanceof ShaderPass04) break block27;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    return false;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            object = other;
                                        }
                                        fm2 = (ShaderPass04)object;
                                        try {
                                            try {
                                                n10 = Float.compare(this.z, fm2.z);
                                                if (callSite == null) break block28;
                                                if (n10 == 0) break block29;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return false;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    n10 = Float.compare(this.d, fm2.d);
                                }
                                try {
                                    try {
                                        if (callSite == null) break block30;
                                        if (n10 == 0) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n10 = Intrinsics.areEqual(this.f, fm2.f) ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite == null) break block32;
                                if (n10 != 0) break block33;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = Float.compare(this.t, fm2.t);
                }
                try {
                    try {
                        if (callSite == null) break block34;
                        if (n10 == 0) break block35;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ShaderPass04.a = KeyCombiner.a(7448802433471271911L, 4875203523872551959L, MethodHandles.lookup().lookupClass()).a(4277480229231L);
                        ShaderPass04.e = new HashMap<K, V>(13);
                        var11 = ShaderPass04.a ^ 87213236539458L;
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
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "\u00f0\u0013Y\u00e8\u00c3\u00a3?\u00d3v\u009d\u009b\u001e\u00e1\u00f0\u0090{\u0090\u00f2\u0013~_\u00c8-o\u008a\u00bc359\u00caP\u00bap\u00d8:\u00a8\u00e3\u00b1=]\u0014Y\u00c3\u00035\u00ef\u00db\u0014\u0098}\u00e8ut\u0089\u0018\u00b3 ZO\u000f\u00bf\u00b3&\u0081\u0082\u00840\r\u00a2\u00b2\u0017\u00edG\u00f1\u00a8\u00bbb\u0087\u00fd\u00de\u00de\u00b2\u00ba@9)\u00cc\u00d2\u00b1\u0010\u0002*L\u00d4\u00d0\u00a4\u00cc*O59\u00a1(\u008al\u0004\u0010zpB%T\u0089\u00e2\u0013I\u00cd\u008fd \u00ce\u001c\u00c2\u0010\u0098\u00cf\u00c4D\u00b1\u00f7\u00bf\u0010f\u00c8,](\u00a1\u0012\u00b0";
                        var19_6 = "\u00f0\u0013Y\u00e8\u00c3\u00a3?\u00d3v\u009d\u009b\u001e\u00e1\u00f0\u0090{\u0090\u00f2\u0013~_\u00c8-o\u008a\u00bc359\u00caP\u00bap\u00d8:\u00a8\u00e3\u00b1=]\u0014Y\u00c3\u00035\u00ef\u00db\u0014\u0098}\u00e8ut\u0089\u0018\u00b3 ZO\u000f\u00bf\u00b3&\u0081\u0082\u00840\r\u00a2\u00b2\u0017\u00edG\u00f1\u00a8\u00bbb\u0087\u00fd\u00de\u00de\u00b2\u00ba@9)\u00cc\u00d2\u00b1\u0010\u0002*L\u00d4\u00d0\u00a4\u00cc*O59\u00a1(\u008al\u0004\u0010zpB%T\u0089\u00e2\u0013I\u00cd\u008fd \u00ce\u001c\u00c2\u0010\u0098\u00cf\u00c4D\u00b1\u00f7\u00bf\u0010f\u00c8,](\u00a1\u0012\u00b0".length();
                        var16_7 = 56;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ShaderPass04.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\b\u0087\u00dbw\u0010\u00e3\u008f2\u0017fz\u0088\u00d3\u00c8c`\u00f4\u00b6\u0098\u00a1\u0011\u0015\u00a7\u008f\u009b2\u0080\u00b1\u00d5\u00180\u0017c\r\u000bp;A\u00dfM \u000f\u00fc\u00e2\u00bf\u00d6\u008a\u00da\u00fc,\u0092\u00f6Ca\u00e3R\u00c9\u0085\u00ab\u008ff\u00c7\t\u00bb\u00c6y\u00cc\u009aj\u0006\u00f6\u007f\u00aa";
                            var19_6 = "\b\u0087\u00dbw\u0010\u00e3\u008f2\u0017fz\u0088\u00d3\u00c8c`\u00f4\u00b6\u0098\u00a1\u0011\u0015\u00a7\u008f\u009b2\u0080\u00b1\u00d5\u00180\u0017c\r\u000bp;A\u00dfM \u000f\u00fc\u00e2\u00bf\u00d6\u008a\u00da\u00fc,\u0092\u00f6Ca\u00e3R\u00c9\u0085\u00ab\u008ff\u00c7\t\u00bb\u00c6y\u00cc\u009aj\u0006\u00f6\u007f\u00aa".length();
                            var16_7 = 40;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ShaderPass04.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                ShaderPass04.b = var20_3;
                ShaderPass04.c = new String[7];
                ShaderPass04.i = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00fa\u007f[\u00f1\u001a\u00e9\u00e8\u009e\u00aa\u001eiA\u0006\u0013\u009ft\u00c0e\u00c1\u00e7eCt\u00a8";
                var5_15 = "\u00fa\u007f[\u00f1\u001a\u00e9\u00e8\u009e\u00aa\u001eiA\u0006\u0013\u009ft\u00c0e\u00c1\u00e7eCt\u00a8".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ShaderPass04.g = var6_12;
        ShaderPass04.h = new Integer[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6B7B;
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
                throw new RuntimeException("su/catlean/ShaderPass04", exception);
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
            ShaderPass04.c[n11] = ShaderPass04.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderPass04.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1AE8;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ShaderPass04", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShaderPass04.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ShaderPass04.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderPass04.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShaderPass04.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

