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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn41;

public final class AutoSoup
extends ModuleBase {
    @NotNull
    public static final AutoSoup i;
    static final /* synthetic */ KProperty[] T;
    @NotNull
    private static final LambdaFn33 N;
    @NotNull
    private static final LambdaFn41 R;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map k;

    private AutoSoup(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2D1EB5FF7362L;
        long cfr_ignored_0 = 0x7147476B12A96FCL ^ l10;
        super(l11, "auto-soup", CategoryRegistry.V(), null, 4, null);
    }

    private final float I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x79D357CF1BF5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n10, this, T[0], (short)n11, n12)).floatValue();
    }

    private final EnumHolder134 L(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x258A8FA85225L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder134)((Object)R.k((short)n10, this, T[1], (short)n11, n12));
    }

    private final void y(long l10, EnumHolder134 uw2) {
        long l11 = (l10 = b ^ l10) ^ 0x54C086D85B7DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        R.P(this, n10, T[1], (short)n11, (Object)uw2, (short)n12);
    }

    @Flow(priority=-10)
    private final void c(PlayerUpdateEvent playerUpdateEvent) {
        block4: {
            long l10;
            long l11 = l10 = b ^ 0x761A8E4B1DDDL;
            long l12 = l11 ^ 0x3D39F4B2F4F5L;
            long l13 = l11 ^ 0xAA0F3E84213L;
            long l14 = l11 ^ 0x61602CD5BD25L;
            long l15 = l14 >>> 16;
            int n10 = (int)(l14 << 48 >>> 48);
            long l16 = l11 ^ 0x2BB839E5C166L;
            String string = "[I@4c24f3a2";
            try {
                float f10;
                try {
                    float f11 = Mc.f(l13).getHealth() - this.I(l12);
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (string == null || f10 > 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Item item = Items.MUSHROOM_STEW;
                long cfr_ignoredFixall = 0x65A0254EAA86416CL ^ l10;
                Intrinsics.checkNotNullExpressionValue(item, "MUSHROOM_STEW");
                f10 = (float)ItemUtil.I.Z(item, this.L(l15, (char)n10), AutoSoup::y, l16);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private static final Unit y() {
        long l10 = b ^ 0xA434D9D3F76L;
        long l11 = l10 ^ 0x19EA51B3C16L;
        int n10 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        long cfr_ignored_0 = 0x2E13DF3145343CA5L ^ l10;
        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n10, 6, l12, null);
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoSoup.b = KeyCombiner.a(5400201662520245492L, 1674611225195464140L, MethodHandles.lookup().lookupClass()).a(22715869067526L);
                        EnumHolder135 = var20 = AutoSoup.b ^ 56573241290260L;
                        var22Fixall = EnumHolder135 ^ 79933200336394L;
                        var24_2 = EnumHolder135 ^ 41722034368359L;
                        var26_3 = EnumHolder135 ^ 74505799488643L;
                        AutoSoup.e = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[8];
                        var16_7 = 0;
                        var15_8 = "t\u00f0\u00c1Q\u000e\u00aa\u00b8\u00aa\u0001n\u00b3\u001f\u00bc7\u00ae\u0004 \u00045\u00c1\u00df\u001f\u0081b\u0085\u001c\u00d3\u0086\u00da\u00ed\u00fcM\u00c3\rjr\fB\u0080\u0084\u00a6\u00fc\u0089\u00c0\u00c4W\u00bc\u008f=0L\u001c\u00ecZ\u0017y\u00f5\u00a0\u00f5A\u00f41\u0000\u009a\u00e4/\u00b5\u00d9\u00b0\u00b8S#\u00d3\u0014+\u00fb\u0082h\u00f4\u00e6l6\u00e81\u00b8\u009b\u001bT\u00b0JNM\u00fb\u00ff\u0001\u00da(Z\u0010\u009f\f/%0\u0003oW\u0084\u008e\u009c;Q\u001dM\u00c9\u0018h|\u0013\u0094LL\u0097n\u00d0r\u00eaX\u0006\t\u00e7\u00aa\u00f1\u0083GX\u0012or\u00f4\u0018y'\u0002\u00b7\u00cfxV\f\u00de\u00a1\u00f4\u00a4\u00c3\u0003\u00de\u00ec\u00ed\u00dc\u00f8\u00a4\u0097mOj";
                        var17_9 = "t\u00f0\u00c1Q\u000e\u00aa\u00b8\u00aa\u0001n\u00b3\u001f\u00bc7\u00ae\u0004 \u00045\u00c1\u00df\u001f\u0081b\u0085\u001c\u00d3\u0086\u00da\u00ed\u00fcM\u00c3\rjr\fB\u0080\u0084\u00a6\u00fc\u0089\u00c0\u00c4W\u00bc\u008f=0L\u001c\u00ecZ\u0017y\u00f5\u00a0\u00f5A\u00f41\u0000\u009a\u00e4/\u00b5\u00d9\u00b0\u00b8S#\u00d3\u0014+\u00fb\u0082h\u00f4\u00e6l6\u00e81\u00b8\u009b\u001bT\u00b0JNM\u00fb\u00ff\u0001\u00da(Z\u0010\u009f\f/%0\u0003oW\u0084\u008e\u009c;Q\u001dM\u00c9\u0018h|\u0013\u0094LL\u0097n\u00d0r\u00eaX\u0006\t\u00e7\u00aa\u00f1\u0083GX\u0012or\u00f4\u0018y'\u0002\u00b7\u00cfxV\f\u00de\u00a1\u00f4\u00a4\u00c3\u0003\u00de\u00ec\u00ed\u00dc\u00f8\u00a4\u0097mOj".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoSoup.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00b5\t\u00dbM\u00f4\u00130\u00d2k\u000b\u00d3\u00dd\u00f9\u00da\u00cc\u0013/\u009a6m\u00af\u00d7]\u00df\u0018Ev\u000f\u008aoN\u0095\u00ea\u001fN1\u0085\u008e\u0012_\u00e8\u00f8\u008b\u00ca\u0086\u00d0\u00b4\u00ae\u00d3";
                            var17_9 = "\u00b5\t\u00dbM\u00f4\u00130\u00d2k\u000b\u00d3\u00dd\u00f9\u00da\u00cc\u0013/\u009a6m\u00af\u00d7]\u00df\u0018Ev\u000f\u008aoN\u0095\u00ea\u001fN1\u0085\u008e\u0012_\u00e8\u00f8\u008b\u00ca\u0086\u00d0\u00b4\u00ae\u00d3".length();
                            var14_10 = 24;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoSoup.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoSoup.c = var18_6;
                AutoSoup.d = new String[8];
                AutoSoup.k = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[3];
                var3_16 = 0;
                var4_17 = "|~p\u00f1\u0001H\u00a7\u007f\u00bb1\u00fa\u00d8\u00b9N\u009c\u001c\u00bd\nP7\u0087/\u0086\u00c0";
                var5_18 = "|~p\u00f1\u0001H\u00a7\u007f\u00bb1\u00fa\u00d8\u00b9N\u009c\u001c\u00bd\nP7\u0087/\u0086\u00c0".length();
                var2_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    var6_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v11 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        AutoSoup.f = var6_15;
        AutoSoup.g = new Integer[3];
        var28_23 = new KProperty[WatermarkWidget];
        790342617864295909L ^ var20;
        3322251823524962740L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(AutoSoup.class, "health", "getHealth()F", 0));
        1191504329438086564L ^ var20;
        6215940679809767435L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoSoup.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        AutoSoup.T = var28_23;
        AutoSoup.i = new AutoSoup(var22Fixall);
        5651129497924442386L ^ var20;
        1358115268124044625L ^ var20;
        AutoSoup.N = SettingFactory.g(AutoSoup.i, "min-health", 5.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, var24_2, null);
        3023304775773766091L ^ var20;
        4122508639525380927L ^ var20;
        AutoSoup.R = SettingFactory.M((ModuleApi)AutoSoup.i, "switch", EnumHolder134.SILENT_FULL, null, null, 12, null, var26_3);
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x50B2;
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
                throw new RuntimeException("su/catlean/AutoSoup", exception);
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
            AutoSoup.d[n11] = AutoSoup.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoSoup.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoSoup" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D83;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoSoup", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoSoup.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoSoup.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AutoSoup" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSoup.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoSoup.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

