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
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.EnumHolder23;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.GuiMove;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;

public final class XCarry
extends ModuleBase {
    @NotNull
    public static final XCarry r;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private XCarry(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x23D9F9D57F25L;
        long cfr_ignored_0 = 0x5E1D097E7E61918DL ^ l10;
        super(l11, "x-carry", CategoryRegistry.b(), null, 4, null);
    }

    @Flow
    private final void O(SendPacket sendPacket) {
        block13: {
            block15: {
                GuiMove kz2;
                int n10;
                int n11;
                int n12;
                int n13;
                int n14;
                int n15;
                long l10;
                block14: {
                    boolean bl2;
                    block12: {
                        long l11 = l10 = b ^ 0x39ECBE1A0733L;
                        long l12 = l11 ^ 0x468FA9FC8781L;
                        n15 = (int)(l12 >>> 48);
                        n14 = (int)(l12 << 16 >>> 32);
                        n13 = (int)(l12 << 48 >>> 48);
                        long l13 = l11 ^ 0x44FC84BFF86EL;
                        n12 = (int)(l13 >>> 32);
                        n11 = (int)(l13 << 32 >>> 48);
                        n10 = (int)(l13 << 48 >>> 48);
                        long l14 = l11 ^ 0x2B4E13CD886FL;
                        CallSite callSite = ReflectionInterop.a("A", (long)-840978459743388953L, (long)l10);
                        try {
                            try {
                                try {
                                    bl2 = sendPacket.getPacket() instanceof CloseHandledScreenC2SPacket;
                                    if (callSite != null) break block12;
                                    if (!bl2) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                kz2 = GuiMove.t;
                                if (callSite != null) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = kz2.Z(l14);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    if (!bl2) break block15;
                    kz2 = GuiMove.t;
                }
                try {
                    if (kz2.A((char)n15, n14, n13) != EnumHolder23.NONE) {
                        long cfr_ignored_0 = 0x250700C8DA10FD52L ^ l10;
                        this.K(n12, (char)n11, (short)n10, "not-compatible");
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            sendPacket.cancel();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(-5053049642669051076L, 6142860477930910548L, MethodHandles.lookup().lookupClass()).a(265172400774276L);
        long l10 = b ^ 0x223B730FBF81L;
        long l11 = l10 ^ 0x573D22D5DBD8L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e = new HashMap(13);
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
        int n13 = 0;
        String string = "o\u0087\u00c7S\u00e9=\u00af\u0087\u009fD\u0080\u00cf\u0018\u0011\u00c6\u0086\u00ba\u0085\u00fe}\u00c5\u00e3.f\u0089\u00b2%wP\u0088U\u00c2\u0010\u00e1\u00edr\u0095\u00ce\u00d5\u001a\u00a8\u00f4`6/\u008e\u0016\u00bb\u00ee";
        int n14 = "o\u0087\u00c7S\u00e9=\u00af\u0087\u009fD\u0080\u00cf\u0018\u0011\u00c6\u0086\u00ba\u0085\u00fe}\u00c5\u00e3.f\u0089\u00b2%wP\u0088U\u00c2\u0010\u00e1\u00edr\u0095\u00ce\u00d5\u001a\u00a8\u00f4`6/\u008e\u0016\u00bb\u00ee".length();
        int n15 = 32;
        int n16 = -1;
        while (true) {
            int n17 = ++n16;
            byte[] byArray3 = cipher.doFinal(string.substring(n17, n17 + n15).getBytes("ISO-8859-1"));
            stringArray[n13++] = XCarry.b(byArray3).intern();
            if ((n16 += n15) >= n14) {
                c = stringArray;
                d = new String[WatermarkWidget];
                r = new XCarry(n10, n11, n12);
                return;
            }
            n15 = string.charAt(n16);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x734D;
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
                throw new RuntimeException("su/catlean/XCarry", exception);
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
            XCarry.d[n11] = XCarry.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = XCarry.a(n10, l10);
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
            throw new RuntimeException("su/catlean/XCarry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(XCarry.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

