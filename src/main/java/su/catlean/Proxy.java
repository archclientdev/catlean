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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil24;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ProxySerializer;

@Serializable
public final class Proxy {
    @NotNull
    public static final JsonUtil24 D;
    @NotNull
    private String w;
    @NotNull
    private String d;
    private int E;
    @NotNull
    private String l;
    @NotNull
    private String n;
    private boolean Y;
    private int M;
    private static int[] F;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public Proxy(@NotNull String id2, long a10, @NotNull String ip2, int port, @NotNull String user, @NotNull String password, boolean socks4, int ping) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)Proxy.a("v", (int)24006, (long)(0x96F5969350BA7C6L ^ a10))));
        Intrinsics.checkNotNullParameter(ip2, (String)((Object)Proxy.a("v", (int)13613, (long)(0x1EA1C3CB3AC94F2BL ^ a10))));
        Intrinsics.checkNotNullParameter(user, (String)((Object)Proxy.a("v", (int)14717, (long)(0x52AB2A0B86C7C374L ^ a10))));
        Intrinsics.checkNotNullParameter(password, (String)((Object)Proxy.a("v", (int)23873, (long)(0x44667B29D7102745L ^ a10))));
        this.w = id2;
        this.d = ip2;
        this.E = port;
        this.l = user;
        this.n = password;
        this.Y = socks4;
        this.M = ping;
    }

    public Proxy(String string, String string2, int n10, String string3, String string4, boolean bl2, long l10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x7EA150A202F7L;
        if ((n12 & Proxy.b("n", (int)4829, (long)(0x1CD92C7E915A8A2EL ^ l10))) != 0) {
            n11 = -1;
        }
        this(string, l11, string2, n10, string3, string4, bl2, n11);
    }

    @NotNull
    public final String a() {
        return this.w;
    }

    public final void c(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)Proxy.a("v", (int)32369, (long)(0x246963D27C0F4D05L ^ a10))));
        this.w = string;
    }

    @NotNull
    public final String W() {
        return this.d;
    }

    public final void s(int a10, char a11, @NotNull String string, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(string, (String)((Object)Proxy.a("v", (int)20404, (long)(0x29855094D03502A7L ^ l10))));
        this.d = string;
    }

    public final int b() {
        return this.E;
    }

    public final void s(int n10) {
        this.E = n10;
    }

    @NotNull
    public final String R() {
        return this.l;
    }

    public final void A(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)Proxy.a("v", (int)32369, (long)(0x24697FAD8F3A311DL ^ a10))));
        this.l = string;
    }

    @NotNull
    public final String M() {
        return this.n;
    }

    public final void F(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)Proxy.a("v", (int)32369, (long)(0x24693C2EA468B0E3L ^ a10))));
        this.n = string;
    }

    public final boolean k() {
        return this.Y;
    }

    public final void V(boolean bl2) {
        this.Y = bl2;
    }

    public final int S() {
        return this.M;
    }

    public final void j(int n10) {
        this.M = n10;
    }

    @Transient
    public static void H() {
    }

    @NotNull
    public final String C() {
        return this.w;
    }

    @NotNull
    public final String z() {
        return this.d;
    }

    public final int e() {
        return this.E;
    }

    @NotNull
    public final String p() {
        return this.l;
    }

    @NotNull
    public final String n() {
        return this.n;
    }

    public final boolean F() {
        return this.Y;
    }

    public final int P() {
        return this.M;
    }

    @NotNull
    public final Proxy P(long a10, @NotNull String id2, @NotNull String ip2, int port, @NotNull String user, @NotNull String password, boolean socks4, int ping) {
        long l10 = (a10 = a ^ a10) ^ 0x6B0FA904141DL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)Proxy.a("v", (int)1871, (long)(0x1E43DCB6207F7D74L ^ a10))));
        Intrinsics.checkNotNullParameter(ip2, (String)((Object)Proxy.a("v", (int)5041, (long)(0x46A17F95301EE981L ^ a10))));
        Intrinsics.checkNotNullParameter(user, (String)((Object)Proxy.a("v", (int)428, (long)(0x2886B2AE40B67B9BL ^ a10))));
        Intrinsics.checkNotNullParameter(password, (String)((Object)Proxy.a("v", (int)4580, (long)(0xDD22D95CDA1EBD1L ^ a10))));
        return new Proxy(id2, l10, ip2, port, user, password, socks4, ping);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static Proxy K(Proxy var0, int var1Fixall, String var2_2, char var3_3, String var4_4, int var5_5, String var6_6, String var7_7, boolean var8_8, int var9_9, int var10_10, int var11_11, Object var12_12) {
        block34: {
            block33: {
                block31: {
                    block32: {
                        block29: {
                            block30: {
                                block27: {
                                    block28: {
                                        block25: {
                                            block26: {
                                                block23: {
                                                    block24: {
                                                        block21: {
                                                            block22: {
                                                                var13_13 = ((long)var1Fixall << 32 | (long)var3_3 << 48 >>> 32 | (long)var11_11 << 48 >>> 48) ^ Proxy.a;
                                                                var15_14 = var13_13 ^ 42459766027066L;
                                                                var17_15 = ReflectionInterop.a("A", (long)7393746556096337732L, (long)var13_13);
                                                                try {
                                                                    EnumHolder135 = var10_10 & 1;
                                                                    if (var17_15 == null) break block21;
                                                                    if (EnumHolder135 == 0) break block22;
                                                                }
                                                                catch (NumberFormatException Proxy) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var2_2 = var0.w;
                                                            }
                                                            EnumHolder135 = var10_10 & WatermarkWidget;
                                                        }
                                                        try {
                                                            ShaderManager = var17_15;
                                                            if (var3_3 > '\u0000') {
                                                                if (ShaderManager == null) break block23;
                                                                if (EnumHolder135 == 0) break block24;
                                                            }
                                                            ** GOTO lbl35
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var4_4 = var0.d;
                                                    }
                                                    EnumHolder135 = var10_10 & 4;
                                                }
                                                try {
                                                    ShaderManager = var17_15;
lbl35:
                                                    // WatermarkWidget sources

                                                    if (var11_11 >= 0) {
                                                        if (ShaderManager == null) break block25;
                                                        if (EnumHolder135 == 0) break block26;
                                                    }
                                                    ** GOTO lbl50
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                var5_5 = var0.E;
                                            }
                                            EnumHolder135 = var10_10 & Proxy.b("n", (int)19819, (long)(3078600953502180462L ^ var13_13));
                                        }
                                        try {
                                            ShaderManager = var17_15;
lbl50:
                                            // WatermarkWidget sources

                                            if (var11_11 > 0) {
                                                if (ShaderManager == null) break block27;
                                                if (EnumHolder135 == 0) break block28;
                                            }
                                            ** GOTO lbl65
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        var6_6 = var0.l;
                                    }
                                    EnumHolder135 = var10_10 & Proxy.b("n", (int)1811, (long)(131949872893783575L ^ var13_13));
                                }
                                try {
                                    ShaderManager = var17_15;
lbl65:
                                    // WatermarkWidget sources

                                    if (var3_3 > '\u0000') {
                                        if (ShaderManager == null) break block29;
                                        if (EnumHolder135 == 0) break block30;
                                    }
                                    ** GOTO lbl80
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var7_7 = var0.n;
                            }
                            EnumHolder135 = var10_10 & Proxy.b("n", (int)20225, (long)(3221779285457151491L ^ var13_13));
                        }
                        try {
                            ShaderManager = var17_15;
lbl80:
                            // WatermarkWidget sources

                            if (var1Fixall > 0) {
                                if (ShaderManager == null) break block31;
                                if (EnumHolder135 == 0) break block32;
                            }
                            ** GOTO lbl96
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        var8_8 = var0.Y;
                    }
                    EnumHolder135 = var10_10 & Proxy.b("n", (int)23642, (long)(8550847528899360089L ^ var13_13));
                }
                try {
                    try {
                        ShaderManager = var17_15;
lbl96:
                        // WatermarkWidget sources

                        if (ShaderManager == null) break block33;
                        if (EnumHolder135 == 0) break block34;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = var0.M;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            var9_9 = EnumHolder135;
        }
        return var0.P(var15_14, var2_2, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x12CAEB74A293L;
        int n10 = this.M;
        boolean bl2 = this.Y;
        String string = this.n;
        String string2 = this.l;
        int n11 = this.E;
        String string3 = this.d;
        String string4 = this.w;
        long cfr_ignored_0 = 0x5AF46A06D28F91FEL ^ l10;
        long cfr_ignoredFixall = 0x25A41BB5481BD892L ^ l10;
        long cfr_ignored_2 = 0x37D2F52A85977A73L ^ l10;
        long cfr_ignored_3 = 0x56E8C2A68B40615DL ^ l10;
        long cfr_ignored_4 = 0x4698BF7119CFAEEBL ^ l10;
        long cfr_ignored_5 = 0x51529F849318B349L ^ l10;
        long cfr_ignored_6 = 0x273D05E966CDF04AL ^ l10;
        return "Proxy(id=" + string4 + ", ip=" + string3 + ", port=" + n11 + ", user=" + string2 + ", password=" + string + ", socks4=" + bl2 + ", ping=" + n10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x2568CECA659BL;
        int n11 = this.w.hashCode();
        long cfr_ignored_0 = 0x77DABC0F725442C3L ^ l10;
        n11 = n11 * 31 + this.d.hashCode();
        String string = "[I@6f1b8544";
        long cfr_ignoredFixall = 0x2FD9A501AFD9ED7BL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.E);
        long cfr_ignored_2 = 0x2FD9A501AFD9ED7BL ^ l10;
        n11 = n11 * 31 + this.l.hashCode();
        long cfr_ignored_3 = 0x2FD9A501AFD9ED7BL ^ l10;
        n11 = n11 * 31 + this.n.hashCode();
        long cfr_ignored_4 = 0x2FD9A501AFD9ED7BL ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.Y);
        long cfr_ignored_5 = 0x2FD9A501AFD9ED7BL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.M);
        try {
            n10 = n11;
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)8093655035460468343L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block53: {
            int n11;
            block51: {
                Proxy v12;
                String string;
                block52: {
                    block49: {
                        block50: {
                            block47: {
                                block48: {
                                    block45: {
                                        block46: {
                                            block43: {
                                                block44: {
                                                    block41: {
                                                        block42: {
                                                            Object object;
                                                            block39: {
                                                                block40: {
                                                                    block37: {
                                                                        block38: {
                                                                            long l10 = a ^ 0x63B8A09066CL;
                                                                            string = "[I@6f1b8544";
                                                                            try {
                                                                                try {
                                                                                    object = this;
                                                                                    if (string == null) break block37;
                                                                                    if (object != other) break block38;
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
                                                                            if (string == null) break block39;
                                                                            if (object instanceof Proxy) break block40;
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
                                                            v12 = (Proxy)object;
                                                            try {
                                                                try {
                                                                    n10 = Intrinsics.areEqual(this.w, v12.w);
                                                                    if (string == null) break block41;
                                                                    if (n10 != 0) break block42;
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
                                                        n10 = Intrinsics.areEqual(this.d, v12.d);
                                                    }
                                                    try {
                                                        try {
                                                            if (string == null) break block43;
                                                            if (n10 != 0) break block44;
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
                                                n10 = this.E;
                                            }
                                            try {
                                                try {
                                                    if (string == null) break block45;
                                                    if (n10 == v12.E) break block46;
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
                                        n10 = Intrinsics.areEqual(this.l, v12.l) ? 1 : 0;
                                    }
                                    try {
                                        try {
                                            if (string == null) break block47;
                                            if (n10 != 0) break block48;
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
                                n10 = Intrinsics.areEqual(this.n, v12.n) ? 1 : 0;
                            }
                            try {
                                try {
                                    if (string == null) break block49;
                                    if (n10 != 0) break block50;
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
                        n10 = this.Y ? 1 : 0;
                    }
                    try {
                        try {
                            n11 = v12.Y;
                            if (string == null) break block51;
                            if (n10 == n11) break block52;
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
                    n10 = this.M;
                    if (string == null) break block53;
                    n11 = v12.M;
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

    @JvmStatic
    public static final void e(Proxy self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.w);
        output.encodeStringElement(serialDesc, 1, self.d);
        output.encodeIntElement(serialDesc, WatermarkWidget, self.E);
        output.encodeStringElement(serialDesc, 3, self.l);
        output.encodeStringElement(serialDesc, 4, self.n);
        output.encodeBooleanElement(serialDesc, 5, self.Y);
    }

    public Proxy(int seen0, String id2, String ip2, int port, String user, long a10, String password, boolean socks4, SerializationConstructorMarker serializationConstructorMarker) {
        if (Proxy.b("n", (int)32489, (long)(0x7B4A303C585B11DFL ^ (a10 = a ^ a10))) != (Proxy.b("n", (int)24226, (long)(0x9416936C4963193L ^ a10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)Proxy.b("n", (int)24226, (long)(0x9416936C4963193L ^ a10)), ProxySerializer.q.getDescriptor());
        }
        this.w = id2;
        this.d = ip2;
        this.E = port;
        this.l = user;
        this.n = password;
        this.Y = socks4;
        this.M = -1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Proxy.a = KeyCombiner.a(276225773842245443L, 6894243968784811520L, MethodHandles.lookup().lookupClass()).a(41365033291655L);
                        var20 = Proxy.a ^ 98284539536367L;
                        Proxy.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[3], (long)-709866336297764861L, (long)var20);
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
                        var18_3 = new String[17];
                        var16_4 = 0;
                        var15_5 = "\u00d7\u000b\"\u009c\u00aa\u0014\u00b0\u00d3:n\u00b5X\u0095\u0001\u00dd-\u0010\u00ce\u0005y\u0087:\u0094\u009a\u00f4\u00cf\u00e11\u00a5@_[b\u0010\u0012\u00fd\u009e\u00c6\u00a5\u000e\u00f3\u00fc[\u00aa\u00fb3\u0090\u00d3KU\u0018\u00a6\u000b\u009f\u0011\u00a7\u00a6\u00d5v\u00aa\u00a6^R\u00f25\u0006b\u00c4y/\u00fb\u001d\u00c7\u00b0?\u0010k\u00843\u00e9g\u0082\u00d8XG\u0003\u00b6\u00d5\u00eb\u0094\n] \u0099a\u000b\u00cd I\u00d6\u00bd\u009c\u0088\u0084[\u0086i\u00c2\u00a1\u0096\u0080\u0000\u0097!&\u008b\u0002\u00f4\\K\u00b2\u00f2\u008e\u00cb\u0001\u00105\u00ebX9\u00eb\u00d1\u0094\u00b9\u00f2UFF\u00c1?sK\u0010\u0012:I\u00dbpr\u00d6 \u0084\u008c\u00eb3\u00bd\u0098\u00d2\u0082\u0010\u00d3\u00e6\t#O\u00bd\u0083\u0014_\u001b\u00d3\u00e2K*\u00d1\u00fa\u0010\u00c9\u0014,\u0088@\u0099\u0085J\u00e1\u00bae\u00f4\u009f\u0010-1\u0018\u00c6\u00f9\u00adS\u0007\u0098\u0013H\u0013\u0082\u00e8y/`\u00e1\u00bb\u0087\u0011=\u00e8\u00cd\u00c1\b\u0092\u0010]@9\u00d9m`\u00f7\u008e\u00d8\\K\u00c0\u00cfL\u00cdV\u0018\u00d8\u00df\u009b\u00a9\u0001\u009cJ\u00c5\u0085\u00f2\u00b7\u0091\"\u00dek0\"\u00f0\u00e0G\u0013\t\u00beZ\u0010v\u00f4\u0000\u00a0\u00f5\u00e0J\u00c47\u00dd\u00eb\u0005\u00cb+e\u00a9\u0010l\u008d\u008du\u00810s[\b\u00c5rV\u00ea$\u008f!";
                        var17_6 = "\u00d7\u000b\"\u009c\u00aa\u0014\u00b0\u00d3:n\u00b5X\u0095\u0001\u00dd-\u0010\u00ce\u0005y\u0087:\u0094\u009a\u00f4\u00cf\u00e11\u00a5@_[b\u0010\u0012\u00fd\u009e\u00c6\u00a5\u000e\u00f3\u00fc[\u00aa\u00fb3\u0090\u00d3KU\u0018\u00a6\u000b\u009f\u0011\u00a7\u00a6\u00d5v\u00aa\u00a6^R\u00f25\u0006b\u00c4y/\u00fb\u001d\u00c7\u00b0?\u0010k\u00843\u00e9g\u0082\u00d8XG\u0003\u00b6\u00d5\u00eb\u0094\n] \u0099a\u000b\u00cd I\u00d6\u00bd\u009c\u0088\u0084[\u0086i\u00c2\u00a1\u0096\u0080\u0000\u0097!&\u008b\u0002\u00f4\\K\u00b2\u00f2\u008e\u00cb\u0001\u00105\u00ebX9\u00eb\u00d1\u0094\u00b9\u00f2UFF\u00c1?sK\u0010\u0012:I\u00dbpr\u00d6 \u0084\u008c\u00eb3\u00bd\u0098\u00d2\u0082\u0010\u00d3\u00e6\t#O\u00bd\u0083\u0014_\u001b\u00d3\u00e2K*\u00d1\u00fa\u0010\u00c9\u0014,\u0088@\u0099\u0085J\u00e1\u00bae\u00f4\u009f\u0010-1\u0018\u00c6\u00f9\u00adS\u0007\u0098\u0013H\u0013\u0082\u00e8y/`\u00e1\u00bb\u0087\u0011=\u00e8\u00cd\u00c1\b\u0092\u0010]@9\u00d9m`\u00f7\u008e\u00d8\\K\u00c0\u00cfL\u00cdV\u0018\u00d8\u00df\u009b\u00a9\u0001\u009cJ\u00c5\u0085\u00f2\u00b7\u0091\"\u00dek0\"\u00f0\u00e0G\u0013\t\u00beZ\u0010v\u00f4\u0000\u00a0\u00f5\u00e0J\u00c47\u00dd\u00eb\u0005\u00cb+e\u00a9\u0010l\u008d\u008du\u00810s[\b\u00c5rV\u00ea$\u008f!".length();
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
                            var18_3[var16_4++] = Proxy.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00b6\u0017\u009bGu\u00baXH\u00a8\u00ea\u00f9\u00ae\u001f\u00da\u00b8R{\u00e4\r\u00ff\u00b0%\r\u0082\u008dj\u00cd\u00e4\u0010\u00ebs}\u0010\u00ce\u009b\u000f9\u0090\u00a4@1\u00df\u00a2\"\u00b1\u009c\u0013s\u00fe";
                            var17_6 = "\u00b6\u0017\u009bGu\u00baXH\u00a8\u00ea\u00f9\u00ae\u001f\u00da\u00b8R{\u00e4\r\u00ff\u00b0%\r\u0082\u008dj\u00cd\u00e4\u0010\u00ebs}\u0010\u00ce\u009b\u000f9\u0090\u00a4@1\u00df\u00a2\"\u00b1\u009c\u0013s\u00fe".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = Proxy.a(var19_9).intern();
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
                Proxy.b = var18_3;
                Proxy.c = new String[17];
                Proxy.h = new HashMap<K, V>(13);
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
                var4_14 = "\u0097T\u00cd\u00a3\\ \u00dc$q\u00b6e3,\u0086\u00c7\u0010\u00b2\u0097\u0018,X\u00b7?L#uog\u008bY\u00ec|\u0081\u009e>\u0012*`\u00afL\u00b5E`}\u001f6|r\u00c4\u00d7\u0013\u00e3\u00ec\u00bfw\u00d5";
                var5_15 = "\u0097T\u00cd\u00a3\\ \u00dc$q\u00b6e3,\u0086\u00c7\u0010\u00b2\u0097\u0018,X\u00b7?L#uog\u008bY\u00ec|\u0081\u009e>\u0012*`\u00afL\u00b5E`}\u001f6|r\u00c4\u00d7\u0013\u00e3\u00ec\u00bfw\u00d5".length();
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
                    var4_14 = "X\u00a6n\u00b8\u0093\u00a6\u00edH\u0090Ll\u00df\u00acJ\u009f{";
                    var5_15 = "X\u00a6n\u00b8\u0093\u00a6\u00edH\u0090Ll\u00df\u00acJ\u009f{".length();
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
        Proxy.f = var6_12;
        Proxy.g = new Integer[9];
        Proxy.D = new JsonUtil24(null);
    }

    public static void C(int[] nArray) {
        F = nArray;
    }

    public static int[] l() {
        return F;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7A94;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/Proxy", exception);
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
            Proxy.c[n11] = Proxy.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Proxy.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Proxy" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xEBE;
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
                throw new RuntimeException("su/catlean/Proxy", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Proxy.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Proxy.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Proxy" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Proxy.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Proxy.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

