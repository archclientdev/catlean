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
import su.catlean.ReflectionUtil12;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class FpsWidget
extends WidgetBase {
    @NotNull
    public static final FpsWidget m;
    private static int I;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;

    private FpsWidget(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ c;
        long l11 = l10 ^ 0x374C1743C50FL;
        long cfr_ignored_0 = 0x23F53E96311913C1L ^ l10;
        super("fps-widget", l11);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        CallSite callSite;
        int n10;
        DrawContext drawContext;
        FpsWidget n32;
        long l10 = a10;
        long l11 = l10 ^ 0x61E27FFF956FL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long l12 = l10 ^ 0x353B03A8963FL;
        try {
            Intrinsics.checkNotNullParameter(context, (String)((Object)FpsWidget.b("m", (int)5156, (long)(0x78C44C6370310D90L ^ a10))));
            n32 = this;
            drawContext = context;
            n10 = I;
            callSite = (Boolean)Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.getEnableVsync().getValue() != false ? FpsWidget.b("m", (int)20394, (long)(0x5F2C75065A12561CL ^ a10)) : FpsWidget.b("m", (int)1908, (long)(0x5BEB2F85050E9EC1L ^ a10));
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        n32.G(drawContext, l12, n10 + " " + (String)((Object)callSite));
    }

    @Override
    public void Y(long l10, char c10) {
        block5: {
            int n10;
            block4: {
                long l11 = l10 << 16 | (long)c10 << 48 >>> 48;
                long l12 = l11 ^ 0x2F5906AB73F2L;
                CallSite callSite = ReflectionInterop.a("A", (long)8148774395364098222L, (long)l11);
                try {
                    try {
                        n10 = Mc.f((long)l12).age % 4;
                        if (callSite != null) break block4;
                        if (n10 != 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = ReflectionUtil12.a.z();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            I = n10;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                FpsWidget.c = KeyCombiner.a(-365488774438730334L, 2383358718149054434L, MethodHandles.lookup().lookupClass()).a(138134150159104L);
                var9 = FpsWidget.c ^ 90823667101468L;
                EnumHolder135 = var9 ^ 112326473225791L;
                var11Fixall = (int)(EnumHolder135 >>> 56);
                var12_2 = (int)(EnumHolder135 << 8 >>> 32);
                var13_3 = (int)(EnumHolder135 << 40 >>> 40);
                FpsWidget.i = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                Proxy = SecretKeyFactory.getInstance("DES");
                ShaderManager = new byte[8];
                Internal36 = ShaderManager;
                ShaderManager[0] = (byte)(var9 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    Internal36 = Internal36;
                    Internal36[var1_5] = (byte)(var9 << var1_5 * 8 >>> 56);
                }
                var0_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                var7_6 = new String[4];
                var5_7 = 0;
                var4_8 = "\u009e\u00f2e\u00c9\u00eb6\u009a7)\u0007\u00e6\u00d2d\u0086\u00fd\u00ec\u00acy\u00e8yV\u0012W7\u0010\u00b4\n\u00ad\u0099\u00eb\u009d\u0086\u0087\u00ac]\u00b7\u0003\u00ea\u0013\u00f2\u0006";
                var6_9 = "\u009e\u00f2e\u00c9\u00eb6\u009a7)\u0007\u00e6\u00d2d\u0086\u00fd\u00ec\u00acy\u00e8yV\u0012W7\u0010\u00b4\n\u00ad\u0099\u00eb\u009d\u0086\u0087\u00ac]\u00b7\u0003\u00ea\u0013\u00f2\u0006".length();
                var3_10 = 24;
                var2_11 = -1;
lbl26:
                // WatermarkWidget sources

                while (true) {
                    ReflectionUtil156 = ++var2_11;
                    EnumHolder136 = var4_8.substring(ReflectionUtil156, ReflectionUtil156 + var3_10);
                    EnumHolder137 = -1;
                    break block10;
                    break;
                }
lbl31:
                // 1 sources

                while (true) {
                    var7_6[var5_7++] = FpsWidget.b(var8_12).intern();
                    if ((var2_11 += var3_10) < var6_9) {
                        var3_10 = var4_8.charAt(var2_11);
                        ** continue;
                    }
                    var4_8 = "\u0002?mX\u008bM\u00f59\u00b0:\u00e9\u00c7\u009f\u00a0\u0092\u00c9\u0010\u00c4P5AC!'\u00fae\u00e5\u001c\u008f\u00075k\u0017";
                    var6_9 = "\u0002?mX\u008bM\u00f59\u00b0:\u00e9\u00c7\u009f\u00a0\u0092\u00c9\u0010\u00c4P5AC!'\u00fae\u00e5\u001c\u008f\u00075k\u0017".length();
                    var3_10 = 16;
                    var2_11 = -1;
lbl40:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil157 = ++var2_11;
                        EnumHolder136 = var4_8.substring(ReflectionUtil157, ReflectionUtil157 + var3_10);
                        EnumHolder137 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl45:
                // 1 sources

                while (true) {
                    var7_6[var5_7++] = FpsWidget.b(var8_12).intern();
                    if ((var2_11 += var3_10) < var6_9) {
                        var3_10 = var4_8.charAt(var2_11);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_12 = var0_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
        FpsWidget.d = var7_6;
        FpsWidget.e = new String[4];
        FpsWidget.m = new FpsWidget((byte)var11Fixall, var12_2, var13_3);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E01;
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
                throw new RuntimeException("su/catlean/FpsWidget", exception);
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
            FpsWidget.e[n11] = FpsWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FpsWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FpsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FpsWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

