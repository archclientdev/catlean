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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil14;
import su.catlean.ERROR;
import su.catlean.PacketData;
import su.catlean.DISPATCH;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil29;
import su.catlean.JsonUtil32;
import su.catlean.ReflectionInterop;

@Serializable
public final class PacketPayload {
    @NotNull
    public static final m j;
    @Nullable
    private final ERROR a;
    @Nullable
    private final DISPATCH K;
    @NotNull
    private final PacketData f;
    @JvmField
    @NotNull
    private static final Lazy[] p;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public PacketPayload(@Nullable ERROR evt, @Nullable DISPATCH cmd, char a10, char a11, int a12, @NotNull PacketData data) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ b;
        Intrinsics.checkNotNullParameter(data, (String)((Object)PacketPayload.a("u", (int)14958, (long)(0x657E101B796F103L ^ l10))));
        this.a = evt;
        this.K = cmd;
        this.f = data;
    }

    @Nullable
    public final ERROR c() {
        return this.a;
    }

    @Nullable
    public final DISPATCH D() {
        return this.K;
    }

    @NotNull
    public final PacketData k() {
        return this.f;
    }

    @Nullable
    public final ERROR o() {
        return this.a;
    }

    @Nullable
    public final DISPATCH R() {
        return this.K;
    }

    @NotNull
    public final PacketData m() {
        return this.f;
    }

    @NotNull
    public final PacketPayload A(@Nullable ERROR evt, @Nullable DISPATCH cmd, @NotNull PacketData data, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x60532E77D6CEL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(data, (String)((Object)PacketPayload.a("u", (int)10359, (long)(0x6BBB5BB5A4BFD401L ^ a10))));
        return new PacketPayload(evt, cmd, (char)n10, (char)n11, n12, data);
    }

    public static PacketPayload x(PacketPayload h22, ERROR fq2, char c10, DISPATCH hd2, PacketData g22, int n10, Object object, long l10) {
        int n11;
        long l11;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        long l12 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
                        l11 = l12 ^ 0x783A57BA29D8L;
                        callSite = ReflectionInterop.a("A", (long)-4997999750172798536L, (long)l12);
                        try {
                            n11 = n10 & 1;
                            if (callSite != null) break block5;
                            if (n11 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        fq2 = h22.a;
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
                hd2 = h22.K;
            }
            n11 = n10 & 4;
        }
        if (n11 != 0) {
            g22 = h22.f;
        }
        return h22.A(fq2, hd2, g22, l11);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x66C882FF79D3L;
        PacketData g22 = this.f;
        DISPATCH hd2 = this.K;
        ERROR fq2 = this.a;
        long cfr_ignored_0 = 0x454B0D93C454BAB9L ^ l10;
        long cfr_ignoredFixall = 0x49F87BF73EE3215EL ^ l10;
        long cfr_ignored_2 = 0x2126948FD8B3C951L ^ l10;
        return "PacketPayload(evt=" + fq2 + ", cmd=" + hd2 + ", data=" + g22 + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        long l10;
        block13: {
            DISPATCH hd2;
            block11: {
                block12: {
                    int n13;
                    CallSite callSite;
                    block10: {
                        ERROR fq2;
                        block8: {
                            block9: {
                                l10 = b ^ 0x269937DFF7A1L;
                                callSite = ReflectionInterop.a("A", (long)1676421256153021528L, (long)l10);
                                try {
                                    try {
                                        fq2 = this.a;
                                        if (callSite != null) break block8;
                                        if (fq2 != null) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n13 = 0;
                                    break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            fq2 = this.a;
                        }
                        n13 = fq2.hashCode();
                    }
                    n12 = n13;
                    try {
                        try {
                            long cfr_ignored_0 = 0x30CC4DD3E31CE65AL ^ l10;
                            n11 = n12 * 31;
                            hd2 = this.K;
                            if (callSite != null) break block11;
                            if (hd2 != null) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                hd2 = this.K;
            }
            n10 = hd2.hashCode();
        }
        n12 = n11 + n10;
        long cfr_ignoredFixall = 0x6F804E7DE81A370CL ^ l10;
        n12 = n12 * 31 + this.f.hashCode();
        return n12;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                PacketPayload h22;
                PacketPayload h23;
                CallSite callSite;
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = b ^ 0x7A15F076E5AL;
                                                callSite = ReflectionInterop.a("A", (long)-8162500028901710429L, (long)l10);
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
                                                if (object instanceof PacketPayload) break block23;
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
                                h23 = (PacketPayload)object;
                                try {
                                    try {
                                        h22 = this;
                                        if (callSite != null) break block24;
                                        if (h22.a == h23.a) break block25;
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
                            h22 = this;
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
                                if (h22.K == h23.K) break block27;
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
                    h22 = this;
                }
                try {
                    try {
                        bl2 = Intrinsics.areEqual(h22.f, h23.f);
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

    @JvmStatic
    public static final void j(PacketPayload self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = p;
        output.encodeNullableSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.a);
        output.encodeNullableSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.K);
        output.encodeSerializableElement(serialDesc, WatermarkWidget, JsonUtil32.T, self.f);
    }

    public PacketPayload(int seen0, ERROR evt, DISPATCH cmd, PacketData data, long a10, SerializationConstructorMarker serializationConstructorMarker) {
        if (PacketPayload.b("v", (int)3233, (long)(0x11319432DC85A340L ^ (a10 = b ^ a10))) != (PacketPayload.b("v", (int)15549, (long)(0x7F6350BF7AAE935EL ^ a10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)PacketPayload.b("v", (int)15549, (long)(0x7F6350BF7AAE935EL ^ a10)), JsonUtil14.o.getDescriptor());
        }
        this.a = evt;
        this.K = cmd;
        this.f = data;
    }

    private static final KSerializer H() {
        return ERROR.Companion.i();
    }

    private static final KSerializer L() {
        return DISPATCH.Companion.j();
    }

    public static final Lazy[] t() {
        return p;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        PacketPayload.b = KeyCombiner.a(2363175191219816377L, 3955222393549446071L, MethodHandles.lookup().lookupClass()).a(64816291952165L);
                        PacketPayload.e = new HashMap<K, V>(13);
                        var11 = PacketPayload.b ^ 122832367169889L;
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
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u00f1/Z\u0005\u00a7~\u00ceU\u0006\u00a2c}Kl\u0090\u0087(\b]\u00af\u0099\u00e3\u001b5y\u00b7\u00f6\u00e3\u00c55\u001b\u00e9\u00c9\u00d4\u00e2\u008c2\u0017\u0095\u0001/\u00d7\u00ff\u00ea\u00b0e\u008f*\u00f6}\u0082}\u00c5\u00c4\u0084\u00f5\u00bc\u0010\u00aaA\u00ec5J\u000f\u008a\u00faM6}\u001b\u00de\\uR";
                        var19_6 = "\u00f1/Z\u0005\u00a7~\u00ceU\u0006\u00a2c}Kl\u0090\u0087(\b]\u00af\u0099\u00e3\u001b5y\u00b7\u00f6\u00e3\u00c55\u001b\u00e9\u00c9\u00d4\u00e2\u008c2\u0017\u0095\u0001/\u00d7\u00ff\u00ea\u00b0e\u008f*\u00f6}\u0082}\u00c5\u00c4\u0084\u00f5\u00bc\u0010\u00aaA\u00ec5J\u000f\u008a\u00faM6}\u001b\u00de\\uR".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = PacketPayload.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0083vdl8\u00d4+\u00deq\u00dd\u001fk{\u001e\u00ac\u00ff\u0010\u008a&\u0089|\u00e6\u001fjE\u00a5\u008aK\u008c\u009a\u00ac@q";
                            var19_6 = "\u0083vdl8\u00d4+\u00deq\u00dd\u001fk{\u001e\u00ac\u00ff\u0010\u008a&\u0089|\u00e6\u001fjE\u00a5\u008aK\u008c\u009a\u00ac@q".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = PacketPayload.a(var21_9).intern();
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
                PacketPayload.c = var20_3;
                PacketPayload.d = new String[5];
                PacketPayload.i = new HashMap<K, V>(13);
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
                var4_14 = "z\u008a\u00b43\u00e8\u00caU\u00d7\u0014\f\u00b3\u00c7\u00fb5PK";
                var5_15 = "z\u008a\u00b43\u00e8\u00caU\u00d7\u0014\f\u00b3\u00c7\u00fb5PK".length();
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
                    var4_14 = "N\u00e5\u00fa\u00a7g\u00fa\u00d8\u00c2\u008f\b\u00f8\u00d4\u00f9\u0019\u00ac1";
                    var5_15 = "N\u00e5\u00fa\u00a7g\u00fa\u00d8\u00c2\u008f\b\u00f8\u00d4\u00f9\u0019\u00ac1".length();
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
        PacketPayload.g = var6_12;
        PacketPayload.h = new Integer[4];
        PacketPayload.j = new JsonUtil29(null);
        var22_20 = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Lkotlinx/serialization/KSerializer;)()), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Lkotlinx/serialization/KSerializer;)()), null};
        PacketPayload.p = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xFED;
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
                throw new RuntimeException("su/catlean/PacketPayload", exception);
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
            PacketPayload.d[n11] = PacketPayload.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PacketPayload.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PacketPayload" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x39BC;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PacketPayload", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PacketPayload.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PacketPayload.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PacketPayload" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PacketPayload.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PacketPayload.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

