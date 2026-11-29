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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.MiddleClick;

final class EnumHolder05
extends Enum {
    @NotNull
    private final Function0 V;
    @NotNull
    private final Function0 H;
    public static final EnumHolder05 FIREWORK;
    public static final EnumHolder05 FRIEND;
    public static final EnumHolder05 PEARL;
    public static final EnumHolder05 XP;
    public static final EnumHolder05 NONE;
    private static final EnumHolder05[] R;
    private static final EnumEntries A;
    private static final long a;

    /*
     * WARNING - void declaration
     */
    private EnumHolder05() {
        void var4Fixall;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.V = var3_2;
        this.H = var4Fixall;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    ac(int n10, Function0 function0, Function0 function02, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        void var7_8;
        void var8_9;
        void var1_-1;
        long l10 = ((long)var1_-1 << 32 | (long)by2 << 40 >>> 32 | (long)function0 << 56 >>> 56) ^ a;
        if ((var8_9 & WatermarkWidget) != 0) {
            Function0<Unit> function03 = EnumHolder05::z;
        }
        this((String)n10, (int)function02, (Function0)n11, (Function0)var7_8);
    }

    @NotNull
    public final Function0 M() {
        return this.V;
    }

    @NotNull
    public final Function0 o() {
        return this.H;
    }

    public static EnumHolder05[] values() {
        return (EnumHolder05[])R.clone();
    }

    public static EnumHolder05 valueOf(String value) {
        return Enum.valueOf(EnumHolder05.class, value);
    }

    @NotNull
    public static EnumEntries H() {
        return A;
    }

    private static final Unit z() {
        return Unit.INSTANCE;
    }

    private static final Unit g() {
        long l10 = a ^ 0x683E12733392L;
        long l11 = l10 ^ 0x63C126EFAB5CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        MiddleClick.s(n10, MiddleClick.g, n11, n12);
        return Unit.INSTANCE;
    }

    private static final Unit y() {
        long l10 = a ^ 0x14ACCE678382L;
        long l11 = l10 ^ 0x436C4669381DL;
        MiddleClick.e(MiddleClick.g, l11);
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit h() {
        block5: {
            MiddleClick tm2;
            long l10;
            block4: {
                long l11;
                long l12 = l11 = a ^ 0x74FC7F80DAA9L;
                l10 = l12 ^ 0x46CA1F91D35L;
                long l13 = l12 ^ 0x2FE75CDB11A2L;
                CallSite callSite = ReflectionInterop.a("A", (long)9218246489043697824L, (long)l11);
                try {
                    try {
                        tm2 = MiddleClick.g;
                        if (callSite != null) break block4;
                        if (MiddleClick.E(l13, tm2)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    tm2 = MiddleClick.g;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            MiddleClick.G(l10, tm2);
        }
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit W() {
        block5: {
            MiddleClick tm2;
            long l10;
            block4: {
                long l11;
                long l12 = l11 = a ^ 0x1A4B138A6178L;
                l10 = l12 ^ 0x6ADBCDF3A6E4L;
                long l13 = l12 ^ 0x415030D1AA73L;
                CallSite callSite = ReflectionInterop.a("A", (long)-4306385861500748943L, (long)l11);
                try {
                    try {
                        tm2 = MiddleClick.g;
                        if (callSite != null) break block4;
                        if (!MiddleClick.E(l13, tm2)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    tm2 = MiddleClick.g;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            MiddleClick.G(l10, tm2);
        }
        return Unit.INSTANCE;
    }

    private static final Unit n() {
        long l10 = a ^ 0x489CAF97D534L;
        long l11 = l10 ^ 0xA18DB44AFAL;
        MiddleClick.Y(l11, MiddleClick.g);
        return Unit.INSTANCE;
    }

    private static final Unit E() {
        return Unit.INSTANCE;
    }

    private static final EnumHolder05[] c() {
        EnumHolder05[] acArray = new EnumHolder05[]{FIREWORK, FRIEND, PEARL, XP, NONE};
        return acArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                EnumHolder05.a = KeyCombiner.a(4793449195636295975L, 7978763939779904397L, MethodHandles.lookup().lookupClass()).a(222132600987464L);
                var9 = EnumHolder05.a ^ 110111970866358L;
                EnumHolder135 = var9 ^ 31916899997290L;
                var11Fixall = (int)(EnumHolder135 >>> 32);
                var12_2 = (int)(EnumHolder135 << 32 >>> 40);
                var13_3 = (int)(EnumHolder135 << 56 >>> 56);
                var1_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                Proxy = SecretKeyFactory.getInstance("DES");
                ShaderManager = new byte[8];
                Internal36 = ShaderManager;
                ShaderManager[0] = (byte)(var9 >>> 56);
                for (var2_5 = 1; var2_5 < 8; ++var2_5) {
                    Internal36 = Internal36;
                    Internal36[var2_5] = (byte)(var9 << var2_5 * 8 >>> 56);
                }
                var1_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                var0_6 = new String[5];
                var6_7 = 0;
                var5_8 = "P\u00f4q\u0002\u0087:9\u0095\b\u00f1\u0089U\u0086x|\u00cf\u000f\b\u00bbr\u00f9\u0019\u007f\u00a6\u001dO";
                var7_9 = "P\u00f4q\u0002\u0087:9\u0095\b\u00f1\u0089U\u0086x|\u00cf\u000f\b\u00bbr\u00f9\u0019\u007f\u00a6\u001dO".length();
                var4_10 = 8;
                var3_11 = -1;
lbl25:
                // WatermarkWidget sources

                while (true) {
                    ReflectionUtil156 = ++var3_11;
                    EnumHolder136 = var5_8.substring(ReflectionUtil156, ReflectionUtil156 + var4_10);
                    EnumHolder137 = -1;
                    break block10;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    var0_6[var6_7++] = EnumHolder05.a(var8_12).intern();
                    if ((var3_11 += var4_10) < var7_9) {
                        var4_10 = var5_8.charAt(var3_11);
                        ** continue;
                    }
                    var5_8 = "f\u00a1IY\u00c5\u0088\u0015V\u00a8\u00d9\u0089\u0007\u00e6\u00be6\u00b0\bM\u00e5\u00d5\u0000\u001d_\u00ba\u009d";
                    var7_9 = "f\u00a1IY\u00c5\u0088\u0015V\u00a8\u00d9\u0089\u0007\u00e6\u00be6\u00b0\bM\u00e5\u00d5\u0000\u001d_\u00ba\u009d".length();
                    var4_10 = 16;
                    var3_11 = -1;
lbl39:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil157 = ++var3_11;
                        EnumHolder136 = var5_8.substring(ReflectionUtil157, ReflectionUtil157 + var4_10);
                        EnumHolder137 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    var0_6[var6_7++] = EnumHolder05.a(var8_12).intern();
                    if ((var3_11 += var4_10) < var7_9) {
                        var4_10 = var5_8.charAt(var3_11);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_12 = var1_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
            switch (EnumHolder137) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder05.FIREWORK = new EnumHolder05(var11Fixall, var12_2, var0_6[3], (byte)var13_3, 0, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, g(), ()Lkotlin/Unit;)(), null, WatermarkWidget, null);
        EnumHolder05.FRIEND = new EnumHolder05(var11Fixall, var12_2, var0_6[1], (byte)var13_3, 1, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Lkotlin/Unit;)(), null, WatermarkWidget, null);
        EnumHolder05.PEARL = new EnumHolder05(var0_6[0], WatermarkWidget, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Lkotlin/Unit;)(), (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Lkotlin/Unit;)());
        EnumHolder05.XP = new EnumHolder05(var11Fixall, var12_2, var0_6[4], (byte)var13_3, 3, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, n(), ()Lkotlin/Unit;)(), null, WatermarkWidget, null);
        EnumHolder05.NONE = new EnumHolder05(var11Fixall, var12_2, var0_6[WatermarkWidget], (byte)var13_3, 4, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, E(), ()Lkotlin/Unit;)(), null, WatermarkWidget, null);
        EnumHolder05.R = EnumHolder05.c();
        EnumHolder05.A = EnumEntriesKt.enumEntries((Enum[])EnumHolder05.R);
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
}

