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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class WorldUtil02 {
    @NotNull
    private final BlockPos H;
    private int l;
    private boolean G;
    private static String P;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public WorldUtil02(int a10, @NotNull BlockPos pos, int progress, short a11, boolean head, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil02.a("p", (int)12432, (long)(0x416EC97B15EFB559L ^ l10))));
        this.H = pos;
        this.l = progress;
        this.G = head;
    }

    public /* synthetic */ gg(BlockPos blockPos, int n10, boolean bl2, long l10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x3F111DDA3255L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        if ((n11 & WatermarkWidget) != 0) {
            n10 = 0;
        }
        if ((n11 & 4) != 0) {
            bl2 = false;
        }
        this(n12, blockPos, n10, (short)n13, bl2, (short)n14);
    }

    @NotNull
    public final BlockPos W() {
        return this.H;
    }

    public final int Y() {
        return this.l;
    }

    public final void Q(int n10) {
        this.l = n10;
    }

    public final boolean A() {
        return this.G;
    }

    public final void v(boolean bl2) {
        this.G = bl2;
    }

    @NotNull
    public final BlockPos B() {
        return this.H;
    }

    public final int K() {
        return this.l;
    }

    public final boolean E() {
        return this.G;
    }

    @NotNull
    public final WorldUtil02 p(@NotNull BlockPos pos, int progress, long a10, boolean head) {
        long l10 = (a10 = a ^ a10) ^ 0x131771C1F461L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil02.a("p", (int)27544, (long)(0x55BD8F6D9700A1FDL ^ a10))));
        return new WorldUtil02(n10, pos, progress, (short)n11, head, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ WorldUtil02 Z(WorldUtil02 var0, BlockPos var1Fixall, int var2_2, long var3_3, boolean var5_4, int var6_5, Object var7_6) {
        block17: {
            block16: {
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                var8_7 = (var3_3 = WorldUtil02.a ^ var3_3) ^ 107697686647863L;
                                var10_8 = ReflectionInterop.a("A", (long)-6364463605052266931L, (long)var3_3);
                                try {
                                    EnumHolder135 = var6_5 & 1;
                                    if (var10_8 == null) break block12;
                                    if (EnumHolder135 == 0) break block13;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.H;
                            }
                            EnumHolder135 = var6_5 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var10_8;
                            if (var3_3 > 0L) {
                                if (ShaderManager == null) break block14;
                                if (EnumHolder135 == 0) break block15;
                            }
                            ** GOTO lbl35
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.l;
                    }
                    EnumHolder135 = var6_5 & 4;
                }
                try {
                    try {
                        ShaderManager = var10_8;
lbl35:
                        // WatermarkWidget sources

                        if (ShaderManager == null) break block16;
                        if (EnumHolder135 == 0) break block17;
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.G;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            var5_4 = EnumHolder135;
        }
        try {
            EnumHolder137 = var0.p(var1Fixall, var2_2, var8_7, var5_4);
            if (var3_3 > 0L && ReflectionInterop.a("A", (long)-6412019592780406167L, (long)var3_3) == null) {
                ReflectionInterop.a("A", "yQpkfb", (long)-6384626164428207102L, (long)var3_3);
            }
        }
        catch (NumberFormatException ReflectionUtil157) {
            throw new NumberFormatException();
        }
        return EnumHolder137;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5D8DF6F45397L;
        boolean bl2 = this.G;
        int n10 = this.l;
        BlockPos blockPos = this.H;
        long cfr_ignored_0 = 0x38DEAF24C7C49C5FL ^ l10;
        long cfr_ignoredFixall = 0xAA6232C359F6910L ^ l10;
        long cfr_ignored_2 = 0x3645DD4D09732A38L ^ l10;
        return "BreakingPos(pos=" + blockPos + ", progress=" + n10 + ", head=" + bl2 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x5C6ACB2F5ED0L;
        int n11 = this.H.hashCode();
        String string = "gSun7";
        long cfr_ignored_0 = 0x3550515977C35325L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.l);
        long cfr_ignoredFixall = 0x7750F80755317E53L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.G);
        try {
            n10 = n11;
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-2002696475695569009L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block29: {
            int n11;
            block27: {
                WorldUtil02 gg2;
                String string;
                block28: {
                    block25: {
                        block26: {
                            Object object;
                            block23: {
                                block24: {
                                    block21: {
                                        block22: {
                                            long l10 = a ^ 0x3B7D786653E5L;
                                            string = "gSun7";
                                            try {
                                                try {
                                                    object = this;
                                                    if (string == null) break block21;
                                                    if (object != other) break block22;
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
                                            if (string == null) break block23;
                                            if (object instanceof WorldUtil02) break block24;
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
                            gg2 = (WorldUtil02)object;
                            try {
                                try {
                                    n10 = Intrinsics.areEqual(this.H, gg2.H);
                                    if (string == null) break block25;
                                    if (n10 != 0) break block26;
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
                        n10 = this.l;
                    }
                    try {
                        try {
                            n11 = gg2.l;
                            if (string == null) break block27;
                            if (n10 == n11) break block28;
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
                try {
                    n10 = this.G ? 1 : 0;
                    if (string == null) break block29;
                    n11 = gg2.G ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != n11) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    public static void w(String string) {
        P = string;
    }

    public static String r() {
        return P;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        WorldUtil02.a = KeyCombiner.a(4416293414622434141L, 5888023840083342886L, MethodHandles.lookup().lookupClass()).a(234137469702122L);
                        var20 = WorldUtil02.a ^ 44802497469019L;
                        WorldUtil02.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", "gSun7", (long)-2296176156051125435L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u00e7\u00db\u00f7\u00c2\u0080&\u00be\u00eeX\u0086\u0005ZE\u00d4QO\u00a9\u00eeOow\u00d6\u0098Q\u0010K\u0013?\u00f3w\u00fc98L\u0091d\u008en\u008f\u00adv\u0010\u00dc\u000f\u00110\u00bbXZ\u00ddF\u00a0A\u0016\u00af,\u00c8\u00de";
                        var17_6 = "\u00e7\u00db\u00f7\u00c2\u0080&\u00be\u00eeX\u0086\u0005ZE\u00d4QO\u00a9\u00eeOow\u00d6\u0098Q\u0010K\u0013?\u00f3w\u00fc98L\u0091d\u008en\u008f\u00adv\u0010\u00dc\u000f\u00110\u00bbXZ\u00ddF\u00a0A\u0016\u00af,\u00c8\u00de".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = WorldUtil02.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00e0\u001c\u009e\u00e7)^t\u00ac\u0095\u0089\u009a\u00e6\u00d6\u00f5\u00d0\u00114[\b\u00ad8:\u00beX1ZS\u00d9\u008d\u00fa\u0088\u00a6\u0010\u00b2\u0095\u000bK\u0088\u00a39\u008fG6s\\\u00e1s@\u000e";
                            var17_6 = "\u00e0\u001c\u009e\u00e7)^t\u00ac\u0095\u0089\u009a\u00e6\u00d6\u00f5\u00d0\u00114[\b\u00ad8:\u00beX1ZS\u00d9\u008d\u00fa\u0088\u00a6\u0010\u00b2\u0095\u000bK\u0088\u00a39\u008fG6s\\\u00e1s@\u000e".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = WorldUtil02.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                WorldUtil02.b = var18_3;
                WorldUtil02.c = new String[5];
                WorldUtil02.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u0086l\u00c2W\u001a\u00e4G\u00e7\u0092\u008c\u0098\u009c\u00f3\u009b\u00c0\u00ed";
                var5_15 = "\u0086l\u00c2W\u001a\u00e4G\u00e7\u0092\u008c\u0098\u009c\u00f3\u009b\u00c0\u00ed".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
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
        WorldUtil02.e = var6_12;
        WorldUtil02.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x434A;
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
                throw new RuntimeException("su/catlean/WorldUtil02", exception);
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
            WorldUtil02.c[n11] = WorldUtil02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5B89;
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
                throw new RuntimeException("su/catlean/WorldUtil02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WorldUtil02.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WorldUtil02.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WorldUtil02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

