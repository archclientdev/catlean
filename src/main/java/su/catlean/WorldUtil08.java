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
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class WorldUtil08 {
    @NotNull
    private final BlockPos Z;
    @NotNull
    private final Direction w;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public WorldUtil08(@NotNull BlockPos position, long a10, @NotNull Direction facing, short a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(position, (String)((Object)WorldUtil08.a("i", (int)26831, (long)(0x2A5DE30DC45A20C6L ^ l10))));
        Intrinsics.checkNotNullParameter(facing, (String)((Object)WorldUtil08.a("i", (int)26259, (long)(0x6F4D04267661AE9CL ^ l10))));
        this.Z = position;
        this.w = facing;
    }

    @NotNull
    public final BlockPos i() {
        return this.Z;
    }

    @NotNull
    public final Direction O() {
        return this.w;
    }

    @NotNull
    public final BlockPos r() {
        return this.Z;
    }

    @NotNull
    public final Direction X() {
        return this.w;
    }

    @NotNull
    public final WorldUtil08 r(char a10, long a11, @NotNull BlockPos position, @NotNull Direction facing) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
        long l11 = l10 ^ 0x18CEBC2F00C6L;
        long l12 = l11 >>> 16;
        int n10 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(position, (String)((Object)WorldUtil08.a("i", (int)5602, (long)(0x7E041FB7EBD6294BL ^ l10))));
        Intrinsics.checkNotNullParameter(facing, (String)((Object)WorldUtil08.a("i", (int)31284, (long)(0x2691F1616AB2C69CL ^ l10))));
        return new WorldUtil08(position, l12, facing, (short)n10);
    }

    public static WorldUtil08 h(WorldUtil08 sv2, BlockPos blockPos, Direction direction, long l10, int n10, Object object) {
        int n11;
        long l11;
        int n12;
        block3: {
            block4: {
                long l12 = (l10 = a ^ l10) ^ 0x662DBF2750L;
                n12 = (int)(l12 >>> 48);
                l11 = l12 << 16 >>> 16;
                CallSite callSite = ReflectionInterop.a("A", (long)5915984670691352893L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                blockPos = sv2.Z;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            direction = sv2.w;
        }
        return sv2.r((char)n12, l11, blockPos, direction);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x371AE82F4B29L;
        long cfr_ignored_0 = 0x27D1715DCE1C0725L ^ l10;
        long cfr_ignoredFixall = 0x1C510587E358C83AL ^ l10;
        return "BlockPosWithFacing(position=" + this.Z + ", facing=" + this.w + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x20B282850830L;
        int n10 = this.Z.hashCode();
        n10 = n10 * (int)e + this.w.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        WorldUtil08 sv2;
        WorldUtil08 sv3;
        block19: {
            block20: {
                Object object;
                int n10;
                block17: {
                    block18: {
                        block15: {
                            block16: {
                                long l10 = a ^ 0xBC1D590819BL;
                                n10 = 0;
                                try {
                                    try {
                                        object = this;
                                        if (n10 != 0) break block15;
                                        if (object != other) break block16;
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
                                if (n10 != 0) break block17;
                                if (object instanceof WorldUtil08) break block18;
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
                sv3 = (WorldUtil08)object;
                try {
                    try {
                        sv2 = this;
                        if (n10 != 0) break block19;
                        if (Intrinsics.areEqual(sv2.Z, sv3.Z)) break block20;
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
            sv2 = this;
        }
        try {
            if (sv2.w != sv3.w) {
                return false;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    WorldUtil08.a = KeyCombiner.a(7820463566611897270L, 738127835331458880L, MethodHandles.lookup().lookupClass()).a(153494540212643L);
                    WorldUtil08.d = new HashMap<K, V>(13);
                    var5 = WorldUtil08.a ^ 66495247866208L;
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
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "\\:\u00e1\u00ff\u00d3I\u00de\u0093\u00af\u00ecbP\u0005\u00db\u0012\u001e \u001e\u00d3\u00ec\u0014\u0090?$ \u00fe\u008cs0B\u00cd\u0019\u008e`mp\u00d7\u0088t%\u0012\u00e2\u009dL\u00ab\u0012\u00c3\u00ee\u00db\u0018%\u009e\u00abI\u00dd\u00a84\u00fd\u00106)\u0093y\u00a5\u00b9\"\u00d8\u0010\u0015h\u00fa\u00fb\u008e\u00bb\u0018\u00e0\u0019\u0086\u00d8\u0016\u00db2\u00d4^R\u00cf!\u0016\u0092\u00ee\u00eaH\u00da\u0083\u00d6\u00d0h\u009a\u00b4";
                    var13_6 = "\\:\u00e1\u00ff\u00d3I\u00de\u0093\u00af\u00ecbP\u0005\u00db\u0012\u001e \u001e\u00d3\u00ec\u0014\u0090?$ \u00fe\u008cs0B\u00cd\u0019\u008e`mp\u00d7\u0088t%\u0012\u00e2\u009dL\u00ab\u0012\u00c3\u00ee\u00db\u0018%\u009e\u00abI\u00dd\u00a84\u00fd\u00106)\u0093y\u00a5\u00b9\"\u00d8\u0010\u0015h\u00fa\u00fb\u008e\u00bb\u0018\u00e0\u0019\u0086\u00d8\u0016\u00db2\u00d4^R\u00cf!\u0016\u0092\u00ee\u00eaH\u00da\u0083\u00d6\u00d0h\u009a\u00b4".length();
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
                        var14_3[var12_4++] = WorldUtil08.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00ba\u00c2\u00b9\u008b\u000b\u00e32U\u00c3\u008f*W\u00ad\u00fe\u00e1.\u00dc=\u0099\u00f6\u00bc\u00dd\u0010\u00da\u001a\u00a1d\u00baEc5\u009a\u001b+N\u00f7\u00ad^r\u0089\u00f2X\u00ca\u0013<i\u00d4g\u00107\u00ca\u008a\u009d\u00df\"\u008d9n\u00d3\u00d2\u0002\u00b7\u00ce \u00b2";
                        var13_6 = "\u00ba\u00c2\u00b9\u008b\u000b\u00e32U\u00c3\u008f*W\u00ad\u00fe\u00e1.\u00dc=\u0099\u00f6\u00bc\u00dd\u0010\u00da\u001a\u00a1d\u00baEc5\u009a\u001b+N\u00f7\u00ad^r\u0089\u00f2X\u00ca\u0013<i\u00d4g\u00107\u00ca\u008a\u009d\u00df\"\u008d9n\u00d3\u00d2\u0002\u00b7\u00ce \u00b2".length();
                        var10_7 = 48;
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
                        var14_3[var12_4++] = WorldUtil08.a(var15_9).intern();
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
            WorldUtil08.b = var14_3;
            WorldUtil08.c = new String[6];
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
        var2_12 = -8085420419360737L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        WorldUtil08.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3CEE;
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
                throw new RuntimeException("su/catlean/WorldUtil08", exception);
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
            WorldUtil08.c[n11] = WorldUtil08.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil08.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil08.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

