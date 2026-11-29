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
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.EntityUtil28;

public final class TpsWidget
extends WidgetBase {
    @NotNull
    public static final TpsWidget D;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;

    private TpsWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x49AE17CDE630L;
        long cfr_ignored_0 = 0x415EB9C9E76E5357L ^ l10;
        super("tps-widget", l11);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        Object object;
        float f10;
        DrawContext drawContext;
        TpsWidget nb2;
        long l10;
        block6: {
            EntityUtil28 vi2;
            block4: {
                block5: {
                    long l11 = a10;
                    long l12 = l11 ^ 0x1BC642C43973L;
                    long l13 = l11 ^ 0x3C88D4DF62B0L;
                    l10 = l11 ^ 0x353B03A8963FL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a10);
                    Intrinsics.checkNotNullParameter(context, (String)((Object)TpsWidget.b("i", (int)7425, (long)(0x651967ABDF8D2042L ^ a10))));
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            nb2 = this;
                            drawContext = context;
                            f10 = EntityUtil28.o.e(l12);
                            vi2 = EntityUtil28.o;
                            if (callSite2 != null) break block4;
                            if (!vi2.h(l13)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = TpsWidget.b("i", (int)15806, (long)(0x516490F7BC8C00FAL ^ a10));
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                vi2 = EntityUtil28.o;
            }
            object = Float.valueOf(vi2.V());
        }
        nb2.G(drawContext, l10, f10 + (String)((Object)TpsWidget.b("i", (int)28290, (long)(0x2763119B7F31D3C2L ^ a10))) + object + (String)((Object)TpsWidget.b("i", (int)2275, (long)(0x13257822FAD7B5A2L ^ a10))));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                TpsWidget.c = KeyCombiner.a(-6535586200304163245L, 136255379510149217L, MethodHandles.lookup().lookupClass()).a(4443935122135L);
                var9 = TpsWidget.c ^ 115201883894961L;
                var11Fixall = var9 ^ 38032005721773L;
                TpsWidget.i = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_3] = (byte)(var9 << var1_3 * 8 >>> 56);
                }
                var0_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_4 = new String[5];
                var5_5 = 0;
                var4_6 = "\u00db\u00dd\u0085t\u00a7\u00a0\u009f\u001cj\"_C\u00fd/`\u008f\u0010\u00a0\u001e\u00f1[\u0099\u00c5\u001c\u0082\u00c1QI\u008c\u0091\u00e8\u0089\u009a \u00eb\u00ba\u00c9lU\nGCE\u00a4\u00c2b\u00c0\u0086'\u00ae!j6u\u001a8`z\u00cd\u00bc\u0091s\u00b8\u00c4+\u00f8";
                var6_7 = "\u00db\u00dd\u0085t\u00a7\u00a0\u009f\u001cj\"_C\u00fd/`\u008f\u0010\u00a0\u001e\u00f1[\u0099\u00c5\u001c\u0082\u00c1QI\u008c\u0091\u00e8\u0089\u009a \u00eb\u00ba\u00c9lU\nGCE\u00a4\u00c2b\u00c0\u0086'\u00ae!j6u\u001a8`z\u00cd\u00bc\u0091s\u00b8\u00c4+\u00f8".length();
                var3_8 = 16;
                var2_9 = -1;
lbl22:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_9;
                    ReflectionUtil156 = var4_6.substring(Internal36, Internal36 + var3_8);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = TpsWidget.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "\u00a5\u00c3T\u009c\u009dw\u0093Kz6l\u00bch\u00da\u00e1\u00c7\u0010\u00c8 \u00f9\u000b\u0094a\u0007\u0011\u00d6\u00a5\u00aa\n\u00af*t\u00a2";
                    var6_7 = "\u00a5\u00c3T\u009c\u009dw\u0093Kz6l\u00bch\u00da\u00e1\u00c7\u0010\u00c8 \u00f9\u000b\u0094a\u0007\u0011\u00d6\u00a5\u00aa\n\u00af*t\u00a2".length();
                    var3_8 = 16;
                    var2_9 = -1;
lbl36:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_9;
                        ReflectionUtil156 = var4_6.substring(EnumHolder137, EnumHolder137 + var3_8);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = TpsWidget.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_10 = var0_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        TpsWidget.d = var7_4;
        TpsWidget.e = new String[5];
        TpsWidget.D = new TpsWidget(var11Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AF6;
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
                throw new RuntimeException("su/catlean/TpsWidget", exception);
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
            TpsWidget.e[n11] = TpsWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TpsWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TpsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TpsWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

