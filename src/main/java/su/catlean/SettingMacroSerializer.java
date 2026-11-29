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
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.SettingMacro;
import su.catlean.Bind;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil53;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class SettingMacroSerializer
implements GeneratedSerializer {
    @NotNull
    public static final SettingMacroSerializer g;
    @NotNull
    private static final SerialDescriptor w;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map h;

    private SettingMacroSerializer() {
    }

    public final void Q(@NotNull Encoder encoder, @NotNull SettingMacro value, int a10, long a11) {
        long l10 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x3DF5185201DL;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)SettingMacroSerializer.a("j", (int)22502, (long)(0x4B2FA3189400D4F3L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)SettingMacroSerializer.a("j", (int)29285, (long)(0x62DD01E7AD44717AL ^ l10))));
        SerialDescriptor serialDescriptor = w;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        SettingMacro.G(value, compositeEncoder, l11, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Handled duff style switch with additional control
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public final SettingMacro L(@NotNull Decoder decoder, long a) {
        block27: {
            block26: {
                EnumHolder135 = (a = SettingMacroSerializer.a ^ a) ^ 48928964009866L;
                var4_3 = (int)(EnumHolder135 >>> 48);
                var5_4 = (int)(EnumHolder135 << 16 >>> 32);
                var6_5 = (int)(EnumHolder135 << 48 >>> 48);
                Intrinsics.checkNotNullParameter(decoder, (String)SettingMacroSerializer.a("j", (int)14756, (long)(1522382673781895975L ^ a)));
                var8_6 = SettingMacroSerializer.w;
                var7_7 = ReflectionInterop.a("A", (long)-2277629175432545442L, (long)a);
                var9_8 = true;
                var11_9 = 0;
                var12_10 = null;
                var13_11 = null;
                var14_12 = false;
                var15_13 = null;
                var16_14 = null;
                var17_15 = null;
                var18_16 = null;
                var19_17 = false;
                var20_18 = decoder.beginStructure(var8_6);
                try {
                    try {
                        Proxy = var20_18;
                        if (var7_7 == false) break block26;
                        if (!Proxy.decodeSequentially()) break block27;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-2265478733573142820L, (long)a);
                    }
                    Proxy = var20_18;
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)-2265478733573142820L, (long)a);
                }
            }
            var12_10 = Proxy.decodeStringElement(var8_6, 0);
            var11_9 |= 1;
            var13_11 = var20_18.decodeSerializableElement(var8_6, 1, JsonUtil53.v, var13_11);
            var11_9 |= WatermarkWidget;
            var14_12 = var20_18.decodeBooleanElement(var8_6, WatermarkWidget);
            var11_9 |= 4;
            var15_13 = var20_18.decodeStringElement(var8_6, 3);
            var11_9 |= SettingMacroSerializer.b("d", (int)15373, (long)(8507874140213242105L ^ a));
            var16_14 = var20_18.decodeStringElement(var8_6, 4);
            var11_9 |= SettingMacroSerializer.b("d", (int)21810, (long)(1390291517686841805L ^ a));
            var17_15 = var20_18.decodeStringElement(var8_6, 5);
            var11_9 |= SettingMacroSerializer.b("d", (int)4217, (long)(682540685343245449L ^ a));
            var18_16 = var20_18.decodeStringElement(var8_6, (int)SettingMacroSerializer.b("d", (int)27301, (long)(8050312434832064084L ^ a)));
            var11_9 |= SettingMacroSerializer.b("d", (int)7181, (long)(69712456463534327L ^ a));
            ReflectionUtil156 = var20_18;
            EnumHolder136 = var8_6;
            if (a < 0L) ** GOTO lbl101
            var19_17 = ReflectionUtil156.decodeBooleanElement(EnumHolder136, (int)SettingMacroSerializer.b("d", (int)13960, (long)(3999317820612797040L ^ a)));
            var11_9 |= SettingMacroSerializer.b("d", (int)23515, (long)(723156984306569000L ^ a));
            try {
                if (var7_7 == false) {
                }
                ** GOTO lbl99
            }
            catch (UnknownFieldException EnumHolder137) {
                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-2265478733573142820L, (long)a);
            }
        }
        block21: do lbl-1000:
        // 10 sources

        {
            block30: {
                block28: {
                    if (!var9_8) ** GOTO lbl99
                    var10_19 = var20_18.decodeElementIndex(var8_6);
                    try {
                        try {
                            block29: {
                                ReflectionUtil157 /* !! */  = var7_7;
                                if (a < 0L) break block29;
                                if (ReflectionUtil157 /* !! */  == false) ** GOTO lbl102
                                ReflectionUtil157 /* !! */  = (CallSite)var10_19;
                            }
                            if (a <= 0L) ** GOTO lbl86
                            if (var7_7 != false) {
                                break block28;
                            }
                            ** GOTO lbl84
                        }
                        catch (UnknownFieldException RenderUtil08) {
                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-2265478733573142820L, (long)a);
                        }
                    }
                    catch (UnknownFieldException ItemUtil10) {
                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-2265478733573142820L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? ReflectionUtil157 /* !! */  : cfr_temp_0) {
                        case -1: {
                            v10 = false;
lbl84:
                            // WatermarkWidget sources

                            var9_8 = v10;
                            ReflectionUtil157 /* !! */  = var7_7;
lbl86:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl92
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 0: {
                            var12_10 = var20_18.decodeStringElement(var8_6, 0);
                            var11_9 |= 1;
                            ReflectionUtil157 /* !! */  = var7_7;
lbl92:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl107
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 1: {
                            v11 = var20_18.decodeSerializableElement(var8_6, 1, JsonUtil53.v, var13_11);
                            ** GOTO lbl103
                        }
                        default: {
                            break block21;
                        }
lbl99:
                        // WatermarkWidget sources

                        ReflectionUtil156 = var20_18;
                        EnumHolder136 = var8_6;
lbl101:
                        // WatermarkWidget sources

                        ReflectionUtil156.endStructure(EnumHolder136);
lbl102:
                        // WatermarkWidget sources

                        return new SettingMacro((short)var4_3, var11_9, var12_10, var13_11, var14_12, var15_13, var16_14, var17_15, var18_16, var19_17, var5_4, null, (char)var6_5);
lbl103:
                        // WatermarkWidget sources

                        while (true) {
                            var13_11 = (Bind)v11;
                            var11_9 |= WatermarkWidget;
                            ReflectionUtil157 /* !! */  = var7_7;
lbl107:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl114
                            cfr_temp_0 = WatermarkWidget;
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                            break;
                        }
                        case WatermarkWidget: {
                            var14_12 = var20_18.decodeBooleanElement(var8_6, WatermarkWidget);
                            var11_9 |= 4;
                            ReflectionUtil157 /* !! */  = var7_7;
lbl114:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl120
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 3: {
                            var15_13 = var20_18.decodeStringElement(var8_6, 3);
                            var11_9 |= SettingMacroSerializer.b("d", (int)29176, (long)(1083059837130712321L ^ a));
                            ReflectionUtil157 /* !! */  = var7_7;
lbl120:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl126
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 4: {
                            var16_14 = var20_18.decodeStringElement(var8_6, 4);
                            var11_9 |= SettingMacroSerializer.b("d", (int)7308, (long)(8350325586044602494L ^ a));
                            ReflectionUtil157 /* !! */  = var7_7;
lbl126:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl132
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 5: {
                            var17_15 = var20_18.decodeStringElement(var8_6, 5);
                            var11_9 |= SettingMacroSerializer.b("d", (int)18735, (long)(1667458761932676561L ^ a));
                            ReflectionUtil157 /* !! */  = var7_7;
lbl132:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl138
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 6: {
                            var18_16 = var20_18.decodeStringElement(var8_6, (int)SettingMacroSerializer.b("d", (int)23389, (long)(8593451782739103654L ^ a)));
                            var11_9 |= SettingMacroSerializer.b("d", (int)18021, (long)(1254168793755390610L ^ a));
                            ReflectionUtil157 /* !! */  = var7_7;
lbl138:
                            // WatermarkWidget sources

                            if (a < 0L) continue block21;
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 7: 
                    }
                    break;
                }
                break block30;
                if (true) ** continue;
            }
            var19_17 = var20_18.decodeBooleanElement(var8_6, (int)SettingMacroSerializer.b("d", (int)16904, (long)(1392046006703855358L ^ a)));
            var11_9 |= SettingMacroSerializer.b("d", (int)28981, (long)(6911746891164263872L ^ a));
            ReflectionUtil157 /* !! */  = var7_7;
        } while (ReflectionUtil157 /* !! */  != false);
        v11 = new UnknownFieldException(var10_19);
        ** while (a < 0L)
lbl150:
        // 1 sources

        throw v11;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return w;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        long l10 = a ^ 0x6E8895C1FE98L;
        long cfr_ignored_0 = 0xF07A0B98CB75AD9L ^ l10;
        KSerializer[] kSerializerArray = new KSerializer[8];
        kSerializerArray[0] = StringSerializer.INSTANCE;
        kSerializerArray[1] = JsonUtil53.v;
        kSerializerArray[WatermarkWidget] = BooleanSerializer.INSTANCE;
        kSerializerArray[3] = StringSerializer.INSTANCE;
        kSerializerArray[4] = StringSerializer.INSTANCE;
        kSerializerArray[5] = StringSerializer.INSTANCE;
        long cfr_ignoredFixall = 0x77427F4ABA80F07EL ^ l10;
        kSerializerArray[6] = StringSerializer.INSTANCE;
        long cfr_ignored_2 = 0x1351E7E0CE89E926L ^ l10;
        kSerializerArray[7] = BooleanSerializer.INSTANCE;
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x7F2BAA5669C8L;
        long l11 = l10 ^ 0x52BCCD998194L;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        this.Q(encoder, (SettingMacro)value, n10, l12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x62FEF6BCEB5AL;
        long l11 = l10 ^ 0x3F9592A50A9BL;
        return this.L(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SettingMacroSerializer.a = KeyCombiner.a(7318978486813099041L, 5263044367859312413L, MethodHandles.lookup().lookupClass()).a(257662457923281L);
                        var20 = SettingMacroSerializer.a ^ 39099422737079L;
                        SettingMacroSerializer.d = new HashMap<K, V>(13);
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
                        var15_5 = "\u008d\u00b1\u00ceY\u0081\u0083\u00f00\u0004\u00c6\u009d_\u00ac\n\u000fG\u0010-\u00c6I_}\u00c8\u00cco15.3G\u0087\u00ff\u00e0\u0010\u00e55\u00a0g][\u00e2Z\u00f5\u00f4\u0014\u00bd\u0018\u00e0\u00dbS\u0010\u00be\u00d3\u0000\u00e5\u0011/\u009e\u0092\u00e2\u0085c\u0084\u00d8\u00fe\u00b7\u0001 Ti\u00c5\u00d6\u00b1F\u00e4\u00a5%\f\u00c2\u00e4\u0012`%\u00f7\u00c5\u00bdk\u00a7\u001b\u001d\u000e=\u0082'\u00d43\u00ff\u00a75L\u0010\b\u001b\u0019\t\u009c\u0081\u00af\u001f\u0013\u0002\u00f7\u00ae\u00fb\u0007\u00bcC \u00ac\u0095[!\u00cc\u000eiMC\u00be\u00fb\u00d3\u00e5_\rN\u00f2\u00ffK\u00bcF\u0086\b\u008b\u00a3_\u008c\u00f6\u009a#\u00c7\u00f5\u0010F\u0019\r\u00c0\u00c6$@\u00d1t\u00bf\u0099\\\u00aeyV7 \u00a6\u00ec\u008dp \u00ady\u00e7+\u00df\\\u00bd\u001eIn\u00c8(_=v\u0000\u00b2-{v-\u00d8\u00aac<\u008a2\u0010\u00ca\u00c4\u00cf\u009ce\u00faK\u00f4\u00ccAA\u00d9\u00bc\u00fb\u00fe1";
                        var17_6 = "\u008d\u00b1\u00ceY\u0081\u0083\u00f00\u0004\u00c6\u009d_\u00ac\n\u000fG\u0010-\u00c6I_}\u00c8\u00cco15.3G\u0087\u00ff\u00e0\u0010\u00e55\u00a0g][\u00e2Z\u00f5\u00f4\u0014\u00bd\u0018\u00e0\u00dbS\u0010\u00be\u00d3\u0000\u00e5\u0011/\u009e\u0092\u00e2\u0085c\u0084\u00d8\u00fe\u00b7\u0001 Ti\u00c5\u00d6\u00b1F\u00e4\u00a5%\f\u00c2\u00e4\u0012`%\u00f7\u00c5\u00bdk\u00a7\u001b\u001d\u000e=\u0082'\u00d43\u00ff\u00a75L\u0010\b\u001b\u0019\t\u009c\u0081\u00af\u001f\u0013\u0002\u00f7\u00ae\u00fb\u0007\u00bcC \u00ac\u0095[!\u00cc\u000eiMC\u00be\u00fb\u00d3\u00e5_\rN\u00f2\u00ffK\u00bcF\u0086\b\u008b\u00a3_\u008c\u00f6\u009a#\u00c7\u00f5\u0010F\u0019\r\u00c0\u00c6$@\u00d1t\u00bf\u0099\\\u00aeyV7 \u00a6\u00ec\u008dp \u00ady\u00e7+\u00df\\\u00bd\u001eIn\u00c8(_=v\u0000\u00b2-{v-\u00d8\u00aac<\u008a2\u0010\u00ca\u00c4\u00cf\u009ce\u00faK\u00f4\u00ccAA\u00d9\u00bc\u00fb\u00fe1".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = SettingMacroSerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0085-\n\u0006f\u0018?lkN-\u007f\u00aa\u0004a\u00f6\u0010\u00f0\u00d6\u0094+\u00ef5\u0018\u00a9\u000b\"\u0088\u00963\u00e8\u00ff\u00e4";
                            var17_6 = "\u0085-\n\u0006f\u0018?lkN-\u007f\u00aa\u0004a\u00f6\u0010\u00f0\u00d6\u0094+\u00ef5\u0018\u00a9\u000b\"\u0088\u00963\u00e8\u00ff\u00e4".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl34:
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
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = SettingMacroSerializer.a(var19_9).intern();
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
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                SettingMacroSerializer.b = var18_3;
                SettingMacroSerializer.c = new String[12];
                SettingMacroSerializer.h = new HashMap<K, V>(13);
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
                var6_12 = new long[14];
                var3_13 = 0;
                var4_14 = "\u00a6\u0086\u0088`\u00a8\u00f6tf\u00aa\u00a6\u00b6\u00afxZ\u0013\u001b\u00c9\u00f2\u00f2\u00b3\u00c0\u0094\u00c9i\u00db \u009d\u00e5r\u00ceM\u001cy\u00ac.Y\u00dbh\u0087\u009c#\u00bf\u00ce\u00bf\u001e\u009f\u00c1\u00b3\u00b2\u00b6I\u00e0\u00cfl\";\u00c6\u00d8\u00d9\u00a7`\u00f2\u00fb\u00dd\u00dbw\u00e8\u00d1\u009f9,\u00d1\u009a]<\u00f0w\u001b\u008c\u00de\u00edFv\u00b27%p\u00a4\u00930w\u00d6&\u00bd0K";
                var5_15 = "\u00a6\u0086\u0088`\u00a8\u00f6tf\u00aa\u00a6\u00b6\u00afxZ\u0013\u001b\u00c9\u00f2\u00f2\u00b3\u00c0\u0094\u00c9i\u00db \u009d\u00e5r\u00ceM\u001cy\u00ac.Y\u00dbh\u0087\u009c#\u00bf\u00ce\u00bf\u001e\u009f\u00c1\u00b3\u00b2\u00b6I\u00e0\u00cfl\";\u00c6\u00d8\u00d9\u00a7`\u00f2\u00fb\u00dd\u00dbw\u00e8\u00d1\u009f9,\u00d1\u009a]<\u00f0w\u001b\u008c\u00de\u00edFv\u00b27%p\u00a4\u00930w\u00d6&\u00bd0K".length();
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
                    var4_14 = "\u00fd\u00e8\u00dcLA\u001dT9 yT\u00b6:P\u00fa\u0098";
                    var5_15 = "\u00fd\u00e8\u00dcLA\u001dT9 yT\u00b6:P\u00fa\u0098".length();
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
        SettingMacroSerializer.e = var6_12;
        SettingMacroSerializer.f = new Integer[14];
        SettingMacroSerializer.g = new SettingMacroSerializer();
        1051554575605625944L ^ var20;
        1083095638159304438L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.SettingMacro", SettingMacroSerializer.g, 8);
        98319690357263626L ^ var20;
        var22_20.addElement("id", false);
        2077840291356872857L ^ var20;
        var22_20.addElement("bind", false);
        1094125086769152704L ^ var20;
        var22_20.addElement("enabled", false);
        815473549949034170L ^ var20;
        var22_20.addElement("module", false);
        6083984253746534922L ^ var20;
        var22_20.addElement("setting", false);
        7580109485807633142L ^ var20;
        var22_20.addElement("pressValue", false);
        4798586726789905299L ^ var20;
        var22_20.addElement("releaseValue", false);
        2668656222130599015L ^ var20;
        var22_20.addElement("hold", false);
        SettingMacroSerializer.w = var22_20;
    }

    private static UnknownFieldException a(UnknownFieldException unknownFieldException) {
        return unknownFieldException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6B40;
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
                throw new RuntimeException("su/catlean/SettingMacroSerializer", exception);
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
            SettingMacroSerializer.c[n11] = SettingMacroSerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SettingMacroSerializer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingMacroSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3532;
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
                throw new RuntimeException("su/catlean/SettingMacroSerializer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SettingMacroSerializer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SettingMacroSerializer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingMacroSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingMacroSerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SettingMacroSerializer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

