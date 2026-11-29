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
import su.catlean.EntityUtil28;

public final class PingWidget
extends WidgetBase {
    @NotNull
    public static final PingWidget t;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;

    private PingWidget(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ c;
        long l12 = l11 ^ 0x33C98E0F4C49L;
        long cfr_ignored_0 = 0x1E7FFB84B44F6AFDL ^ l11;
        super("ping-widget", l12);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x353B03A8963FL;
        long l12 = l10 ^ 0x6ADD28018278L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)PingWidget.b("a", (int)19524, (long)(0x1CA277B94637D3AAL ^ a10))));
        this.G(context, l11, EntityUtil28.h(EntityUtil28.o, null, 1, l12, null) + (String)((Object)PingWidget.b("a", (int)3779, (long)(0x6243FE21607C112CL ^ a10))));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = KeyCombiner.a(-3634293957448502321L, 957292341484704515L, MethodHandles.lookup().lookupClass()).a(48802712538245L);
        long l10 = c ^ 0x2DC3370094A3L;
        long l11 = l10 ^ 0x1DF52DAF24C6L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        i = new HashMap(13);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n11 = 0;
        String string = "\u008a\u00c3$\u00dcY\u001d-X\u00f3\u00c1\u00b3\u00d0\u00a7\u0088\u00e8l\u0010\u00b1\u000bb\u001a\u00ee\u00e5-\"\u00f4\u0014gsD<\u00fc\u009a \u00f4\u00d0\u0081\u007f\n\u00b2\u00f0\u00b7*\u00aeS\u00b40<\u0014\u00f95\\*Uo\u00fd\u007f\u00cf)\u00dad\u00ca\u00f9\u0017\u0005+";
        int n12 = "\u008a\u00c3$\u00dcY\u001d-X\u00f3\u00c1\u00b3\u00d0\u00a7\u0088\u00e8l\u0010\u00b1\u000bb\u001a\u00ee\u00e5-\"\u00f4\u0014gsD<\u00fc\u009a \u00f4\u00d0\u0081\u007f\n\u00b2\u00f0\u00b7*\u00aeS\u00b40<\u0014\u00f95\\*Uo\u00fd\u007f\u00cf)\u00dad\u00ca\u00f9\u0017\u0005+".length();
        int n13 = 16;
        int n14 = -1;
        while (true) {
            int n15 = ++n14;
            byte[] byArray3 = cipher.doFinal(string.substring(n15, n15 + n13).getBytes("ISO-8859-1"));
            stringArray[n11++] = PingWidget.b(byArray3).intern();
            if ((n14 += n13) >= n12) {
                d = stringArray;
                e = new String[3];
                t = new PingWidget(l12, (byte)n10);
                return;
            }
            n13 = string.charAt(n14);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7858;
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
                throw new RuntimeException("su/catlean/PingWidget", exception);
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
            PingWidget.e[n11] = PingWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PingWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PingWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PingWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

