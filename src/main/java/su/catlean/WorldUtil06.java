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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

final class WorldUtil06 {
    @NotNull
    private final BlockPos S;
    private final float d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;

    public WorldUtil06(@NotNull BlockPos blockPos, long a10, float damage) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(blockPos, (String)((Object)WorldUtil06.a("f", (int)25625, (long)(0x5472770D6682A46FL ^ a10))));
        this.S = blockPos;
        this.d = damage;
    }

    @NotNull
    public final BlockPos h() {
        return this.S;
    }

    public final float E() {
        return this.d;
    }

    @NotNull
    public final BlockPos k() {
        return this.S;
    }

    public final float l() {
        return this.d;
    }

    @NotNull
    public final WorldUtil06 h(@NotNull BlockPos blockPos, long a10, short a11, float damage) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x18E8AD04BC5EL;
        Intrinsics.checkNotNullParameter(blockPos, (String)((Object)WorldUtil06.a("f", (int)1843, (long)(0x5A647B9A81C4CE4FL ^ l10))));
        return new WorldUtil06(blockPos, l11, damage);
    }

    public static WorldUtil06 J(WorldUtil06 n02, BlockPos blockPos, float f10, int n10, Object object, long l10) {
        int n11;
        int n12;
        long l11;
        block3: {
            block4: {
                long l12 = (l10 = a ^ l10) ^ 0x24DD57D15E10L;
                l11 = l12 >>> 16;
                n12 = (int)(l12 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-1300809654799867049L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                blockPos = n02.S;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            f10 = n02.d;
        }
        return n02.h(blockPos, l11, (short)n12, f10);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5CBDE77185C8L;
        long cfr_ignored_0 = 0x69653F4C1AD53DL ^ l10;
        long cfr_ignoredFixall = 0x3DE1947F12A8B739L ^ l10;
        return "BreakData(blockPos=" + this.S + ", damage=" + this.d + ")";
    }

    public int hashCode() {
        int n10;
        block4: {
            boolean bl2;
            long l10;
            block6: {
                block5: {
                    l10 = a ^ 0x5DDB26BE7E5CL;
                    int n11 = this.S.hashCode();
                    boolean bl3 = false;
                    n11 = n11 * (int)f + Float.hashCode(this.d);
                    try {
                        try {
                            n10 = n11;
                            if ("[I@b8e246c" != null) break block4;
                            if (!bl3) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-3864241092140644856L, (long)l10);
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block22: {
            block23: {
                boolean bl2;
                block20: {
                    WorldUtil06 n02;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x9D9DBD7C0F9L;
                                        bl2 = true;
                                        try {
                                            try {
                                                object = this;
                                                if (!bl2) break block16;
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
                                        if (!bl2) break block18;
                                        if (object instanceof WorldUtil06) break block19;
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
                        n02 = (WorldUtil06)object;
                        try {
                            try {
                                n10 = Intrinsics.areEqual(this.S, n02.S);
                                if (!bl2) break block20;
                                if (n10 != 0) break block21;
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
                    n10 = Float.compare(this.d, n02.d);
                }
                try {
                    try {
                        if (!bl2) break block22;
                        if (n10 == 0) break block23;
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
        block14: {
            block13: {
                block12: {
                    WorldUtil06.a = KeyCombiner.a(7159831975796390681L, 2738721351465930234L, MethodHandles.lookup().lookupClass()).a(103026715257155L);
                    WorldUtil06.e = new HashMap<K, V>(13);
                    var5 = WorldUtil06.a ^ 137069947309300L;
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
                    var14_3 = new String[4];
                    var12_4 = 0;
                    var11_5 = "\u008e\u009d\u00f7\u00fe[\u00da\u00bc\u0017\u008b\u000bB\u00a7\u009f\u00e0z\u001aq\u00a5\u00fbu\u001a\u008d\u00abN\u0002t\u00c2\u00a2!i(\u0089\"\u00c4K\u0099\u00ed\u00d8m\u0089 \u00a9\u00f7\u00bbS\u00b1wE\u0088\u0017\u00c1ng\u00caMSo\u0016\u00da\u00cb\u0098\u00eay\u00ac~\u00b0\u00d8C7-\u008b\b'";
                    var13_6 = "\u008e\u009d\u00f7\u00fe[\u00da\u00bc\u0017\u008b\u000bB\u00a7\u009f\u00e0z\u001aq\u00a5\u00fbu\u001a\u008d\u00abN\u0002t\u00c2\u00a2!i(\u0089\"\u00c4K\u0099\u00ed\u00d8m\u0089 \u00a9\u00f7\u00bbS\u00b1wE\u0088\u0017\u00c1ng\u00caMSo\u0016\u00da\u00cb\u0098\u00eay\u00ac~\u00b0\u00d8C7-\u008b\b'".length();
                    var10_7 = 40;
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
                        var14_3[var12_4++] = WorldUtil06.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00ca\u007f\u000f\u00ef\u0002\u00b0\u00e2L\u0083\u00e1xv\u00b0\u0092\u00cc\u0003\u0080\u00a4\u009e\u0088\u00b7f\u00b7\u00df\u00a8\u00b3j\u00cfUs\u00d3=\u0018\u00aa\u00a1\u00c6\u00bfb\u00ed8\u00dc\u00a3\u00a8\u00d4\u00c9\u0082?\u009as\u00ae\u00e2\u00e0k5\u0003fq";
                        var13_6 = "\u00ca\u007f\u000f\u00ef\u0002\u00b0\u00e2L\u0083\u00e1xv\u00b0\u0092\u00cc\u0003\u0080\u00a4\u009e\u0088\u00b7f\u00b7\u00df\u00a8\u00b3j\u00cfUs\u00d3=\u0018\u00aa\u00a1\u00c6\u00bfb\u00ed8\u00dc\u00a3\u00a8\u00d4\u00c9\u0082?\u009as\u00ae\u00e2\u00e0k5\u0003fq".length();
                        var10_7 = 32;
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
                        var14_3[var12_4++] = WorldUtil06.a(var15_9).intern();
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
            WorldUtil06.b = var14_3;
            WorldUtil06.c = new String[4];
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
        var2_12 = -2080505345176759341L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        WorldUtil06.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4E73;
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
                throw new RuntimeException("su/catlean/WorldUtil06", exception);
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
            WorldUtil06.c[n11] = WorldUtil06.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil06.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil06.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

