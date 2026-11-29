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
import kotlin.math.MathKt;
import net.minecraft.client.input.Input;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.KeyboardInputEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.SXffI;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.ClientInputAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.InputManager;

public final class LegitStrafe
extends ModuleBase {
    @NotNull
    public static final LegitStrafe X;
    private static boolean s;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private LegitStrafe(int n10, char c10, char c11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x292AAC232EDEL;
        long cfr_ignored_0 = 0x30BAA4D3EE6EC99L ^ l10;
        super(l11, "legit-strafe", CategoryRegistry.E(), null, 4, null);
    }

    @Flow
    private final void k(PlayerUpdateEvent playerUpdateEvent) {
        block20: {
            boolean bl2;
            block19: {
                boolean bl3;
                CallSite callSite;
                long l10;
                int n10;
                int n11;
                int n12;
                long l11;
                long l12;
                block17: {
                    block16: {
                        block18: {
                            int n13;
                            int n14;
                            int n15;
                            block15: {
                                long l13;
                                long l14 = l13 = b ^ 0x47A53FDF222DL;
                                l12 = l14 ^ 0x9E164289726L;
                                l11 = l14 ^ 0x222FDFD2EDFEL;
                                long l15 = l14 ^ 0xBD552F9D2DL;
                                n15 = (int)(l15 >>> 48);
                                n14 = (int)(l15 << 16 >>> 48);
                                n13 = (int)(l15 << 32 >>> 32);
                                long l16 = l14 ^ 0x575526AD07A3L;
                                n12 = (int)(l16 >>> 48);
                                n11 = (int)(l16 << 16 >>> 32);
                                n10 = (int)(l16 << 48 >>> 48);
                                l10 = l14 ^ 0x5D3631932B0FL;
                                long l17 = l14 ^ 0x40F4D10EDCF4L;
                                int n16 = (int)(l17 >>> 32);
                                int n17 = (int)(l17 << 32 >>> 48);
                                int n18 = (int)(l17 << 48 >>> 48);
                                callSite = ReflectionInterop.a("A", (long)-1247335219713509982L, (long)l13);
                                try {
                                    try {
                                        bl3 = MovementEngine.v.Y(n16, (short)n17, (short)n18);
                                        if (callSite != null) break block15;
                                        if (!bl3) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).options.forwardKey.isPressed();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (callSite != null) break block17;
                                        if (!bl3) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).options.backKey.isPressed();
                                    if (callSite != null) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl3) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl3 = true;
                        break block17;
                    }
                    bl3 = false;
                }
                boolean bl4 = bl3;
                try {
                    try {
                        bl2 = bl4;
                        if (callSite != null) break block19;
                        if (bl2) {
                        }
                        break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    InputManager.Z.j(l12, new Rotation(MovementEngine.ReflectionUtil155.W((char)n12, n11, n10), Mc.f(l11).getPitch(), l10, false, SXffI.FORCE, 4, null), 0);
                    bl2 = true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            s = bl2;
        }
    }

    @Flow(priority=10)
    private final void Q(KeyboardInputEvent keyboardInputEvent) {
        boolean bl2;
        int n10;
        int n11;
        int n12;
        long l10;
        long l11;
        block2: {
            block3: {
                long l12 = l11 = b ^ 0x7933AE2B3332L;
                l10 = l12 ^ 0x1CB94E26FCE1L;
                long l13 = l12 ^ 0x69C3B75916BCL;
                n12 = (int)(l13 >>> 48);
                n11 = (int)(l13 << 16 >>> 32);
                n10 = (int)(l13 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-22608504358411075L, (long)l11);
                try {
                    bl2 = s;
                    if (callSite != null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return;
            }
            bl2 = false;
        }
        s = bl2;
        float f10 = Mc.f((long)l10).input.getMovementInput().y;
        float f11 = Mc.f((long)l10).input.getMovementInput().x;
        float f12 = (Mc.f(l10).getYaw() - MovementEngine.ReflectionUtil155.W((char)n12, n11, n10)) * ((float)Math.PI / 180);
        float f13 = (float)Math.cos(f12);
        float f14 = (float)Math.sin(f12);
        Input input = Mc.f((long)l10).input;
        long cfr_ignored_0 = 0xC125EE52FB8EF17L ^ l11;
        Intrinsics.checkNotNull(input, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientInputAccessor");
        ((ClientInputAccessor)input).setMoveVector(new Vec2f((float)MathKt.roundToInt(f11 * f13 - f10 * f14), (float)MathKt.roundToInt(f10 * f13 + f11 * f14)));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(-1903763184234745767L, 2505711662499762691L, MethodHandles.lookup().lookupClass()).a(248975576726249L);
        long l10 = b ^ 0x347FD2E3A882L;
        long l11 = l10 ^ 0x4B8AD6CF9D20L;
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
        String string = "D\u00dex\u00aa]\u00ab\u0010\u00f6\u0097wsQ\u00ee\u00b8a,=\u00f3w\u0086\u00f2\u0010\u00c1 x\u00e5\u00c65\u000bO\u008b]u\u00be\u00f6\u00a3\u00a3\u00b8\u0011\f+\u00f0\u00f5\u00f6I\u00f4\u00ee\u001a\u00c4\u00c2\u0003\"`\u0095\u00a3\u00f8\u00ba\u00a8$\u00e1Y\u00e6&+i\u009f\u008e\u00f8\u00aa\u00d0)\f\u00da\u009f5\u00ee\u00fe\u00ac\u00f8L\u008d\u009d\u0017\fZ\u00c3}\u0005\u00e2\u001c\u00b1r\u009e\u00ec\u0085\u00c8\u0098\u00a3\u0018\u00d3s\u00d5\u00ef\u0095\u00c0\u00b5\u00f1\u0089p9\u00ae\\\u00b9\u007f6\u00a4\u00ce\f6\b\u00a7E\u0014\u00c7\u00ed\u00d5\u00f0X\u00dd\rKF\u00c0\u00b2\u00d0z\u00ea\u00e3}\u0013\u00cc\u0017]\u00bfe";
        int n14 = "D\u00dex\u00aa]\u00ab\u0010\u00f6\u0097wsQ\u00ee\u00b8a,=\u00f3w\u0086\u00f2\u0010\u00c1 x\u00e5\u00c65\u000bO\u008b]u\u00be\u00f6\u00a3\u00a3\u00b8\u0011\f+\u00f0\u00f5\u00f6I\u00f4\u00ee\u001a\u00c4\u00c2\u0003\"`\u0095\u00a3\u00f8\u00ba\u00a8$\u00e1Y\u00e6&+i\u009f\u008e\u00f8\u00aa\u00d0)\f\u00da\u009f5\u00ee\u00fe\u00ac\u00f8L\u008d\u009d\u0017\fZ\u00c3}\u0005\u00e2\u001c\u00b1r\u009e\u00ec\u0085\u00c8\u0098\u00a3\u0018\u00d3s\u00d5\u00ef\u0095\u00c0\u00b5\u00f1\u0089p9\u00ae\\\u00b9\u007f6\u00a4\u00ce\f6\b\u00a7E\u0014\u00c7\u00ed\u00d5\u00f0X\u00dd\rKF\u00c0\u00b2\u00d0z\u00ea\u00e3}\u0013\u00cc\u0017]\u00bfe".length();
        int n15 = 24;
        int n16 = -1;
        while (true) {
            int n17 = ++n16;
            byte[] byArray3 = cipher.doFinal(string.substring(n17, n17 + n15).getBytes("ISO-8859-1"));
            stringArray[n13++] = LegitStrafe.b(byArray3).intern();
            if ((n16 += n15) >= n14) {
                c = stringArray;
                d = new String[WatermarkWidget];
                X = new LegitStrafe(n10, (char)n11, (char)n12);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x376B;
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
                throw new RuntimeException("su/catlean/LegitStrafe", exception);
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
            LegitStrafe.d[n11] = LegitStrafe.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LegitStrafe.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LegitStrafe" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LegitStrafe.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

