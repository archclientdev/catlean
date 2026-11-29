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
import java.util.ArrayList;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ItemMacroSerializer;
import su.catlean.JsonUtil15;
import su.catlean.KeyCombiner;
import su.catlean.ChatMacroSerializer;
import su.catlean.SettingMacroSerializer;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil46;

@Serializable
public final class MacroConfig {
    @NotNull
    public static final JsonUtil15 C;
    @NotNull
    private final List l;
    @NotNull
    private final List D;
    @NotNull
    private final List O;
    @JvmField
    @NotNull
    private static final Lazy[] g;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map h;

    public MacroConfig(@NotNull List settingMacros, char a10, int a11, @NotNull List chatMacros, char a12, @NotNull List itemMacros) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(settingMacros, (String)((Object)MacroConfig.a("z", (int)32224, (long)(0x24928F325643B869L ^ l10))));
        Intrinsics.checkNotNullParameter(chatMacros, (String)((Object)MacroConfig.a("z", (int)9048, (long)(0x1B39C8D8270266DEL ^ l10))));
        Intrinsics.checkNotNullParameter(itemMacros, (String)((Object)MacroConfig.a("z", (int)27118, (long)(0x1497E02F675D2C65L ^ l10))));
        this.l = settingMacros;
        this.D = chatMacros;
        this.O = itemMacros;
    }

    public MacroConfig(List list, List list2, List list3, long l10, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x6326C42407DFL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 32);
        int n13 = (int)(l11 << 48 >>> 48);
        if ((n10 & 1) != 0) {
            list = new ArrayList();
        }
        if ((n10 & WatermarkWidget) != 0) {
            list2 = new ArrayList();
        }
        if ((n10 & 4) != 0) {
            list3 = new ArrayList();
        }
        this(list, (char)n11, n12, list2, (char)n13, list3);
    }

    @NotNull
    public final List D() {
        return this.l;
    }

    @NotNull
    public final List U() {
        return this.D;
    }

    @NotNull
    public final List G() {
        return this.O;
    }

    @NotNull
    public final List i() {
        return this.l;
    }

    @NotNull
    public final List Y() {
        return this.D;
    }

    @NotNull
    public final List m() {
        return this.O;
    }

    @NotNull
    public final MacroConfig b(@NotNull List settingMacros, @NotNull List chatMacros, long a10, @NotNull List itemMacros) {
        long l10 = (a10 = a ^ a10) ^ 0x45FC6809BCEEL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(settingMacros, (String)((Object)MacroConfig.a("z", (int)17809, (long)(0x3B1B354E3A225A49L ^ a10))));
        Intrinsics.checkNotNullParameter(chatMacros, (String)((Object)MacroConfig.a("z", (int)24183, (long)(0x477314AF98D041AAL ^ a10))));
        Intrinsics.checkNotNullParameter(itemMacros, (String)((Object)MacroConfig.a("z", (int)24746, (long)(0x60DF23993C7B7F74L ^ a10))));
        return new MacroConfig(settingMacros, (char)n10, n11, chatMacros, (char)n12, itemMacros);
    }

    public static MacroConfig e(MacroConfig e02, List list, long l10, List list2, List list3, int n10, Object object) {
        int n11;
        long l11;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        l11 = (l10 = a ^ l10) ^ 0x78ED9043CBEEL;
                        callSite = ReflectionInterop.a("A", (long)-7980962850329151255L, (long)l10);
                        try {
                            n11 = n10 & 1;
                            if (callSite == false) break block5;
                            if (n11 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        list = e02.l;
                    }
                    n11 = n10 & WatermarkWidget;
                }
                try {
                    if (callSite == false) break block7;
                    if (n11 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                list2 = e02.D;
            }
            n11 = n10 & 4;
        }
        if (n11 != 0) {
            list3 = e02.O;
        }
        return e02.b(list, list2, l11, list3);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x61D4440D8596L;
        List list = this.O;
        List list2 = this.D;
        List list3 = this.l;
        long cfr_ignored_0 = 0x5E4514B2AFE86D65L ^ l10;
        long cfr_ignoredFixall = 0x28613CA770617820L ^ l10;
        long cfr_ignored_2 = 0x604F12E54E3648AL ^ l10;
        return "MacroConfig(settingMacros=" + list3 + ", chatMacros=" + list2 + ", itemMacros=" + list + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x63C87A983AB1L;
        int n10 = ((Object)this.l).hashCode();
        long cfr_ignored_0 = 0x73C13ABB2CE98B2EL ^ l10;
        n10 = n10 * 31 + ((Object)this.D).hashCode();
        long cfr_ignoredFixall = 0x61F8180A01836565L ^ l10;
        n10 = n10 * 31 + ((Object)this.O).hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                int n10;
                block26: {
                    MacroConfig e02;
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0xF3D6A9FBEEFL;
                                                n10 = 109;
                                                try {
                                                    try {
                                                        object = this;
                                                        if (n10 == 0) break block20;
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
                                                if (n10 == 0) break block22;
                                                if (object instanceof MacroConfig) break block23;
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
                                e02 = (MacroConfig)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.l, e02.l);
                                        if (n10 == 0) break block24;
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
                            bl2 = Intrinsics.areEqual(this.D, e02.D);
                        }
                        try {
                            try {
                                if (n10 == 0) break block26;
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
                    bl2 = Intrinsics.areEqual(this.O, e02.O);
                }
                try {
                    try {
                        if (n10 == 0) break block28;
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
    public static final void t(MacroConfig self, long a, CompositeEncoder output, SerialDescriptor serialDesc) {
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
                                                        a = MacroConfig.a ^ a;
                                                        var6_4 = MacroConfig.g;
                                                        var5_5 = ReflectionInterop.a("A", (long)-3090982181174444850L, (long)a);
                                                        try {
                                                            try {
                                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 0);
                                                                if (var5_5 == false) break block31;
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
                                                    EnumHolder135 = Intrinsics.areEqual(self.l, new ArrayList<E>());
                                                }
                                                try {
                                                    if (var5_5 == false) break block33;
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
                                            if (a > 0L) {
                                                if (EnumHolder135) {
                                                    output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)var6_4[0].getValue(), self.l);
                                                }
                                            }
                                            ** GOTO lbl49
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            try {
                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 1);
lbl49:
                                                // WatermarkWidget sources

                                                EnumHolder136 = var5_5;
                                                if (a > 0L) {
                                                    if (EnumHolder136 == false) break block35;
                                                    if (!EnumHolder135) break block36;
                                                }
                                                ** GOTO lbl70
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
                                    EnumHolder135 = Intrinsics.areEqual(self.D, new ArrayList<E>());
                                }
                                try {
                                    EnumHolder136 = var5_5;
lbl70:
                                    // WatermarkWidget sources

                                    if (EnumHolder136 == false) break block37;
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
                            if (a > 0L) {
                                if (EnumHolder135) {
                                    output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)var6_4[1].getValue(), self.D);
                                }
                            }
                            ** GOTO lbl95
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        try {
                            try {
                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, WatermarkWidget);
lbl95:
                                // WatermarkWidget sources

                                v10 = var5_5;
                                if (a >= 0L) {
                                    if (v10 == false) break block39;
                                    if (!EnumHolder135) break block40;
                                }
                                ** GOTO lbl116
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
                    EnumHolder135 = Intrinsics.areEqual(self.O, new ArrayList<E>());
                }
                try {
                    v10 = var5_5;
lbl116:
                    // WatermarkWidget sources

                    if (v10 == false) break block41;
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
                output.encodeSerializableElement(serialDesc, WatermarkWidget, (SerializationStrategy)var6_4[WatermarkWidget].getValue(), self.O);
            }
        }
        catch (NumberFormatException v14) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public MacroConfig(int seen0, List settingMacros, List chatMacros, List itemMacros, SerializationConstructorMarker serializationConstructorMarker, long a) {
        block20: {
            block18: {
                block17: {
                    block22: {
                        a = MacroConfig.a ^ a;
                        var8_7 = ReflectionInterop.a("A", (long)3503509386333919562L, (long)a);
                        if ((0 & seen0) != 0) {
                            PluginExceptionsKt.throwMissingFieldException(seen0, 0, JsonUtil46.v.getDescriptor());
                        }
                        super();
                        EnumHolder135 /* !! */  = var8_7;
                        if (a <= 0L) ** GOTO lbl21
                        if (EnumHolder135 /* !! */  == false) break block22;
                        try {
                            if ((seen0 & 1) == 0) {
                                this.l = new ArrayList<E>();
                            }
                            ** GOTO lbl24
                        }
                        catch (NumberFormatException Proxy) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        EnumHolder135 /* !! */  = var8_7;
lbl21:
                        // WatermarkWidget sources

                        if (a >= 0L) {
                            if (EnumHolder135 /* !! */  != false) break block17;
                        }
                        ** GOTO lbl35
lbl24:
                        // WatermarkWidget sources

                        this.l = settingMacros;
                    }
                    catch (NumberFormatException ShaderManager) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block19: {
                        try {
                            if (a <= 0L) break block18;
                            EnumHolder135 /* !! */  = (CallSite)(seen0 & WatermarkWidget);
lbl35:
                            // WatermarkWidget sources

                            if (EnumHolder135 /* !! */  != false) break block19;
                            this.D = new ArrayList<E>();
                            Internal36 /* !! */  = var8_7;
                            if (a > 0L) {
                                if (Internal36 /* !! */  != false) break block18;
                            }
                            ** GOTO lbl58
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                    }
                    this.D = chatMacros;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            try {
                block21: {
                    try {
                        if (a <= 0L) break block20;
                        Internal36 /* !! */  = (CallSite)(seen0 & 4);
lbl58:
                        // WatermarkWidget sources

                        if (Internal36 /* !! */  != false) break block21;
                        this.O = new ArrayList<E>();
                        if (var8_7 != false) break block20;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                }
                this.O = itemMacros;
            }
            catch (NumberFormatException ReflectionUtil157) {
                throw new NumberFormatException();
            }
        }
    }

    private static final KSerializer B() {
        return new ArrayListSerializer(SettingMacroSerializer.g);
    }

    private static final KSerializer l() {
        return new ArrayListSerializer(ChatMacroSerializer.O);
    }

    private static final KSerializer v() {
        return new ArrayListSerializer(ItemMacroSerializer.r);
    }

    public MacroConfig(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x69F5FD2B201CL;
        this(null, null, null, l11, (int)MacroConfig.b("f", (int)17050, (long)(0xE44B230DDC79B7AL ^ l10)), null);
    }

    public static final Lazy[] H() {
        return g;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        MacroConfig.a = KeyCombiner.a(8571725247470304539L, 9128134874645030475L, MethodHandles.lookup().lookupClass()).a(56247170896241L);
                        MacroConfig.d = new HashMap<K, V>(13);
                        var11 = MacroConfig.a ^ 95380754410545L;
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
                        var20_3 = new String[9];
                        var18_4 = 0;
                        var17_5 = "\u00da8?\u00e2\u00a5,Z|\u00cd\u00fd\u001e\u009e7\u00d6!p\u0084G=O\u00afu\u00f8\u008e\u0088r\u00ccf\u001a\u001c\u00e6:\u0018J\u0081e\u00a8\u00d6>\u00dc\u0098c\u008d\u00f4\u00b2\u00d4\u0099#Search\u00bd\u00c3\u00f8I\u0012\u00c1\u0093 KL\u00f3\u00c5\u00c8~}\u0012\u0000{\u0001=l:\u001d\u00c3\u0091\bj\u0012\u00a2\u00ab\u0014\u00c9\u00f6G\u000f?\u000fZ\t\u0094 \u0094\u00f8\u00fd\u009b'\u0017\u00b8\u0005\\3\u0015^\u00d4\u009c}\u00a8 :\u0011)=\u00b7\u00cb}+y\u00b7\u0011j\u00f1\u0011\u00f0 \u0092t\u00cb9\u001d\u0007\u00b6\u00c5\u00c9\u00f3\u00f9]\u00e5\u008f\u0099\u00bc\u0089\u00f7\u00bbu\u00da\u00fa\u00dc\u00fa\u0098O\u00017\u00cfR;\u00e6 \u0085\u00d3\u00ddg\u008eFF\u0092\u0095w\u00dc\u00b7\u00c6\u00f4\u0092\u0005\u00e3\u008d\u00f8\u009aV\u00f8\u00d7,\u00adS\u008c\u0097L\u009bA\u001a0#\u0018z\u00af\u009c\u00f0y\u0019\u00e3\u00c9GJ\u0097\u0086(pk\r\u00b4\u00da\u008a\u00f3i\u00c3\u0018\u00f1\ReFiller\u00fd\u00ec\u00bf\u00a3:\u00ad\u0004\u008b\u00c0\u00f1U\u00fcVd\u0016\u00d3;\u00da\u0099\u009b";
                        var19_6 = "\u00da8?\u00e2\u00a5,Z|\u00cd\u00fd\u001e\u009e7\u00d6!p\u0084G=O\u00afu\u00f8\u008e\u0088r\u00ccf\u001a\u001c\u00e6:\u0018J\u0081e\u00a8\u00d6>\u00dc\u0098c\u008d\u00f4\u00b2\u00d4\u0099#Search\u00bd\u00c3\u00f8I\u0012\u00c1\u0093 KL\u00f3\u00c5\u00c8~}\u0012\u0000{\u0001=l:\u001d\u00c3\u0091\bj\u0012\u00a2\u00ab\u0014\u00c9\u00f6G\u000f?\u000fZ\t\u0094 \u0094\u00f8\u00fd\u009b'\u0017\u00b8\u0005\\3\u0015^\u00d4\u009c}\u00a8 :\u0011)=\u00b7\u00cb}+y\u00b7\u0011j\u00f1\u0011\u00f0 \u0092t\u00cb9\u001d\u0007\u00b6\u00c5\u00c9\u00f3\u00f9]\u00e5\u008f\u0099\u00bc\u0089\u00f7\u00bbu\u00da\u00fa\u00dc\u00fa\u0098O\u00017\u00cfR;\u00e6 \u0085\u00d3\u00ddg\u008eFF\u0092\u0095w\u00dc\u00b7\u00c6\u00f4\u0092\u0005\u00e3\u008d\u00f8\u009aV\u00f8\u00d7,\u00adS\u008c\u0097L\u009bA\u001a0#\u0018z\u00af\u009c\u00f0y\u0019\u00e3\u00c9GJ\u0097\u0086(pk\r\u00b4\u00da\u008a\u00f3i\u00c3\u0018\u00f1\ReFiller\u00fd\u00ec\u00bf\u00a3:\u00ad\u0004\u008b\u00c0\u00f1U\u00fcVd\u0016\u00d3;\u00da\u0099\u009b".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = MacroConfig.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "{\u009d\u0004\u00eb@_\u00cb\u00d9N#\u00c8\u0080/\u009c\u0002\u00fc\u00c4$\u0013\u008d\u009c\u00b8\u0000\u008f\u00b2\u00c0\u00b9\u00d5a\u00ea\u00b1\u0004 L\u00df\u00f3T{$R0\u009bV76F\u00c7+x\u0093\u0092'Q\u00d5\u00a9\t\u00ebk7\u00ba\u0002\u0084\u00c8\u00d7\u00a7";
                            var19_6 = "{\u009d\u0004\u00eb@_\u00cb\u00d9N#\u00c8\u0080/\u009c\u0002\u00fc\u00c4$\u0013\u008d\u009c\u00b8\u0000\u008f\u00b2\u00c0\u00b9\u00d5a\u00ea\u00b1\u0004 L\u00df\u00f3T{$R0\u009bV76F\u00c7+x\u0093\u0092'Q\u00d5\u00a9\t\u00ebk7\u00ba\u0002\u0084\u00c8\u00d7\u00a7".length();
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
                            var20_3[var18_4++] = MacroConfig.a(var21_9).intern();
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
                MacroConfig.b = var20_3;
                MacroConfig.c = new String[9];
                MacroConfig.h = new HashMap<K, V>(13);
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
                var4_14 = "\u00edcq\u008e{ >\u00a8&8/a\u00a5d\u00e5\u001cF\u009c\u00f6.H\u00db\u0084r";
                var5_15 = "\u00edcq\u008e{ >\u00a8&8/a\u00a5d\u00e5\u001cF\u009c\u00f6.H\u00db\u0084r".length();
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
        MacroConfig.e = var6_12;
        MacroConfig.f = new Integer[3];
        MacroConfig.C = new JsonUtil15(null);
        var22_20 = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, B(), ()Lkotlinx/serialization/KSerializer;)()), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, l(), ()Lkotlinx/serialization/KSerializer;)()), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Lkotlinx/serialization/KSerializer;)())};
        MacroConfig.g = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x22D2;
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
                throw new RuntimeException("su/catlean/MacroConfig", exception);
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
            MacroConfig.c[n11] = MacroConfig.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MacroConfig.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MacroConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x197F;
        if (f[n11] == null) {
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
                throw new RuntimeException("su/catlean/MacroConfig", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MacroConfig.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MacroConfig.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MacroConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MacroConfig.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MacroConfig.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

