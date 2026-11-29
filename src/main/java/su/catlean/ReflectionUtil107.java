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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil107 {
    private final int S;
    @NotNull
    private final List a;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    public ReflectionUtil107(int playerId, @NotNull List particles, char a10, long a11) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ b;
        Intrinsics.checkNotNullParameter(particles, (String)((Object)ReflectionUtil107.a("b", (int)6283, (long)(0x68853AFA07EF5EE8L ^ l10))));
        this.S = playerId;
        this.a = particles;
    }

    public ReflectionUtil107(int n10, List list, int n11, DefaultConstructorMarker defaultConstructorMarker, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x45F85C2EFFCBL;
        int n12 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        if ((n11 & WatermarkWidget) != 0) {
            list = new ArrayList();
        }
        this(n10, list, (char)n12, l12);
    }

    public final int Q() {
        return this.S;
    }

    @NotNull
    public final List O() {
        return this.a;
    }

    public final int E() {
        return this.S;
    }

    @NotNull
    public final List P() {
        return this.a;
    }

    @NotNull
    public final ReflectionUtil107 D(int playerId, @NotNull List particles, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x698A238B4431L;
        int n10 = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        Intrinsics.checkNotNullParameter(particles, (String)((Object)ReflectionUtil107.a("b", (int)14143, (long)(0x6F51C8959BAB24A3L ^ a10))));
        return new ReflectionUtil107(playerId, particles, (char)n10, l11);
    }

    public static ReflectionUtil107 u(ReflectionUtil107 pv2, long l10, int n10, List list, int n11, Object object) {
        int n12;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = b ^ l10) ^ 0x2A98AEF49449L;
                CallSite callSite = ReflectionInterop.a("A", (long)-2808235589090395223L, (long)l10);
                try {
                    n12 = n11 & 1;
                    if (callSite != false) break block3;
                    if (n12 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = pv2.S;
            }
            n12 = n11 & WatermarkWidget;
        }
        if (n12 != 0) {
            list = pv2.a;
        }
        return pv2.D(n10, list, l11);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x20BBB49ABD16L;
        long cfr_ignored_0 = 0x5AE6659DBC60A64FL ^ l10;
        long cfr_ignoredFixall = 0x551A78F76A7BE1A5L ^ l10;
        return "Sphere(playerId=" + this.S + ", particles=" + this.a + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x6CF2F4A70D70L;
        int n10 = Integer.hashCode(this.S);
        n10 = n10 * (int)f + ((Object)this.a).hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                int n10;
                block20: {
                    ReflectionUtil107 pv2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = b ^ 0x17069B51AAE6L;
                                        n10 = 0;
                                        try {
                                            try {
                                                object = this;
                                                if (n10 != 0) break block16;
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
                                        if (n10 != 0) break block18;
                                        if (object instanceof ReflectionUtil107) break block19;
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
                        pv2 = (ReflectionUtil107)object;
                        try {
                            try {
                                bl2 = this.S;
                                if (n10 != 0) break block20;
                                if (bl2 == pv2.S) break block21;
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
                    bl2 = Intrinsics.areEqual(this.a, pv2.a);
                }
                try {
                    try {
                        if (n10 != 0) break block22;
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
                    ReflectionUtil107.b = KeyCombiner.a(1107662597811270449L, 4343767109078625540L, MethodHandles.lookup().lookupClass()).a(132558427490247L);
                    ReflectionUtil107.e = new HashMap<K, V>(13);
                    var5 = ReflectionUtil107.b ^ 50311410502202L;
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
                    var11_5 = "\u00a8\u00c4\u00ceO'\u00e8p\u000b\\!;\u0019$\u0013%&\u00dd\u00d0\u009a!\u00cc\u00919H\u0011\u00ac\u00027\u00b2\u00e9\u00e5\u00d1 \u00d4[\u00ed\u0088w\u001b\u0081\u00eaQ/KC9^!\u008b!G\u00bc\u0012\"o>J\u0017\u00a067Sj\Quiver";
                    var13_6 = "\u00a8\u00c4\u00ceO'\u00e8p\u000b\\!;\u0019$\u0013%&\u00dd\u00d0\u009a!\u00cc\u00919H\u0011\u00ac\u00027\u00b2\u00e9\u00e5\u00d1 \u00d4[\u00ed\u0088w\u001b\u0081\u00eaQ/KC9^!\u008b!G\u00bc\u0012\"o>J\u0017\u00a067Sj\Quiver".length();
                    var10_7 = 32;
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
                        var14_3[var12_4++] = ReflectionUtil107.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\t\u00ed\u00ef\u00e6^\u00df\u00a9\u0000\u0006A]\u00de\u00eer$\u009e\u00ad\u0004\u00af\u00b65\u001b!\u00a3rix\u00f0\u00d5\u008d\u0004\u0016\u00efp\u009c\u001d*E\u00b7\u0097\u00ac\u00e7\u00a6\u00eco\u0002\u001ek [\u00b1Bd{\u001f\u00c0\u00d6\u00e5py^\u00c6P\u00d2\rTb(?\u007f{\u00b0\u007f\u000b\u0081\u00d4|i\u0016-\u0013";
                        var13_6 = "\t\u00ed\u00ef\u00e6^\u00df\u00a9\u0000\u0006A]\u00de\u00eer$\u009e\u00ad\u0004\u00af\u00b65\u001b!\u00a3rix\u00f0\u00d5\u008d\u0004\u0016\u00efp\u009c\u001d*E\u00b7\u0097\u00ac\u00e7\u00a6\u00eco\u0002\u001ek [\u00b1Bd{\u001f\u00c0\u00d6\u00e5py^\u00c6P\u00d2\rTb(?\u007f{\u00b0\u007f\u000b\u0081\u00d4|i\u0016-\u0013".length();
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
                        var14_3[var12_4++] = ReflectionUtil107.a(var15_9).intern();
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
            ReflectionUtil107.c = var14_3;
            ReflectionUtil107.d = new String[4];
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
        var2_12 = -3306450957000125176L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil107.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4E3B;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/ReflectionUtil107", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            ReflectionUtil107.d[n11] = ReflectionUtil107.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil107.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil107" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil107.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

