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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.ServerboundMovePlayerPacketAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.BooleanSetting;

public final class AntiHunger
extends ModuleBase {
    @NotNull
    public static final AntiHunger q;
    static final KProperty[] n;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final BooleanSetting O;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private AntiHunger(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x44FD4693EC99L;
        long cfr_ignored_0 = 0x71FEF34786889910L ^ l10;
        super(l11, "anti-hunger", CategoryRegistry.e(), null, 4, null);
    }

    private final boolean C(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x242964FE7F9BL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, n[0], (short)n11, n12);
    }

    private final boolean c(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3760A873FD4CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, n[1], (short)n11, n12);
    }

    @Flow
    private final void C(SendPacket sendPacket) {
        block21: {
            SendPacket sendPacket2;
            block22: {
                boolean bl2;
                int n10;
                block20: {
                    long l10;
                    block18: {
                        block19: {
                            long l11;
                            long l12 = l11 = b ^ 0x743B5286E75AL;
                            l10 = l12 ^ 0x71ABD7C3E8CBL;
                            long l13 = l12 ^ 0x62E21B4E6A1CL;
                            int n11 = (int)(l13 >>> 48);
                            long l14 = l13 << 16 >>> 16;
                            n10 = 0;
                            try {
                                try {
                                    try {
                                        try {
                                            bl2 = sendPacket.getPacket() instanceof PlayerMoveC2SPacket;
                                            if (n10 != 0) break block18;
                                            if (!bl2) break block19;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = this.C((char)n11, l14);
                                        if (n10 != 0) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl2) break block19;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                Packet<?> packet = sendPacket.getPacket();
                                long cfr_ignored_0 = 0x3BC054497CE992B0L ^ l11;
                                Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ServerboundMovePlayerPacketAccessor");
                                ((ServerboundMovePlayerPacketAccessor)packet).setGround(false);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl2 = sendPacket.getPacket() instanceof ClientCommandC2SPacket;
                    }
                    try {
                        try {
                            if (n10 != 0) break block20;
                            if (!bl2) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = this.c(l10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        try {
                            if (!bl2) break block21;
                            sendPacket2 = sendPacket;
                            if (n10 != 0) break block22;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (((ClientCommandC2SPacket)sendPacket2.getPacket()).getMode() != ClientCommandC2SPacket.Mode.START_SPRINTING) break block21;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    sendPacket2 = sendPacket;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            sendPacket2.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AntiHunger.b = KeyCombiner.a(-627411229165482035L, 2269283929241768107L, MethodHandles.lookup().lookupClass()).a(260821989174136L);
                        EnumHolder135 = var20 = AntiHunger.b ^ 21585698261086L;
                        Proxy = EnumHolder135 ^ 1662714150843L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 6264117489237L;
                        AntiHunger.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[8];
                        var16_8 = 0;
                        var15_9 = "\u00b8\u001f\u008fnQ9G57;\u0014z\u008e\u00f2\u009b\u00ef1\u0007\u0001n\u00c8F\u00f3\u00dc z\u0019sbx\u00d4\u00a8mo[MP\u00df\u00ed\u00db\u001e\u0084\u0000\u008cN?\u00b4\u001f,h\u00c3\u00f4\u001e\u00afTUU\u0010\u00e0\"\u00c0\u0094n\u00e1d\u009c%\u0004\u00d0\u001ch\u00ccs\u0093 Z\u00dc\u0081=y\u00ff`\u0088\u00c4\u00cf\u00bb\u0094\u008b;\u0004|\u00f9\u0088\u0087\u00a5\u008f\u0005{\u001f\u00a5\u00b39\n\u00b4\u008dy\\\u0010'\u00a5dnf\u0014\u00ae\u008c\u0000\u009d\u00d1\u00e0k\f\u00beT \"\u00b9~\u001eR\u0015\u00ebg\u009a\u0090\u0089\u00a8\u00f2\u008c\u00b2@\u00f6\u00f5\u000f9\u0090l\u00f1j\u0014\u0094\u00a8\u0007\u00d5\u007f\u00a4<";
                        var17_10 = "\u00b8\u001f\u008fnQ9G57;\u0014z\u008e\u00f2\u009b\u00ef1\u0007\u0001n\u00c8F\u00f3\u00dc z\u0019sbx\u00d4\u00a8mo[MP\u00df\u00ed\u00db\u001e\u0084\u0000\u008cN?\u00b4\u001f,h\u00c3\u00f4\u001e\u00afTUU\u0010\u00e0\"\u00c0\u0094n\u00e1d\u009c%\u0004\u00d0\u001ch\u00ccs\u0093 Z\u00dc\u0081=y\u00ff`\u0088\u00c4\u00cf\u00bb\u0094\u008b;\u0004|\u00f9\u0088\u0087\u00a5\u008f\u0005{\u001f\u00a5\u00b39\n\u00b4\u008dy\\\u0010'\u00a5dnf\u0014\u00ae\u008c\u0000\u009d\u00d1\u00e0k\f\u00beT \"\u00b9~\u001eR\u0015\u00ebg\u009a\u0090\u0089\u00a8\u00f2\u008c\u00b2@\u00f6\u00f5\u000f9\u0090l\u00f1j\u0014\u0094\u00a8\u0007\u00d5\u007f\u00a4<".length();
                        var14_11 = 24;
                        var13_12 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_12;
                            EnumHolder137 = var15_9.substring(EnumHolder136, EnumHolder136 + var14_11);
                            ReflectionUtil157 = -1;
                            break block13;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = AntiHunger.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u0086\u00b0\u000fW.m@q\u00a8SFb\u00df\u00c58\u00df\u00e8\u00e4p\u00d7\u009e\u00e2W\u0012\u0091g)\u0088A\u00b7\u0088w\u00e6\u0096T\u00b2)\u00ba~\u00f7\u00b4\t\u00ec\u00f6\u00f7h\u00ca\u00fclK\u00ba\u0098r\u00ff\u00dc\u0003\u0098GQw\u0013q\u00f6%\u0097\u0001qg\u00bc\u0002\u00f2\u0096Z\u00c2D\u00e2>\u00b1\u009cP\u0018\u0015\u00f7b\u0017\"\u00eea\u00b0\u00fc8\u00d7\u008e\u00df\u00aa\u00ac\u00ed\u00c9Z@\u0092/!\u0016g\u0084\r*\u00c1z\u00e7{\u0014~z\u00ddD<\u00ba\u00b6\u0099\u00ad\u001a\u0012\u0016wwbt6^f\u0089~T\u00db\u00f6\u00d8\u00ad\u008d\u0084\u00e3\u00d2\u00b7\u0006\u00b8\u00e9\u0013\u00f7!\u00dbTq{6BN\u0012\u000fg\u0018\u00d0i\u0016\u00ba1uk\"\u00d0\u001d\u000e\u00a1\u00f2\u00c4\u00a1\u00f1}\u00d9\u00f6\u001c\u008e\u00b8\u00f7\u00ea";
                            var17_10 = "\u0086\u00b0\u000fW.m@q\u00a8SFb\u00df\u00c58\u00df\u00e8\u00e4p\u00d7\u009e\u00e2W\u0012\u0091g)\u0088A\u00b7\u0088w\u00e6\u0096T\u00b2)\u00ba~\u00f7\u00b4\t\u00ec\u00f6\u00f7h\u00ca\u00fclK\u00ba\u0098r\u00ff\u00dc\u0003\u0098GQw\u0013q\u00f6%\u0097\u0001qg\u00bc\u0002\u00f2\u0096Z\u00c2D\u00e2>\u00b1\u009cP\u0018\u0015\u00f7b\u0017\"\u00eea\u00b0\u00fc8\u00d7\u008e\u00df\u00aa\u00ac\u00ed\u00c9Z@\u0092/!\u0016g\u0084\r*\u00c1z\u00e7{\u0014~z\u00ddD<\u00ba\u00b6\u0099\u00ad\u001a\u0012\u0016wwbt6^f\u0089~T\u00db\u00f6\u00d8\u00ad\u008d\u0084\u00e3\u00d2\u00b7\u0006\u00b8\u00e9\u0013\u00f7!\u00dbTq{6BN\u0012\u000fg\u0018\u00d0i\u0016\u00ba1uk\"\u00d0\u001d\u000e\u00a1\u00f2\u00c4\u00a1\u00f1}\u00d9\u00f6\u001c\u008e\u00b8\u00f7\u00ea".length();
                            var14_11 = 160;
                            var13_12 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_12;
                                EnumHolder137 = var15_9.substring(RenderUtil08, RenderUtil08 + var14_11);
                                ReflectionUtil157 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = AntiHunger.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                AntiHunger.c = var18_7;
                AntiHunger.d = new String[8];
                var1_14 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var2_15 = 1; var2_15 < 8; ++var2_15) {
                    v11 = v11;
                    v11[var2_15] = (byte)(var20 << var2_15 * 8 >>> 56);
                }
                var1_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var0_16 = new long[WatermarkWidget];
                var4_17 = 0;
                var5_18 = "%\u001cJ\u00b4g&\u00e5\u0093\u00d2\u0082\u008a\u00a8*(\u00e2,";
                var6_19 = "%\u001cJ\u00b4g&\u00e5\u0093\u00d2\u0082\u008a\u00a8*(\u00e2,".length();
                var3_20 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    var0_16[v12] = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
                    if (var3_20 < var6_19) ** continue;
                    break block16;
                    break;
                }
            }
            var7_21 = var5_18.substring(var3_20, var3_20 += 8).getBytes("ISO-8859-1");
            v12 = var4_17++;
            var8_22 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
            var10_23 = var1_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            ** while (true)
        }
        var27_24 = new KProperty[WatermarkWidget];
        4282833602895705147L ^ var20;
        8447540511150682363L ^ var20;
        var27_24[0] = Reflection.property1(new PropertyReference1Impl(AntiHunger.class, "ground", "getGround()Z", 0));
        5395127674650166146L ^ var20;
        7908820537090854321L ^ var20;
        var27_24[1] = Reflection.property1(new PropertyReference1Impl(AntiHunger.class, "sprint", "getSprint()Z", 0));
        AntiHunger.n = var27_24;
        AntiHunger.q = new AntiHunger(var22Fixall, var23_2, (short)var24_3);
        2799638578593682118L ^ var20;
        AntiHunger.S = SettingFactory.R(AntiHunger.q, "cancel-ground", true, null, null, (int)var0_16[0], var25_4, null);
        3847184964470166585L ^ var20;
        AntiHunger.O = SettingFactory.R(AntiHunger.q, "cancel-sprint", true, null, null, (int)var0_16[1], var25_4, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6634;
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
                throw new RuntimeException("su/catlean/AntiHunger", exception);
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
            AntiHunger.d[n11] = AntiHunger.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiHunger.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiHunger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiHunger.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

