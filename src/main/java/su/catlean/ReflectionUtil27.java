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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ActivityAsset;
import su.catlean.ReflectionUtil28;
import su.catlean.ZseI1b;
import su.catlean.ReflectionUtil64;
import su.catlean.ReflectionUtil71;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.DiscordActivity;
import su.catlean.ReflectionUtil160;

public final class ReflectionUtil27
extends ReflectionUtil28 {
    @NotNull
    public static final ReflectionUtil27 P;
    static final /* synthetic */ KProperty[] W;
    @NotNull
    private static final ReadWriteProperty Z;
    @NotNull
    private static final ReadWriteProperty z;
    @NotNull
    private static final ReadWriteProperty C;
    @NotNull
    private static final ReadWriteProperty u;
    @NotNull
    private static final ReadWriteProperty a;
    @NotNull
    private static final ReadWriteProperty M;
    @NotNull
    private static final ReadWriteProperty h;
    private static String[] r;
    private static final long c;
    private static final long[] s;
    private static final Integer[] t;
    private static final Map v;

    private ReflectionUtil27(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x538E50FE1DA9L;
        super(l11);
    }

    @Nullable
    public final Long O() {
        return (Long)Z.getValue(this, W[0]);
    }

    public final void k(@Nullable Long l10) {
        Z.setValue(this, W[0], l10);
    }

    @Nullable
    public final String l() {
        return (String)z.getValue(this, W[1]);
    }

    public final void L(@Nullable String string) {
        z.setValue(this, W[1], string);
    }

    @Nullable
    public final String v() {
        return (String)C.getValue(this, W[WatermarkWidget]);
    }

    public final void P(@Nullable String string) {
        C.setValue(this, W[WatermarkWidget], string);
    }

    @Nullable
    public final Pair z() {
        return (Pair)u.getValue(this, W[3]);
    }

    public final void f(@Nullable Pair pair) {
        u.setValue(this, W[3], pair);
    }

    @Nullable
    public final Pair y() {
        return (Pair)a.getValue(this, W[4]);
    }

    public final void E(@Nullable Pair pair) {
        a.setValue(this, W[4], pair);
    }

    @Nullable
    public final Pair I() {
        return (Pair)M.getValue(this, W[5]);
    }

    public final void A(@Nullable Pair pair) {
        M.setValue(this, W[5], pair);
    }

    @Nullable
    public final Pair f(long l10) {
        l10 = c ^ l10;
        return (Pair)h.getValue(this, W[ReflectionUtil27.c("q", (int)18169, (long)(0x40A983FB3549DCFBL ^ l10))]);
    }

    public final void i(@Nullable Pair pair, long a10) {
        a10 = c ^ a10;
        h.setValue(this, W[ReflectionUtil27.c("q", (int)18169, (long)(0x40A9C0B80D342ED0L ^ a10))], pair);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final DiscordActivity d(char var1Fixall, short var2_2, int var3_3) {
        block21: {
            block22: {
                block18: {
                    block20: {
                        block19: {
                            block17: {
                                block16: {
                                    EnumHolder135 = var4_4 = ((long)var1Fixall << 48 | (long)var2_2 << 48 >>> 16 | (long)var3_3 << 32 >>> 32) ^ ReflectionUtil27.c;
                                    var6_5 = EnumHolder135 ^ 27262979974464L;
                                    var8_6 = EnumHolder135 ^ 120313349956580L;
                                    Proxy = EnumHolder135 ^ 134831121019705L;
                                    var10_7 = (int)(Proxy >>> 32);
                                    var11_8 = (int)(Proxy << 32 >>> 48);
                                    var12_9 = (int)(Proxy << 48 >>> 48);
                                    var13_10 = EnumHolder135 ^ 27634903351540L;
                                    var16_11 = new ArrayList<E>();
                                    var15_12 = ReflectionInterop.a("A", (long)5624658581967779026L, (long)var4_4);
                                    try {
                                        if (var15_12 == false) break block16;
                                        ShaderManager = this.I();
                                        if (ShaderManager == null) break block16;
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw new NumberFormatException();
                                    }
                                    var19_13 = ShaderManager;
                                    var20_14 = false;
                                    var16_11.add(new ReflectionUtil71(var6_5, (String)var19_13.getFirst(), (String)var19_13.getSecond()));
                                }
                                ReflectionUtil156 = this.f(var13_10);
                                if (ReflectionUtil156 != null) {
                                    var19_13 = ReflectionUtil156;
                                    var20_14 = false;
                                    var16_11.add(new ReflectionUtil71(var6_5, (String)var19_13.getFirst(), (String)var19_13.getSecond()));
                                }
                                var17_16 = this.l();
                                var18_17 = this.v();
                                try {
                                    try {
                                        EnumHolder136 = this.z();
                                        if (var1Fixall < '\u0000' || var15_12 == false) break block17;
                                        if (EnumHolder136 == null) {
                                        }
                                        ** GOTO lbl58
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = this.y();
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (EnumHolder136 == null) break block18;
lbl58:
                                    // WatermarkWidget sources

                                    RenderUtil08 = ItemUtil10;
                                    v10 = ItemUtil10;
                                    v11 = this.z();
                                    if (v11 == null) break block19;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                v13 = (String)v11.getFirst();
                                break block20;
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                        }
                        v13 = null;
                    }
                    v15 = this.z();
                    v16 = this.y();
                    v17 = this.y();
                    v8(v13, v15 != null ? (String)v15.getSecond() : null, v16 != null ? (String)v16.getFirst() : null, v17 != null ? (String)v17.getSecond() : null);
                    break block22;
                }
                v10 = null;
            }
            var19_13 = v10;
            var20_15 = new ReflectionUtil160(var10_7, var11_8, this.m(), (char)var12_9, null, WatermarkWidget, null);
            try {
                v18 = new DiscordActivity(var17_16, var18_17, var20_15, (ActivityAsset)var19_13, var16_11, var8_6);
                v19 /* !! */  = var15_12;
                if (var3_3 >= 0) {
                    if (v19 /* !! */  != false) break block21;
                    v19 /* !! */  = (CallSite)true;
                }
                ReflectionInterop.a("A", (Object)new int[v19 /* !! */ ], (long)5627244672817728940L, (long)var4_4);
            }
            catch (NumberFormatException v20) {
                throw new NumberFormatException();
            }
        }
        return v18;
    }

    private final ReadWriteProperty G(boolean bl2, Object object) {
        Delegates delegates = Delegates.INSTANCE;
        Object object2 = object;
        boolean bl3 = false;
        return new ReflectionUtil64(object2, bl2);
    }

    static /* synthetic */ ReadWriteProperty M(ReflectionUtil27 co2, long l10, boolean bl2, Object object, int n10, Object object2) {
        l10 = c ^ l10;
        if ((n10 & 1) != 0) {
            bl2 = false;
        }
        if ((n10 & WatermarkWidget) != 0) {
            object = null;
        }
        return co2.G(bl2, object);
    }

    public final void s() {
        ZseI1b.e.V(0);
        ZseI1b.e.y(true);
    }

    public final void u() {
        ZseI1b.e.y(false);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        ReflectionUtil27.c = KeyCombiner.a(-4900378176314234166L, 1603113914968400610L, MethodHandles.lookup().lookupClass()).a(241798545951945L);
                        EnumHolder135 = var20 = ReflectionUtil27.c ^ 54140850260052L;
                        var22Fixall = EnumHolder135 ^ 123249384147444L;
                        var24_2 = EnumHolder135 ^ 102903852662784L;
                        if ("[Ljava.lang.String;@6ccac6f4" == null) {
                            ReflectionInterop.a("A", (Object)new String[4], (long)4557470455683458811L, (long)var20);
                        }
                        var12_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var13_4 = 1; var13_4 < 8; ++var13_4) {
                            Internal36 = Internal36;
                            Internal36[var13_4] = (byte)(var20 << var13_4 * 8 >>> 56);
                        }
                        var12_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var11_5 = new String[14];
                        var17_6 = 0;
                        var16_7 = "E\u00b5\u00e1n\u00ee\u0092\u00cacLA5oU\u0017X\u00e2 \u007f\u00ea\u001by\u00e6\\\u0088\u00aa\u00c8\u00ed\u00efMt\u00ce\u00a7@\u0010}\u0013z\u00f31\u00e2\u0099\u00b8T)WatermarkWidget\u00d675\u00ed\b\u0091\u001d\u00a2\u00e1W\u009d\u0091\u00cb \u007f\u00ea\u001by\u00e6\\\u0088\u00aaPV=P[:\t\u0084\u00e0\u00f4\u0001)\u0002Fx8>x\u00835sS\u00be]\bt\u00f9\u0004\u0099\u000f\u00d87\u009f\b\u00del7:\u0005>!\u00fd \n\u00f4a\u0000xc\u00a7\u00f7\u007f\u00e2Z\u001b\u00df\f\u00a7\u000ea#\u00a0\u0092\u001c|\u0000\u00bbyKkb\u001f\u0080?\u0018 R\u00c3\u00be\u00cfCY\u00bf\u00e4\u008c\u009e\u000e\u00fa;1Hg\u008f|a\u00d6\u001d\u00bd\u00da\u00d5\f\u00c4\u007f$\u00a3T\f8 6\u00a6Q\u007f!\u0086\u00a6\u00d0\u00d4*\u0014&\u00c2\u00f5\u00e0Z\u00f1\u001d\u00deiAE\u00deW)\u00e8\u00b6\u00b3\u00be\u00c5V\u00d4 TXn4@\u00c5\u00d3\u0007\u0013C\u0096\u0081z\u008b\u00b54\u00cfS\u00acr\u00f4\u00d7\u00a5!Ji~0\u00ee\u00bc\u00b9\u008f\bz\u0007\u00cd\u00bd\u0004[\u00f2\u00e2 h\u0006\EcExploit\u0010\u009e\u0085a\u001bN\u00ec\u00cb3\u0019\u00da\u009f\u0018\u00e6*q\u00d5/\u00f8\u00fc$\u00c4\u00da\u00c0\u00cc\u00da\u00dc\u009f";
                        var18_8 = "E\u00b5\u00e1n\u00ee\u0092\u00cacLA5oU\u0017X\u00e2 \u007f\u00ea\u001by\u00e6\\\u0088\u00aa\u00c8\u00ed\u00efMt\u00ce\u00a7@\u0010}\u0013z\u00f31\u00e2\u0099\u00b8T)WatermarkWidget\u00d675\u00ed\b\u0091\u001d\u00a2\u00e1W\u009d\u0091\u00cb \u007f\u00ea\u001by\u00e6\\\u0088\u00aaPV=P[:\t\u0084\u00e0\u00f4\u0001)\u0002Fx8>x\u00835sS\u00be]\bt\u00f9\u0004\u0099\u000f\u00d87\u009f\b\u00del7:\u0005>!\u00fd \n\u00f4a\u0000xc\u00a7\u00f7\u007f\u00e2Z\u001b\u00df\f\u00a7\u000ea#\u00a0\u0092\u001c|\u0000\u00bbyKkb\u001f\u0080?\u0018 R\u00c3\u00be\u00cfCY\u00bf\u00e4\u008c\u009e\u000e\u00fa;1Hg\u008f|a\u00d6\u001d\u00bd\u00da\u00d5\f\u00c4\u007f$\u00a3T\f8 6\u00a6Q\u007f!\u0086\u00a6\u00d0\u00d4*\u0014&\u00c2\u00f5\u00e0Z\u00f1\u001d\u00deiAE\u00deW)\u00e8\u00b6\u00b3\u00be\u00c5V\u00d4 TXn4@\u00c5\u00d3\u0007\u0013C\u0096\u0081z\u008b\u00b54\u00cfS\u00acr\u00f4\u00d7\u00a5!Ji~0\u00ee\u00bc\u00b9\u008f\bz\u0007\u00cd\u00bd\u0004[\u00f2\u00e2 h\u0006\EcExploit\u0010\u009e\u0085a\u001bN\u00ec\u00cb3\u0019\u00da\u009f\u0018\u00e6*q\u00d5/\u00f8\u00fc$\u00c4\u00da\u00c0\u00cc\u00da\u00dc\u009f".length();
                        var15_9 = 16;
                        var14_10 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var14_10;
                            EnumHolder136 = var16_7.substring(ReflectionUtil156, ReflectionUtil156 + var15_9);
                            EnumHolder137 = -1;
                            break block14;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var11_5[var17_6++] = ReflectionUtil27.b(var19_11).intern();
                            if ((var14_10 += var15_9) < var18_8) {
                                var15_9 = var16_7.charAt(var14_10);
                                ** continue;
                            }
                            var16_7 = "U\u00b4\u0005\u0013t\u0000\u00ce\u00d4\u007f{\u00c4\u00f5\u00ea>\u00f3\u0001\b\u00ca\u00e2\u00e8\u00f82X\u0091\u00b3";
                            var18_8 = "U\u00b4\u0005\u0013t\u0000\u00ce\u00d4\u007f{\u00c4\u00f5\u00ea>\u00f3\u0001\b\u00ca\u00e2\u00e8\u00f82X\u0091\u00b3".length();
                            var15_9 = 16;
                            var14_10 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var14_10;
                                EnumHolder136 = var16_7.substring(ReflectionUtil157, ReflectionUtil157 + var15_9);
                                EnumHolder137 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var11_5[var17_6++] = ReflectionUtil27.b(var19_11).intern();
                            if ((var14_10 += var15_9) < var18_8) {
                                var15_9 = var16_7.charAt(var14_10);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var19_11 = var12_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                ReflectionUtil27.v = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[3];
                var3_15 = 0;
                var4_16 = "Y\u0003\u00e3\u009a\u0080B\u00a6\u00bc\u00e0\u00a0\u008b\u00af\u0098\u00f0/\u00d045E\u0011\u008d\u00dc\u00bc\u00a1";
                var5_17 = "Y\u0003\u00e3\u009a\u0080B\u00a6\u00bc\u00e0\u00a0\u008b\u00af\u0098\u00f0/\u00d045E\u0011\u008d\u00dc\u00bc\u00a1".length();
                var2_18 = 0;
                while (true) {
                    break block16;
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    var6_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var2_18 < var5_17) ** continue;
                    break block17;
                    break;
                }
            }
            var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
            v11 = var3_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        ReflectionUtil27.s = var6_14;
        ReflectionUtil27.t = new Integer[3];
        4805886332690613050L ^ var20;
        var26_22 = new KProperty[7];
        var26_22[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[WatermarkWidget], var11_5[6], 0));
        var26_22[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[13], var11_5[11], 0));
        var26_22[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[4], var11_5[9], 0));
        var26_22[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[0], var11_5[7], 0));
        var26_22[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[12], var11_5[8], 0));
        var26_22[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[10], var11_5[1], 0));
        5427133881501805612L ^ var20;
        var26_22[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ReflectionUtil27.class, var11_5[5], var11_5[3], 0));
        ReflectionUtil27.W = var26_22;
        ReflectionUtil27.P = new ReflectionUtil27(var22Fixall);
        ReflectionUtil27.Z = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, true, null, WatermarkWidget, null);
        ReflectionUtil27.z = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, false, null, 3, null);
        ReflectionUtil27.C = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, false, null, 3, null);
        ReflectionUtil27.u = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, false, null, 3, null);
        ReflectionUtil27.a = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, false, null, 3, null);
        ReflectionUtil27.M = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, false, null, 3, null);
        ReflectionUtil27.h = ReflectionUtil27.M(ReflectionUtil27.P, var24_2, false, null, 3, null);
    }

    public static void G(String[] stringArray) {
        r = stringArray;
    }

    public static String[] a() {
        return r;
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

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2327;
        if (t[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = s[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    v.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil27", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil27.t[n11] = n12;
        }
        return t[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil27.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil27" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil27.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

