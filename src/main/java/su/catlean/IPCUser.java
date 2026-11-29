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
import kotlin.text.StringsKt;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil13;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil28;
import su.catlean.ReflectionInterop;

@Serializable
public final class IPCUser {
    @NotNull
    public static final JsonUtil13 h;
    @NotNull
    private String c;
    @NotNull
    private String l;
    @NotNull
    private String R;
    private static int[] f;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;

    public IPCUser(long a10, @NotNull String id2, @NotNull String username, @NotNull String avatar) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)IPCUser.a("w", (int)26893, (long)(0xDD4BF971A697B3BL ^ a10))));
        Intrinsics.checkNotNullParameter(username, (String)((Object)IPCUser.a("w", (int)14060, (long)(0x30932D1D850EA4D6L ^ a10))));
        Intrinsics.checkNotNullParameter(avatar, (String)((Object)IPCUser.a("w", (int)18618, (long)(0x203D5686A8D9DA85L ^ a10))));
        this.c = id2;
        this.l = username;
        this.R = avatar;
    }

    public IPCUser(int n10, String object, String object2, String object3, int n11, char c10, short s10, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x59599F4DA85BL;
        if ((n11 & 1) != 0) {
            object = IPCUser.a("w", (int)15806, (long)(0x271E3BF13C549C75L ^ l10));
        }
        if ((n11 & WatermarkWidget) != 0) {
            object2 = IPCUser.a("w", (int)25208, (long)(0x6264A36C22FCC3A7L ^ l10));
        }
        if ((n11 & 4) != 0) {
            object3 = IPCUser.a("w", (int)25208, (long)(0x6264A36C22FCC3A7L ^ l10));
        }
        this(l11, (String)object, (String)object2, (String)object3);
    }

    @NotNull
    public final String P() {
        return this.c;
    }

    public final void k(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)IPCUser.a("w", (int)28321, (long)(0x55EE8C232C58099AL ^ a10))));
        this.c = string;
    }

    @NotNull
    public final String V() {
        return this.l;
    }

    public final void p(@NotNull String string, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)IPCUser.a("w", (int)28321, (long)(0x55EED9BF65863DFEL ^ a10))));
        this.l = string;
    }

    @NotNull
    public final String G() {
        return this.R;
    }

    public final void E(int a10, char a11, short a12, @NotNull String string) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(string, (String)((Object)IPCUser.a("w", (int)15354, (long)(0x3192E3B1709EF386L ^ l10))));
        this.R = string;
    }

    @NotNull
    public final String g(int size, boolean forcePng, long a10) {
        String string;
        block6: {
            int n10;
            Object object;
            String string2;
            block4: {
                block5: {
                    a10 = a ^ a10;
                    CallSite callSite = ReflectionInterop.a("A", (long)2963249927735804420L, (long)a10);
                    try {
                        try {
                            string2 = this.R;
                            object = IPCUser.a("w", (int)14731, (long)(0x1EFA9B507E0668E0L ^ a10));
                            n10 = 0;
                            if (callSite != null) break block4;
                            if (!StringsKt.startsWith$default(string2, (String)object, n10 != 0, WatermarkWidget, null)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (forcePng) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    int n11 = size;
                    String string3 = this.R;
                    String string4 = this.c;
                    string = (String)((Object)IPCUser.a("w", (int)24265, (long)(0x6AF57F5340C08FA3L ^ a10))) + string4 + "/" + string3 + (String)((Object)IPCUser.a("w", (int)9839, (long)(0x5A5BDBCBE18EF700L ^ a10))) + n11;
                    break block6;
                }
                string2 = this.c;
                object = this.R;
                n10 = size;
            }
            int n12 = n10;
            CallSite callSite = object;
            String string5 = string2;
            string = (String)((Object)IPCUser.a("w", (int)1485, (long)(0x19B73524B93B54A5L ^ a10))) + string5 + "/" + (String)((Object)callSite) + (String)((Object)IPCUser.a("w", (int)18913, (long)(0x79985F9A596F188CL ^ a10))) + n12;
        }
        return string;
    }

    /*
     * WARNING - void declaration
     */
    public static String N(IPCUser ex2, int object, boolean bl2, int n10, Object object2, long l10) {
        boolean bl3;
        long l11;
        block7: {
            boolean bl4;
            block6: {
                CallSite callSite;
                block4: {
                    void var3_4;
                    block5: {
                        long l12;
                        l11 = (l12 = a ^ l12) ^ 0x6B2707D84C20L;
                        callSite = ReflectionInterop.a("A", (long)-106961722378758760L, (long)l12);
                        try {
                            bl4 = var3_4 & 1;
                            if (callSite != null) break block4;
                            if (!bl4) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = IPCUser.b("k", (int)11102, (long)(0x141F1AAA7BFB8725L ^ l12));
                    }
                    bl4 = var3_4 & WatermarkWidget;
                }
                try {
                    if (callSite != null) break block6;
                    if (!bl4) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        return ex2.g((int)object, bl3, l11);
    }

    @NotNull
    public final String g() {
        return this.c;
    }

    @NotNull
    public final String J() {
        return this.l;
    }

    @NotNull
    public final String r() {
        return this.R;
    }

    @NotNull
    public final IPCUser P(@NotNull String id2, @NotNull String username, @NotNull String avatar, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2268F12A0AB4L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)IPCUser.a("w", (int)13524, (long)(0x72403B7410FB37E9L ^ a10))));
        Intrinsics.checkNotNullParameter(username, (String)((Object)IPCUser.a("w", (int)2510, (long)(0x1AD405F5F4340AF7L ^ a10))));
        Intrinsics.checkNotNullParameter(avatar, (String)((Object)IPCUser.a("w", (int)30183, (long)(0xD56331E147C76D8L ^ a10))));
        return new IPCUser(l10, id2, username, avatar);
    }

    public static IPCUser o(IPCUser ex2, String string, long l10, String string2, String string3, int n10, Object object) {
        int n11;
        long l11;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        l11 = (l10 = a ^ l10) ^ 0x77D8DBEBC574L;
                        callSite = ReflectionInterop.a("A", (long)2704843953613835922L, (long)l10);
                        try {
                            n11 = n10 & 1;
                            if (callSite != null) break block5;
                            if (n11 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        string = ex2.c;
                    }
                    n11 = n10 & WatermarkWidget;
                }
                try {
                    if (callSite != null) break block7;
                    if (n11 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string2 = ex2.l;
            }
            n11 = n10 & 4;
        }
        if (n11 != 0) {
            string3 = ex2.R;
        }
        return ex2.P(string, string2, string3, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2DDCF37990E8L;
        String string = this.R;
        String string2 = this.l;
        String string3 = this.c;
        long cfr_ignored_0 = 0x7AF55D9E6BFF1B6FL ^ l10;
        long cfr_ignoredFixall = 0x68D0C89E02F0C7AFL ^ l10;
        long cfr_ignored_2 = 0x29ECE4C85DB75184L ^ l10;
        return "IPCUser(id=" + string3 + ", username=" + string2 + ", avatar=" + string + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x6CB49DBF570CL;
        int n10 = this.c.hashCode();
        long cfr_ignored_0 = 0x62881BDA5413D385L ^ l10;
        n10 = n10 * 31 + this.l.hashCode();
        long cfr_ignoredFixall = 0xCC48520CD6E5CDBL ^ l10;
        n10 = n10 * 31 + this.R.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                CallSite callSite;
                block26: {
                    IPCUser ex2;
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0x6EEA0ED957A0L;
                                                callSite = ReflectionInterop.a("A", (long)-3662101356696639946L, (long)l10);
                                                try {
                                                    try {
                                                        object = this;
                                                        if (callSite != null) break block20;
                                                        if (object != other) break block21;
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
                                                if (callSite != null) break block22;
                                                if (object instanceof IPCUser) break block23;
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
                                ex2 = (IPCUser)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.c, ex2.c);
                                        if (callSite != null) break block24;
                                        if (bl2) break block25;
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
                            bl2 = Intrinsics.areEqual(this.l, ex2.l);
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
                                if (bl2) break block27;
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
                    bl2 = Intrinsics.areEqual(this.R, ex2.R);
                }
                try {
                    try {
                        if (callSite != null) break block28;
                        if (bl2) break block29;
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
    @JvmStatic
    public static final void N(IPCUser self, long a, CompositeEncoder output, SerialDescriptor serialDesc) {
        block41: {
            block42: {
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        block33: {
                                            block34: {
                                                block31: {
                                                    block32: {
                                                        a = IPCUser.a ^ a;
                                                        var5_4 = ReflectionInterop.a("A", (long)-8948390754126223157L, (long)a);
                                                        try {
                                                            try {
                                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 0);
                                                                if (var5_4 != null) break block31;
                                                                if (!EnumHolder135) break block32;
                                                            }
                                                            catch (NumberFormatException Proxy) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder135 = true;
                                                            break block33;
                                                        }
                                                        catch (NumberFormatException ShaderManager) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    EnumHolder135 = Intrinsics.areEqual(self.c, IPCUser.a("w", (int)25208, (long)(7090013142678215129L ^ a)));
                                                }
                                                try {
                                                    if (var5_4 != null) break block33;
                                                    if (EnumHolder135) break block34;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder135 = true;
                                                break block33;
                                            }
                                            EnumHolder135 = false;
                                        }
                                        try {
                                            if (a >= 0L) {
                                                if (EnumHolder135) {
                                                    output.encodeStringElement(serialDesc, 0, self.c);
                                                }
                                            }
                                            ** GOTO lbl48
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            try {
                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 1);
lbl48:
                                                // WatermarkWidget sources

                                                EnumHolder136 = var5_4;
                                                if (a > 0L) {
                                                    if (EnumHolder136 != null) break block35;
                                                    if (!EnumHolder135) break block36;
                                                }
                                                ** GOTO lbl69
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = true;
                                            break block37;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = Intrinsics.areEqual(self.l, IPCUser.a("w", (int)25208, (long)(7090013142678215129L ^ a)));
                                }
                                try {
                                    EnumHolder136 = var5_4;
lbl69:
                                    // WatermarkWidget sources

                                    if (EnumHolder136 != null) break block37;
                                    if (EnumHolder135) break block38;
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = true;
                                break block37;
                            }
                            EnumHolder135 = false;
                        }
                        try {
                            if (a >= 0L) {
                                if (EnumHolder135) {
                                    output.encodeStringElement(serialDesc, 1, self.l);
                                }
                            }
                            ** GOTO lbl94
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        try {
                            try {
                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, WatermarkWidget);
lbl94:
                                // WatermarkWidget sources

                                v10 = var5_4;
                                if (a >= 0L) {
                                    if (v10 != null) break block39;
                                    if (!EnumHolder135) break block40;
                                }
                                ** GOTO lbl115
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                            EnumHolder135 = true;
                            break block41;
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = Intrinsics.areEqual(self.R, IPCUser.a("w", (int)25208, (long)(7090013142678215129L ^ a)));
                }
                try {
                    v10 = var5_4;
lbl115:
                    // WatermarkWidget sources

                    if (v10 != null) break block41;
                    if (EnumHolder135) break block42;
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = true;
                break block41;
            }
            EnumHolder135 = false;
        }
        try {
            if (EnumHolder135) {
                output.encodeStringElement(serialDesc, WatermarkWidget, self.R);
            }
        }
        catch (NumberFormatException v14) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public IPCUser(int seen0, String RotationUtil, String username, long a, short a, String avatar, SerializationConstructorMarker serializationConstructorMarker) {
        block18: {
            block16: {
                block15: {
                    block20: {
                        var9_8 = (a << 16 | (long)a << 48 >>> 48) ^ IPCUser.a;
                        var11_9 = ReflectionInterop.a("A", (long)-573375675372940527L, (long)var9_8);
                        if ((0 & seen0) != 0) {
                            PluginExceptionsKt.throwMissingFieldException(seen0, 0, JsonUtil28.I.getDescriptor());
                        }
                        super();
                        EnumHolder135 = var11_9;
                        if (a < 0) ** GOTO lbl22
                        if (EnumHolder135 != null) break block20;
                        try {
                            if ((seen0 & 1) == 0) {
                                this.c = IPCUser.a("w", (int)25208, (long)(7090023413859672579L ^ var9_8));
                            }
                            ** GOTO lbl23
                        }
                        catch (NumberFormatException Proxy) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (a <= 0L) break block15;
                        EnumHolder135 = var11_9;
lbl22:
                        // WatermarkWidget sources

                        if (EnumHolder135 == null) break block15;
lbl23:
                        // WatermarkWidget sources

                        this.c = RotationUtil;
                    }
                    catch (NumberFormatException ShaderManager) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block17: {
                        try {
                            if (a < 0) break block16;
                            if ((seen0 & WatermarkWidget) != 0) break block17;
                            this.l = IPCUser.a("w", (int)25208, (long)(7090023413859672579L ^ var9_8));
                            if (a < 0L || var11_9 == null) break block16;
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                    }
                    this.l = username;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
            }
            try {
                block19: {
                    try {
                        if (a < 0L) break block18;
                        if ((seen0 & 4) != 0) break block19;
                        this.R = IPCUser.a("w", (int)25208, (long)(7090023413859672579L ^ var9_8));
                        if (var11_9 == null) break block18;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                }
                this.R = avatar;
            }
            catch (NumberFormatException EnumHolder137) {
                throw new NumberFormatException();
            }
        }
    }

    public IPCUser(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x1908861E58C3L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this(n10, null, null, null, (int)IPCUser.b("k", (int)14062, (long)(0x6193F7160AC2FEC4L ^ l10)), (char)n11, (short)n12, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        IPCUser.a = KeyCombiner.a(695615068871290912L, 6923475457506897417L, MethodHandles.lookup().lookupClass()).a(245133568521130L);
                        var20 = IPCUser.a ^ 27486305830L;
                        IPCUser.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)2642282092805094800L, (long)var20);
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
                        var18_3 = new String[18];
                        var16_4 = 0;
                        var15_5 = "\u001b\u001e\u00b4\u00a9hM\u0080Yd\b*%Q\u00c0!\u00aa@\u0012(\u0018E\u00fc\u008a3K\u00bd\u00e5\u00a3\u00f3\u00e6\u0014\u0096C\u00a3E@\u0010\u00f6V\u00cf\u008e\u00c9\u0015\u00fb\u00f7\u0000\u00bd\u00db\u00ad\u00ec\u00e6$\u0002\u008fW3\u00a7zr\u00e5\u00afS\u0090!\u00fd\u00b1\u00fdN\u00fcE\u0006-\u00d0\u0017\u0088\u00fb\b\u00bfIV\u00ab\u0010\u0091\u00e4\u00bf\u00c3\u009b\u00e3\u0089S\u00e3\u00aec\u00e9{\u00be%H@\u00c0\u008c\u00ac\u0010\u00ee;\u00ea\u009b\u009bk\u00dd\u00e0\u00da\u00ce\u000b\u00f3dY\u0089\u00ad\u00ae\u00c84\u008a\u0000\u00f1\u00d8\r1M[\u00e4\u00b6-\u00c5\u00e1\u001c|\u0095g{\u00ce\u00a0\u00e3\u0018\u00fe\u00ef\u00e1\u0013\u0095bI\u00ec\u0098\u00bb@\u009d\u00ec\u00fb-\\\u00fcw\u0085 =\u0006\u001f\u00c4WE\u008b\u00c6\u008a\u001fy>T\u00d6\u00f3\u00c2\u00001(\u008e'\u00d8i\u00e4\t\u00aa\u00deCP\u00ca\u00c7\u00e7\u0010\u00969\u008a\u0012J=\u00a2*\u00fb\u0085\u0086q\u007f\u001d+i\u0018ja\u00a7Ny'\u00b2J-\u009d\u0088\u00f5\u009f\u00ec\u0099\u00e7\u00d4<\u00ca\u00d4\u0015\u0013\u00b8A B\u00b1\u0094\u00a2C\u0087\u00d6\u00e1\"\u00cbB\u00834\u00dc\u00f8\u0086VH+\u0091\u00eeN\u00d4\u0019\u00ba\u00ee\u00a2ipT\u00a7\u00b1\u0010\u00cf#\u00db#\u0012\u00b4\fw\u0085\u00a5v\u00a2eF\u009e\u0089\u0018\u00bf\u00f8\u0005\u00cc\n\u00c2\u0088\u00cf\u001d\u00b3\u00fc\u0083V\u00fa\u0006\u007f\u000e\u00e2\u0089\u00cf\u0084\u00f3I\u0018\u0010\u0086\"\u00d5\u00cc\u001f9P\u00aey3\ny6P\u0013\u00ab\u0010\u008d\u00bf@\u0087\u0086\u00cb\u00cb!]\u008es\u00f6\u008ec/g \u0007O\u00cf\u00d3L\u00d1:\u00e6\u00b3\u008fB\u00be@F&\u00a17i0x\u00d95\u00f4&\u0091l\u00c0h\u00bc\u00a2\u00dc#\u0018\tO1i\u00c2\u0081\u008e\u0017-\u001e\u008c\u0090\u0014\u009d\u007fq\u00bej \u00c7\u0004\u00d9`y \u0083O\u00a3\u0087`_\u00cc\u00b6\u00a7\u0000$\u008d\u0084\u00e6j\u0087\u00c2k^{\u00a9\u00c1\u00ea\u00ffb}\u00e4=m\u0012Ms\u0010\u001f\u00c3\u00c1\u0097DP\u00af\u00e8{\u0013-HM{\u0093Z";
                        var17_6 = "\u001b\u001e\u00b4\u00a9hM\u0080Yd\b*%Q\u00c0!\u00aa@\u0012(\u0018E\u00fc\u008a3K\u00bd\u00e5\u00a3\u00f3\u00e6\u0014\u0096C\u00a3E@\u0010\u00f6V\u00cf\u008e\u00c9\u0015\u00fb\u00f7\u0000\u00bd\u00db\u00ad\u00ec\u00e6$\u0002\u008fW3\u00a7zr\u00e5\u00afS\u0090!\u00fd\u00b1\u00fdN\u00fcE\u0006-\u00d0\u0017\u0088\u00fb\b\u00bfIV\u00ab\u0010\u0091\u00e4\u00bf\u00c3\u009b\u00e3\u0089S\u00e3\u00aec\u00e9{\u00be%H@\u00c0\u008c\u00ac\u0010\u00ee;\u00ea\u009b\u009bk\u00dd\u00e0\u00da\u00ce\u000b\u00f3dY\u0089\u00ad\u00ae\u00c84\u008a\u0000\u00f1\u00d8\r1M[\u00e4\u00b6-\u00c5\u00e1\u001c|\u0095g{\u00ce\u00a0\u00e3\u0018\u00fe\u00ef\u00e1\u0013\u0095bI\u00ec\u0098\u00bb@\u009d\u00ec\u00fb-\\\u00fcw\u0085 =\u0006\u001f\u00c4WE\u008b\u00c6\u008a\u001fy>T\u00d6\u00f3\u00c2\u00001(\u008e'\u00d8i\u00e4\t\u00aa\u00deCP\u00ca\u00c7\u00e7\u0010\u00969\u008a\u0012J=\u00a2*\u00fb\u0085\u0086q\u007f\u001d+i\u0018ja\u00a7Ny'\u00b2J-\u009d\u0088\u00f5\u009f\u00ec\u0099\u00e7\u00d4<\u00ca\u00d4\u0015\u0013\u00b8A B\u00b1\u0094\u00a2C\u0087\u00d6\u00e1\"\u00cbB\u00834\u00dc\u00f8\u0086VH+\u0091\u00eeN\u00d4\u0019\u00ba\u00ee\u00a2ipT\u00a7\u00b1\u0010\u00cf#\u00db#\u0012\u00b4\fw\u0085\u00a5v\u00a2eF\u009e\u0089\u0018\u00bf\u00f8\u0005\u00cc\n\u00c2\u0088\u00cf\u001d\u00b3\u00fc\u0083V\u00fa\u0006\u007f\u000e\u00e2\u0089\u00cf\u0084\u00f3I\u0018\u0010\u0086\"\u00d5\u00cc\u001f9P\u00aey3\ny6P\u0013\u00ab\u0010\u008d\u00bf@\u0087\u0086\u00cb\u00cb!]\u008es\u00f6\u008ec/g \u0007O\u00cf\u00d3L\u00d1:\u00e6\u00b3\u008fB\u00be@F&\u00a17i0x\u00d95\u00f4&\u0091l\u00c0h\u00bc\u00a2\u00dc#\u0018\tO1i\u00c2\u0081\u008e\u0017-\u001e\u008c\u0090\u0014\u009d\u007fq\u00bej \u00c7\u0004\u00d9`y \u0083O\u00a3\u0087`_\u00cc\u00b6\u00a7\u0000$\u008d\u0084\u00e6j\u0087\u00c2k^{\u00a9\u00c1\u00ea\u00ffb}\u00e4=m\u0012Ms\u0010\u001f\u00c3\u00c1\u0097DP\u00af\u00e8{\u0013-HM{\u0093Z".length();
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
                            var18_3[var16_4++] = IPCUser.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d2F~\u001c\u00de]\u0004\u0013\u00d3\u00bd\u00ca\u00dc\u00807\u00d22\u0010,\u00fe\u00cc\u00f0g\u00e5\u00d7!\u00a1\u00f2R\u00b0w\u00dd\u00ad\u00bf";
                            var17_6 = "\u00d2F~\u001c\u00de]\u0004\u0013\u00d3\u00bd\u00ca\u00dc\u00807\u00d22\u0010,\u00fe\u00cc\u00f0g\u00e5\u00d7!\u00a1\u00f2R\u00b0w\u00dd\u00ad\u00bf".length();
                            var14_7 = 16;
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
                            var18_3[var16_4++] = IPCUser.a(var19_9).intern();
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
                IPCUser.b = var18_3;
                IPCUser.d = new String[18];
                IPCUser.j = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "I\u00f9\u008d\u00bd\u0006\u001a\u0095U`.?\n\f\u008dQ\u00bf";
                var5_15 = "I\u00f9\u008d\u00bd\u0006\u001a\u0095U`.?\n\f\u008dQ\u00bf".length();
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
                    var4_14 = "\u00db\u001d\u00fd\u00d1\u00cc}\u00db\u001e\u0089y[\u00a1\u0081/\u00c2\u00c1";
                    var5_15 = "\u00db\u001d\u00fd\u00d1\u00cc}\u00db\u001e\u0089y[\u00a1\u0081/\u00c2\u00c1".length();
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
        IPCUser.g = var6_12;
        IPCUser.i = new Integer[4];
        IPCUser.h = new JsonUtil13(null);
    }

    public static void Y(int[] nArray) {
        f = nArray;
    }

    public static int[] D() {
        return f;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7945;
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
                throw new RuntimeException("su/catlean/IPCUser", exception);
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
            IPCUser.d[n11] = IPCUser.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = IPCUser.a(n10, l10);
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
            throw new RuntimeException("su/catlean/IPCUser" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x53C9;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/IPCUser", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            IPCUser.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = IPCUser.b(n10, l10);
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
            throw new RuntimeException("su/catlean/IPCUser" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IPCUser.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IPCUser.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

