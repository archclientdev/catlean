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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil41 {
    private final float C;
    private final float t;
    private final boolean S;
    private final boolean V;
    private final boolean Q;
    private final boolean D;
    private final boolean w;
    private final boolean T;
    private final boolean b;
    private final boolean B;
    private static boolean R;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public ReflectionUtil41(float yaw, float pitch, boolean forward, boolean back, boolean left, boolean right, boolean sneak, boolean jump, boolean use, boolean attack) {
        this.C = yaw;
        this.t = pitch;
        this.S = forward;
        this.V = back;
        this.Q = left;
        this.D = right;
        this.w = sneak;
        this.T = jump;
        this.b = use;
        this.B = attack;
    }

    public final float T() {
        return this.C;
    }

    public final float n() {
        return this.t;
    }

    public final boolean e() {
        return this.S;
    }

    public final boolean l() {
        return this.V;
    }

    public final boolean z() {
        return this.Q;
    }

    public final boolean E() {
        return this.D;
    }

    public final boolean M() {
        return this.w;
    }

    public final boolean H() {
        return this.T;
    }

    public final boolean S() {
        return this.b;
    }

    public final boolean K() {
        return this.B;
    }

    public final float a() {
        return this.C;
    }

    public final float F() {
        return this.t;
    }

    public final boolean s() {
        return this.S;
    }

    public final boolean C() {
        return this.V;
    }

    public final boolean m() {
        return this.Q;
    }

    public final boolean q() {
        return this.D;
    }

    public final boolean P() {
        return this.w;
    }

    public final boolean Z() {
        return this.T;
    }

    public final boolean G() {
        return this.b;
    }

    public final boolean Y() {
        return this.B;
    }

    @NotNull
    public final ReflectionUtil41 m(float yaw, float pitch, boolean forward, boolean back, boolean left, boolean right, boolean sneak, boolean jump, boolean use, boolean attack) {
        return new ReflectionUtil41(yaw, pitch, forward, back, left, right, sneak, jump, use, attack);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static ReflectionUtil41 U(ReflectionUtil41 var0, float var1Fixall, float var2_2, boolean var3_3, boolean var4_4, boolean var5_5, boolean var6_6, boolean var7_7, boolean var8_8, long var9_9, boolean var11_10, boolean var12_11, int var13_12, Object var14_13) {
        block54: {
            block56: {
                block55: {
                    block53: {
                        block52: {
                            block50: {
                                block51: {
                                    block48: {
                                        block49: {
                                            block46: {
                                                block47: {
                                                    block44: {
                                                        block45: {
                                                            block42: {
                                                                block43: {
                                                                    block40: {
                                                                        block41: {
                                                                            block38: {
                                                                                block39: {
                                                                                    block36: {
                                                                                        block37: {
                                                                                            block34: {
                                                                                                block35: {
                                                                                                    var9_9 = ReflectionUtil41.a ^ var9_9;
                                                                                                    var15_14 = ReflectionInterop.a("A", (long)4856126654580272108L, (long)var9_9);
                                                                                                    try {
                                                                                                        EnumHolder135 = var13_12 & 1;
                                                                                                        if (var15_14 != false) break block34;
                                                                                                        if (EnumHolder135 == 0) break block35;
                                                                                                    }
                                                                                                    catch (NumberFormatException Proxy) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    var1Fixall = var0.C;
                                                                                                }
                                                                                                EnumHolder135 = var13_12 & WatermarkWidget;
                                                                                            }
                                                                                            try {
                                                                                                ShaderManager = var15_14;
                                                                                                if (var9_9 > 0L) {
                                                                                                    if (ShaderManager != false) break block36;
                                                                                                    if (EnumHolder135 == 0) break block37;
                                                                                                }
                                                                                                ** GOTO lbl33
                                                                                            }
                                                                                            catch (NumberFormatException Internal36) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            var2_2 = var0.t;
                                                                                        }
                                                                                        EnumHolder135 = var13_12 & 4;
                                                                                    }
                                                                                    try {
                                                                                        ShaderManager = var15_14;
lbl33:
                                                                                        // WatermarkWidget sources

                                                                                        if (var9_9 >= 0L) {
                                                                                            if (ShaderManager != false) break block38;
                                                                                            if (EnumHolder135 == 0) break block39;
                                                                                        }
                                                                                        ** GOTO lbl48
                                                                                    }
                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var3_3 = var0.S;
                                                                                }
                                                                                EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)14875, (long)(1321157484236164136L ^ var9_9));
                                                                            }
                                                                            try {
                                                                                ShaderManager = var15_14;
lbl48:
                                                                                // WatermarkWidget sources

                                                                                if (var9_9 >= 0L) {
                                                                                    if (ShaderManager != false) break block40;
                                                                                    if (EnumHolder135 == 0) break block41;
                                                                                }
                                                                                ** GOTO lbl63
                                                                            }
                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            var4_4 = var0.V;
                                                                        }
                                                                        EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)11952, (long)(5082413137309816962L ^ var9_9));
                                                                    }
                                                                    try {
                                                                        ShaderManager = var15_14;
lbl63:
                                                                        // WatermarkWidget sources

                                                                        if (var9_9 >= 0L) {
                                                                            if (ShaderManager != false) break block42;
                                                                            if (EnumHolder135 == 0) break block43;
                                                                        }
                                                                        ** GOTO lbl78
                                                                    }
                                                                    catch (NumberFormatException EnumHolder137) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    var5_5 = var0.Q;
                                                                }
                                                                EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)29059, (long)(5270016894674405301L ^ var9_9));
                                                            }
                                                            try {
                                                                ShaderManager = var15_14;
lbl78:
                                                                // WatermarkWidget sources

                                                                if (var9_9 > 0L) {
                                                                    if (ShaderManager != false) break block44;
                                                                    if (EnumHolder135 == 0) break block45;
                                                                }
                                                                ** GOTO lbl93
                                                            }
                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var6_6 = var0.D;
                                                        }
                                                        EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)26700, (long)(8760379719894146680L ^ var9_9));
                                                    }
                                                    try {
                                                        ShaderManager = var15_14;
lbl93:
                                                        // WatermarkWidget sources

                                                        if (var9_9 > 0L) {
                                                            if (ShaderManager != false) break block46;
                                                            if (EnumHolder135 == 0) break block47;
                                                        }
                                                        ** GOTO lbl108
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw new NumberFormatException();
                                                    }
                                                    var7_7 = var0.w;
                                                }
                                                EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)13124, (long)(5071465631987090801L ^ var9_9));
                                            }
                                            try {
                                                ShaderManager = var15_14;
lbl108:
                                                // WatermarkWidget sources

                                                if (var9_9 > 0L) {
                                                    if (ShaderManager != false) break block48;
                                                    if (EnumHolder135 == 0) break block49;
                                                }
                                                ** GOTO lbl123
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            var8_8 = var0.T;
                                        }
                                        EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)29750, (long)(6008714946057077255L ^ var9_9));
                                    }
                                    try {
                                        ShaderManager = var15_14;
lbl123:
                                        // WatermarkWidget sources

                                        if (var9_9 >= 0L) {
                                            if (ShaderManager != false) break block50;
                                            if (EnumHolder135 == 0) break block51;
                                        }
                                        ** GOTO lbl139
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    var11_10 = var0.b;
                                }
                                EnumHolder135 = var13_12 & ReflectionUtil41.b("t", (int)21359, (long)(6885541315335595351L ^ var9_9));
                            }
                            try {
                                try {
                                    ShaderManager = var15_14;
lbl139:
                                    // WatermarkWidget sources

                                    if (ShaderManager != false) break block52;
                                    if (EnumHolder135 == 0) break block53;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = (int)var0.B;
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                        }
                        var12_11 = EnumHolder135;
                    }
                    try {
                        try {
                            v13 = var0.m(var1Fixall, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var11_10, var12_11);
                            if (ReflectionInterop.a("A", (long)4834028063208916607L, (long)var9_9) != null) break block54;
                            if (var15_14 == false) break block55;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                        v15 = false;
                        break block56;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                }
                v15 = true;
            }
            ReflectionInterop.a("A", (boolean)v15, (long)4879126210960526290L, (long)var9_9);
        }
        return v13;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5551D85B7FDAL;
        boolean bl2 = this.B;
        boolean bl3 = this.b;
        boolean bl4 = this.T;
        boolean bl5 = this.w;
        boolean bl6 = this.D;
        boolean bl7 = this.Q;
        boolean bl8 = this.V;
        boolean bl9 = this.S;
        float f10 = this.t;
        float f11 = this.C;
        long cfr_ignored_0 = 0x27A3760658548930L ^ l10;
        long cfr_ignoredFixall = 0x389B86B05E3B7F99L ^ l10;
        long cfr_ignored_2 = 0x78BEB4E7D6EB0195L ^ l10;
        long cfr_ignored_3 = 0x4A21BDBA83A9EFB1L ^ l10;
        long cfr_ignored_4 = 0x7F1AB02CC03667FEL ^ l10;
        long cfr_ignored_5 = 0x3EF92BCE35F1CEE1L ^ l10;
        long cfr_ignored_6 = 0x738FAAB6BC115842L ^ l10;
        long cfr_ignored_7 = 0x4086CA00AB3343D1L ^ l10;
        long cfr_ignored_8 = 0x7AC830BA00DC06A8L ^ l10;
        long cfr_ignored_9 = 0x3270D0010678F51AL ^ l10;
        return "ActionRecord(yaw=" + f11 + ", pitch=" + f10 + ", forward=" + bl9 + ", back=" + bl8 + ", left=" + bl7 + ", right=" + bl6 + ", sneak=" + bl5 + ", jump=" + bl4 + ", use=" + bl3 + ", attack=" + bl2 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x784368873AAL;
        int n11 = Float.hashCode(this.C);
        long cfr_ignored_0 = 0x3BEBE9541559F17L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.t);
        long cfr_ignoredFixall = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.S);
        long cfr_ignored_2 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.V);
        long cfr_ignored_3 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.Q);
        long cfr_ignored_4 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.D);
        boolean bl2 = false;
        long cfr_ignored_5 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.w);
        long cfr_ignored_6 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.T);
        long cfr_ignored_7 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.b);
        long cfr_ignored_8 = 0x1FE1E6D1A2A4C605L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.B);
        try {
            n10 = n11;
            if (bl2) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)3862571220344370721L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block71: {
            boolean bl3;
            block69: {
                ReflectionUtil41 e52;
                boolean bl4;
                block70: {
                    block67: {
                        block68: {
                            block65: {
                                block66: {
                                    block63: {
                                        block64: {
                                            block61: {
                                                block62: {
                                                    block59: {
                                                        block60: {
                                                            block57: {
                                                                block58: {
                                                                    block55: {
                                                                        block56: {
                                                                            block53: {
                                                                                block54: {
                                                                                    Object object;
                                                                                    block51: {
                                                                                        block52: {
                                                                                            block49: {
                                                                                                block50: {
                                                                                                    long l10 = a ^ 0x2DA44DFF7494L;
                                                                                                    bl4 = false;
                                                                                                    try {
                                                                                                        try {
                                                                                                            object = this;
                                                                                                            if (bl4) break block49;
                                                                                                            if (object != other) break block50;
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
                                                                                                    if (bl4) break block51;
                                                                                                    if (object instanceof ReflectionUtil41) break block52;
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
                                                                                    e52 = (ReflectionUtil41)object;
                                                                                    try {
                                                                                        try {
                                                                                            bl2 = Float.compare(this.C, e52.C);
                                                                                            if (bl4) break block53;
                                                                                            if (!bl2) break block54;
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
                                                                                bl2 = Float.compare(this.t, e52.t);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (bl4) break block55;
                                                                                    if (!bl2) break block56;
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
                                                                        bl2 = this.S;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            bl3 = e52.S;
                                                                            if (bl4) break block57;
                                                                            if (bl2 == bl3) break block58;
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
                                                                boolean bl3 = this.V;
                                                                bl3 = e52.V;
                                                            }
                                                            try {
                                                                try {
                                                                    if (bl4) break block59;
                                                                    if (bl2 == bl3) break block60;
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
                                                        boolean bl3 = this.Q;
                                                        bl3 = e52.Q;
                                                    }
                                                    try {
                                                        try {
                                                            if (bl4) break block61;
                                                            if (bl2 == bl3) break block62;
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
                                                boolean bl3 = this.D;
                                                bl3 = e52.D;
                                            }
                                            try {
                                                try {
                                                    if (bl4) break block63;
                                                    if (bl2 == bl3) break block64;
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
                                        boolean bl3 = this.w;
                                        bl3 = e52.w;
                                    }
                                    try {
                                        try {
                                            if (bl4) break block65;
                                            if (bl2 == bl3) break block66;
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
                                boolean bl3 = this.T;
                                bl3 = e52.T;
                            }
                            try {
                                try {
                                    if (bl4) break block67;
                                    if (bl2 == bl3) break block68;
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
                        boolean bl3 = this.b;
                        bl3 = e52.b;
                    }
                    try {
                        try {
                            if (bl4) break block69;
                            if (bl2 == bl3) break block70;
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
                    bl2 = this.B;
                    if (bl4) break block71;
                    bl3 = e52.B;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2 != bl3) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            bl2 = true;
        }
        return bl2;
    }

    public static void G(boolean bl2) {
        R = bl2;
    }

    public static boolean v() {
        return R;
    }

    public static boolean I() {
        boolean bl2 = ReflectionUtil41.v();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil41.a(numberFormatException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil41.a = KeyCombiner.a(3625896299889374017L, 111167478409407990L, MethodHandles.lookup().lookupClass()).a(131847218772200L);
                        var20 = ReflectionUtil41.a ^ 25369985820272L;
                        ReflectionUtil41.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)false, (long)6924344349554157692L, (long)var20);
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
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "\u00cb\u0088^\u00ea\u00b1\u0080{\u00ca\u00ab\u00c4G\u00a8y\u00b4\u00f5\u0084 \u00ee\u0016\u0017\u00aa$C\u00a5\u00b8\u000f\u00c8\u00e0]OV<+\u0097\u009e\u00a4]}WatermarkWidget\u001f\u00bbSK\u00f2\u00f6\u00ff\u0082\u009b\u000b\u0018<\u00db\u00da`\u0006\u00bb\u00a3\u001d\u00f8x\n\u0086a_\t\u00a7\u00e0\u00a0\u0006\u00bc*\u0099OT\u0010\u0088\u0080 g\u00e7\nD zO\u0098\u0001\u00dbL\u00fc\u00e8(T\u00a5\u00f5\u0007\u00c4\u00e4\u00c7\u00160X\u00f1\u00e5\u0092\u0010\u00c9\u0082'#\u00fd3\u001d\b9\u00f8\u00df^/n7\u00a6\u00b7\u00bb\u0099\u008dhB\u008c\u001b\u008b\u00c3 \u00fd\u00cef\u009e3\u00b0B9\u00be\u009a\u00b4\u0019\u0083+|\u0086\u00d59+\u0086\u008c\u00e2L\u0006\u0016\u00b4\u00ca]\u0012\u00884\u00f3\u0018S>\u00b6m\u0016ar\u008eI\u0097\u0088T\u00f2T\u00c4v\u00b7y^\u00cd8`+s\u0018\u00de\u000e77\u00abT\u000b\u00c2\u0011\u00ab\u0018\u00e4\u007f$\u0080)O\t)\u00e8\u0005({;";
                        var17_6 = "\u00cb\u0088^\u00ea\u00b1\u0080{\u00ca\u00ab\u00c4G\u00a8y\u00b4\u00f5\u0084 \u00ee\u0016\u0017\u00aa$C\u00a5\u00b8\u000f\u00c8\u00e0]OV<+\u0097\u009e\u00a4]}WatermarkWidget\u001f\u00bbSK\u00f2\u00f6\u00ff\u0082\u009b\u000b\u0018<\u00db\u00da`\u0006\u00bb\u00a3\u001d\u00f8x\n\u0086a_\t\u00a7\u00e0\u00a0\u0006\u00bc*\u0099OT\u0010\u0088\u0080 g\u00e7\nD zO\u0098\u0001\u00dbL\u00fc\u00e8(T\u00a5\u00f5\u0007\u00c4\u00e4\u00c7\u00160X\u00f1\u00e5\u0092\u0010\u00c9\u0082'#\u00fd3\u001d\b9\u00f8\u00df^/n7\u00a6\u00b7\u00bb\u0099\u008dhB\u008c\u001b\u008b\u00c3 \u00fd\u00cef\u009e3\u00b0B9\u00be\u009a\u00b4\u0019\u0083+|\u0086\u00d59+\u0086\u008c\u00e2L\u0006\u0016\u00b4\u00ca]\u0012\u00884\u00f3\u0018S>\u00b6m\u0016ar\u008eI\u0097\u0088T\u00f2T\u00c4v\u00b7y^\u00cd8`+s\u0018\u00de\u000e77\u00abT\u000b\u00c2\u0011\u00ab\u0018\u00e4\u007f$\u0080)O\t)\u00e8\u0005({;".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil41.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0099\u00da\u00a1;\u00af\r\u001a\u00ed\u0003i\u0086\u00bc\u00c7\u00c0\u00b6Y\u00172Sb\u001f\u00b5l'\u0010\u00c1\u00f2\u0090=\u000b\u00d46\u00c1\u00ec\u00f4\u00e4\u00b2!\u00f8\u00ed\u00e3";
                            var17_6 = "\u0099\u00da\u00a1;\u00af\r\u001a\u00ed\u0003i\u0086\u00bc\u00c7\u00c0\u00b6Y\u00172Sb\u001f\u00b5l'\u0010\u00c1\u00f2\u0090=\u000b\u00d46\u00c1\u00ec\u00f4\u00e4\u00b2!\u00f8\u00ed\u00e3".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil41.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                ReflectionUtil41.c = var18_3;
                ReflectionUtil41.d = new String[10];
                ReflectionUtil41.h = new HashMap<K, V>(13);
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
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "I\u00e9>\u00ecB\u00fe\u00d9~\u00fb\u00849\u00d4\u00bc\u0018\t\u00c7#\u00ad62\u00b2\u0012\u00ba! (D\u0084\u00a20<\u00af\u00df}l\u000b\u009f\u0087G\u00cf\u0098\u009e\u00ae\u00ea#\u00c8\u00bc\r\u00c2\u0005S\u00b5j\u00c6\u00d9\u00d2";
                var5_15 = "I\u00e9>\u00ecB\u00fe\u00d9~\u00fb\u00849\u00d4\u00bc\u0018\t\u00c7#\u00ad62\u00b2\u0012\u00ba! (D\u0084\u00a20<\u00af\u00df}l\u000b\u009f\u0087G\u00cf\u0098\u009e\u00ae\u00ea#\u00c8\u00bc\r\u00c2\u0005S\u00b5j\u00c6\u00d9\u00d2".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "t=\u00bba:\u0002\u0000S@\u001e\u0099\u00b7\u00ca\u00b6\u00ec\u0003";
                    var5_15 = "t=\u00bba:\u0002\u0000S@\u001e\u0099\u00b7\u00ca\u00b6\u00ec\u0003".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil41.f = var6_12;
        ReflectionUtil41.g = new Integer[9];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2F46;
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
                throw new RuntimeException("su/catlean/ReflectionUtil41", exception);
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
            ReflectionUtil41.d[n11] = ReflectionUtil41.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil41.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil41" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x34F2;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil41", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil41.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil41.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil41" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil41.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil41.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

