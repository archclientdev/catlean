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
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class RenderUtil10
implements DynamicUniformStorage.Uploadable {
    @NotNull
    private final Matrix4f i;
    @Nullable
    private final Matrix4f I;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public RenderUtil10(int a10, int a11, @NotNull Matrix4f projection, int a12, @Nullable Matrix4f view) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(projection, (String)((Object)RenderUtil10.a("g", (int)13974, (long)(0x78D1038E6CE2CE84L ^ l10))));
        this.i = projection;
        this.I = view;
    }

    @NotNull
    public final Matrix4f Z() {
        return this.i;
    }

    @Nullable
    public final Matrix4f b() {
        return this.I;
    }

    public void write(@NotNull ByteBuffer buffer) {
        Matrix4f matrix4f;
        Std140Builder std140Builder;
        block4: {
            Matrix4f matrix4f2;
            block5: {
                long l10 = a ^ 0x26376A19C55BL;
                CallSite callSite = ReflectionInterop.a("A", (long)-9140712372628951265L, (long)l10);
                long cfr_ignored_0 = 0x6D0AB3657C3B13AAL ^ l10;
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                CallSite callSite2 = callSite;
                try {
                    try {
                        std140Builder = Std140Builder.intoBuffer((ByteBuffer)buffer).putMat4f((Matrix4fc)this.i);
                        matrix4f = this.I;
                        if (callSite2 == null) break block4;
                        matrix4f2 = matrix4f;
                        if (matrix4f != null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    matrix4f2 = new Matrix4f();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            matrix4f = (Matrix4fc)matrix4f2;
        }
        std140Builder.putMat4f((Matrix4fc)matrix4f);
    }

    @NotNull
    public final Matrix4f C() {
        return this.i;
    }

    @Nullable
    public final Matrix4f u() {
        return this.I;
    }

    @NotNull
    public final RenderUtil10 N(long a10, @NotNull Matrix4f projection, @Nullable Matrix4f view) {
        long l10 = (a10 = a ^ a10) ^ 0x21D3A25835F0L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(projection, (String)((Object)RenderUtil10.a("g", (int)9195, (long)(0x5F6D8691CCC7ABEEL ^ a10))));
        return new RenderUtil10(n10, n11, projection, n12, view);
    }

    public static RenderUtil10 j(RenderUtil10 ze2, Matrix4f matrix4f, Matrix4f matrix4f2, int n10, Object object, long l10) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x4974DAB7B324L;
                CallSite callSite = ReflectionInterop.a("A", (long)-4099433907597694687L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                matrix4f = ze2.i;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            matrix4f2 = ze2.I;
        }
        return ze2.N(l11, matrix4f, matrix4f2);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5D0BA8ED5C82L;
        long cfr_ignored_0 = 0x6B79DC56D0DC9DF4L ^ l10;
        long cfr_ignoredFixall = 0x39DD631EFA5402ADL ^ l10;
        return "UniformData(projection=" + this.i + ", view=" + this.I + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        block6: {
            Matrix4f matrix4f;
            block4: {
                block5: {
                    long l10 = a ^ 0x3AB2E6424070L;
                    n12 = this.i.hashCode();
                    CallSite callSite = ReflectionInterop.a("A", (long)292371151424154164L, (long)l10);
                    try {
                        try {
                            n11 = n12 * (int)e;
                            matrix4f = this.I;
                            if (callSite == null) break block4;
                            if (matrix4f != null) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                matrix4f = this.I;
            }
            n10 = matrix4f.hashCode();
        }
        n12 = n11 + n10;
        return n12;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    RenderUtil10 ze2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0xBF796A58911L;
                                        callSite = ReflectionInterop.a("A", (long)-3643544837999647915L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite == null) break block16;
                                                if (object != other) break block17;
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
                                        if (callSite == null) break block18;
                                        if (object instanceof RenderUtil10) break block19;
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
                        ze2 = (RenderUtil10)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.i, ze2.i);
                                if (callSite == null) break block20;
                                if (bl2) break block21;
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
                    bl2 = Intrinsics.areEqual(this.I, ze2.I);
                }
                try {
                    try {
                        if (callSite == null) break block22;
                        if (bl2) break block23;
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
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    RenderUtil10.a = KeyCombiner.a(7067516637807624763L, 4745707637345657229L, MethodHandles.lookup().lookupClass()).a(249674065957934L);
                    RenderUtil10.d = new HashMap<K, V>(13);
                    var5 = RenderUtil10.a ^ 51459561070933L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[5];
                    var12_4 = 0;
                    var11_5 = "E\u0011\u0090\u00f1Ao\u009f\u00af)Y!l\u00bf\u001a\u0013\u00cf \u00c9\u0089f\u00d5\u008aT\u00c5\u00813\u0005\u0018eo\u00f8\u00a07cgG\u0088\u0094\u0003\u00c0K\u00161\u009eg\u00bf\u0084g\u0084\u0018\u00f0\u00e12\u00b1\u00a6T\u0000Y\u0099\u00ae:\t\u00b0\u00a5\u00c6\u0088o\u00a2\u00a5S\u009b\u0084\u0099\u00a0";
                    var13_6 = "E\u0011\u0090\u00f1Ao\u009f\u00af)Y!l\u00bf\u001a\u0013\u00cf \u00c9\u0089f\u00d5\u008aT\u00c5\u00813\u0005\u0018eo\u00f8\u00a07cgG\u0088\u0094\u0003\u00c0K\u00161\u009eg\u00bf\u0084g\u0084\u0018\u00f0\u00e12\u00b1\u00a6T\u0000Y\u0099\u00ae:\t\u00b0\u00a5\u00c6\u0088o\u00a2\u00a5S\u009b\u0084\u0099\u00a0".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = RenderUtil10.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u0080\u008e7\u00ff\u00d5{\u00f8\u00bfop\u00ddI\u00a0}\u009d\u00b7\u00a9!\nY%\u0017\u001d\u0015\u00b7'\u00f9\u00ec\u0099Ps#\u00a5\u0011\u00d8$\u008d?\u00b63\u0010A\u00b0\u00fb\u0001\u00ff\u00a7\u00bcrg\u00b9*\u00e2\u0099M\u0096\u0098";
                        var13_6 = "\u0080\u008e7\u00ff\u00d5{\u00f8\u00bfop\u00ddI\u00a0}\u009d\u00b7\u00a9!\nY%\u0017\u001d\u0015\u00b7'\u00f9\u00ec\u0099Ps#\u00a5\u0011\u00d8$\u008d?\u00b63\u0010A\u00b0\u00fb\u0001\u00ff\u00a7\u00bcrg\u00b9*\u00e2\u0099M\u0096\u0098".length();
                        var10_7 = 40;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = RenderUtil10.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            RenderUtil10.b = var14_3;
            RenderUtil10.c = new String[5];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -8820811504499301953L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        RenderUtil10.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3846;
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
                throw new RuntimeException("su/catlean/RenderUtil10", exception);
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
            RenderUtil10.c[n11] = RenderUtil10.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderUtil10.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderUtil10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderUtil10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

