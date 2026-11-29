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
import kotlin.text.StringsKt;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ItemUtil;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.DamageComparatorResult;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.SpeedMine;
import su.catlean.EnumHolder157;

public final class ReflectionUtil60 {
    @NotNull
    public static final ReflectionUtil60 f;
    private static float D;
    @NotNull
    private static final ReflectionUtil84 i;
    @NotNull
    private static final ReflectionUtil84 d;
    private static boolean z;
    private static float R;
    private static long b;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map g;
    private static final long[] h;
    private static final Integer[] j;
    private static final Map k;

    private ReflectionUtil60() {
    }

    public final float X() {
        return D;
    }

    public final void J(float f10) {
        D = f10;
    }

    @NotNull
    public final ReflectionUtil84 P() {
        return i;
    }

    @NotNull
    public final ReflectionUtil84 G() {
        return d;
    }

    public final boolean h() {
        return z;
    }

    public final void E(boolean bl2) {
        z = bl2;
    }

    public final float u() {
        return R;
    }

    public final void B(float f10) {
        R = f10;
    }

    public final long C() {
        return b;
    }

    public final void J(long l10) {
        b = l10;
    }

    public final void g(char a10, char a11, int a12, float damage) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
                D = damage;
                CallSite callSite = ReflectionInterop.a("A", (long)-2781871699499916818L, (long)l10);
                try {
                    ReflectionUtil78.a();
                    bl2 = z;
                    if (callSite != null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        z = bl2;
    }

    public final void o() {
        ItemUtil03.a();
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final boolean T(@Nullable DamageComparatorResult damage, boolean random, @NotNull EnumHolder157 damageSync, boolean facePlaceSync, boolean lowCrystals, float stacksLeft, long a, float minDamage) {
        block85: {
            block84: {
                block86: {
                    block87: {
                        block83: {
                            block82: {
                                block81: {
                                    block79: {
                                        block80: {
                                            block77: {
                                                block78: {
                                                    block76: {
                                                        block75: {
                                                            block74: {
                                                                block66: {
                                                                    block69: {
                                                                        block72: {
                                                                            block70: {
                                                                                block73: {
                                                                                    block71: {
                                                                                        block67: {
                                                                                            block68: {
                                                                                                block64: {
                                                                                                    block65: {
                                                                                                        block62: {
                                                                                                            block63: {
                                                                                                                EnumHolder135 = a = ReflectionUtil60.a ^ a;
                                                                                                                var10_9 = EnumHolder135 ^ 73379268725410L;
                                                                                                                var12_10 = EnumHolder135 ^ 22530316552578L;
                                                                                                                var14_11 = EnumHolder135 ^ 66317094671186L;
                                                                                                                var16_12 = EnumHolder135 ^ 43568737699293L;
                                                                                                                var18_13 = EnumHolder135 ^ 83893711155895L;
                                                                                                                var20_14 = ReflectionInterop.a("A", (long)-8868507766835692442L, (long)a);
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        Proxy = damageSync;
                                                                                                                        if (var20_14 != null) break block62;
                                                                                                                        Intrinsics.checkNotNullParameter((Object)Proxy, (String)ReflectionUtil60.a("m", (int)2562, (long)(8840466589623173604L ^ a)));
                                                                                                                        if (damage != null) break block63;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException ShaderManager) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    return true;
                                                                                                                }
                                                                                                                catch (NumberFormatException Internal36) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            Proxy = damageSync;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                ReflectionUtil156 = EnumHolder157.OFF;
                                                                                                                if (a < 0L || var20_14 != null) break block64;
                                                                                                                if (Proxy != ReflectionUtil156) break block65;
                                                                                                            }
                                                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            return true;
                                                                                                        }
                                                                                                        catch (NumberFormatException EnumHolder137) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    Proxy = damageSync;
                                                                                                    ReflectionUtil156 = EnumHolder157.CONDITIONS;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (Proxy != ReflectionUtil156) break block66;
                                                                                                                ReflectionUtil157 = lowCrystals;
                                                                                                                RenderUtil08 = var20_14;
                                                                                                                if (a >= 0L) {
                                                                                                                    if (RenderUtil08 != null) break block67;
                                                                                                                }
                                                                                                                ** GOTO lbl90
                                                                                                            }
                                                                                                            catch (NumberFormatException ItemUtil10) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            if (ReflectionUtil157 == 0) break block68;
                                                                                                        }
                                                                                                        catch (NumberFormatException v10) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v11 = Items.END_CRYSTAL;
                                                                                                        Intrinsics.checkNotNullExpressionValue(v11, (String)ReflectionUtil60.a("m", (int)28661, (long)(5892173233487881234L ^ a)));
                                                                                                        cfr_temp_0 = (float)ItemUtil.I.N(v11, true, var14_11) - (float)ReflectionUtil60.b("b", (int)460, (long)(1193432538244529644L ^ a)) * stacksLeft;
                                                                                                        ReflectionUtil157 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                        if (var20_14 != null) break block69;
                                                                                                    }
                                                                                                    catch (NumberFormatException v12) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (ReflectionUtil157 <= 0) break block70;
                                                                                                }
                                                                                                catch (NumberFormatException v13) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            ReflectionUtil157 = facePlaceSync;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                RenderUtil08 = var20_14;
lbl90:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > 0L) {
                                                                                                    if (RenderUtil08 != null) break block71;
                                                                                                    if (ReflectionUtil157 == 0) break block72;
                                                                                                }
                                                                                                ** GOTO lbl109
                                                                                            }
                                                                                            catch (NumberFormatException v14) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            ReflectionUtil157 = damage.m();
                                                                                        }
                                                                                        catch (NumberFormatException v15) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            RenderUtil08 = var20_14;
lbl109:
                                                                                            // WatermarkWidget sources

                                                                                            if (a >= 0L) {
                                                                                                if (RenderUtil08 != null) break block73;
                                                                                                if (ReflectionUtil157 != 0) break block72;
                                                                                            }
                                                                                            ** GOTO lbl128
                                                                                        }
                                                                                        catch (NumberFormatException v16) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        cfr_tempFixall = damage.e() - minDamage;
                                                                                        ReflectionUtil157 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException v17) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    RenderUtil08 = var20_14;
lbl128:
                                                                                    // WatermarkWidget sources

                                                                                    if (RenderUtil08 != null) break block69;
                                                                                    if (ReflectionUtil157 >= 0) break block72;
                                                                                }
                                                                                catch (NumberFormatException v18) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            ReflectionUtil157 = 1;
                                                                            break block69;
                                                                        }
                                                                        ReflectionUtil157 = 0;
                                                                    }
                                                                    var21_15 = ReflectionUtil157;
                                                                    try {
                                                                        try {
                                                                            v19 = var21_15;
                                                                            v20 = var20_14;
                                                                            if (a >= 0L) {
                                                                                if (v20 != null) break block74;
                                                                                if (v19 != false) break block66;
                                                                            }
                                                                            ** GOTO lbl165
                                                                        }
                                                                        catch (NumberFormatException v21) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        return true;
                                                                    }
                                                                    catch (NumberFormatException v22) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v19 = (cfr_temp_2 = damage.e() - ReflectionUtil60.D - WatermarkWidget.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                            }
                                                            try {
                                                                v20 = var20_14;
lbl165:
                                                                // WatermarkWidget sources

                                                                if (v20 != null) break block75;
                                                                if (v19 <= 0) break block76;
                                                            }
                                                            catch (NumberFormatException v23) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v19 = (float)true;
                                                        }
                                                        return (boolean)v19;
                                                    }
                                                    try {
                                                        v24 = ReflectionUtil60.i;
                                                        v25 = 510.0f;
                                                        v26 /* !! */  = random;
                                                        if (var20_14 != null) break block77;
                                                        if (!v26 /* !! */ ) break block78;
                                                    }
                                                    catch (NumberFormatException v27) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v26 /* !! */  = ReflectionUtil60.b("b", (int)21920, (long)(332018175374846339L ^ a));
                                                    break block77;
                                                }
                                                v26 /* !! */  = false;
                                            }
                                            try {
                                                try {
                                                    v28 = v24.C((int)((v25 + (float)v26 /* !! */ ) / EntityUtil28.o.N(var12_10)), var18_13);
                                                    v29 = var20_14;
                                                    if (a > 0L) {
                                                        if (v29 != null) break block79;
                                                        if (!v28) break block80;
                                                    }
                                                    ** GOTO lbl215
                                                }
                                                catch (NumberFormatException v30) {
                                                    throw new NumberFormatException();
                                                }
                                                return true;
                                            }
                                            catch (NumberFormatException v31) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v28 = SpeedMine.e(SpeedMine.m, false, 1, var16_12, null).isEmpty();
                                    }
                                    try {
                                        v29 = var20_14;
lbl215:
                                        // WatermarkWidget sources

                                        if (v29 != null) break block81;
                                        if (v28) break block82;
                                    }
                                    catch (NumberFormatException v32) {
                                        throw new NumberFormatException();
                                    }
                                    v28 = true;
                                }
                                return v28;
                            }
                            try {
                                try {
                                    v33 = Mc.Y(var10_9).getServerInfo();
                                    if (a <= 0L || var20_14 != null) break block83;
                                    if (v33 == null) break block84;
                                }
                                catch (NumberFormatException v34) {
                                    throw new NumberFormatException();
                                }
                                v35 = Mc.Y(var10_9).getServerInfo();
                                v33 = v35;
                                Intrinsics.checkNotNull(v35);
                            }
                            catch (NumberFormatException v36) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        v37 = v33.address;
                                        Intrinsics.checkNotNullExpressionValue(v37, (String)ReflectionUtil60.a("m", (int)4869, (long)(1434426881212111073L ^ a)));
                                        v38 = StringsKt.contains$default((CharSequence)v37, (CharSequence)ReflectionUtil60.a("m", (int)16265, (long)(7373278314679465068L ^ a)), false, WatermarkWidget, null);
                                        if (var20_14 != null) break block85;
                                        if (!v38) break block84;
                                    }
                                    catch (NumberFormatException v39) {
                                        throw new NumberFormatException();
                                    }
                                    v38 = ReflectionUtil60.z;
                                    v40 = var20_14;
                                    if (a > 0L) {
                                        if (v40 != null) break block86;
                                    }
                                    ** GOTO lbl286
                                }
                                catch (NumberFormatException v41) {
                                    throw new NumberFormatException();
                                }
                                if (!v38) break block87;
                            }
                            catch (NumberFormatException v42) {
                                throw new NumberFormatException();
                            }
                            return true;
                        }
                        catch (NumberFormatException v43) {
                            throw new NumberFormatException();
                        }
                    }
                    v38 = ReflectionUtil60.d.C((int)ReflectionUtil60.b("b", (int)6334, (long)(508549503830434975L ^ a)), var18_13);
                }
                try {
                    try {
                        v40 = var20_14;
lbl286:
                        // WatermarkWidget sources

                        if (v40 != null) break block85;
                        if (v38) break block84;
                    }
                    catch (NumberFormatException v44) {
                        throw new NumberFormatException();
                    }
                    return true;
                }
                catch (NumberFormatException v45) {
                    throw new NumberFormatException();
                }
            }
            v38 = false;
        }
        return v38;
    }

    public final void C(long a10, float damage) {
        float f10;
        block4: {
            block5: {
                a10 = a ^ a10;
                CallSite callSite = ReflectionInterop.a("A", (long)-4490377545273345756L, (long)a10);
                try {
                    try {
                        f10 = damage;
                        if (callSite != null) break block4;
                        if (!(f10 < 0.0f)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            f10 = damage;
        }
        R = f10;
        b = Mc.Z();
    }

    public final float w(float currentDamage) {
        return currentDamage;
    }

    public final void Y() {
        D = 0.0f;
        R = 0.0f;
        b = 0L;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil60.a = KeyCombiner.a(3669273273443481168L, 2482377039618551842L, MethodHandles.lookup().lookupClass()).a(42390138140910L);
                        ReflectionUtil60.g = new HashMap<K, V>(13);
                        var11 = ReflectionUtil60.a ^ 127975908209099L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[4];
                        var18_4 = 0;
                        var17_5 = "u1lo\u0087\u00f5\u00ef\u0096\u00a6\u00e7\"\u000ey\u00c2\u007f\u0095\u0010\u00af_\u0015[\u00feF\u00e3\u00ccb\u0018\u008c\u00c1\u00bf\u0088\u00bb\u00d4";
                        var19_6 = "u1lo\u0087\u00f5\u00ef\u0096\u00a6\u00e7\"\u000ey\u00c2\u007f\u0095\u0010\u00af_\u0015[\u00feF\u00e3\u00ccb\u0018\u008c\u00c1\u00bf\u0088\u00bb\u00d4".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil60.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "FH\u00d6\u00a6G1\u00f0\u00d4\u00c9\u0004\t\r\u00f88h4\u0005\u00ba:\u00fe]\u00c6\u00afW\u00a5\u00c1\u00fd\u00c5\u00aej\u00df\u00fa\u0018\u009f\u00a9e\u00b3\u009e<(Xt\u00e7lE\u001a_\u0086o`9\u00fa\u0012p\u0091Tr";
                            var19_6 = "FH\u00d6\u00a6G1\u00f0\u00d4\u00c9\u0004\t\r\u00f88h4\u0005\u00ba:\u00fe]\u00c6\u00afW\u00a5\u00c1\u00fd\u00c5\u00aej\u00df\u00fa\u0018\u009f\u00a9e\u00b3\u009e<(Xt\u00e7lE\u001a_\u0086o`9\u00fa\u0012p\u0091Tr".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil60.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ReflectionUtil60.c = var20_3;
                ReflectionUtil60.e = new String[4];
                ReflectionUtil60.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u0089\u00da\u00d7@WatermarkWidget\u00ee6\u00ee\u0013\u0085\u0089\u0093\t\u00c4-9\bB`73\u0080\u00da\u001c";
                var5_15 = "\u0089\u00da\u00d7@WatermarkWidget\u00ee6\u00ee\u0013\u0085\u0089\u0093\t\u00c4-9\bB`73\u0080\u00da\u001c".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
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
        ReflectionUtil60.h = var6_12;
        ReflectionUtil60.j = new Integer[3];
        ReflectionUtil60.f = new ReflectionUtil60();
        ReflectionUtil60.i = new ReflectionUtil84();
        ReflectionUtil60.d = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4EBB;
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
                throw new RuntimeException("su/catlean/ReflectionUtil60", exception);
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
            ReflectionUtil60.e[n11] = ReflectionUtil60.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil60.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil60" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x397E;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil60", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil60.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil60.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil60" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil60.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil60.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

