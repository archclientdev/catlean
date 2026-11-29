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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ItemMacroSerializer;
import su.catlean.JsonUtil16;
import su.catlean.KeyCombiner;
import su.catlean.Bind;
import su.catlean.ReflectionInterop;
import su.catlean.Internal34;
import su.catlean.JsonUtil53;

@Serializable
public final class ItemMacro
implements Internal34 {
    @NotNull
    public static final JsonUtil16 z;
    @NotNull
    private String L;
    @NotNull
    private Bind M;
    private boolean V;
    @NotNull
    private String W;
    private boolean T;
    private static boolean Q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ItemMacro(@NotNull String id2, @NotNull Bind bind, long a10, boolean enabled, @NotNull String item, boolean legit) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ItemMacro.a("r", (int)20891, (long)(0x79D0443E9F75992L ^ a10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)ItemMacro.a("r", (int)6549, (long)(0x43368FCCF32A919DL ^ a10))));
        Intrinsics.checkNotNullParameter(item, (String)((Object)ItemMacro.a("r", (int)4214, (long)(0x8F602340C991870L ^ a10))));
        this.L = id2;
        this.M = bind;
        this.V = enabled;
        this.W = item;
        this.T = legit;
    }

    @Override
    @NotNull
    public String L() {
        return this.L;
    }

    @Override
    public void T(@NotNull String string, long a10) {
        Intrinsics.checkNotNullParameter(string, (String)((Object)ItemMacro.a("r", (int)25297, (long)(0x20E3BD8759C2ADF1L ^ a10))));
        this.L = string;
    }

    @Override
    @NotNull
    public Bind f() {
        return this.M;
    }

    @Override
    public void d(long a10, @NotNull Bind n_2) {
        Intrinsics.checkNotNullParameter(n_2, (String)((Object)ItemMacro.a("r", (int)24051, (long)(0x30463CA2B2EC97FDL ^ a10))));
        this.M = n_2;
    }

    @Override
    public boolean X() {
        return this.V;
    }

    @Override
    public void l(boolean bl2) {
        this.V = bl2;
    }

    @NotNull
    public final String K() {
        return this.W;
    }

    public final void E(int a10, byte a11, @NotNull String string, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        Intrinsics.checkNotNullParameter(string, (String)((Object)ItemMacro.a("r", (int)24051, (long)(0x30460DEC313FCBDAL ^ l10))));
        this.W = string;
    }

    public final boolean O() {
        return this.T;
    }

    public final void R(boolean bl2) {
        this.T = bl2;
    }

    @NotNull
    public final String T() {
        return this.L;
    }

    @NotNull
    public final Bind u() {
        return this.M;
    }

    public final boolean Q() {
        return this.V;
    }

    @NotNull
    public final String W() {
        return this.W;
    }

    public final boolean B() {
        return this.T;
    }

    @NotNull
    public final ItemMacro Q(@NotNull String id2, short a10, @NotNull Bind bind, boolean enabled, @NotNull String item, boolean legit, char a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x238A740C7D7AL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ItemMacro.a("r", (int)22188, (long)(0x2C4BBF32BB9A2CFCL ^ l10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)ItemMacro.a("r", (int)3661, (long)(0x5BA484D68684F415L ^ l10))));
        Intrinsics.checkNotNullParameter(item, (String)((Object)ItemMacro.a("r", (int)11915, (long)(0x2ECB4C9B3579D4D8L ^ l10))));
        return new ItemMacro(id2, bind, l11, enabled, item, legit);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static ItemMacro W(ItemMacro var0, String var1Fixall, char var2_2, Bind var3_3, short var4_4, boolean var5_5, int var6_6, String var7_7, boolean var8_8, int var9_9, Object var10_10) {
        block24: {
            block23: {
                block21: {
                    block22: {
                        block19: {
                            block20: {
                                block17: {
                                    block18: {
                                        block15: {
                                            block16: {
                                                var11_11 = ((long)var2_2 << 48 | (long)var4_4 << 48 >>> 16 | (long)var6_6 << 32 >>> 32) ^ ItemMacro.a;
                                                EnumHolder135 = var11_11 ^ 43545320384682L;
                                                var13_12 = (int)(EnumHolder135 >>> 48);
                                                var14_13 = (int)(EnumHolder135 << 16 >>> 48);
                                                var15_14 = (int)(EnumHolder135 << 32 >>> 32);
                                                var16_15 = ReflectionInterop.a("A", (long)9004762611103538876L, (long)var11_11);
                                                try {
                                                    Proxy = var9_9 & 1;
                                                    if (var16_15 != false) break block15;
                                                    if (Proxy == 0) break block16;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                var1Fixall = var0.L;
                                            }
                                            Proxy = var9_9 & WatermarkWidget;
                                        }
                                        try {
                                            Internal36 = var16_15;
                                            if (var2_2 >= '\u0000') {
                                                if (Internal36 != false) break block17;
                                                if (Proxy == 0) break block18;
                                            }
                                            ** GOTO lbl39
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        var3_3 = var0.M;
                                    }
                                    Proxy = var9_9 & 4;
                                }
                                try {
                                    Internal36 = var16_15;
lbl39:
                                    // WatermarkWidget sources

                                    if (var6_6 >= 0) {
                                        if (Internal36 != false) break block19;
                                        if (Proxy == 0) break block20;
                                    }
                                    ** GOTO lbl54
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                var5_5 = var0.V;
                            }
                            Proxy = var9_9 & ItemMacro.b("b", (int)25687, (long)(2046887390342059363L ^ var11_11));
                        }
                        try {
                            Internal36 = var16_15;
lbl54:
                            // WatermarkWidget sources

                            if (var2_2 >= '\u0000') {
                                if (Internal36 != false) break block21;
                                if (Proxy == 0) break block22;
                            }
                            ** GOTO lbl70
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                        var7_7 = var0.W;
                    }
                    Proxy = var9_9 & ItemMacro.b("b", (int)12430, (long)(9013976129398423993L ^ var11_11));
                }
                try {
                    try {
                        Internal36 = var16_15;
lbl70:
                        // WatermarkWidget sources

                        if (Internal36 != false) break block23;
                        if (Proxy == 0) break block24;
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                    Proxy = (int)var0.T;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
            }
            var8_8 = Proxy;
        }
        return var0.Q(var1Fixall, (short)var13_12, var3_3, var5_5, var7_7, var8_8, (char)var14_13, var15_14);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4165E9B78069L;
        boolean bl2 = this.T;
        String string = this.W;
        boolean bl3 = this.V;
        Bind n_2 = this.M;
        String string2 = this.L;
        long cfr_ignored_0 = 0x58407880DF2CED11L ^ l10;
        long cfr_ignoredFixall = 0x7B212997C06783ADL ^ l10;
        long cfr_ignored_2 = 0x1AFDBAA9E8DEF870L ^ l10;
        long cfr_ignored_3 = 0x3E138653C89BB1A7L ^ l10;
        long cfr_ignored_4 = 0x139F5E4952384B2EL ^ l10;
        return "ItemMacro(id=" + string2 + ", bind=" + n_2 + ", enabled=" + bl3 + ", item=" + string + ", legit=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x1E0F8C2A4917L;
        int n10 = this.L.hashCode();
        long cfr_ignored_0 = 0x18B9BE6DE752BC23L ^ l10;
        n10 = n10 * 31 + this.M.hashCode();
        long cfr_ignoredFixall = 0x5D4046CB98898F32L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.V);
        long cfr_ignored_2 = 0x5D4046CB98898F32L ^ l10;
        n10 = n10 * 31 + this.W.hashCode();
        long cfr_ignored_3 = 0x5D4046CB98898F32L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.T);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                ItemMacro so2;
                boolean bl3;
                block38: {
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
                                                                long l10 = a ^ 0x6D6FD992B6A5L;
                                                                bl3 = true;
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (!bl3) break block28;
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
                                                                if (!bl3) break block30;
                                                                if (object instanceof ItemMacro) break block31;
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
                                                so2 = (ItemMacro)object;
                                                try {
                                                    try {
                                                        bl2 = Intrinsics.areEqual(this.L, so2.L);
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
                                            bl2 = Intrinsics.areEqual(this.M, so2.M);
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
                                    bl2 = this.V;
                                }
                                try {
                                    try {
                                        if (!bl3) break block36;
                                        if (bl2 == so2.V) break block37;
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
                            bl2 = Intrinsics.areEqual(this.W, so2.W);
                        }
                        try {
                            try {
                                if (!bl3) break block38;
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
                    bl2 = this.T;
                }
                try {
                    try {
                        if (!bl3) break block40;
                        if (bl2 == so2.T) break block41;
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
    public static final void H(ItemMacro self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.L());
        output.encodeSerializableElement(serialDesc, 1, JsonUtil53.v, self.f());
        output.encodeBooleanElement(serialDesc, WatermarkWidget, self.X());
        output.encodeStringElement(serialDesc, 3, self.W);
        output.encodeBooleanElement(serialDesc, 4, self.T);
    }

    public ItemMacro(int seen0, String id2, Bind bind, long a10, boolean enabled, String item, boolean legit, SerializationConstructorMarker serializationConstructorMarker) {
        if (ItemMacro.b("b", (int)17750, (long)(0x5D4075621F3A5A04L ^ (a10 = a ^ a10))) != (ItemMacro.b("b", (int)17750, (long)(0x5D4075621F3A5A04L ^ a10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)ItemMacro.b("b", (int)17750, (long)(0x5D4075621F3A5A04L ^ a10)), ItemMacroSerializer.ConfigManager.getDescriptor());
        }
        this.L = id2;
        this.M = bind;
        this.V = enabled;
        this.W = item;
        this.T = legit;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemMacro.a = KeyCombiner.a(1777402336840974232L, 6501475400465227743L, MethodHandles.lookup().lookupClass()).a(275071350352220L);
                        var20 = ItemMacro.a ^ 108144433494868L;
                        ItemMacro.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)8493417017587415079L, (long)var20);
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
                        var18_3 = new String[13];
                        var16_4 = 0;
                        var15_5 = ">+\u008b[ \u0015y\u00ebE\u0012\u00c2\u0005\f\u0087\u00c5\u00ef\u00c3\u0097\u001d\u0088\u0085\u0002\u0092\u00a7\"\u00fc\u00c1M9\u0089\u000b\u00b3\u0010\u00a2\u0007a\u001a\u008b\u00b0\u009c\u0095\u00cb\u0003mhE\u00f2\u00a5\u0018\u0010\u0003\u00a7X\r\u00f1\u0097\u00b5\u00e4\u00c5\u00d5\u0094g~\u00bb\u00d3\u008e\u0010\u00c2NG\u00b6\u0015\u00fa\u00ad\u00e6z\u00c5\u00c0g\u0080\u0091\u0091]\u0010sn(\u0019\u008c\u009cf\u00185\f\u009e\u0001\u00cd!X%\u0010\u00a4\u00bf\b\u00ce\u009fI\u00b0\u0016\u00d9(b\u00acH8\u00d4L\u0010\u00d0\u00b5\u00a4\b\u008c\u008e\u0085\u00d0\u0016\u00bbv\u00f4\u00f9\u009e\u00cb\u00ec\u0010v.\u00c9\u0098\u00b6\u00014u\u00ae\u00d5&\u00c7\u0098\u0099\u0015\u00c5\u0018\u008f`\"AutoFish\u00b0\u001d\u0084+\u00f7\u0096+\u009f\u0083\u0013\u00c8\u00cc\u00a6\u00fa\u00e2\u00c0Yb9\u00104h\r>\u0089\u0017q\u009a\u00ea\u00f8p\u0081\u0081\u009fe\u0081\u0010\u00f8\u00dd\u00a5\u00d8\u00a2D\u00c3\u00d8e\u00e9B\u00d0\u00d0\u0001KZ";
                        var17_6 = ">+\u008b[ \u0015y\u00ebE\u0012\u00c2\u0005\f\u0087\u00c5\u00ef\u00c3\u0097\u001d\u0088\u0085\u0002\u0092\u00a7\"\u00fc\u00c1M9\u0089\u000b\u00b3\u0010\u00a2\u0007a\u001a\u008b\u00b0\u009c\u0095\u00cb\u0003mhE\u00f2\u00a5\u0018\u0010\u0003\u00a7X\r\u00f1\u0097\u00b5\u00e4\u00c5\u00d5\u0094g~\u00bb\u00d3\u008e\u0010\u00c2NG\u00b6\u0015\u00fa\u00ad\u00e6z\u00c5\u00c0g\u0080\u0091\u0091]\u0010sn(\u0019\u008c\u009cf\u00185\f\u009e\u0001\u00cd!X%\u0010\u00a4\u00bf\b\u00ce\u009fI\u00b0\u0016\u00d9(b\u00acH8\u00d4L\u0010\u00d0\u00b5\u00a4\b\u008c\u008e\u0085\u00d0\u0016\u00bbv\u00f4\u00f9\u009e\u00cb\u00ec\u0010v.\u00c9\u0098\u00b6\u00014u\u00ae\u00d5&\u00c7\u0098\u0099\u0015\u00c5\u0018\u008f`\"AutoFish\u00b0\u001d\u0084+\u00f7\u0096+\u009f\u0083\u0013\u00c8\u00cc\u00a6\u00fa\u00e2\u00c0Yb9\u00104h\r>\u0089\u0017q\u009a\u00ea\u00f8p\u0081\u0081\u009fe\u0081\u0010\u00f8\u00dd\u00a5\u00d8\u00a2D\u00c3\u00d8e\u00e9B\u00d0\u00d0\u0001KZ".length();
                        var14_7 = 32;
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
                            var18_3[var16_4++] = ItemMacro.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d6\r\b\u00f9\u0006fF\u00a4\u00ce\u0094\u00cb\u00e9\u0004\u00e4\u001e\u0090_N\u00c5\u0088J?&1\u008f\u00c1\u0086+jw\u0097\u007f\u0010\u008c\u0095\u0095\u00e2\u00e4e\u009c\u00feZkG\u00c1#x;<";
                            var17_6 = "\u00d6\r\b\u00f9\u0006fF\u00a4\u00ce\u0094\u00cb\u00e9\u0004\u00e4\u001e\u0090_N\u00c5\u0088J?&1\u008f\u00c1\u0086+jw\u0097\u007f\u0010\u008c\u0095\u0095\u00e2\u00e4e\u009c\u00feZkG\u00c1#x;<".length();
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
                            var18_3[var16_4++] = ItemMacro.a(var19_9).intern();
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
                ItemMacro.b = var18_3;
                ItemMacro.c = new String[13];
                ItemMacro.g = new HashMap<K, V>(13);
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
                var4_14 = ">\u00e2\u0088<Dg(\u0013Fj\u0002\u0014\u00d5\u00da_e";
                var5_15 = ">\u00e2\u0088<Dg(\u0013Fj\u0002\u0014\u00d5\u00da_e".length();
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
                    var4_14 = "t\u00b9B\u00c6\u0087\u00a9\u00f5\u00f1\u00ed\u00e8t*\u00e8\u00b6\u0082p";
                    var5_15 = "t\u00b9B\u00c6\u0087\u00a9\u00f5\u00f1\u00ed\u00e8t*\u00e8\u00b6\u0082p".length();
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
        ItemMacro.e = var6_12;
        ItemMacro.f = new Integer[4];
        ItemMacro.z = new JsonUtil16(null);
    }

    public static void B(boolean bl2) {
        Q = bl2;
    }

    public static boolean P() {
        return Q;
    }

    public static boolean n() {
        boolean bl2 = ItemMacro.P();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ItemMacro.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x60B6;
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
                throw new RuntimeException("su/catlean/ItemMacro", exception);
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
            ItemMacro.c[n11] = ItemMacro.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemMacro.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemMacro" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xC59;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemMacro", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemMacro.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemMacro.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemMacro" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemMacro.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemMacro.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

