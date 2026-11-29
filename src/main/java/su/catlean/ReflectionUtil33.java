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

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil37;
import su.catlean.ReflectionUtil82;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ThemeConfig;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil161;

public final class ReflectionUtil33
extends ReflectionUtil37 {
    @NotNull
    private final ReflectionUtil161 u;
    @NotNull
    private final File v;
    public List x;
    public ThemeConfig R;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map g;
    private static final long h;

    public ReflectionUtil33(long a10, @NotNull Json json, @NotNull ReflectionUtil161 sharedSource) {
        long l10 = (a10 = b ^ a10) ^ 0x4DB15C554886L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil33.b("l", (int)10006, (long)(0x4C7F7C6F65347E8BL ^ a10))));
        Intrinsics.checkNotNullParameter(sharedSource, (String)((Object)ReflectionUtil33.b("l", (int)24071, (long)(0x4E13B0F86620079EL ^ a10))));
        super(n10, (char)n11, json, (char)n12);
        this.u = sharedSource;
        this.v = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil33.b("l", (int)19457, (long)(0x47FC0122C2DB959AL ^ a10))));
    }

    @Override
    @NotNull
    public File K() {
        return this.v;
    }

    @NotNull
    public final List I(long l10, short s10) {
        block4: {
            long l11;
            block5: {
                l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
                CallSite callSite = ReflectionInterop.a("A", (long)-2847075162383666647L, (long)l11);
                try {
                    List list;
                    try {
                        if (callSite != false) break block4;
                        list = this.x;
                        if (list == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    return list;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil33.b("l", (int)11106, (long)(0x14B4A9B9366A7463L ^ l11))));
        }
        return null;
    }

    public final void t(long a10, @NotNull List list) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)ReflectionUtil33.b("l", (int)23008, (long)(0x29D33FBC0209826FL ^ a10))));
        this.x = list;
    }

    @NotNull
    public final ThemeConfig E(long l10) {
        l10 = b ^ l10;
        try {
            ThemeConfig mm2 = this.R;
            if (mm2 != null) {
                return mm2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil33.b("l", (int)474, (long)(0x3D256B700E3E91F5L ^ l10))));
        return null;
    }

    public final void v(long a10, @NotNull ThemeConfig mm2) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(mm2, (String)((Object)ReflectionUtil33.b("l", (int)11070, (long)(0x5666B952C4CF3A36L ^ a10))));
        this.R = mm2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void N(long var1Fixall) {
        block46: {
            block45: {
                block44: {
                    EnumHolder135 = var1Fixall;
                    var3_2 = EnumHolder135 ^ 50428096119625L;
                    var5_3 = EnumHolder135 ^ 46639309729325L;
                    Proxy = EnumHolder135 ^ 121278162198573L;
                    var7_4 = Proxy >>> 16;
                    var9_5 = (int)(Proxy << 48 >>> 48);
                    var10_6 = EnumHolder135 ^ 7675724194977L;
                    ShaderManager = ReflectionInterop.a("A", (long)47364984068776127L, (long)var1Fixall);
                    this.K().mkdirs();
                    var12_7 = ShaderManager;
                    var30_8 = this;
                    try {
                        block39: {
                            block40: {
                                block37: {
                                    block38: {
                                        block36: {
                                            block47: {
                                                var13_9 = this;
                                                var31_10 = var30_8;
                                                var14_11 = false;
                                                Internal36 = var13_9.K().exists();
                                                if (var12_7 == false) break block36;
                                                if (!Internal36) ** GOTO lbl49
                                                break block47;
                                                catch (Exception ReflectionUtil156) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block48: {
                                                    EnumHolder136 = var13_9.K();
                                                    if (var12_7 == false) break block37;
                                                    break block48;
                                                    catch (Exception EnumHolder137) {
                                                        throw new Exception();
                                                    }
                                                }
                                                Internal36 = EnumHolder136.isDirectory();
                                            }
                                            catch (Exception ReflectionUtil157) {
                                                throw new Exception();
                                            }
                                        }
                                        try {
                                            if (Internal36) break block38;
lbl49:
                                            // WatermarkWidget sources

                                            RenderUtil08 = (List<T>)new ArrayList<E>();
                                            break block39;
                                        }
                                        catch (Exception ItemUtil10) {
                                            throw new Exception();
                                        }
                                    }
                                    EnumHolder136 = var13_9.K();
                                }
                                var15_14 = EnumHolder136.listFiles();
                                try {
                                    v10 = var15_14;
                                    if (var12_7 == false) break block40;
                                    if (v10 == null) ** break block41
                                }
                                catch (Exception v11) {
                                    throw new Exception();
                                }
                                v10 = var15_14;
                            }
                            var16_17 = v10;
                            var17_19 = false;
                            var18_22 = var16_17;
                            var19_25 = new ArrayList<E>();
                            var20_27 = false;
                            var21_29 = 0;
                            var22_30 = var18_22.length;
                            while (var21_29 < var22_30) {
                                block42: {
                                    block49: {
                                        block43: {
                                            block50: {
                                                var24_33 = var23_32 /* !! */  = var18_22[var21_29];
                                                var25_34 = false;
                                                Intrinsics.checkNotNull(var24_33);
                                                v12 = var12_7;
                                                if (var1Fixall <= 0L) ** GOTO lbl88
                                                if (v12 == false) ** break block41
                                                v12 = var12_7;
lbl88:
                                                // WatermarkWidget sources

                                                if (var1Fixall <= 0L) break block42;
                                                if (v12 == false) break block49;
                                                break block50;
                                                catch (Exception v13) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block51: {
                                                    if (!Intrinsics.areEqual(FilesKt.getExtension(var24_33), ReflectionUtil33.b("l", (int)6300, (long)(7218512783180472313L ^ var1Fixall)))) break block43;
                                                    break block51;
                                                    catch (Exception v14) {
                                                        throw new Exception();
                                                    }
                                                }
                                                var19_25.add((File)var23_32 /* !! */ );
                                            }
                                            catch (Exception v15) {
                                                throw new Exception();
                                            }
                                        }
                                        ++var21_29;
                                    }
                                    v12 = var12_7;
                                }
                                if (v12 != false) continue;
                                break;
                            }
                            var17_20 = (List)var19_25;
                            var18_23 = false;
                            var19_25 = var17_20;
                            var20_28 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var17_20, (int)ReflectionUtil33.h));
                            var21_29 = 0;
                            if (var1Fixall >= 0L) {
                                var22_31 = var19_25.iterator();
                                block27: while (var22_31.hasNext()) {
                                    var24_33 = var23_32 /* !! */  = var22_31.next();
                                    var26_35 = var20_28;
                                    var25_34 = false;
                                    var27_36 = ReflectionUtil37.D((ReflectionUtil37)var13_9);
                                    Intrinsics.checkNotNull(var24_33);
                                    var28_37 = FilesKt.readText$default(var24_33, null, 1, null);
                                    var29_38 = false;
                                    try {
                                        var27_36.getSerializersModule();
                                        var26_35.add(var27_36.decodeFromString(ThemeConfig.n.c(), var28_37));
                                        do {
                                            v16 = var12_7;
                                            if (var1Fixall >= 0L) {
                                                if (v16 == false) ** break block41
                                                v16 = var12_7;
                                            }
                                            if (v16 != false) continue block27;
                                        } while (var1Fixall < 0L);
                                        break;
                                    }
                                    catch (Exception v17) {
                                        throw new Exception();
                                    }
                                }
                                var17_20 = CollectionsKt.toMutableList((List)var20_28);
                                try {
                                    RenderUtil08 = var17_20;
                                    if (var12_7 == false) break block39;
                                    if (RenderUtil08 == null) ** break block41
                                }
                                catch (Exception v18) {
                                    throw new Exception();
                                }
                                RenderUtil08 = var17_20;
                            } else {
                                RenderUtil08 = new ArrayList<E>();
                            }
                        }
                        v19 = var31_10;
                        var13_9 = RenderUtil08;
                    }
                    catch (Exception var14_12) {
                        v19 = var30_8;
                        Mc.T().warn((String)ReflectionUtil33.b("l", (int)1654, (long)(8041422195966378269L ^ var1Fixall)));
                        var13_9 = new ArrayList<E>();
                    }
                    v19.t(var10_6, (List)var13_9);
                    var14_13 = this.I(var7_4, (short)var9_5);
                    var30_8 = this;
                    var15_15 = false;
                    var16_17 = var14_13.iterator();
                    block29: while (var16_17.hasNext()) {
                        v20 = var16_17.next();
                        block30: while (true) {
                            v21 = var17_21 = v20;
                            do {
                                var18_24 = v21;
                                var19_26 = false;
                                if (!Intrinsics.areEqual(var18_24.F(), this.u.A(var3_2).U())) continue block29;
                                v20 = var17_21;
                                if (var1Fixall < 0L) continue block30;
                            } while (var12_7 == false);
                            break;
                        }
                        break block44;
                    }
                    v20 = null;
                }
                try {
                    try {
                        v22 = var30_8;
                        v23 = v20;
                        if (var12_7 == false) break block45;
                        v24 = v23;
                        if (v23 != null) break block46;
                    }
                    catch (Exception v25) {
                        throw new Exception();
                    }
                    v23 = ReflectionUtil82.p();
                }
                catch (Exception v26) {
                    throw new Exception();
                }
            }
            var15_16 = var14_13 = v23;
            var30_8 = v22;
            var16_18 = false;
            this.I(var7_4, (short)var9_5).addAll((Collection)CollectionsKt.listOf(ReflectionUtil82.p()));
            v22 = var30_8;
            v24 = var14_13;
        }
        v22.v(var5_3, (ThemeConfig)v24);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x75CB01361F98L;
        long l12 = l11 >>> 16;
        int n10 = (int)(l11 << 48 >>> 48);
        Iterable iterable = this.I(l12, (short)n10);
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-63791783468409078L, (long)l10);
        block2: for (Object t10 : iterable) {
            Object object;
            ThemeConfig mm2 = (ThemeConfig)t10;
            boolean bl3 = false;
            Object object2 = object = new File(this.K(), mm2.F() + (String)((Object)ReflectionUtil33.b("l", (int)20999, (long)(0x697E6EB67D672ADBL ^ l10))));
            boolean bl4 = false;
            ((File)object2).createNewFile();
            File file = object;
            object = this.M();
            object2 = mm2;
            bl4 = false;
            try {
                ((Json)object).getSerializersModule();
                FilesKt.writeText$default(file, ((Json)object).encodeToString(ThemeConfig.n.c(), object2), null, WatermarkWidget, null);
                do {
                    CallSite callSite2 = callSite;
                    if (l10 >= 0L) {
                        if (callSite2 == false) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l10 <= 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil33.b = KeyCombiner.a(8552608121350729826L, 8713183864378722183L, MethodHandles.lookup().lookupClass()).a(92591315171358L);
                    ReflectionUtil33.g = new HashMap<K, V>(13);
                    var5 = ReflectionUtil33.b ^ 73360864957930L;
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
                    var14_3 = new String[10];
                    var12_4 = 0;
                    var11_5 = "\u00f0\u008dL2\u00f2M\u00ae\u00ede\u00d7\u00fax \u00bb\u008b\u00b8l\u0017t,Hr\u0001xs\u00b1\u0006\u0082\u00e3'N\u007f\u0010\u00adG\u00ee\u00d9\u00fd^\u00a9Q\u00a9\u001a\u00b0\u000f_@\u0094\u0086\u0010\u00bc\t@\u00de\u0015e\u00c6\u00d3\u0015}8\u00b7\u00f9Fz}\u0010*Pm\u00f8\u0019XJ\u00ccS\u00d1P6Vu\u0000\u00fa\u0010\u001c\u00da^\u00b9\u00a4\u00d7J.\u00dd\u00b1\u00c4A\u0082/\u008b\u00d0\u0010\u0006J=\u00baq\u00a4\u0015)\u00f4e<Rk\u0011\u00e7\u00c3\u0010\u0002IG\u00b9/\u00ac\u00e6\u0000\u001c\u00bas\u00c1VU\u00c3\u00b6XO\u00dc\u00b1\r\u00e9x\u000f\u001a=:\u00cb\u00daG\u0087\u00e5#\u00f8\u00e0=\u00d2\u0085a\u00de\u00819\u0086^M\u00a3\u00bf\u00a9\u00d1f\u00a1\u0091\u00ef\u0088\u009b\u00bb\u00c3\u00e4\u0003i\u00d2\u00f1\u0091\u0089\u00d3\u00ae>!Z\u00ec\u001778\u0006\u00f6\u000e2\u0089\u00c3E\u00d1\u0012\u00bd9Y\u0092r\u00a3\u00da>\u008c\u001dzq\u00ba\u00d5\u0083P\u00f3\u00a2\u0083\u00c0?\u0094@";
                    var13_6 = "\u00f0\u008dL2\u00f2M\u00ae\u00ede\u00d7\u00fax \u00bb\u008b\u00b8l\u0017t,Hr\u0001xs\u00b1\u0006\u0082\u00e3'N\u007f\u0010\u00adG\u00ee\u00d9\u00fd^\u00a9Q\u00a9\u001a\u00b0\u000f_@\u0094\u0086\u0010\u00bc\t@\u00de\u0015e\u00c6\u00d3\u0015}8\u00b7\u00f9Fz}\u0010*Pm\u00f8\u0019XJ\u00ccS\u00d1P6Vu\u0000\u00fa\u0010\u001c\u00da^\u00b9\u00a4\u00d7J.\u00dd\u00b1\u00c4A\u0082/\u008b\u00d0\u0010\u0006J=\u00baq\u00a4\u0015)\u00f4e<Rk\u0011\u00e7\u00c3\u0010\u0002IG\u00b9/\u00ac\u00e6\u0000\u001c\u00bas\u00c1VU\u00c3\u00b6XO\u00dc\u00b1\r\u00e9x\u000f\u001a=:\u00cb\u00daG\u0087\u00e5#\u00f8\u00e0=\u00d2\u0085a\u00de\u00819\u0086^M\u00a3\u00bf\u00a9\u00d1f\u00a1\u0091\u00ef\u0088\u009b\u00bb\u00c3\u00e4\u0003i\u00d2\u00f1\u0091\u0089\u00d3\u00ae>!Z\u00ec\u001778\u0006\u00f6\u000e2\u0089\u00c3E\u00d1\u0012\u00bd9Y\u0092r\u00a3\u00da>\u008c\u001dzq\u00ba\u00d5\u0083P\u00f3\u00a2\u0083\u00c0?\u0094@".length();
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
                        var14_3[var12_4++] = ReflectionUtil33.b(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "m\u008bO\u00bep\u00ef\u001e4\u008eL\u001f@\u0019\u0015d\u00ce\u0010\u00a7>\u00b6 (\u00beWv\u00f0\u00a6\u00f7\u00a6L\u00aa?8";
                        var13_6 = "m\u008bO\u00bep\u00ef\u001e4\u008eL\u001f@\u0019\u0015d\u00ce\u0010\u00a7>\u00b6 (\u00beWv\u00f0\u00a6\u00f7\u00a6L\u00aa?8".length();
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
                        var14_3[var12_4++] = ReflectionUtil33.b(var15_9).intern();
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
            ReflectionUtil33.d = var14_3;
            ReflectionUtil33.e = new String[10];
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
        var2_12 = -34718472835460284L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil33.h = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
    }

    private static Exception a(Exception exception) {
        return exception;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x653;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil33", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            ReflectionUtil33.e[n11] = ReflectionUtil33.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil33.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil33" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil33.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

