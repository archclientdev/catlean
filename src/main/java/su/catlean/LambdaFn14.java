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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.GuiMove;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.Mc;
import su.catlean.InputManager;

public final class LambdaFn14
extends Thread {
    private int y;
    private int w;
    private int E;
    private boolean h;
    private static String[] R;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    public LambdaFn14(long a10, int epSlot, int originalSlot, int delay, boolean inv) {
        a10 = a ^ a10;
        this.y = epSlot;
        this.w = originalSlot;
        this.E = delay;
        this.h = inv;
        CallSite callSite = ReflectionInterop.a("A", (long)-8317626047914249252L, (long)a10);
        try {
            if (ReflectionInterop.a("A", (long)-8302792897110111828L, (long)a10) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-8334752388267736181L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void run() {
        block15: {
            CallSite callSite;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            int n13;
            long l12;
            long l13;
            long l14;
            long l15;
            block13: {
                int n14;
                block11: {
                    block12: {
                        long l16 = l15 = a ^ 0x728BA5C363BEL;
                        l14 = l16 ^ 0x35FF0296CC36L;
                        l13 = l16 ^ 0x77713D727C6EL;
                        l12 = l16 ^ 0x5B361630F88AL;
                        long l17 = l16 ^ 0x7C5CA4EDB2B8L;
                        n13 = (int)(l17 >>> 32);
                        l11 = l17 << 32 >>> 32;
                        l10 = l16 ^ 0x242FF8713E7BL;
                        long l18 = l16 ^ 0x1CE5E497E2CL;
                        n12 = (int)(l18 >>> 56);
                        n11 = (int)(l18 << 8 >>> 32);
                        n10 = (int)(l18 << 40 >>> 40);
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-360142733000539059L, (long)l15);
                        GuiMove.t.A(true);
                        callSite = callSite2;
                        try {
                            try {
                                try {
                                    n14 = this.h;
                                    if (callSite != null) break block11;
                                    if (n14 != 0) break block12;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                ItemUtil.I.W((byte)n12, this.y, n11, n10);
                                if (callSite == null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            ReflectionInterop.a("A", (Object)new int[5], (long)-311696580051650537L, (long)l15);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n14 = this.y;
                }
                long cfr_ignored_0 = 0x47712F49D7AA241L ^ l15;
                EntityUtil17.G(n14, this.w, n13, SlotActionType.SWAP, false, 8, l11, null);
            }
            GuiMove.t.A(false);
            Thread.sleep(this.E);
            long cfr_ignoredFixall = 0x2F254974612826FEL ^ l15;
            long cfr_ignored_2 = 0x6F527DD14665BEE2L ^ l15;
            Function0<Unit> function0 = LambdaFn14::b;
            int n15 = 200;
            Rotation qq2 = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l10, false, null, 12, null);
            InputManager.Z.l(l13, new LambdaFn23(l14, qq2, n15, function0));
            Thread.sleep(this.E);
            GuiMove.t.A(true);
            int n16 = this.h;
            if (callSite == null) {
                try {
                    block14: {
                        try {
                            if (n16 != 0) break block14;
                            ItemUtil.I.W((byte)n12, this.w, n11, n10);
                            if (callSite == null) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n16 = this.y;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            long cfr_ignored_3 = 0x4DE7E928A5C73C0BL ^ l15;
            EntityUtil17.G(n16, this.w, n13, SlotActionType.SWAP, false, 8, l11, null);
        }
        GuiMove.t.A(false);
        super.run();
    }

    private static final Unit b() {
        long l10;
        long l11 = l10 = a ^ 0x3AB8E032238BL;
        long l12 = l11 ^ 0x1BCF68389921L;
        long l13 = l11 ^ 0x6462C6E4E411L;
        int n10 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        long cfr_ignored_0 = 0x2C8B51BE1B6F30A4L ^ l10;
        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n10, 6, l14, null);
        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l12);
        return Unit.INSTANCE;
    }

    public static void v(String[] stringArray) {
        R = stringArray;
    }

    public static String[] k() {
        return R;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block9: {
            block8: {
                LambdaFn14.a = KeyCombiner.a(4604941533213051698L, 5188079150241443884L, MethodHandles.lookup().lookupClass()).a(77388447705755L);
                var11 = LambdaFn14.a ^ 84903358479572L;
                LambdaFn14.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", null, (long)2643158149559233392L, (long)var11);
                var0Fixall = Cipher.getInstance("DES/CBC/NoPadding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var11 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var11 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var6_3 = new long[5];
                var3_4 = 0;
                var4_5 = "\u0013\u00c44\u00ca\u0016\u00bc,\u00ceWt{\u0017\u00deLg\u00bb<q\u0097\u00e6\u0011\u008a\u00d9\u00ca";
                var5_6 = "\u0013\u00c44\u00ca\u0016\u00bc,\u00ceWt{\u0017\u00deLg\u00bb<q\u0097\u00e6\u0011\u008a\u00d9\u00ca".length();
                var2_7 = 0;
                while (true) {
                    var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                    Internal36 = var6_3;
                    ReflectionUtil156 = var3_4++;
                    EnumHolder136 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[WatermarkWidget] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    EnumHolder137 = -1;
                    break block8;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var2_7 < var5_6) ** continue;
                    var4_5 = "\u0019\u00ad\u00c0YN/q\u0003}\u0087\u00fd\u009b\u009e.\u00a5\u00d6";
                    var5_6 = "\u0019\u00ad\u00c0YN/q\u0003}\u0087\u00fd\u009b\u009e.\u00a5\u00d6".length();
                    var2_7 = 0;
                    while (true) {
                        var7_8 = var4_5.substring(var2_7, var2_7 += 8).getBytes("ISO-8859-1");
                        Internal36 = var6_3;
                        ReflectionUtil156 = var3_4++;
                        EnumHolder136 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[WatermarkWidget] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        EnumHolder137 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var2_7 < var5_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = EnumHolder136;
            var10_10 = var0Fixall.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            ReflectionUtil157 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[WatermarkWidget] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (EnumHolder137) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        LambdaFn14.b = var6_3;
        LambdaFn14.c = new Integer[5];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7EB8;
        if (c[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn14", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn14.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn14.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn14.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

