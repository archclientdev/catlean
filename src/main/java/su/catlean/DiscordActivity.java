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
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ActivitySerializer;
import su.catlean.ActivityAsset;
import su.catlean.DiscordRpcAssets;
import su.catlean.JsonUtil21;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil27;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil160;
import su.catlean.JsonUtil50;

@Serializable
public final class DiscordActivity {
    @NotNull
    public static final JsonUtil50 A;
    @Nullable
    private final String D;
    @Nullable
    private final String h;
    @NotNull
    private final ReflectionUtil160 a;
    @Nullable
    private final ActivityAsset Z;
    @Nullable
    private final List Q;
    @JvmField
    @NotNull
    private static final Lazy[] b;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;

    public DiscordActivity(@Nullable String details, @Nullable String state, @NotNull ReflectionUtil160 timestamps, @Nullable ActivityAsset assets, @Nullable List buttons, long a10) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(timestamps, (String)((Object)DiscordActivity.a("x", (int)32512, (long)(0x8A0EBDD322525DDL ^ a10))));
        this.D = details;
        this.h = state;
        this.a = timestamps;
        this.Z = assets;
        this.Q = buttons;
    }

    @Nullable
    public final String k() {
        return this.D;
    }

    @Nullable
    public final String p() {
        return this.h;
    }

    @NotNull
    public final ReflectionUtil160 y() {
        return this.a;
    }

    @Nullable
    public final ActivityAsset X() {
        return this.Z;
    }

    @Nullable
    public final List O() {
        return this.Q;
    }

    @Nullable
    public final String Q() {
        return this.D;
    }

    @Nullable
    public final String g() {
        return this.h;
    }

    @NotNull
    public final ReflectionUtil160 T() {
        return this.a;
    }

    @Nullable
    public final ActivityAsset L() {
        return this.Z;
    }

    @Nullable
    public final List P() {
        return this.Q;
    }

    @NotNull
    public final DiscordActivity S(@Nullable String details, long a10, @Nullable String state, @NotNull ReflectionUtil160 timestamps, byte a11, @Nullable ActivityAsset assets, @Nullable List buttons) {
        long l10 = (a10 << 8 | (long)a11 << 56 >>> 56) ^ c;
        long l11 = l10 ^ 0x6BFD03CCEFCEL;
        Intrinsics.checkNotNullParameter(timestamps, (String)((Object)DiscordActivity.a("x", (int)25541, (long)(0x846D212A2213D30L ^ l10))));
        return new DiscordActivity(details, state, timestamps, assets, buttons, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static DiscordActivity l(DiscordActivity var0, String var1Fixall, String var2_2, ReflectionUtil160 var3_3, ActivityAsset var4_4, List var5_5, long var6_6, int var8_7, Object var9_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        EnumHolder135 = (var6_6 = DiscordActivity.c ^ var6_6) ^ 6197218838034L;
                                        var10_9 = EnumHolder135 >>> 8;
                                        var12_10 = (int)(EnumHolder135 << 56 >>> 56);
                                        var13_11 = ReflectionInterop.a("A", (long)3425387616232333079L, (long)var6_6);
                                        try {
                                            Proxy = var8_7 & 1;
                                            if (var13_11 != false) break block11;
                                            if (Proxy == 0) break block12;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.D;
                                    }
                                    Proxy = var8_7 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var13_11;
                                    if (var6_6 >= 0L) {
                                        if (Internal36 != false) break block13;
                                        if (Proxy == 0) break block14;
                                    }
                                    ** GOTO lbl37
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = var0.h;
                            }
                            Proxy = var8_7 & 4;
                        }
                        try {
                            Internal36 = var13_11;
lbl37:
                            // WatermarkWidget sources

                            if (var6_6 > 0L) {
                                if (Internal36 != false) break block15;
                                if (Proxy == 0) break block16;
                            }
                            ** GOTO lbl52
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var3_3 = var0.a;
                    }
                    Proxy = var8_7 & DiscordActivity.b("w", (int)16436, (long)(3335444995355645197L ^ var6_6));
                }
                try {
                    Internal36 = var13_11;
lbl52:
                    // WatermarkWidget sources

                    if (Internal36 != false) break block17;
                    if (Proxy == 0) break block18;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var4_4 = var0.Z;
            }
            Proxy = var8_7 & DiscordActivity.b("w", (int)179, (long)(7155679757964170632L ^ var6_6));
        }
        if (Proxy != 0) {
            var5_5 = var0.Q;
        }
        return var0.S(var1Fixall, var10_9, var2_2, var3_3, (byte)var12_10, var4_4, var5_5);
    }

    @NotNull
    public String toString() {
        long l10 = c ^ 0x4908ABCD9BA8L;
        List list = this.Q;
        ActivityAsset bd2 = this.Z;
        ReflectionUtil160 vPhaseWidget = this.a;
        String string = this.h;
        String string2 = this.D;
        long cfr_ignored_0 = 0x5E9F42F2A4421F76L ^ l10;
        long cfr_ignoredFixall = 0x5B6056BEFC5DA9FDL ^ l10;
        long cfr_ignored_2 = 0x6584E99AD1A9BC3FL ^ l10;
        long cfr_ignored_3 = 0x761D26E2A5A1852L ^ l10;
        long cfr_ignored_4 = 0x42A09CEB8A11F289L ^ l10;
        return "Activity(details=" + string2 + ", state=" + string + ", timestamps=" + vPhaseWidget + ", assets=" + bd2 + ", buttons=" + list + ")";
    }

    public int hashCode() {
        int n10;
        block32: {
            boolean bl2;
            long l10;
            block34: {
                block33: {
                    int n11;
                    int n12;
                    int n13;
                    boolean bl3;
                    block31: {
                        List list;
                        block29: {
                            block30: {
                                int n14;
                                int n15;
                                block28: {
                                    ActivityAsset bd2;
                                    block26: {
                                        block27: {
                                            int n16;
                                            int n17;
                                            block25: {
                                                String string;
                                                block23: {
                                                    block24: {
                                                        int n18;
                                                        block22: {
                                                            String string2;
                                                            block20: {
                                                                block21: {
                                                                    l10 = c ^ 0x4AA60AB981F0L;
                                                                    bl3 = true;
                                                                    try {
                                                                        try {
                                                                            string2 = this.D;
                                                                            if (!bl3) break block20;
                                                                            if (string2 != null) break block21;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        n18 = 0;
                                                                        break block22;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                string2 = this.D;
                                                            }
                                                            n18 = string2.hashCode();
                                                        }
                                                        n13 = n18;
                                                        try {
                                                            try {
                                                                long cfr_ignored_0 = 0x36A6F7106DF7F61EL ^ l10;
                                                                n17 = n13 * 31;
                                                                string = this.h;
                                                                if (!bl3) break block23;
                                                                if (string != null) break block24;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            n16 = 0;
                                                            break block25;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    string = this.h;
                                                }
                                                n16 = string.hashCode();
                                            }
                                            n13 = n17 + n16;
                                            long cfr_ignoredFixall = 0x36A6F7106DF7F61EL ^ l10;
                                            n13 = n13 * 31 + this.a.hashCode();
                                            try {
                                                try {
                                                    long cfr_ignored_2 = 0x36A6F7106DF7F61EL ^ l10;
                                                    n15 = n13 * 31;
                                                    bd2 = this.Z;
                                                    if (!bl3) break block26;
                                                    if (bd2 != null) break block27;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                n14 = 0;
                                                break block28;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        bd2 = this.Z;
                                    }
                                    n14 = bd2.hashCode();
                                }
                                n13 = n15 + n14;
                                try {
                                    try {
                                        long cfr_ignored_3 = 0x36A6F7106DF7F61EL ^ l10;
                                        n12 = n13 * 31;
                                        list = this.Q;
                                        if (!bl3) break block29;
                                        if (list != null) break block30;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n11 = 0;
                                    break block31;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            list = this.Q;
                        }
                        n11 = ((Object)list).hashCode();
                    }
                    n13 = n12 + n11;
                    try {
                        try {
                            n10 = n13;
                            if ("[I@b8e246c" != null) break block32;
                            if (!bl3) break block33;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block34;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)7781734181615774310L, (long)l10);
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                boolean bl3;
                block38: {
                    DiscordActivity sm2;
                    block39: {
                        block36: {
                            block37: {
                                block34: {
                                    block35: {
                                        block32: {
                                            block33: {
                                                Object object;
                                                block30: {
                                                    block31: {
                                                        block28: {
                                                            block29: {
                                                                long l10 = c ^ 0x548C7C3B8BE3L;
                                                                bl3 = false;
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (bl3) break block28;
                                                                        if (object != other) break block29;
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
                                                                if (bl3) break block30;
                                                                if (object instanceof DiscordActivity) break block31;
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
                                                sm2 = (DiscordActivity)object;
                                                try {
                                                    try {
                                                        bl2 = Intrinsics.areEqual(this.D, sm2.D);
                                                        if (bl3) break block32;
                                                        if (bl2) break block33;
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
                                            bl2 = Intrinsics.areEqual(this.h, sm2.h);
                                        }
                                        try {
                                            try {
                                                if (bl3) break block34;
                                                if (bl2) break block35;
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
                                    bl2 = Intrinsics.areEqual(this.a, sm2.a);
                                }
                                try {
                                    try {
                                        if (bl3) break block36;
                                        if (bl2) break block37;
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
                            bl2 = Intrinsics.areEqual(this.Z, sm2.Z);
                        }
                        try {
                            try {
                                if (bl3) break block38;
                                if (bl2) break block39;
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
                    bl2 = Intrinsics.areEqual(this.Q, sm2.Q);
                }
                try {
                    try {
                        if (bl3) break block40;
                        if (bl2) break block41;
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

    @JvmStatic
    public static final void t(DiscordActivity self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = b;
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.D);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.h);
        output.encodeSerializableElement(serialDesc, WatermarkWidget, JsonUtil27.r, self.a);
        output.encodeNullableSerializableElement(serialDesc, 3, su.catlean.DiscordRpcAssets.X, self.Z);
        output.encodeNullableSerializableElement(serialDesc, 4, (SerializationStrategy)lazyArray[4].getValue(), self.Q);
    }

    public DiscordActivity(int seen0, String details, String state, long a10, ReflectionUtil160 timestamps, ActivityAsset assets, List buttons, SerializationConstructorMarker serializationConstructorMarker) {
        if (DiscordActivity.b("w", (int)675, (long)(0x79A08D049013D481L ^ (a10 = c ^ a10))) != (DiscordActivity.b("w", (int)26581, (long)(0x36A6C14517B5B1F5L ^ a10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)DiscordActivity.b("w", (int)26581, (long)(0x36A6C14517B5B1F5L ^ a10)), ActivitySerializer.L.getDescriptor());
        }
        this.D = details;
        this.h = state;
        this.a = timestamps;
        this.Z = assets;
        this.Q = buttons;
    }

    private static final KSerializer c() {
        return new ArrayListSerializer(JsonUtil21.M);
    }

    public static final Lazy[] n() {
        return b;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        DiscordActivity.c = KeyCombiner.a(6003960408327357070L, 1398495126057775855L, MethodHandles.lookup().lookupClass()).a(189324777171324L);
                        DiscordActivity.f = new HashMap<K, V>(13);
                        var11 = DiscordActivity.c ^ 122531597082087L;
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
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "\u00c0\f\u00bf\u001a\u00ea5\u009d\u001d\u00e5\u0083\u00d3\u00fb04X\u00a0k\u00fb\u00c6\u00c3vW\\;s\u00a9g!\u0083\u00b8\u0000\u00f0 \u00b8D,\u0091\u00e3\u008f\u0091z\AutoEz\u00ecT\u009eKm\u00ef\u00cd\u00b8L\u009co\u00b6\u00c1\u00a5U\u00f0\u00ce\u00c8\u00f1)C\u00e3 \u00ea\u009c\u00e5v\u0001F\u0016\u0090\u0085\u00c1\u000b\u0001\u00fc\u00e7\u00ff8S\u00c2Q>\u00eb\r\u00ad\u00fb\u008cLJ']\u00cf\u00b9k z\u00f1\u00af\u00f6% \u00cb\u00ab\u0000\u00b1m\u0093\u00a5\u0095op\u00dcq)\u00ff \u00cb\u00f2Mu\\}O\u00c1\u0000\u00e7\u00fd(\t\u00a70:\u001e2\u00e8W\u009f?\u0090\u0095\u00b5}x\u0001\u0003|6)\u00c5\u00b2\u0094\u0012&.\u00ec\u00e3\u00d9f\u00b5\u00f6\u00f9\u00aa\u00ce\u008a\u0018\u00128r";
                        var19_6 = "\u00c0\f\u00bf\u001a\u00ea5\u009d\u001d\u00e5\u0083\u00d3\u00fb04X\u00a0k\u00fb\u00c6\u00c3vW\\;s\u00a9g!\u0083\u00b8\u0000\u00f0 \u00b8D,\u0091\u00e3\u008f\u0091z\AutoEz\u00ecT\u009eKm\u00ef\u00cd\u00b8L\u009co\u00b6\u00c1\u00a5U\u00f0\u00ce\u00c8\u00f1)C\u00e3 \u00ea\u009c\u00e5v\u0001F\u0016\u0090\u0085\u00c1\u000b\u0001\u00fc\u00e7\u00ff8S\u00c2Q>\u00eb\r\u00ad\u00fb\u008cLJ']\u00cf\u00b9k z\u00f1\u00af\u00f6% \u00cb\u00ab\u0000\u00b1m\u0093\u00a5\u0095op\u00dcq)\u00ff \u00cb\u00f2Mu\\}O\u00c1\u0000\u00e7\u00fd(\t\u00a70:\u001e2\u00e8W\u009f?\u0090\u0095\u00b5}x\u0001\u0003|6)\u00c5\u00b2\u0094\u0012&.\u00ec\u00e3\u00d9f\u00b5\u00f6\u00f9\u00aa\u00ce\u008a\u0018\u00128r".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = DiscordActivity.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0092%R$\u00d8Gw(\u00beNz\u001ek.\t\u00c3\u00bd\u00ab\u00e8=\u00d3,\u0010\u0099v\u00e7\u00a4\u00d9\u0094CY\u00f0 \u00d2\u00fck3\u00ee\u0097\u00ec\u00b5\u00a6\u00a6\u0080\u0097c*\u00be\u00c4o\u001d\"F\u000e\u0011\u00e4\u0018\u0083[\u00e8\u00b7\u00cf\r\u00d5\u0092";
                            var19_6 = "\u0092%R$\u00d8Gw(\u00beNz\u001ek.\t\u00c3\u00bd\u00ab\u00e8=\u00d3,\u0010\u0099v\u00e7\u00a4\u00d9\u0094CY\u00f0 \u00d2\u00fck3\u00ee\u0097\u00ec\u00b5\u00a6\u00a6\u0080\u0097c*\u00be\u00c4o\u001d\"F\u000e\u0011\u00e4\u0018\u0083[\u00e8\u00b7\u00cf\r\u00d5\u0092".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = DiscordActivity.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                DiscordActivity.d = var20_3;
                DiscordActivity.e = new String[7];
                DiscordActivity.j = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "=m#\u009b\u00a90/\u0015\u007f\u0083\u0092\u00f1\u007f\u00df\u00e1\u0003";
                var5_15 = "=m#\u009b\u00a90/\u0015\u007f\u0083\u0092\u00f1\u007f\u00df\u00e1\u0003".length();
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
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u001f\u0006\u001e\u00c8L\u00a6\u008fm\u00a3\u00fa\u0092\u00beoh\u00a0\u00f9";
                    var5_15 = "\u001f\u0006\u001e\u00c8L\u00a6\u008fm\u00a3\u00fa\u0092\u00beoh\u00a0\u00f9".length();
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
lbl91:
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        DiscordActivity.g = var6_12;
        DiscordActivity.i = new Integer[4];
        DiscordActivity.A = new JsonUtil50(null);
        var22_20 = new Lazy[]{null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, c(), ()Lkotlinx/serialization/KSerializer;)())};
        DiscordActivity.b = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1DE4;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/DiscordActivity", exception);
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
            DiscordActivity.e[n11] = DiscordActivity.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DiscordActivity.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DiscordActivity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7BDB;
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
                throw new RuntimeException("su/catlean/DiscordActivity", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            DiscordActivity.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = DiscordActivity.b(n10, l10);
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
            throw new RuntimeException("su/catlean/DiscordActivity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DiscordActivity.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DiscordActivity.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

