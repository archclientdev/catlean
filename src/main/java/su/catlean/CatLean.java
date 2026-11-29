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
import kotlin.Metadata;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import su.catlean.ExcludeCommon;
import su.catlean.PreLaunch;
import su.catlean.ReflectionUtil10;
import su.catlean.api.IPasteable;
import su.catlean.api.event.events.client.InitEvent;
import su.catlean.api.event.events.client.PostTitleScreenInitEvent;
import su.catlean.ReflectionUtil11;
import su.catlean.ReflectionUtil63;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil97;
import su.catlean.ReflectionUtil99;
import su.catlean.Mc;
import su.catlean.UpdateGui;

@ExcludeCommon
@Metadata(EnumHolder90={WatermarkWidget, WatermarkWidget, 0}, k=1, Comparator21=48, PlayerHolder={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0003\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, JsonUtil13={"Lsu/catlean/CatLean;", "Lsu/catlean/api/IPasteable;", "CatLean", "()V", "", "onInitializeClient", "Lsu/catlean/api/event/events/client/InitEvent;", "event", "k", "(Lsu/catlean/api/event/events/client/InitEvent;)V", "Lsu/catlean/api/event/events/client/PostTitleScreenInitEvent;", "w", "(Lsu/catlean/api/event/events/client/PostTitleScreenInitEvent;)V", "catlean"})
public final class CatLean
implements IPasteable {
    @NotNull
    public static final CatLean INSTANCE;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private CatLean() {
    }

    public void onInitializeClient() {
        long l10;
        long l11 = l10 = a ^ 0x60714B47963BL;
        long l12 = l11 ^ 0x7B157550AFBDL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x294244BFDF20L;
        ReflectionUtil10.S(this, (char)n10, (char)n11, n12);
        ReflectionUtil11.p(l13, this);
    }

    @Flow
    private final void k(InitEvent initEvent) {
        long l10;
        long l11 = l10 = a ^ 0x60CC5F02EB0BL;
        long l12 = l11 ^ 0x6468583179C3L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x351ECB715D13L;
        PreLaunch.INSTANCE.H();
        ReflectionUtil63.Y((short)n10, this, n11, (char)n12);
        ReflectionUtil99.s.i(l13);
        long cfr_ignored_0 = 0x709B7D8F805E2A10L ^ l10;
        long cfr_ignoredFixall = 0x3BA59E7A2430E958L ^ l10;
        long cfr_ignored_2 = 0x7A972FDCB5CB4BE7L ^ l10;
        System.setProperty("java.version", "CatVM " + System.getProperty("java.version"));
    }

    @Flow
    private final void w(PostTitleScreenInitEvent postTitleScreenInitEvent) {
        long l10;
        long l11 = l10 = a ^ 0x647AF780C767L;
        long l12 = l11 ^ 0x650FBBCFE96EL;
        long l13 = l11 ^ 0x52418E10ED8CL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        try {
            if (ReflectionUtil97.j()) {
                Mc.H((short)n10, (short)n11, n12).setScreen((Screen)new UpdateGui(l12));
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7477152948481933584L, 154828754357827827L, MethodHandles.lookup().lookupClass()).a(31458672692143L);
        d = new HashMap(13);
        long l10 = a ^ 0x7A4BF0B464D6L;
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
        int n10 = 0;
        String string = "\u00aby\u00d3f\u00d1\u0099\u009a6\u0083\u0007\u0098Vo\u00a1\u00d7\u00de \u00d3\u007f\u0085\u00dd\u00182'\u008b\u00f6\u00a0j\u00ddg;\u00ebx\u00cctC\u0015\u00d3\u00e2\u00e1\u0090\u0013\u00d6\u0017\u00f7\u00b2\u00d29\u00a8 @\u009a\u00b9\u00c1=C\u007f{\u00fe\u008cj\u000e\u00a1\u008a\u00fb1\u00b9\u00ab\u0092\u00b5(\u00da\u0012\u00f3\u00d9\u001dX\u00db)U\u009c\u00f6";
        int n11 = "\u00aby\u00d3f\u00d1\u0099\u009a6\u0083\u0007\u0098Vo\u00a1\u00d7\u00de \u00d3\u007f\u0085\u00dd\u00182'\u008b\u00f6\u00a0j\u00ddg;\u00ebx\u00cctC\u0015\u00d3\u00e2\u00e1\u0090\u0013\u00d6\u0017\u00f7\u00b2\u00d29\u00a8 @\u009a\u00b9\u00c1=C\u007f{\u00fe\u008cj\u000e\u00a1\u008a\u00fb1\u00b9\u00ab\u0092\u00b5(\u00da\u0012\u00f3\u00d9\u001dX\u00db)U\u009c\u00f6".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = CatLean.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                INSTANCE = new CatLean();
                return;
            }
            n12 = string.charAt(n13);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2690;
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
                throw new RuntimeException("su/catlean/CatLean", exception);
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
            CatLean.c[n11] = CatLean.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CatLean.a(n10, l10);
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
            throw new RuntimeException("su/catlean/CatLean" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CatLean.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

