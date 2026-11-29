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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class Mc {
    @NotNull
    private static final Logger W;
    private static int[] K;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @NotNull
    public static final MinecraftClient H(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        Intrinsics.checkNotNullExpressionValue(minecraftClient, (String)((Object)Mc.a("y", (int)9148, (long)(0x301DB6163E06C0AAL ^ l10))));
        return minecraftClient;
    }

    @NotNull
    public static final ClientPlayerEntity f(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x1BA19A9F12C3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        ClientPlayerEntity clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
        Intrinsics.checkNotNull(clientPlayerEntity);
        return clientPlayerEntity;
    }

    @NotNull
    public static final ClientWorld i(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x7BBA481A5776L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        ClientWorld clientWorld = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).world;
        Intrinsics.checkNotNull(clientWorld);
        return clientWorld;
    }

    @NotNull
    public static final ClientPlayerInteractionManager r(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x75157E377F63L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        ClientPlayerInteractionManager clientPlayerInteractionManager = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).interactionManager;
        Intrinsics.checkNotNull(clientPlayerInteractionManager);
        return clientPlayerInteractionManager;
    }

    @NotNull
    public static final ClientPlayNetworkHandler Y(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x7BA429A09F34L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler();
        Intrinsics.checkNotNull(clientPlayNetworkHandler);
        return clientPlayNetworkHandler;
    }

    public static final long Z() {
        return System.currentTimeMillis();
    }

    @NotNull
    public static final Logger T() {
        return W;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7981372930679384280L, 5590247911577710940L, MethodHandles.lookup().lookupClass()).a(44336797310472L);
        long l10 = a ^ 0x7AABF15EEE69L;
        d = new HashMap(13);
        ReflectionInterop.a("A", null, (long)-8322178505624848304L, (long)l10);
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
        String string = " <t\u00f2\u0089\u00f4\u00bf\u00891\u0015\u009cN\u00bf\u00e8'\u0084 \u0087%\u008e\u00c1\u00a2i\u0016Ayl\u00c5\u009b\u00ddMy\u00d36S\\\u00cf \u009d\u00fc\u00fb\u0083\u0082\u00ba\"\u00cc\u00c7nF(Q\u00ad\u00c0\u00d9V\u00ac\u0017@\u00db\u00cd\u00d4\u00a8\u00ac\u00fd\u00af\u008cu\u00ef\u00bb\u00e6\n\u00ef\u00a6~\u0007\u00c4\u00fc\u009c\u00c6\u00b1\u00bb\u001b\u00cb\u0081\u00e7\u00a7\u0083\u00a6\u00fe\u00ed";
        int n11 = " <t\u00f2\u0089\u00f4\u00bf\u00891\u0015\u009cN\u00bf\u00e8'\u0084 \u0087%\u008e\u00c1\u00a2i\u0016Ayl\u00c5\u009b\u00ddMy\u00d36S\\\u00cf \u009d\u00fc\u00fb\u0083\u0082\u00ba\"\u00cc\u00c7nF(Q\u00ad\u00c0\u00d9V\u00ac\u0017@\u00db\u00cd\u00d4\u00a8\u00ac\u00fd\u00af\u008cu\u00ef\u00bb\u00e6\n\u00ef\u00a6~\u0007\u00c4\u00fc\u009c\u00c6\u00b1\u00bb\u001b\u00cb\u0081\u00e7\u00a7\u0083\u00a6\u00fe\u00ed".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = Mc.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                long cfr_ignored_0 = 0x64F9FAD39D7CDD8BL ^ l10;
                Logger logger = LoggerFactory.getLogger((String)"catlean");
                long cfr_ignoredFixall = 0x4817B8525C40C60FL ^ l10;
                Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
                W = logger;
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void Y(int[] nArray) {
        K = nArray;
    }

    public static int[] Q() {
        return K;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x73DD;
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
                throw new RuntimeException("su/catlean/Mc", exception);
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
            Mc.c[n11] = Mc.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Mc.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Mc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mc.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

