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
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.BooleanSetting;

public final class SpeedWidget
extends WidgetBase {
    @NotNull
    public static final SpeedWidget V;
    static final /* synthetic */ KProperty[] Z;
    @NotNull
    private static final BooleanSetting c;
    private static final long d;
    private static final String[] e;
    private static final String[] i;
    private static final Map j;

    private SpeedWidget(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x579AD6435A6CL;
        long cfr_ignored_0 = 0x799C319E575CC59L ^ l10;
        super("speed-widget", l11);
    }

    private final boolean V(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ d;
        long l12 = l11 ^ 0x7DF38067FB6AL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)c.k((short)n11, this, Z[0], (short)n12, n13);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        String string;
        long l10;
        block4: {
            Object[] objectArray;
            CallSite callSite;
            long l11;
            block3: {
                long l12 = a10;
                long l13 = l12 ^ 0x7D9F7E2BD5C5L;
                int n10 = (int)(l13 >>> 32);
                long l14 = l13 << 32 >>> 32;
                l10 = l12 ^ 0x353B03A8963FL;
                l11 = l12 ^ 0x7925C3581F07L;
                long l15 = l12 ^ 0x754B3E11D57FL;
                CallSite callSite2 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a10);
                Intrinsics.checkNotNullParameter(context, (String)((Object)SpeedWidget.b("b", (int)5405, (long)(0x7162CE4D08B72DE4L ^ a10))));
                CallSite callSite3 = callSite2;
                try {
                    if (callSite3 != null) break block3;
                    if (!this.V(n10, l14)) {
                    }
                    break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                callSite = SpeedWidget.b("b", (int)18818, (long)(0x3FB47B733715F174L ^ a10));
                objectArray = new Object[]{(double)((float)Math.rint(this.w(l15) * ReflectionUtil165.E.g())) * 0.1};
                String string2 = String.format((String)((Object)callSite), Arrays.copyOf(objectArray, objectArray.length));
                Intrinsics.checkNotNullExpressionValue(string2, (String)((Object)SpeedWidget.b("b", (int)14374, (long)(0x3E414931424380DAL ^ a10))));
                string = string2 + (String)((Object)SpeedWidget.b("b", (int)4425, (long)(0x446F03C2A61529B6L ^ a10)));
                break block4;
            }
            callSite = SpeedWidget.b("b", (int)13061, (long)(0x4DEB45AD97498BFFL ^ a10));
            objectArray = new Object[]{(double)((float)Math.rint(this.D(l11) * ReflectionUtil165.E.g())) * 0.1};
            String string3 = String.format((String)((Object)callSite), Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string3, (String)((Object)SpeedWidget.b("b", (int)8741, (long)(0xCF4910A8F971AD8L ^ a10))));
            string = string3 + (String)((Object)SpeedWidget.b("b", (int)30272, (long)(0x376FF227BE844EB8L ^ a10)));
        }
        String string4 = string;
        this.G(context, l10, string4);
    }

    private final float w(long l10) {
        float f10;
        long l11 = (l10 = d ^ l10) ^ 0x360F17ED0B07L;
        try {
            f10 = Mc.f(l11).isGliding() ? MovementEngine.v.b() * 720.0f : MovementEngine.v.h() * 720.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    private final float D(long l10) {
        float f10;
        long l11 = (l10 = d ^ l10) ^ 0x3A61EAA4C17FL;
        try {
            f10 = Mc.f(l11).isGliding() ? MovementEngine.v.b() * 200.0f : MovementEngine.v.h() * 200.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    SpeedWidget.d = KeyCombiner.a(-4488668845498099066L, 2727059057366441153L, MethodHandles.lookup().lookupClass()).a(162340045344539L);
                    EnumHolder135 = var16 = SpeedWidget.d ^ 2803847655242L;
                    var18Fixall = EnumHolder135 ^ 95561155102986L;
                    var20_2 = EnumHolder135 ^ 85043309343790L;
                    SpeedWidget.j = new HashMap<K, V>(13);
                    var7_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var16 >>> 56);
                    for (var8_4 = 1; var8_4 < 8; ++var8_4) {
                        Internal36 = Internal36;
                        Internal36[var8_4] = (byte)(var16 << var8_4 * 8 >>> 56);
                    }
                    var7_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var14_5 = new String[11];
                    var12_6 = 0;
                    var11_7 = "_7\nT\u0006x\\V&\u00a9\u00d7\u00d7\u00d1'\u008e\u00dc_8\u00c0#\u00d1\u00e9\u0083\u00ed\u0010\u008a:\u009bE\u00d4\u00df\u00bc-\u00c0\u00d5\u00e8\u001b\u0094\u00f6h\u00ac \u008a\u00bb\u001e\u0007t\u00ff\u00be\u00a1\u00bf\u00ec\u0088\u00b6\u00f6\bD\u00a9Z^\u00d3\u00be\u009c\u0098\u00ac\u00e4bqI\u008aa\u001b\"\u00d5 \u00a6\u00af\u001d\u00a5\u0084\u00c2\u00f7\u001dI]\u0093Upd\u00cda7LY\u00e2&\b03B\\$\u001c\u00bf\u00ae\u00d6\u0096\u0010\u0016,\u0010\u00e3U\u0087\u00b0Hn\u00b7\u001b\u0014)\u00d9\u00beC\u0010\u00b6\u0013\u0088\u00b7\u00f3L\u008b\rk\u00ea\u00d4r\u00f7\u00a45\u00c7\u0010\u00d4\u00d4\u00e0\u0094\u0003\u000e\u0092\u00fa\u00fc\u001bY<0\u00a2JK\u0010\u0089\u00ba\t\u00f2/\u00f5;\u00ae\u00b8\u00ae\u0081\u00bc\u00cd\u00bbQ\u0014\u0010\u00fb\u00a94\u00e4d\u0084\u0002\u00df%`\u00bc%\u0097\u00cc_I";
                    var13_8 = "_7\nT\u0006x\\V&\u00a9\u00d7\u00d7\u00d1'\u008e\u00dc_8\u00c0#\u00d1\u00e9\u0083\u00ed\u0010\u008a:\u009bE\u00d4\u00df\u00bc-\u00c0\u00d5\u00e8\u001b\u0094\u00f6h\u00ac \u008a\u00bb\u001e\u0007t\u00ff\u00be\u00a1\u00bf\u00ec\u0088\u00b6\u00f6\bD\u00a9Z^\u00d3\u00be\u009c\u0098\u00ac\u00e4bqI\u008aa\u001b\"\u00d5 \u00a6\u00af\u001d\u00a5\u0084\u00c2\u00f7\u001dI]\u0093Upd\u00cda7LY\u00e2&\b03B\\$\u001c\u00bf\u00ae\u00d6\u0096\u0010\u0016,\u0010\u00e3U\u0087\u00b0Hn\u00b7\u001b\u0014)\u00d9\u00beC\u0010\u00b6\u0013\u0088\u00b7\u00f3L\u008b\rk\u00ea\u00d4r\u00f7\u00a45\u00c7\u0010\u00d4\u00d4\u00e0\u0094\u0003\u000e\u0092\u00fa\u00fc\u001bY<0\u00a2JK\u0010\u0089\u00ba\t\u00f2/\u00f5;\u00ae\u00b8\u00ae\u0081\u00bc\u00cd\u00bbQ\u0014\u0010\u00fb\u00a94\u00e4d\u0084\u0002\u00df%`\u00bc%\u0097\u00cc_I".length();
                    var10_9 = 24;
                    var9_10 = -1;
lbl23:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var9_10;
                        EnumHolder136 = var11_7.substring(ReflectionUtil156, ReflectionUtil156 + var10_9);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = SpeedWidget.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        var11_7 = "\u007f\u00024*\u00a6\u0010\u0007\u00c6\u00c4r?3\u001fv\u00a4\u0010\u0018?\u00d5-\u008fS\u00a8\u0095\u00d3\u00fd\u00c1\u0090\u0082\u00a5\u00cf\u0001m\u00b8)\u00a7IY\u00df\u0085j";
                        var13_8 = "\u007f\u00024*\u00a6\u0010\u0007\u00c6\u00c4r?3\u001fv\u00a4\u0010\u0018?\u00d5-\u008fS\u00a8\u0095\u00d3\u00fd\u00c1\u0090\u0082\u00a5\u00cf\u0001m\u00b8)\u00a7IY\u00df\u0085j".length();
                        var10_9 = 16;
                        var9_10 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var9_10;
                            EnumHolder136 = var11_7.substring(ReflectionUtil157, ReflectionUtil157 + var10_9);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = SpeedWidget.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_11 = var7_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                switch (EnumHolder137) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl54:
                    // 1 sources

                    ** continue;
                }
            }
            SpeedWidget.e = var14_5;
            SpeedWidget.i = new String[11];
            var2_12 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var16 >>> 56);
            for (var3_13 = 1; var3_13 < 8; ++var3_13) {
                v10 = v10;
                v10[var3_13] = (byte)(var16 << var3_13 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var4_15 = -7271825264401507859L;
        var6_16 = var2_12.doFinal(new byte[]{(byte)(var4_15 >>> 56), (byte)(var4_15 >>> 48), (byte)(var4_15 >>> 40), (byte)(var4_15 >>> 32), (byte)(var4_15 >>> 24), (byte)(var4_15 >>> 16), (byte)(var4_15 >>> 8), (byte)var4_15});
        ** while (true)
        var0_14 = ((long)var6_16[0] & 255L) << 56 | ((long)var6_16[1] & 255L) << 48 | ((long)var6_16[WatermarkWidget] & 255L) << 40 | ((long)var6_16[3] & 255L) << 32 | ((long)var6_16[4] & 255L) << 24 | ((long)var6_16[5] & 255L) << 16 | ((long)var6_16[6] & 255L) << 8 | (long)var6_16[7] & 255L;
        var22_17 = new KProperty[1];
        680834707297273213L ^ var16;
        3386325696204421764L ^ var16;
        var22_17[0] = Reflection.property1(new PropertyReference1Impl(SpeedWidget.class, "bps", "getBps()Z", 0));
        SpeedWidget.Z = var22_17;
        SpeedWidget.V = new SpeedWidget(var18Fixall);
        1197732973442775393L ^ var16;
        SpeedWidget.c = SettingFactory.R(SpeedWidget.V, "bps", false, null, null, (int)var0_14, var20_2, null);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5F48;
        if (i[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SpeedWidget", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            SpeedWidget.i[n11] = SpeedWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SpeedWidget.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/SpeedWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SpeedWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

