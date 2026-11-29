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
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil124 {
    @NotNull
    private final Identifier x;
    @NotNull
    private final Matrix3x2f T;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ReflectionUtil124(@NotNull Identifier texture, long a10, @NotNull Matrix3x2f matrix) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(texture, (String)((Object)ReflectionUtil124.a("c", (int)9714, (long)(0x5E7A6F777049EF53L ^ a10))));
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)ReflectionUtil124.a("c", (int)255, (long)(0x5A465F8EA8C4CA5FL ^ a10))));
        this.x = texture;
        this.T = matrix;
    }

    @NotNull
    public final Identifier q() {
        return this.x;
    }

    @NotNull
    public final Matrix3x2f N() {
        return this.T;
    }

    @NotNull
    public final Identifier K() {
        return this.x;
    }

    @NotNull
    public final Matrix3x2f X() {
        return this.T;
    }

    @NotNull
    public final ReflectionUtil124 H(long a10, @NotNull Identifier texture, @NotNull Matrix3x2f matrix) {
        long l10 = (a10 = a ^ a10) ^ 0x7A38A976DDAFL;
        Intrinsics.checkNotNullParameter(texture, (String)((Object)ReflectionUtil124.a("c", (int)21355, (long)(0x1E40517DAB10857AL ^ a10))));
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)ReflectionUtil124.a("c", (int)19613, (long)(0x5DD4AE0543619A8EL ^ a10))));
        return new ReflectionUtil124(texture, l10, matrix);
    }

    public static /* synthetic */ ReflectionUtil124 M(ReflectionUtil124 r92, Identifier identifier, Matrix3x2f matrix3x2f, long l10, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x513DBA4A59FCL;
                CallSite callSite = ReflectionInterop.a("A", (long)-1113416148263356874L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                identifier = r92.x;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            matrix3x2f = r92.T;
        }
        return r92.H(l11, identifier, matrix3x2f);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x149D73F53D5EL;
        long cfr_ignored_0 = 0x543FDD6094840C25L ^ l10;
        long cfr_ignoredFixall = 0xF713FD87893CD30L ^ l10;
        return "BatchKey(texture=" + this.x + ", matrix=" + this.T + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x803EA6C9117L;
        int n10 = this.x.hashCode();
        n10 = n10 * (int)e + this.T.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                String string;
                block20: {
                    ReflectionUtil124 r92;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x4DA16DD6E9A2L;
                                        string = "[Lsu.catlean.ModuleBase;@76437e9b";
                                        try {
                                            try {
                                                object = this;
                                                if (string == null) break block16;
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
                                        if (string == null) break block18;
                                        if (object instanceof ReflectionUtil124) break block19;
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
                        r92 = (ReflectionUtil124)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.x, r92.x);
                                if (string == null) break block20;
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
                    bl2 = Intrinsics.areEqual(this.T, r92.T);
                }
                try {
                    try {
                        if (string == null) break block22;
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
                    ReflectionUtil124.a = KeyCombiner.a(8191412126880213925L, 3072806150023662858L, MethodHandles.lookup().lookupClass()).a(198572008848325L);
                    ReflectionUtil124.d = new HashMap<K, V>(13);
                    var5 = ReflectionUtil124.a ^ 56115522098869L;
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
                    var11_5 = "\u00803\u0094\u0096j\u00f6\u00c7\u00c4\u00db\u00f2|<\u00b5\u00c2\u00c1\u00c0\u00a9G\u00bf'>\u00fa\u001a\u00de\u00db\u001fNC\u00e0\u00f9$a\u00d5\u00bee\u00c5\u0098M\u00d5-\u0010\u00f2>\u00ce\u001c\u008b\u00bf\u00ce$N\u00ef\fM\u001b\u00ae\u0018\u0092\u0018\u0089>\u00020\u00bfV\u0016\u00ebD\u001b\u00b03\u00b8\u0006\u00f0\u0080.\b\u0019\u009bV\u00d7k\b\u00108\u0099\u00f6\u00edg\u0080\u00f8\u00b8Q\u001e\u00a7\u00a70\u0088C\u00e3";
                    var13_6 = "\u00803\u0094\u0096j\u00f6\u00c7\u00c4\u00db\u00f2|<\u00b5\u00c2\u00c1\u00c0\u00a9G\u00bf'>\u00fa\u001a\u00de\u00db\u001fNC\u00e0\u00f9$a\u00d5\u00bee\u00c5\u0098M\u00d5-\u0010\u00f2>\u00ce\u001c\u008b\u00bf\u00ce$N\u00ef\fM\u001b\u00ae\u0018\u0092\u0018\u0089>\u00020\u00bfV\u0016\u00ebD\u001b\u00b03\u00b8\u0006\u00f0\u0080.\b\u0019\u009bV\u00d7k\b\u00108\u0099\u00f6\u00edg\u0080\u00f8\u00b8Q\u001e\u00a7\u00a70\u0088C\u00e3".length();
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
                        var14_3[var12_4++] = ReflectionUtil124.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "n\u00be\u00e6\u0017\u0006\u0090+B\u00d2\u00e4\u00cd\u00d3B\u008e\u00b4\u0013\u0010\u00a0\u00cf\u00d7\u00eb\u00c31\u00bf\u001fh\u0016UM~A\u009e\u00ff";
                        var13_6 = "n\u00be\u00e6\u0017\u0006\u0090+B\u00d2\u00e4\u00cd\u00d3B\u008e\u00b4\u0013\u0010\u00a0\u00cf\u00d7\u00eb\u00c31\u00bf\u001fh\u0016UM~A\u009e\u00ff".length();
                        var10_7 = 16;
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
                        var14_3[var12_4++] = ReflectionUtil124.a(var15_9).intern();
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
            ReflectionUtil124.b = var14_3;
            ReflectionUtil124.c = new String[6];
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
        var2_12 = 6448437661372620606L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil124.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3F70;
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
                throw new RuntimeException("su/catlean/ReflectionUtil124", exception);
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
            ReflectionUtil124.c[n11] = ReflectionUtil124.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil124.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil124" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil124.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

