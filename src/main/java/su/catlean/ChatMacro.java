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
import su.catlean.KeyCombiner;
import su.catlean.ChatMacroSerializer;
import su.catlean.Bind;
import su.catlean.JsonUtil34;
import su.catlean.ReflectionInterop;
import su.catlean.Internal34;
import su.catlean.JsonUtil53;

@Serializable
public final class ChatMacro
implements Internal34 {
    @NotNull
    public static final JsonUtil34 d;
    @NotNull
    private String C;
    @NotNull
    private Bind Z;
    private boolean M;
    @NotNull
    private String K;
    private static int[] f;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public ChatMacro(@NotNull String id2, @NotNull Bind bind, boolean enabled, @NotNull String message, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ChatMacro.a("m", (int)23493, (long)(0x31F2151AB328F3AFL ^ a10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)ChatMacro.a("m", (int)11394, (long)(0x7830B4523C2784EEL ^ a10))));
        Intrinsics.checkNotNullParameter(message, (String)((Object)ChatMacro.a("m", (int)11325, (long)(0x9B19ECFECDC045AL ^ a10))));
        this.C = id2;
        this.Z = bind;
        this.M = enabled;
        this.K = message;
    }

    @Override
    @NotNull
    public String L() {
        return this.C;
    }

    @Override
    public void T(@NotNull String string, long a10) {
        Intrinsics.checkNotNullParameter(string, (String)((Object)ChatMacro.a("m", (int)6602, (long)(0x4C8C54110954FE10L ^ a10))));
        this.C = string;
    }

    @Override
    @NotNull
    public Bind f() {
        return this.Z;
    }

    @Override
    public void d(long a10, @NotNull Bind n_2) {
        Intrinsics.checkNotNullParameter(n_2, (String)((Object)ChatMacro.a("m", (int)1044, (long)(0x52C5D23C412CE6E6L ^ a10))));
        this.Z = n_2;
    }

    @Override
    public boolean X() {
        return this.M;
    }

    @Override
    public void l(boolean bl2) {
        this.M = bl2;
    }

    @NotNull
    public final String k() {
        return this.K;
    }

    public final void W(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)ChatMacro.a("m", (int)1044, (long)(0x52C581F66D0340D2L ^ a10))));
        this.K = string;
    }

    @NotNull
    public final String H() {
        return this.C;
    }

    @NotNull
    public final Bind e() {
        return this.Z;
    }

    public final boolean r() {
        return this.M;
    }

    @NotNull
    public final String s() {
        return this.K;
    }

    @NotNull
    public final ChatMacro B(@NotNull String id2, int a10, @NotNull Bind bind, char a11, boolean enabled, char a12, @NotNull String message) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x40892628BCFCL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ChatMacro.a("m", (int)10512, (long)(0xD128B4FE13C4931L ^ l10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)ChatMacro.a("m", (int)4742, (long)(0x5450E5A9322F2A8L ^ l10))));
        Intrinsics.checkNotNullParameter(message, (String)((Object)ChatMacro.a("m", (int)21293, (long)(0x14D4AAD5C370B308L ^ l10))));
        return new ChatMacro(id2, bind, enabled, message, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ChatMacro J(int var0, ChatMacro var1Fixall, short var2_2, short var3_3, String var4_4, Bind var5_5, boolean var6_6, String var7_7, int var8_8, Object var9_9) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var10_10 = ((long)var0 << 32 | (long)var2_2 << 48 >>> 32 | (long)var3_3 << 48 >>> 48) ^ ChatMacro.a;
                                EnumHolder135 = var10_10 ^ 54262257890730L;
                                var12_11 = (int)(EnumHolder135 >>> 32);
                                var13_12 = (int)(EnumHolder135 << 32 >>> 48);
                                var14_13 = (int)(EnumHolder135 << 48 >>> 48);
                                var15_14 = ReflectionInterop.a("A", (long)-1663135587319280992L, (long)var10_10);
                                try {
                                    Proxy = var8_8 & 1;
                                    if (var15_14 != false) break block8;
                                    if (Proxy == 0) break block9;
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw new NumberFormatException();
                                }
                                var4_4 = var1Fixall.C;
                            }
                            Proxy = var8_8 & WatermarkWidget;
                        }
                        try {
                            Internal36 = var15_14;
                            if (var3_3 >= 0) {
                                if (Internal36 != false) break block10;
                                if (Proxy == 0) break block11;
                            }
                            ** GOTO lbl39
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var5_5 = var1Fixall.Z;
                    }
                    Proxy = var8_8 & 4;
                }
                try {
                    Internal36 = var15_14;
lbl39:
                    // WatermarkWidget sources

                    if (Internal36 != false) break block12;
                    if (Proxy == 0) break block13;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
                var6_6 = var1Fixall.M;
            }
            Proxy = var8_8 & ChatMacro.b("g", (int)29138, (long)(3182371886836937076L ^ var10_10));
        }
        if (Proxy != 0) {
            var7_7 = var1Fixall.K;
        }
        return var1Fixall.B(var4_4, var12_11, var5_5, (char)var13_12, var6_6, (char)var14_13, var7_7);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x7E40C523F6CL;
        String string = this.K;
        boolean bl2 = this.M;
        Bind n_2 = this.Z;
        String string2 = this.C;
        long cfr_ignored_0 = 0xEC99DA8ED73605EL ^ l10;
        long cfr_ignoredFixall = 0x3DABA545A8B379BBL ^ l10;
        long cfr_ignored_2 = 0x16CFF46211F26044L ^ l10;
        long cfr_ignored_3 = 0x60237419A0C7E0DL ^ l10;
        return "ChatMacro(id=" + string2 + ", bind=" + n_2 + ", enabled=" + bl2 + ", message=" + string + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x43ADCAE53B59L;
        int n10 = this.C.hashCode();
        long cfr_ignored_0 = 0x3C2DD15179D7673DL ^ l10;
        n10 = n10 * 31 + this.Z.hashCode();
        long cfr_ignoredFixall = 0x8A2C4BC43712458L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.M);
        long cfr_ignored_2 = 0x8A2C4BC43712458L ^ l10;
        n10 = n10 * 31 + this.K.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block34: {
            block35: {
                boolean bl3;
                block32: {
                    ChatMacro md2;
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
                                                        long l10 = a ^ 0x430D2555BA9L;
                                                        bl3 = false;
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (bl3) break block24;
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
                                                        if (bl3) break block26;
                                                        if (object instanceof ChatMacro) break block27;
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
                                        md2 = (ChatMacro)object;
                                        try {
                                            try {
                                                bl2 = Intrinsics.areEqual(this.C, md2.C);
                                                if (bl3) break block28;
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
                                    bl2 = Intrinsics.areEqual(this.Z, md2.Z);
                                }
                                try {
                                    try {
                                        if (bl3) break block30;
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
                            bl2 = this.M;
                        }
                        try {
                            try {
                                if (bl3) break block32;
                                if (bl2 == md2.M) break block33;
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
                    bl2 = Intrinsics.areEqual(this.K, md2.K);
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
            bl2 = true;
        }
        return bl2;
    }

    @JvmStatic
    public static final void F(ChatMacro self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.L());
        output.encodeSerializableElement(serialDesc, 1, JsonUtil53.v, self.f());
        output.encodeBooleanElement(serialDesc, WatermarkWidget, self.X());
        output.encodeStringElement(serialDesc, 3, self.K);
    }

    public ChatMacro(char a10, int seen0, String id2, Bind bind, boolean enabled, int a11, String message, SerializationConstructorMarker serializationConstructorMarker, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        if (ChatMacro.b("g", (int)22199, (long)(0x7CC9C31A87B3A581L ^ l10)) != (ChatMacro.b("g", (int)19694, (long)(0x229C44EAC701BFDDL ^ l10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)ChatMacro.b("g", (int)19694, (long)(0x229C44EAC701BFDDL ^ l10)), ChatMacroSerializer.O.getDescriptor());
        }
        this.C = id2;
        this.Z = bind;
        this.M = enabled;
        this.K = message;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ChatMacro.a = KeyCombiner.a(1992983907566893008L, 2300346997741445819L, MethodHandles.lookup().lookupClass()).a(112866094938982L);
                        var20 = ChatMacro.a ^ 119078433172921L;
                        ChatMacro.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[1], (long)6375955612650660768L, (long)var20);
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
                        var18_3 = new String[12];
                        var16_4 = 0;
                        var15_5 = "(\u008e\u00dde\u00a5\u00cf\u00d0zL\u00af\u0001i\u007f\u00f4\u0013y\u0010\u00b3h*\u0011Z{d\u008fH\u00dd\u00ed\u00056\r\u00ba\u00ed\u0010\u0087C\\:=\u00f0>\u0088\u00be\u0016~t\u00b2Y\u00e55 J\u0014\u00ddv\u00df\u00f4\u00ecW{\u00ffC\u0001.~\u00d0\u00e13\u00a8\u0003%d\u00f6l'\u00002\u00b1P\u00df\u00f7\u0013\u00da\u0010;*+\u009a\u008d^Hr{B\u001e\u0098\u00cc`*\u0089\u0010\u00bd\u0091S}E\u00b6\u0016\u000f\u00d0\u0017\u00df\u0017d\u00d6\n+\u0010\u00ac\u0005\u00b2\u0097N=c\u00f5\u00e5\u00d7\u00bb\u00d8o\u009ff\u000f\u0010\u00c2L\u00e8C\u00a2U\u0018\u007f\u00e5\u0082\u00ec\u009a\u00e0\u00f2@\u00fd \u00d7\u007f\u0099\u00f8\u001d6\u00889B\u0083\t\u00f5 t\u0000\u00ef\u00a7p\u00bd\"%\\\u001dv\u00da\u00f4%\u0098\u0080th\u00f2\u0010@\u00be\u007f\u008e\u00b2\u00deQ\u00c4\u00a3\u0003\u0095D\u00c4bI[";
                        var17_6 = "(\u008e\u00dde\u00a5\u00cf\u00d0zL\u00af\u0001i\u007f\u00f4\u0013y\u0010\u00b3h*\u0011Z{d\u008fH\u00dd\u00ed\u00056\r\u00ba\u00ed\u0010\u0087C\\:=\u00f0>\u0088\u00be\u0016~t\u00b2Y\u00e55 J\u0014\u00ddv\u00df\u00f4\u00ecW{\u00ffC\u0001.~\u00d0\u00e13\u00a8\u0003%d\u00f6l'\u00002\u00b1P\u00df\u00f7\u0013\u00da\u0010;*+\u009a\u008d^Hr{B\u001e\u0098\u00cc`*\u0089\u0010\u00bd\u0091S}E\u00b6\u0016\u000f\u00d0\u0017\u00df\u0017d\u00d6\n+\u0010\u00ac\u0005\u00b2\u0097N=c\u00f5\u00e5\u00d7\u00bb\u00d8o\u009ff\u000f\u0010\u00c2L\u00e8C\u00a2U\u0018\u007f\u00e5\u0082\u00ec\u009a\u00e0\u00f2@\u00fd \u00d7\u007f\u0099\u00f8\u001d6\u00889B\u0083\t\u00f5 t\u0000\u00ef\u00a7p\u00bd\"%\\\u001dv\u00da\u00f4%\u0098\u0080th\u00f2\u0010@\u00be\u007f\u008e\u00b2\u00deQ\u00c4\u00a3\u0003\u0095D\u00c4bI[".length();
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
                            var18_3[var16_4++] = ChatMacro.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0018AT\u00d4\u00e0l\u00e5\u008e\u0017\u00c3\u008b\u00a7\u0084,4\u0090 \u009d IV\u0012U0]-\u009b\u00cep\u001f&=8K\u00f1\u00c3T\u00ad\u00bb\u0016\u0097Si\u00fa\u00af\u001f\u00f1\u0010B";
                            var17_6 = "\u0018AT\u00d4\u00e0l\u00e5\u008e\u0017\u00c3\u008b\u00a7\u0084,4\u0090 \u009d IV\u0012U0]-\u009b\u00cep\u001f&=8K\u00f1\u00c3T\u00ad\u00bb\u0016\u0097Si\u00fa\u00af\u001f\u00f1\u0010B".length();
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
                            var18_3[var16_4++] = ChatMacro.a(var19_9).intern();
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
                ChatMacro.b = var18_3;
                ChatMacro.c = new String[12];
                ChatMacro.i = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "{\u00f1\u0094\u00eb\u00f4:^{\u00b2b\u00f1\u00c8\u0096\u00057\u00a6\u00ea)\u00cdj\u008b\u0004\u009b@";
                var5_15 = "{\u00f1\u0094\u00eb\u00f4:^{\u00b2b\u00f1\u00c8\u0096\u00057\u00a6\u00ea)\u00cdj\u008b\u0004\u009b@".length();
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
                    var4_14 = "\u00e7\u00c3\u0014\u00fc)\u00ce\u00d9\u00c1\u00b5%=\u00b3FG\u00ac\u00d7";
                    var5_15 = "\u00e7\u00c3\u0014\u00fc)\u00ce\u00d9\u00c1\u00b5%=\u00b3FG\u00ac\u00d7".length();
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
        ChatMacro.g = var6_12;
        ChatMacro.h = new Integer[5];
        ChatMacro.d = new JsonUtil34(null);
    }

    public static void H(int[] nArray) {
        f = nArray;
    }

    public static int[] l() {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4848;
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
                throw new RuntimeException("su/catlean/ChatMacro", exception);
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
            ChatMacro.c[n11] = ChatMacro.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ChatMacro.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ChatMacro" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x69D5;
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
                throw new RuntimeException("su/catlean/ChatMacro", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ChatMacro.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ChatMacro.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ChatMacro" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChatMacro.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ChatMacro.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

