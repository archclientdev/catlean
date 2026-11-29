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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil19;
import su.catlean.DiscordRpcAssets;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Serializable
public final class ActivityAsset {
    @NotNull
    public static final JsonUtil19 S;
    @Nullable
    private final String f;
    @Nullable
    private final String Z;
    @Nullable
    private final String Q;
    @Nullable
    private final String I;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;

    public ActivityAsset(@Nullable String largeImage, @Nullable String largeText, @Nullable String smallImage, @Nullable String smallText) {
        this.f = largeImage;
        this.Z = largeText;
        this.Q = smallImage;
        this.I = smallText;
    }

    @Nullable
    public final String I() {
        return this.f;
    }

    @Nullable
    public final String D() {
        return this.Z;
    }

    @Nullable
    public final String x() {
        return this.Q;
    }

    @Nullable
    public final String k() {
        return this.I;
    }

    @Nullable
    public final String B() {
        return this.f;
    }

    @Nullable
    public final String P() {
        return this.Z;
    }

    @Nullable
    public final String j() {
        return this.Q;
    }

    @Nullable
    public final String N() {
        return this.I;
    }

    @NotNull
    public final ActivityAsset T(@Nullable String largeImage, @Nullable String largeText, @Nullable String smallImage, @Nullable String smallText) {
        return new ActivityAsset(largeImage, largeText, smallImage, smallText);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ActivityAsset H(ActivityAsset var0, String var1Fixall, String var2_2, String var3_3, String var4_4, long var5_5, int var7_6, Object var8_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var5_5 = ActivityAsset.a ^ var5_5;
                                var9_8 = ReflectionInterop.a("A", (long)-6861903339336541671L, (long)var5_5);
                                try {
                                    EnumHolder135 = var7_6 & 1;
                                    if (var9_8 == false) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.f;
                            }
                            EnumHolder135 = var7_6 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var9_8;
                            if (var5_5 >= 0L) {
                                if (ShaderManager == false) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl33
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.Z;
                    }
                    EnumHolder135 = var7_6 & 4;
                }
                try {
                    ShaderManager = var9_8;
lbl33:
                    // WatermarkWidget sources

                    if (ShaderManager == false) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var3_3 = var0.Q;
            }
            EnumHolder135 = var7_6 & ActivityAsset.b("k", (int)15239, (long)(5928561921269744020L ^ var5_5));
        }
        if (EnumHolder135 != 0) {
            var4_4 = var0.I;
        }
        return var0.T(var1Fixall, var2_2, var3_3, var4_4);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x396E456AE062L;
        String string = this.I;
        String string2 = this.Q;
        String string3 = this.Z;
        String string4 = this.f;
        long cfr_ignored_0 = 0x121294AEE919723FL ^ l10;
        long cfr_ignoredFixall = 0x4F41EA1938BE3C42L ^ l10;
        long cfr_ignored_2 = 0x370B8C87B1A68962L ^ l10;
        long cfr_ignored_3 = 0x212D4917376C5C9CL ^ l10;
        return "ActivityAsset(largeImage=" + string4 + ", largeText=" + string3 + ", smallImage=" + string2 + ", smallText=" + string + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        block27: {
            String string;
            block25: {
                block26: {
                    int n13;
                    int n14;
                    boolean bl2;
                    long l10;
                    block24: {
                        String string2;
                        block22: {
                            block23: {
                                int n15;
                                int n16;
                                block21: {
                                    String string3;
                                    block19: {
                                        block20: {
                                            int n17;
                                            block18: {
                                                String string4;
                                                block16: {
                                                    block17: {
                                                        l10 = a ^ 0x6F9A9A63B2C6L;
                                                        bl2 = true;
                                                        try {
                                                            try {
                                                                string4 = this.f;
                                                                if (!bl2) break block16;
                                                                if (string4 != null) break block17;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            n17 = 0;
                                                            break block18;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    string4 = this.f;
                                                }
                                                n17 = string4.hashCode();
                                            }
                                            n12 = n17;
                                            try {
                                                try {
                                                    long cfr_ignored_0 = 0x9D19AF9617CE1D1L ^ l10;
                                                    n16 = n12 * 31;
                                                    string3 = this.Z;
                                                    if (!bl2) break block19;
                                                    if (string3 != null) break block20;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                n15 = 0;
                                                break block21;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        string3 = this.Z;
                                    }
                                    n15 = string3.hashCode();
                                }
                                n12 = n16 + n15;
                                try {
                                    try {
                                        long cfr_ignoredFixall = 0x2E57F3996631313L ^ l10;
                                        n14 = n12 * 31;
                                        string2 = this.Q;
                                        if (!bl2) break block22;
                                        if (string2 != null) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n13 = 0;
                                    break block24;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            string2 = this.Q;
                        }
                        n13 = string2.hashCode();
                    }
                    n12 = n14 + n13;
                    try {
                        try {
                            long cfr_ignored_2 = 0x2E57F3996631313L ^ l10;
                            n11 = n12 * 31;
                            string = this.I;
                            if (!bl2) break block25;
                            if (string != null) break block26;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block27;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                string = this.I;
            }
            n10 = string.hashCode();
        }
        n12 = n11 + n10;
        return n12;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block34: {
            block35: {
                boolean bl3;
                block32: {
                    ActivityAsset bd2;
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = a ^ 0x4842A9ED54C8L;
                                                        bl3 = true;
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (!bl3) break block24;
                                                                if (object != other) break block25;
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
                                                        if (!bl3) break block26;
                                                        if (object instanceof ActivityAsset) break block27;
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
                                        bd2 = (ActivityAsset)object;
                                        try {
                                            try {
                                                bl2 = Intrinsics.areEqual(this.f, bd2.f);
                                                if (!bl3) break block28;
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
                                    bl2 = Intrinsics.areEqual(this.Z, bd2.Z);
                                }
                                try {
                                    try {
                                        if (!bl3) break block30;
                                        if (bl2) break block31;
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
                            bl2 = Intrinsics.areEqual(this.Q, bd2.Q);
                        }
                        try {
                            try {
                                if (!bl3) break block32;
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
                    bl2 = Intrinsics.areEqual(this.I, bd2.I);
                }
                try {
                    try {
                        if (!bl3) break block34;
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
            bl2 = true;
        }
        return bl2;
    }

    @JvmStatic
    public static final void T(ActivityAsset self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.f);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.Z);
        output.encodeNullableSerializableElement(serialDesc, WatermarkWidget, StringSerializer.INSTANCE, self.Q);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.I);
    }

    public ActivityAsset(int seen0, String largeImage, String largeText, long a10, String smallImage, String smallText, SerializationConstructorMarker serializationConstructorMarker) {
        if (ActivityAsset.b("k", (int)14518, (long)(0x561773D575A4C188L ^ (a10 = a ^ a10))) != (ActivityAsset.b("k", (int)5699, (long)(0x7E4F2D4CE3076F7EL ^ a10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)ActivityAsset.b("k", (int)5699, (long)(0x7E4F2D4CE3076F7EL ^ a10)), su.catlean.DiscordRpcAssets.X.getDescriptor());
        }
        this.f = largeImage;
        this.Z = largeText;
        this.Q = smallImage;
        this.I = smallText;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ActivityAsset.a = KeyCombiner.a(2960373457393629350L, 2617115388300343147L, MethodHandles.lookup().lookupClass()).a(256753999142553L);
                        ActivityAsset.d = new HashMap<K, V>(13);
                        var11 = ActivityAsset.a ^ 16871723530182L;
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
                        var17_5 = "\u00d9\u00ae\u00f1G5\u00d6\u0086\u00d0E\u00e7\u008e\u008d\u00e7\u00b2\u00a5$_\u00ffX\u00fe'\u0003\u00b8J (y\u00f4\u00ba\u00a2\\\u00ce\u008f?M\u0092o\u00f7\u007fT\u00ff\u00ef\u00f5C\u00e5\u0001\u00a9pr\u00ab\u001d\u0096\u00f7\u00bd\u0018\u00e4\r";
                        var19_6 = "\u00d9\u00ae\u00f1G5\u00d6\u0086\u00d0E\u00e7\u008e\u008d\u00e7\u00b2\u00a5$_\u00ffX\u00fe'\u0003\u00b8J (y\u00f4\u00ba\u00a2\\\u00ce\u008f?M\u0092o\u00f7\u007fT\u00ff\u00ef\u00f5C\u00e5\u0001\u00a9pr\u00ab\u001d\u0096\u00f7\u00bd\u0018\u00e4\r".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = ActivityAsset.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00a7o\u000f\u00bfW\u00b7\u0006\u00cd\u00f6\u00185\u0088\u0006\u001a\u00cb\u00d4\u00f6\u009a\u00f5\u00a4\u00e4\u0000z\u00f4\u00fa%\u0093\u0091SS8\u00ab0\u0002\u0001\u00f0\u00a4\u00a4!\u00ea\u009b\u00b2G\u0089w\u00bf\u0090P\u009f\u00e1\u00b7\u00c9a\u008b\u00f0\u00d9l>k\u0001\u0014qi\u00eb\u009e\u0099\u000eU\u0004q\u00aa\u00d4\\\u00ad\u00e0Q\u00f1\u00cb\u00e9E\u00ea";
                            var19_6 = "\u00a7o\u000f\u00bfW\u00b7\u0006\u00cd\u00f6\u00185\u0088\u0006\u001a\u00cb\u00d4\u00f6\u009a\u00f5\u00a4\u00e4\u0000z\u00f4\u00fa%\u0093\u0091SS8\u00ab0\u0002\u0001\u00f0\u00a4\u00a4!\u00ea\u009b\u00b2G\u0089w\u00bf\u0090P\u009f\u00e1\u00b7\u00c9a\u008b\u00f0\u00d9l>k\u0001\u0014qi\u00eb\u009e\u0099\u000eU\u0004q\u00aa\u00d4\\\u00ad\u00e0Q\u00f1\u00cb\u00e9E\u00ea".length();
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
                            var20_3[var18_4++] = ActivityAsset.a(var21_9).intern();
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
                ActivityAsset.b = var20_3;
                ActivityAsset.c = new String[4];
                ActivityAsset.h = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u000fW~\u00d9\u001fj\u00f49\u001c\u00e0m\u00efJp\u0000V\u00d9?\u00ec|\u00faV2\u00f6";
                var5_15 = "\u000fW~\u00d9\u001fj\u00f49\u001c\u00e0m\u00efJp\u0000V\u00d9?\u00ec|\u00faV2\u00f6".length();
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
                    var4_14 = "n\u00dcP+\u001a\u00bb\u00d1o\u00ae\u009dx6\u00bf\u00c8\u00bd\u008e";
                    var5_15 = "n\u00dcP+\u001a\u00bb\u00d1o\u00ae\u009dx6\u00bf\u00c8\u00bd\u008e".length();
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
        ActivityAsset.e = var6_12;
        ActivityAsset.g = new Integer[5];
        ActivityAsset.S = new JsonUtil19(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x674D;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ActivityAsset", exception);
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
            ActivityAsset.c[n11] = ActivityAsset.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ActivityAsset.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ActivityAsset" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5BE3;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/ActivityAsset", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ActivityAsset.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ActivityAsset.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ActivityAsset" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ActivityAsset.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ActivityAsset.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

