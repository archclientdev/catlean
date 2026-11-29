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
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Translator;

public final class ReflectionUtil32
implements Runnable {
    final int n;
    final ChatMessageC2SPacket w;
    private static final long a = KeyCombiner.a(2533542803055071850L, 1895906199667229669L, MethodHandles.lookup().lookupClass()).a(91311339830801L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil32(int n10, ChatMessageC2SPacket chatMessageC2SPacket) {
        this.n = n10;
        this.w = chatMessageC2SPacket;
    }

    /*
     * Loose catch block
     */
    @Override
    public final void run() {
        block10: {
            long l10;
            long l11 = l10 = a ^ 0x600ECDBC447EL;
            long l12 = l11 ^ 0x9B52FE952FEL;
            long l13 = l11 ^ 0x7DA8A964E7B3L;
            long l14 = l11 ^ 0x57996BD7C9D8L;
            int n10 = (int)(l14 >>> 48);
            int n11 = (int)(l14 << 16 >>> 32);
            int n12 = (int)(l14 << 48 >>> 48);
            Thread.sleep(this.n);
            boolean bl2 = false;
            String string = "[Ljava.lang.String;@69a2b3b6";
            try {
                String string2;
                String string3;
                block8: {
                    block9: {
                        block11: {
                            String string4 = this.w.chatMessage();
                            long cfr_ignored_0 = 0x1D31820ACE1AF01FL ^ l10;
                            Intrinsics.checkNotNullExpressionValue(string4, "message(...)");
                            String string5 = Translator.n(Translator.c, (char)n10, n11, (short)n12).name().toLowerCase(Locale.ROOT);
                            long cfr_ignoredFixall = 0x625C4A4DD3F7981L ^ l10;
                            Intrinsics.checkNotNullExpressionValue(string5, "toLowerCase(...)");
                            string3 = Translator.T(Translator.c, l12, string4, string5);
                            string2 = this.w.chatMessage();
                            if (string == null) break block8;
                            if (!Objects.equals(string2, string3)) break block9;
                            break block11;
                            catch (Exception exception) {
                                throw new Exception();
                            }
                        }
                        try {
                            block12: {
                                Translator.k(this.w.chatMessage());
                                ModuleBase k92 = Translator.c;
                                String string6 = this.w.chatMessage();
                                long cfr_ignored_2 = 0x10D29B2EE35BB649L ^ l10;
                                Intrinsics.checkNotNullExpressionValue(string6, "message(...)");
                                ItemUtil07.O(k92, l13, string6, true);
                                if (string != null) break block10;
                                break block12;
                                catch (Exception exception) {
                                    throw new Exception();
                                }
                            }
                            ReflectionInterop.a("A", (Object)new int[3], (long)8228346740349514123L, (long)l10);
                        }
                        catch (Exception exception) {
                            throw new Exception();
                        }
                    }
                    string2 = string3;
                }
                Translator.k(string2);
                ItemUtil07.O(Translator.c, l13, string3, true);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new HashMap(13);
        long l10 = a ^ 0x40785AA9438EL;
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
        String string = "\u00c14\u00ee\u00d6\u0019I4J\u00da\u00c5Jt,\u0085\u00d0\u0014\u00f7\u009f\n\u00ef\u007f\u00f3\u0084\u00b2Z\u00c9\u00e6C\u00d6l\u00c4&\u00f2\u007f,c\u008c\u0084\b\u0085\u0018|AutoBoneMeal\r\\h\u0097nN^s\u000f\u0081G\u00f5U\u0017\u0085\u00d307\u00c0Z\u00eb \u00c7\u0011P\u0017\u00d0\u008a\u00c3J&\u00c4YD\u00ed\u00fc+\u00e3~\u00d1\u00c8\u0006REb\u00ef%\u00a3\u00f8\u00f6\u0095g\u00c8\u00a2";
        int n11 = "\u00c14\u00ee\u00d6\u0019I4J\u00da\u00c5Jt,\u0085\u00d0\u0014\u00f7\u009f\n\u00ef\u007f\u00f3\u0084\u00b2Z\u00c9\u00e6C\u00d6l\u00c4&\u00f2\u007f,c\u008c\u0084\b\u0085\u0018|AutoBoneMeal\r\\h\u0097nN^s\u000f\u0081G\u00f5U\u0017\u0085\u00d307\u00c0Z\u00eb \u00c7\u0011P\u0017\u00d0\u008a\u00c3J&\u00c4YD\u00ed\u00fc+\u00e3~\u00d1\u00c8\u0006REb\u00ef%\u00a3\u00f8\u00f6\u0095g\u00c8\u00a2".length();
        int n12 = 40;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil32.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3A02;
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
                throw new RuntimeException("su/catlean/ReflectionUtil32", exception);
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
            ReflectionUtil32.c[n11] = ReflectionUtil32.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil32.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil32.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

