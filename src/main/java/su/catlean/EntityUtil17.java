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
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil17 {
    private static String J;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public static final void K(int id2, int button, @NotNull SlotActionType type, boolean closeAfter, int a10, long a11) {
        long l10;
        long l11;
        block7: {
            long l12;
            long l13 = l12 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
            l11 = l13 ^ 0x5C217A4A2953L;
            long l14 = l13 ^ 0x7EB3F0B75980L;
            int n10 = (int)(l14 >>> 48);
            int n11 = (int)(l14 << 16 >>> 48);
            int n12 = (int)(l14 << 32 >>> 32);
            l10 = l13 ^ 0x54EB41B308CDL;
            CallSite callSite = ReflectionInterop.a("A", (long)3045890559536141804L, (long)l12);
            Intrinsics.checkNotNullParameter(type, (String)((Object)EntityUtil17.a("n", (int)28258, (long)(0x5D1FEC2AED524097L ^ l12))));
            CallSite callSite2 = callSite;
            try {
                ClientPlayerInteractionManager clientPlayerInteractionManager;
                try {
                    if (callSite2 != null || (clientPlayerInteractionManager = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).interactionManager) == null) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                clientPlayerInteractionManager.clickSlot(Mc.f((long)l11).currentScreenHandler.syncId, id2, button, type, (PlayerEntity)Mc.f(l11));
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (a11 >= 0L && closeAfter) {
                VN0csc.G((Packet)new CloseHandledScreenC2SPacket(Mc.f((long)l11).currentScreenHandler.syncId), l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ void G(int var0, int var1Fixall, int var2_2, SlotActionType var3_3, boolean var4_4, int var5_5, long var6_6, Object var8_7) {
        block11: {
            block12: {
                block9: {
                    block10: {
                        block7: {
                            block8: {
                                var9_8 = ((long)var2_2 << 32 | var6_6 << 32 >>> 32) ^ EntityUtil17.a;
                                EnumHolder135 = var9_8 ^ 135565418128225L;
                                var11_9 = (int)(EnumHolder135 >>> 32);
                                var12_10 = EnumHolder135 << 32 >>> 32;
                                var14_11 = ReflectionInterop.a("A", (long)-8505760378148833700L, (long)var9_8);
                                try {
                                    Proxy = var5_5 & WatermarkWidget;
                                    if (var14_11 != null) break block7;
                                    if (Proxy == 0) break block8;
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = 0;
                            }
                            Proxy = var5_5 & 4;
                        }
                        try {
                            Internal36 = var14_11;
                            if (var2_2 > 0) {
                                if (Internal36 != null) break block9;
                                if (Proxy == 0) break block10;
                            }
                            ** GOTO lbl38
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var3_3 = SlotActionType.PICKUP;
                    }
                    Proxy = var5_5 & (int)EntityUtil17.e;
                }
                try {
                    Internal36 = var14_11;
lbl38:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block11;
                    if (Proxy == 0) break block12;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
                var4_4 = false;
            }
            Proxy = var0;
        }
        EntityUtil17.K(Proxy, var1Fixall, var3_3, var4_4, var11_9, var12_10);
    }

    @NotNull
    public static final ActionResult y(@NotNull Hand hand, long a10, float y10, float p10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x587B749ABE2DL;
        long l12 = l10 ^ 0x36CF9032D38DL;
        Intrinsics.checkNotNullParameter(hand, (String)((Object)EntityUtil17.a("n", (int)30122, (long)(0x781D2B5E9DAA2183L ^ a10))));
        ActionResult actionResult = Mc.r(l11).interactItem((PlayerEntity)Mc.f(l12), hand);
        Intrinsics.checkNotNullExpressionValue(actionResult, (String)((Object)EntityUtil17.a("n", (int)14794, (long)(0x384414C65DE86DE0L ^ a10))));
        ActionResult actionResult2 = actionResult;
        return actionResult2;
    }

    public static /* synthetic */ ActionResult f(Hand hand, float f10, float f11, char c10, int n10, long l10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                long l12 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ a;
                l11 = l12 ^ 0x41A805178F23L;
                CallSite callSite = ReflectionInterop.a("A", (long)-6959987711681716032L, (long)l12);
                try {
                    n11 = n10 & WatermarkWidget;
                    if (callSite != null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f10 = -1337.0f;
            }
            n11 = n10 & 4;
        }
        if (n11 != 0) {
            f11 = -1337.0f;
        }
        return EntityUtil17.y(hand, l11, f10, f11);
    }

    public static void N(String string) {
        J = string;
    }

    public static String T() {
        return J;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(8518295999099538099L, 1833779339367632587L, MethodHandles.lookup().lookupClass()).a(140347601469430L);
        long l10 = a ^ 0x596D1A1B3D8FL;
        d = new HashMap(13);
        ReflectionInterop.a("A", null, (long)-265481725463494758L, (long)l10);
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
        String string = "\u00edv\u00eag\u0096\u00b7\u001d{\u00d5\u00bb\u00d9\u00a6=\u0098\u00e1\u0017\u0018E\AMBIG:CatLean,CatLeanKt,LoadingPanel,PreLaunch\u00bf\u0095,\ru\u00d6A\u00d9\u00ceLv\u0000\u009eU\u00ee\u00983i\u008c\u00fe=\u0010j\u00e0\u0010\u00e6'\u0016\u00dcg*\u00b8\u00d5\u008c\u009a\u0000\u00ff\u00fa";
        int n11 = "\u00edv\u00eag\u0096\u00b7\u001d{\u00d5\u00bb\u00d9\u00a6=\u0098\u00e1\u0017\u0018E\AMBIG:CatLean,CatLeanKt,LoadingPanel,PreLaunch\u00bf\u0095,\ru\u00d6A\u00d9\u00ceLv\u0000\u009eU\u00ee\u00983i\u008c\u00fe=\u0010j\u00e0\u0010\u00e6'\u0016\u00dcg*\u00b8\u00d5\u008c\u009a\u0000\u00ff\u00fa".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EntityUtil17.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        c = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = 6355440120219304533L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                e = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AC;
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
                throw new RuntimeException("su/catlean/EntityUtil17", exception);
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
            EntityUtil17.c[n11] = EntityUtil17.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil17.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil17.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

