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
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil58 {
    @NotNull
    private final Direction v;
    @NotNull
    private final Vec3d x;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ReflectionUtil58(long a10, @NotNull Direction dir, @NotNull Vec3d vector) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(dir, (String)((Object)ReflectionUtil58.a("l", (int)23213, (long)(0x629381E1FA01CD45L ^ a10))));
        Intrinsics.checkNotNullParameter(vector, (String)((Object)ReflectionUtil58.a("l", (int)14689, (long)(0x3BD5D04311AFAE8CL ^ a10))));
        this.v = dir;
        this.x = vector;
    }

    @NotNull
    public final Direction s() {
        return this.v;
    }

    @NotNull
    public final Vec3d p() {
        return this.x;
    }

    @NotNull
    public final Direction X() {
        return this.v;
    }

    @NotNull
    public final Vec3d G() {
        return this.x;
    }

    @NotNull
    public final ReflectionUtil58 Y(@NotNull Direction dir, long a10, @NotNull Vec3d vector) {
        long l10 = (a10 = a ^ a10) ^ 0x5814F3326DD7L;
        Intrinsics.checkNotNullParameter(dir, (String)((Object)ReflectionUtil58.a("l", (int)25938, (long)(0x3A59F9E0C7C4E331L ^ a10))));
        Intrinsics.checkNotNullParameter(vector, (String)((Object)ReflectionUtil58.a("l", (int)29469, (long)(0x678C11443A6D757BL ^ a10))));
        return new ReflectionUtil58(l10, dir, vector);
    }

    public static ReflectionUtil58 V(ReflectionUtil58 fy2, Direction direction, Vec3d vec3d, int n10, Object object, long l10) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x1EE97463CC8DL;
                CallSite callSite = ReflectionInterop.a("A", (long)-7380559790180455754L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                direction = fy2.v;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            vec3d = fy2.x;
        }
        return fy2.Y(direction, l11, vec3d);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x6C629345E998L;
        long cfr_ignored_0 = 0x2A868D7C27D2AEBBL ^ l10;
        long cfr_ignoredFixall = 0x1CF3B637FA2BCE50L ^ l10;
        return "BreakData(dir=" + this.v + ", vector=" + this.x + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x4B2CC0347FF1L;
        int n10 = this.v.hashCode();
        n10 = n10 * (int)e + this.x.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                ReflectionUtil58 fy2;
                ReflectionUtil58 fy3;
                int n10;
                block20: {
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x3A4F5FD0BB96L;
                                        n10 = 37;
                                        try {
                                            try {
                                                object = this;
                                                if (n10 == 0) break block16;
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
                                        if (n10 == 0) break block18;
                                        if (object instanceof ReflectionUtil58) break block19;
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
                        fy3 = (ReflectionUtil58)object;
                        try {
                            try {
                                fy2 = this;
                                if (n10 == 0) break block20;
                                if (fy2.v == fy3.v) break block21;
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
                    fy2 = this;
                }
                try {
                    try {
                        bl2 = Intrinsics.areEqual(fy2.x, fy3.x);
                        if (n10 == 0) break block22;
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
                    ReflectionUtil58.a = KeyCombiner.a(199480565143962297L, 732730607343010843L, MethodHandles.lookup().lookupClass()).a(52691894165106L);
                    ReflectionUtil58.d = new HashMap<K, V>(13);
                    var5 = ReflectionUtil58.a ^ 105237103809998L;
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
                    var11_5 = "\u00b5J\u0098wi\u00c75f\u009fy\u00f4Gk^\u00ec\u00d1\u0010\"V&sb8\u00af3\u009a9\u00f2#CY\u0011x e-\n\u0085\u00ba>\u00f4S\u00b1?\u00ed\u00c0\u00f11\b\u00f8p2}C\u0089\u00c9p\u0011\u00e3!D$`\u00da\u001a\u0098 \u0097p\u00b5Djk\u00c9m\u00c8w\u0095\u007f\u00d6iB~i\u001fIuF\u00a9#T\u00e1\u00f0\n~\u0012\u0084\u0089\u00be";
                    var13_6 = "\u00b5J\u0098wi\u00c75f\u009fy\u00f4Gk^\u00ec\u00d1\u0010\"V&sb8\u00af3\u009a9\u00f2#CY\u0011x e-\n\u0085\u00ba>\u00f4S\u00b1?\u00ed\u00c0\u00f11\b\u00f8p2}C\u0089\u00c9p\u0011\u00e3!D$`\u00da\u001a\u0098 \u0097p\u00b5Djk\u00c9m\u00c8w\u0095\u007f\u00d6iB~i\u001fIuF\u00a9#T\u00e1\u00f0\n~\u0012\u0084\u0089\u00be".length();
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
                        var14_3[var12_4++] = ReflectionUtil58.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00e3\u00c5\u00c6*8{\u00b8\u0004\u0096\u0000]\u00f0\u0089\u00a8\u009f\u00e4\u0017\u000b\u00e0\u00a6\u00bd\u00d7\u00cb~\u0010v=R\u00dd\u00e9@\u0000}\u00ae\u00ae\u00fe%\u00c2F\u00ed\f";
                        var13_6 = "\u00e3\u00c5\u00c6*8{\u00b8\u0004\u0096\u0000]\u00f0\u0089\u00a8\u009f\u00e4\u0017\u000b\u00e0\u00a6\u00bd\u00d7\u00cb~\u0010v=R\u00dd\u00e9@\u0000}\u00ae\u00ae\u00fe%\u00c2F\u00ed\f".length();
                        var10_7 = 24;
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
                        var14_3[var12_4++] = ReflectionUtil58.a(var15_9).intern();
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
            ReflectionUtil58.b = var14_3;
            ReflectionUtil58.c = new String[6];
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
        var2_12 = -5494861496877856656L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil58.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E4A;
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
                throw new RuntimeException("su/catlean/ReflectionUtil58", exception);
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
            ReflectionUtil58.c[n11] = ReflectionUtil58.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil58.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil58" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil58.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

