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

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.packet.ServerboundPackets1_21_5;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.Protocol1_21_5To1_21_6;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.input.Input;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.VN0csc;
import su.catlean.ReflectionUtil81;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class PacketUtil01 {
    @NotNull
    public static final PacketUtil01 W;
    private static String[] j;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private PacketUtil01() {
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void x(long a, boolean value) {
        block29: {
            block30: {
                block28: {
                    block27: {
                        block26: {
                            block23: {
                                block25: {
                                    block24: {
                                        block34: {
                                            block22: {
                                                EnumHolder135 = a = PacketUtil01.a ^ a;
                                                var4_3 = EnumHolder135 ^ 91110685792442L;
                                                Proxy = EnumHolder135 ^ 123488210954345L;
                                                var6_4 = (int)(Proxy >>> 48);
                                                var7_5 = (int)(Proxy << 16 >>> 48);
                                                var8_6 = (int)(Proxy << 32 >>> 32);
                                                var9_7 = EnumHolder135 ^ 99056574986532L;
                                                var11_8 = EnumHolder135 ^ 103963010553292L;
                                                var13_9 = ReflectionInterop.a("A", (long)-2641263645646281405L, (long)a);
                                                ShaderManager /* !! */  = FabricLoader.getInstance();
                                                if (var13_9 == null) break block22;
                                                try {
                                                    block33: {
                                                        if (!ShaderManager /* !! */ .isModLoaded((String)PacketUtil01.a("t", (int)12695, (long)(2671903796232638757L ^ a)))) break block23;
                                                        break block33;
                                                        catch (Throwable Internal36) {
                                                            throw ReflectionInterop.a("A", (Object)Internal36, (long)-2604872072523797963L, (long)a);
                                                        }
                                                    }
                                                    ReflectionUtil156 = Via.getManager().getConnectionManager().getConnections();
                                                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)PacketUtil01.a("t", (int)3671, (long)(7180696587906641638L ^ a)));
                                                    ShaderManager /* !! */  = CollectionsKt.firstOrNull(ReflectionUtil156);
                                                }
                                                catch (Throwable EnumHolder136) {
                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-2604872072523797963L, (long)a);
                                                }
                                            }
                                            EnumHolder137 = (UserConnection)ShaderManager /* !! */ ;
                                            if (EnumHolder137 == null) break block24;
                                            if ((EnumHolder137 = EnumHolder137.getProtocolInfo()) == null) break block24;
                                            break block34;
                                            catch (Throwable ReflectionUtil157) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-2604872072523797963L, (long)a);
                                            }
                                        }
                                        try {
                                            block35: {
                                                if ((EnumHolder137 = EnumHolder137.getPipeline()) == null) break block24;
                                                break block35;
                                                catch (Throwable RenderUtil08) {
                                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-2604872072523797963L, (long)a);
                                                }
                                            }
                                            ItemUtil10 = EnumHolder137.contains(Protocol1_21_5To1_21_6.class);
                                            break block25;
                                        }
                                        catch (Throwable v10) {
                                            throw ReflectionInterop.a("A", (Object)v10, (long)-2604872072523797963L, (long)a);
                                        }
                                    }
                                    ItemUtil10 = false;
                                }
                                try {
                                    if (a < 0L) break block26;
                                    if (!ItemUtil10) break block23;
                                    ItemUtil10 = true;
                                    break block26;
                                }
                                catch (Throwable v11) {
                                    throw ReflectionInterop.a("A", (Object)v11, (long)-2604872072523797963L, (long)a);
                                }
                            }
                            ItemUtil10 = false;
                        }
                        var14_10 = ItemUtil10;
                        v12 = var13_9;
                        if (a < 0L) ** GOTO lbl82
                        if (v12 == null) break block27;
                        try {
                            block36: {
                                if (var14_10) break block28;
                                break block36;
                                catch (Throwable v13) {
                                    throw ReflectionInterop.a("A", (Object)v13, (long)-2604872072523797963L, (long)a);
                                }
                            }
                            v14 = Mc.f((long)var4_3).input;
                            Intrinsics.checkNotNullExpressionValue(v14, (String)PacketUtil01.a("t", (int)30280, (long)(1829808644189492984L ^ a)));
                            VN0csc.G((Packet)new PlayerInputC2SPacket(ReflectionUtil81.f((long)var11_8, (Input)v14, (boolean)value).playerInput), var9_7);
                        }
                        catch (Throwable v15) {
                            throw ReflectionInterop.a("A", (Object)v15, (long)-2604872072523797963L, (long)a);
                        }
                    }
                    try {
                        if (a < 0L) break block29;
                        v12 = var13_9;
lbl82:
                        // WatermarkWidget sources

                        if (v12 != null) break block30;
                        ReflectionInterop.a("A", (Object)new int[4], (long)-2622035649981704153L, (long)a);
                    }
                    catch (Throwable v16) {
                        throw ReflectionInterop.a("A", (Object)v16, (long)-2604872072523797963L, (long)a);
                    }
                }
                var15_11 = this;
                try {
                    block31: {
                        block32: {
                            var16_12 = var15_11;
                            var17_13 = false;
                            v17 = (PacketType)ServerboundPackets1_21_5.PLAYER_COMMAND;
                            v18 = Via.getManager().getConnectionManager().getConnections();
                            Intrinsics.checkNotNullExpressionValue(v18, (String)PacketUtil01.a("t", (int)22780, (long)(3143970759806793807L ^ a)));
                            var18_15 = PacketWrapper.create((PacketType)v17, (UserConnection)((UserConnection)CollectionsKt.firstOrNull(v18)));
                            try {
                                var18_15.write((Type)Types.VAR_INT, (Object)Mc.f(var4_3).getId());
                                v19 = var18_15;
                                v20 = (Type)Types.VAR_INT;
                                v21 = value;
                                if (var13_9 == null) break block31;
                                if (v21 == 0) break block32;
                            }
                            catch (Throwable v22) {
                                throw ReflectionInterop.a("A", (Object)v22, (long)-2604872072523797963L, (long)a);
                            }
                            v21 = 0;
                            break block31;
                        }
                        v21 = 1;
                    }
                    v19.write(v20, (Object)v21);
                    var18_15.write((Type)Types.VAR_INT, (Object)0);
                    var18_15.scheduleSendToServer(Protocol1_21_5To1_21_6.class);
                    var16_12 = Result.constructor-impl(Unit.INSTANCE);
                }
                catch (Throwable var17_14) {
                    var16_12 = Result.constructor-impl(ResultKt.createFailure(var17_14));
                }
                Result.box-impl(var16_12);
            }
            Mc.f(var4_3).setSneaking(value);
            Mc.H((short)((short)var6_4), (short)((short)var7_5), (int)var8_6).options.sneakKey.setPressed(value);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                PacketUtil01.a = KeyCombiner.a(2510675271468184751L, 5408471488949253135L, MethodHandles.lookup().lookupClass()).a(221715876154206L);
                var9 = PacketUtil01.a ^ 107985246190155L;
                PacketUtil01.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (Object)new String[1], (long)8492036615372253281L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "bw\u009dh\u00a4(\u00cbH\u00e9#/\u00c3\t\u0014\u00ddTAa\u00bfh\u00ee[\u00e9\u00f6(\u00d0;\u009d\u00ac\u00ea\u00deu\u00f8\u009d\u0011L\u00a2\u0098$]\u00f4\u00f3\u00ef\u00acf\u001d\u00b6<\u00a2\u00fb0s\u0016\u00c2KBe\u00f6\u00cd\u001a\u00bc\u0086j\u0010\u009c";
                var6_6 = "bw\u009dh\u00a4(\u00cbH\u00e9#/\u00c3\t\u0014\u00ddTAa\u00bfh\u00ee[\u00e9\u00f6(\u00d0;\u009d\u00ac\u00ea\u00deu\u00f8\u009d\u0011L\u00a2\u0098$]\u00f4\u00f3\u00ef\u00acf\u001d\u00b6<\u00a2\u00fb0s\u0016\u00c2KBe\u00f6\u00cd\u001a\u00bc\u0086j\u0010\u009c".length();
                var3_7 = 24;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = PacketUtil01.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "K%\u00dc\u00bb\u00c2\u00a1\u00d9\u00cdl\u009b\n\u00cbz[\u001f\u0007(E\t\u0017\u0083\u00a1\u00a0F\u00e2'5\u00a7P_&-\u00f3;\u0004g\u00ean\u00d8y\u00a8\u00e8t\u0094\r\u00ea\u00f0F\u00e8\u00ae&\u00ad#\u00a9\u00e7\u00b5x";
                    var6_6 = "K%\u00dc\u00bb\u00c2\u00a1\u00d9\u00cdl\u009b\n\u00cbz[\u001f\u0007(E\t\u0017\u0083\u00a1\u00a0F\u00e2'5\u00a7P_&-\u00f3;\u0004g\u00ean\u00d8y\u00a8\u00e8t\u0094\r\u00ea\u00f0F\u00e8\u00ae&\u00ad#\u00a9\u00e7\u00b5x".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = PacketUtil01.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl52:
                // 1 sources

                ** continue;
            }
        }
        PacketUtil01.b = var7_3;
        PacketUtil01.c = new String[4];
        PacketUtil01.W = new PacketUtil01();
    }

    public static void w(String[] stringArray) {
        j = stringArray;
    }

    public static String[] A() {
        return j;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
                throw new RuntimeException("su/catlean/PacketUtil01", exception);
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
            PacketUtil01.c[n11] = PacketUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PacketUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PacketUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PacketUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

