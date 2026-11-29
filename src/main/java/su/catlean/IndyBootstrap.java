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

import ReflectionUtil82.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil105;
import su.catlean.Mc;

public final class IndyBootstrap {
    private final char G;
    private final char q;
    @NotNull
    private final Font J;
    @NotNull
    private final Identifier o;
    private final int c;
    @NotNull
    private final Char2ObjectArrayMap F;
    private int s;
    private int i;
    private boolean k;
    private static final long a = KeyCombiner.a(5071759337303716568L, 8792446296104546052L, MethodHandles.lookup().lookupClass()).a(95988789786804L);
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public IndyBootstrap(long a10, char fromIncl, char toExcl, @NotNull Font font, @NotNull Identifier bindToTexture, int pixelPadding) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(font, (String)((Object)su.catlean.IndyBootstrap.a("w", (int)2071, (long)(0x662012C8ACAC30DFL ^ a10))));
        Intrinsics.checkNotNullParameter(bindToTexture, (String)((Object)su.catlean.IndyBootstrap.a("w", (int)14933, (long)(0xC5480A21651029CL ^ a10))));
        this.G = fromIncl;
        this.q = toExcl;
        this.J = font;
        this.o = bindToTexture;
        this.c = pixelPadding;
        this.F = new Char2ObjectArrayMap();
    }

    @NotNull
    public final Font Y() {
        return this.J;
    }

    @NotNull
    public final Identifier R() {
        return this.o;
    }

    public final int k() {
        return this.s;
    }

    public final void a(int n10) {
        this.s = n10;
    }

    public final int n() {
        return this.i;
    }

    public final void k(int n10) {
        this.i = n10;
    }

    @Nullable
    public final ReflectionUtil105 V(long a10, char c10) {
        long l10 = (a10 = a ^ a10) ^ 0x64493AA69F5AL;
        try {
            if (!this.k) {
                this.v(l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return (ReflectionUtil105)this.F.get(c10);
    }

    public final void H(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x357046E251E4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).getTextureManager().destroyTexture(this.o);
        this.F.clear();
        this.s = -1;
        this.i = -1;
        this.k = false;
    }

    public final boolean B(long a10, char c10) {
        char c11;
        block5: {
            block4: {
                block6: {
                    a10 = a ^ a10;
                    char c12 = this.G;
                    try {
                        try {
                            if (c10 >= this.q) break block4;
                            c11 = c12;
                            if (a10 <= 0L) break block5;
                            if (c11 > c10) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        c11 = '\u0001';
                        break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                c11 = '\u0000';
                break block5;
            }
            c11 = '\u0000';
        }
        return c11 != '\u0000';
    }

    private final Font m(char c10, long l10) {
        l10 = a ^ l10;
        try {
            if (this.J.canDisplay(c10)) {
                return this.J;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return this.J;
    }

    private final void v(long l10) {
        block8: {
            Object object;
            long l11 = l10 = a ^ l10;
            long l12 = l11 ^ 0x47E00FBDC939L;
            long l13 = l11 ^ 0x1DA9A42F897BL;
            long l14 = l11 ^ 0xFABF7FD847BL;
            try {
                if (this.k) {
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            int n10 = this.q - this.G - 1;
            int n11 = (int)(Math.ceil(Math.sqrt(n10)) * 1.5);
            this.F.clear();
            int n12 = 0;
            int n13 = 0;
            int n14 = 0;
            int n15 = 0;
            int n16 = 0;
            int n17 = 0;
            int n18 = 0;
            List list = new ArrayList();
            AffineTransform affineTransform = new AffineTransform();
            FontRenderContext fontRenderContext = new FontRenderContext(affineTransform, true, false);
            while (n12 <= n10) {
                char c10 = (char)(this.G + n12);
                object = this.m(c10, l12);
                Rectangle2D rectangle2D = ((Font)object).getStringBounds(String.valueOf(c10), fontRenderContext);
                int n19 = (int)Math.ceil(rectangle2D.getWidth());
                int n20 = (int)Math.ceil(rectangle2D.getHeight());
                ++n12;
                n14 = (int)Math.max((double)n14, (double)(n16 + n19));
                n15 = (int)Math.max((double)n15, (double)(n17 + n20));
                int n21 = n13;
                int n22 = n11;
                if (l10 > 0L) {
                    if (n21 >= n22) {
                        n16 = 0;
                        n17 += n18 + this.c;
                        n13 = 0;
                        n18 = 0;
                    }
                    n18 = (int)Math.max((double)n18, (double)n20);
                    list.add(new ReflectionUtil105(n16, l14, n17, n19, n20, c10, this));
                    n21 = n16;
                    n22 = n19 + this.c;
                }
                n16 = n21 + n22;
                ++n13;
                if (l10 >= 0L) continue;
            }
            BufferedImage bufferedImage = new BufferedImage((int)Math.max((double)(n14 + this.c), 1.0), (int)Math.max((double)(n15 + this.c), 1.0), WatermarkWidget);
            this.s = bufferedImage.getWidth();
            this.i = bufferedImage.getHeight();
            object = bufferedImage.createGraphics();
            ((Graphics)object).setColor(new Color((int)su.catlean.IndyBootstrap.b("c", (int)3938, (long)(0x738ED0D10E9FD631L ^ l10)), (int)su.catlean.IndyBootstrap.b("c", (int)30814, (long)(0x596D0DF08CC4210CL ^ l10)), (int)su.catlean.IndyBootstrap.b("c", (int)30814, (long)(0x596D0DF08CC4210CL ^ l10)), 0));
            ((Graphics)object).fillRect(0, 0, this.s, this.i);
            ((Graphics)object).setColor(Color.WHITE);
            ((Graphics2D)object).setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
            ((Graphics2D)object).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            ((Graphics2D)object).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            for (ReflectionUtil105 ps2 : list) {
                ((Graphics)object).setFont(this.m(ps2.E(), l12));
                ((Graphics2D)object).drawString(String.valueOf(ps2.E()), ps2.I(), ps2.e() + ((Graphics)object).getFontMetrics().getAscent());
                this.F.put(ps2.E(), (Object)ps2);
                if (l10 >= 0L) {
                    if (l10 > 0L) continue;
                }
                break block8;
            }
            RenderUtil.E.c(this.o, bufferedImage, l13);
            this.k = true;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new HashMap(13);
        long l10 = a ^ 0x4E8045AD32D5L;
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
        String[] stringArray = new String[WatermarkWidget];
        int n10 = 0;
        String string = "jx\u008c\u0004\u001b\u00c0t\u00fbx\u00d5\u008e\u00d1Fk\u008f\u00e4\u00ea\u009e\u00df\u00bc'<\u0084\u00c8\u00ba\u008e\u00f6\u00ebS{\u00e3\u0018\u0010\u00a3\u00ff\u00c7\u0097\u009cE8\u00f0\u00aa\u00b5\u00bd\u00e3\u00a5\u0000\u00ee\u00db";
        int n11 = "jx\u008c\u0004\u001b\u00c0t\u00fbx\u00d5\u008e\u00d1Fk\u008f\u00e4\u00ea\u009e\u00df\u00bc'<\u0084\u00c8\u00ba\u008e\u00f6\u00ebS{\u00e3\u0018\u0010\u00a3\u00ff\u00c7\u0097\u009cE8\u00f0\u00aa\u00b5\u00bd\u00e3\u00a5\u0000\u00ee\u00db".length();
        int n12 = 32;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = su.catlean.IndyBootstrap.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        d = new String[WatermarkWidget];
        h = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        for (int i11 = 1; i11 < 8; ++i11) {
            byArray5 = byArray5;
            byArray5[i11] = (byte)(l10 << i11 * 8 >>> 56);
        }
        cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[WatermarkWidget];
        int n15 = 0;
        String string2 = "O\u00a7c\u0006\u0097>\u0081>\u00dd&6\u00b2\u000b>\u001fV";
        int n16 = "O\u00a7c\u0006\u0097>\u0081>\u00dd&6\u00b2\u000b>\u001fV".length();
        int n17 = 0;
        do {
            byte[] byArray6 = string2.substring(n17, n17 += 8).getBytes("ISO-8859-1");
            int n18 = n15++;
            long l11 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
            lArray[n18] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n17 < n16);
        f = lArray;
        g = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2CCB;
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
                throw new RuntimeException("su/catlean/IndyBootstrap", exception);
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
            su.catlean.IndyBootstrap.d[n11] = su.catlean.IndyBootstrap.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = su.catlean.IndyBootstrap.a(n10, l10);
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
            throw new RuntimeException("su/catlean/IndyBootstrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C3D;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/IndyBootstrap", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            su.catlean.IndyBootstrap.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = su.catlean.IndyBootstrap.b(n10, l10);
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
            throw new RuntimeException("su/catlean/IndyBootstrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(a.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(a.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

