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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.DamageComparatorResult;
import su.catlean.WidgetBase;
import su.catlean.AutoCrystal;
import su.catlean.DamageData;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil138;

public final class CrystalSpeedWidget
extends WidgetBase {
    @NotNull
    public static final CrystalSpeedWidget S;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long j;

    private CrystalSpeedWidget(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x252C732E357L;
        long cfr_ignored_0 = 0x240595A9B0EE22D6L ^ l10;
        super("crystal-speed-widget", l11);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        float f10;
        float f11;
        long l10;
        long l11;
        int n10;
        DrawContext drawContext;
        CrystalSpeedWidget nd2;
        long l12;
        block13: {
            block12: {
                block11: {
                    block10: {
                        l12 = a10 ^ 0x353B03A8963FL;
                        CallSite callSite = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a10);
                        Intrinsics.checkNotNullParameter(context, (String)((Object)CrystalSpeedWidget.b("m", (int)13367, (long)(0x70C48BFC376E852BL ^ a10))));
                        CallSite callSite2 = callSite;
                        try {
                            Object object;
                            try {
                                try {
                                    nd2 = this;
                                    drawContext = context;
                                    n10 = ReflectionUtil138.v.b();
                                    l11 = AutoCrystal.V.AA();
                                    l10 = AutoCrystal.V.Au();
                                    if (callSite2 != null || (object = (DamageData)AutoCrystal.V.A8().get()) == null) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if ((object = ((DamageData)object).R()) == null) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f11 = ((DamageComparatorResult)object).e();
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    f11 = 0.0f;
                }
                try {
                    Object object;
                    try {
                        if (a10 < 0L || (object = (DamageData)AutoCrystal.V.A8().get()) == null || (object = ((DamageData)object).R()) == null) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f10 = ((DamageComparatorResult)object).X();
                    break block13;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            f10 = 0.0f;
        }
        float f12 = (float)((int)(f11 / f10 * (float)((int)j))) / 10.0f;
        long l13 = l10;
        long l14 = l11;
        nd2.G(drawContext, l12, n10 + (String)((Object)CrystalSpeedWidget.b("m", (int)27762, (long)(0x55E629993B28DD6FL ^ a10))) + l14 + (String)((Object)CrystalSpeedWidget.b("m", (int)13452, (long)(0x62709101F6E98595L ^ a10))) + l13 + (String)((Object)CrystalSpeedWidget.b("m", (int)32183, (long)(0x4F8D0B88E0C5CCACL ^ a10))) + f12 + (String)((Object)CrystalSpeedWidget.b("m", (int)31539, (long)(0x5B05E49A3DEA4A29L ^ a10))));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    CrystalSpeedWidget.c = KeyCombiner.a(8652201158689320625L, 2175880929291672892L, MethodHandles.lookup().lookupClass()).a(117860574543605L);
                    var14 = CrystalSpeedWidget.c ^ 140712592587803L;
                    EnumHolder135 = var14 ^ 138913864393568L;
                    var16Fixall = (int)(EnumHolder135 >>> 32);
                    var17_2 = (int)(EnumHolder135 << 32 >>> 48);
                    var18_3 = (int)(EnumHolder135 << 48 >>> 48);
                    CrystalSpeedWidget.i = new HashMap<K, V>(13);
                    var5_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var14 >>> 56);
                    for (var6_5 = 1; var6_5 < 8; ++var6_5) {
                        Internal36 = Internal36;
                        Internal36[var6_5] = (byte)(var14 << var6_5 * 8 >>> 56);
                    }
                    var5_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var12_6 = new String[6];
                    var10_7 = 0;
                    var9_8 = "f\u00d1\u00dc\u0081\u00c5\u0011\u0016:\u00afd\n\u000f0R\u0081\u009az)Y\u0088\u00f1\u00132\u009a|\u00e6V\u00ac\u0006\u008bl\u0089(\u000bx\u00d1\u00d7\u000b\u0081c\u00c8\u00b9v\u00b7\u00d1l`J v\u00f2\u00c3\u0094\u00fa4\u001b\u0085\u001cQUn\u001f\u001d\u00bd\u00ec\u00c6 WatermarkWidget\u00dd\u00f0C\u00adA\u0010\r\u00e1\u008a]\u00eb\u00b7\u0089\u0015$\u00ad\u00b6\u00c7\u0000\u000f\u0093`\u0010\u00b76\n\u00c5A\u00d8\u00b3|\u00be\b\u00f4D\u00ea\b\u0003\u001e";
                    var11_9 = "f\u00d1\u00dc\u0081\u00c5\u0011\u0016:\u00afd\n\u000f0R\u0081\u009az)Y\u0088\u00f1\u00132\u009a|\u00e6V\u00ac\u0006\u008bl\u0089(\u000bx\u00d1\u00d7\u000b\u0081c\u00c8\u00b9v\u00b7\u00d1l`J v\u00f2\u00c3\u0094\u00fa4\u001b\u0085\u001cQUn\u001f\u001d\u00bd\u00ec\u00c6 WatermarkWidget\u00dd\u00f0C\u00adA\u0010\r\u00e1\u008a]\u00eb\u00b7\u0089\u0015$\u00ad\u00b6\u00c7\u0000\u000f\u0093`\u0010\u00b76\n\u00c5A\u00d8\u00b3|\u00be\b\u00f4D\u00ea\b\u0003\u001e".length();
                    var8_10 = 32;
                    var7_11 = -1;
lbl26:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var7_11;
                        EnumHolder136 = var9_8.substring(ReflectionUtil156, ReflectionUtil156 + var8_10);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl31:
                    // 1 sources

                    while (true) {
                        var12_6[var10_7++] = CrystalSpeedWidget.b(var13_12).intern();
                        if ((var7_11 += var8_10) < var11_9) {
                            var8_10 = var9_8.charAt(var7_11);
                            ** continue;
                        }
                        var9_8 = "\u0089\b\r\u00cb\b\"\u0090i:\u00e6Z\u008e\u00f5\u00bf9\u0004\u0010\u00edp]\u000bfv#\u00b7\u00cfh\u00f3\u0090\u00cc\u009b\u00cf\u00ae";
                        var11_9 = "\u0089\b\r\u00cb\b\"\u0090i:\u00e6Z\u008e\u00f5\u00bf9\u0004\u0010\u00edp]\u000bfv#\u00b7\u00cfh\u00f3\u0090\u00cc\u009b\u00cf\u00ae".length();
                        var8_10 = 16;
                        var7_11 = -1;
lbl40:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var7_11;
                            EnumHolder136 = var9_8.substring(ReflectionUtil157, ReflectionUtil157 + var8_10);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl45:
                    // 1 sources

                    while (true) {
                        var12_6[var10_7++] = CrystalSpeedWidget.b(var13_12).intern();
                        if ((var7_11 += var8_10) < var11_9) {
                            var8_10 = var9_8.charAt(var7_11);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_12 = var5_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                switch (EnumHolder137) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl57:
                    // 1 sources

                    ** continue;
                }
            }
            CrystalSpeedWidget.d = var12_6;
            CrystalSpeedWidget.e = new String[6];
            var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var14 >>> 56);
            for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                v10 = v10;
                v10[var1_14] = (byte)(var14 << var1_14 * 8 >>> 56);
            }
            break block14;
lbl71:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_15 = 2625029845596780769L;
        var4_16 = var0_13.doFinal(new byte[]{(byte)(var2_15 >>> 56), (byte)(var2_15 >>> 48), (byte)(var2_15 >>> 40), (byte)(var2_15 >>> 32), (byte)(var2_15 >>> 24), (byte)(var2_15 >>> 16), (byte)(var2_15 >>> 8), (byte)var2_15});
        ** while (true)
        CrystalSpeedWidget.j = ((long)var4_16[0] & 255L) << 56 | ((long)var4_16[1] & 255L) << 48 | ((long)var4_16[WatermarkWidget] & 255L) << 40 | ((long)var4_16[3] & 255L) << 32 | ((long)var4_16[4] & 255L) << 24 | ((long)var4_16[5] & 255L) << 16 | ((long)var4_16[6] & 255L) << 8 | (long)var4_16[7] & 255L;
        CrystalSpeedWidget.S = new CrystalSpeedWidget(var16Fixall, (short)var17_2, (char)var18_3);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x56AF;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalSpeedWidget", exception);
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
            CrystalSpeedWidget.e[n11] = CrystalSpeedWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrystalSpeedWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalSpeedWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrystalSpeedWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

