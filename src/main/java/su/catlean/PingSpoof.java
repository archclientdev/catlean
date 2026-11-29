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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;

public final class PingSpoof
extends ModuleBase {
    @NotNull
    public static final PingSpoof X;
    static final KProperty[] b;
    @NotNull
    private static final LambdaFn29 P;
    @NotNull
    private static final ConcurrentHashMap s;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private PingSpoof(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x173CE526D18CL;
        long cfr_ignored_0 = 0x2D832ED7401307B6L ^ l10;
        super(l11, "ping-spoof", CategoryRegistry.V(), null, 4, null);
    }

    private final int h(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x74415738CFE3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, b[0], (short)n11, n12)).intValue();
    }

    @Flow
    private final void e(ReceivePacket receivePacket) {
        block10: {
            block8: {
                long l10 = c ^ 0x69C7DAD98E8CL;
                CallSite callSite = ReflectionInterop.a("A", (long)7062645865566085053L, (long)l10);
                try {
                    Object object;
                    block9: {
                        try {
                            try {
                                try {
                                    object = receivePacket.getPacket();
                                    if (callSite != null) break block8;
                                    if (object instanceof CommonPingS2CPacket) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                object = receivePacket.getPacket();
                                if (callSite != null) break block8;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            if (!(object instanceof KeepAliveS2CPacket)) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    object = ((Map)s).put(receivePacket.getPacket(), Mc.Z());
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            receivePacket.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void d(Render3DEvent var1Fixall) {
        block20: {
            EnumHolder135 = var2_2 = PingSpoof.c ^ 83757189483619L;
            var4_3 = EnumHolder135 ^ 45842845511360L;
            Proxy = EnumHolder135 ^ 44038994524113L;
            var6_4 = (int)(Proxy >>> 32);
            var7_5 = (int)(Proxy << 32 >>> 48);
            var8_6 = (int)(Proxy << 48 >>> 48);
            var9_7 = EnumHolder135 ^ 11666331332957L;
            ShaderManager = PingSpoof.s.entrySet();
            1665645389716510997L ^ var2_2;
            Intrinsics.checkNotNullExpressionValue(ShaderManager, "<get-entries>(...)");
            var13_8 = ShaderManager;
            var14_9 = false;
            var15_10 = var13_8;
            7548216871762441664L ^ var2_2;
            var16_11 /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var13_8, 10));
            var17_12 = false;
            var18_14 = var15_10.iterator();
            var11_16 = ReflectionInterop.a("A", (long)2372459206644981074L, (long)var2_2);
            while (var18_14.hasNext()) {
                var19_17 /* !! */  = var18_14.next();
                Internal36 = var16_11 /* !! */ ;
                var20_18 = (Map.Entry)var19_17 /* !! */ ;
                if (var11_16 == null) {
                    var23_23 = Internal36;
                    var21_19 = false;
                    Intrinsics.checkNotNull(var20_18);
                    var22_21 = var20_18;
                    var23_23.add(new Pair<K, V>(var22_21.getKey(), var22_21.getValue()));
                    if (var11_16 == null) continue;
                }
                break block20;
            }
            Internal36 = var16_11 /* !! */ ;
        }
        var12_24 = (List)Internal36;
        var13_8 = var12_24;
        var14_9 = false;
        for (Collection var16_11 : var13_8) {
            block21: {
                var17_13 = (Pair)var16_11 /* !! */ ;
                var18_15 = false;
                ReflectionUtil156 = var17_13.component1();
                1910263450677885223L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, "component1(...)");
                var19_17 /* !! */  = (Packet)ReflectionUtil156;
                EnumHolder136 = var17_13.component2();
                110115105469523270L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(EnumHolder136, "component2(...)");
                var20_18 = (Long)EnumHolder136;
                if (var11_16 != null) break;
                try {
                    block24: {
                        if (var11_16 != null) break block21;
                        break block24;
                        catch (Exception EnumHolder137) {
                            throw new Exception();
                        }
                    }
                    if (Mc.Z() - var20_18.longValue() < (long)PingSpoof.X.h(var9_7)) break block21;
                }
                catch (Exception ReflectionUtil157) {
                    throw new Exception();
                }
                try {
                    block23: {
                        block22: {
                            block26: {
                                block25: {
                                    var21_20 /* !! */  = var19_17 /* !! */ ;
                                    RenderUtil08 = var21_20 /* !! */  instanceof CommonPingS2CPacket;
                                    if (var11_16 != null) break block22;
                                    if (!RenderUtil08) ** GOTO lbl98
                                    break block25;
                                    catch (Exception ItemUtil10) {
                                        throw new Exception();
                                    }
                                }
                                ((CommonPingS2CPacket)var19_17 /* !! */ ).apply((ClientCommonPacketListener)Mc.Y(var4_3));
                                if (var11_16 == null) break block23;
                                break block26;
                                catch (Exception v10) {
                                    throw new Exception();
                                }
                            }
                            try {
                                block27: {
                                    v11 /* !! */  = var21_20 /* !! */ ;
                                    if (var11_16 != null) break block21;
                                    break block27;
                                    catch (Exception v12) {
                                        throw new Exception();
                                    }
                                }
                                RenderUtil08 = v11 /* !! */  instanceof KeepAliveS2CPacket;
                            }
                            catch (Exception v13) {
                                throw new Exception();
                            }
                        }
                        try {
                            if (RenderUtil08) {
                                ((KeepAliveS2CPacket)var19_17 /* !! */ ).apply((ClientCommonPacketListener)Mc.Y(var4_3));
                            }
                        }
                        catch (Exception v14) {
                            throw new Exception();
                        }
                    }
                    v11 /* !! */  = PingSpoof.s.remove(var19_17 /* !! */ );
                }
                catch (Exception var22_22) {
                    3815723533865378428L ^ var2_2;
                    ItemUtil07.F(PingSpoof.X, var6_4, var7_5, "Error processing packet: " + var22_22.getMessage(), false, WatermarkWidget, null, var8_6);
                }
            }
            if (var11_16 == null) continue;
            break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        PingSpoof.c = KeyCombiner.a(595476941299379757L, 6007343940601306277L, MethodHandles.lookup().lookupClass()).a(181120961922518L);
                        EnumHolder135 = var20 = PingSpoof.c ^ 95202284257038L;
                        var22Fixall = EnumHolder135 ^ 81706170940470L;
                        var24_2 = EnumHolder135 ^ 25792612169214L;
                        PingSpoof.f = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[8];
                        var16_6 = 0;
                        var15_7 = "\u008e_fT\u0092\u00a4\u00bfs\u00023\u008b\u00ce,\u0097\u00c1{\u00e0tv>oW\u00d7(\u00bd\u00b2b\u00b6\u00fd\u00c3iV7H\u00a9\u0080u\u00e3\u00e7; +\u0087,\u00ecN<&\u0016\u00fa\u00bd\u00ce\u000b\u00df\u00b2\u009a\u00ffS\u009f\u00e7}Li\t\u00c2\u0089J/Z.\u0010\u0019\u00c6\u0018\u00f0Og\u00f6!\r\rE\u0003=\u0011\u00b8\u0000e\u008d\u00f6\u00d4aY\u00f1\u00de\u00e5\u0088\u00850\u00d8\u00a0\u00d9H\u0080\u00f8\u0086\u00f5\u0092\u0018#\u009a\u00a9|\u0080\u0014\u001c\\\u00ccs\u00e0\u00fat\u0006i\u00e56\u00fa(\u00b7P%\u00aff/\u0014}@\u008f\u00d6\u00ed\u00fd\u001bQ\u0018\u0097p\u00bf\u0010\u00beh\u0091\u00fb\u00c4\NameProtect\u000b\u000f\u00a8\u00c8\u00e4\u00a9E1\u00bf\u0018Gf\u00c8\u0087\u00ffK\u00de\u00a6&\u00bbB\u0087\u0012F[\u00bf\u0012\u00ff\fF\u00a8b\u000e\u00bb";
                        var17_8 = "\u008e_fT\u0092\u00a4\u00bfs\u00023\u008b\u00ce,\u0097\u00c1{\u00e0tv>oW\u00d7(\u00bd\u00b2b\u00b6\u00fd\u00c3iV7H\u00a9\u0080u\u00e3\u00e7; +\u0087,\u00ecN<&\u0016\u00fa\u00bd\u00ce\u000b\u00df\u00b2\u009a\u00ffS\u009f\u00e7}Li\t\u00c2\u0089J/Z.\u0010\u0019\u00c6\u0018\u00f0Og\u00f6!\r\rE\u0003=\u0011\u00b8\u0000e\u008d\u00f6\u00d4aY\u00f1\u00de\u00e5\u0088\u00850\u00d8\u00a0\u00d9H\u0080\u00f8\u0086\u00f5\u0092\u0018#\u009a\u00a9|\u0080\u0014\u001c\\\u00ccs\u00e0\u00fat\u0006i\u00e56\u00fa(\u00b7P%\u00aff/\u0014}@\u008f\u00d6\u00ed\u00fd\u001bQ\u0018\u0097p\u00bf\u0010\u00beh\u0091\u00fb\u00c4\NameProtect\u000b\u000f\u00a8\u00c8\u00e4\u00a9E1\u00bf\u0018Gf\u00c8\u0087\u00ffK\u00de\u00a6&\u00bbB\u0087\u0012F[\u00bf\u0012\u00ff\fF\u00a8b\u000e\u00bb".length();
                        var14_9 = 40;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = PingSpoof.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00cd\u0002\u0086F\u00c6\u00f3\u001b2\u001e\u0018\u00c8\u00e4D\u00cf\"\u00fe \u00f1A\u00f4\u00c5+\u00d30=\u00d9.\u00c0\u0014\u00bc\u0003\u00aa\u0082x\u001bG\u00e4\u00aee\u008e\u0010T\u008dq\u00a8\u008f\u0094\u00efh";
                            var17_8 = "\u00cd\u0002\u0086F\u00c6\u00f3\u001b2\u001e\u0018\u00c8\u00e4D\u00cf\"\u00fe \u00f1A\u00f4\u00c5+\u00d30=\u00d9.\u00c0\u0014\u00bc\u0003\u00aa\u0082x\u001bG\u00e4\u00aee\u008e\u0010T\u008dq\u00a8\u008f\u0094\u00efh".length();
                            var14_9 = 16;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = PingSpoof.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                PingSpoof.d = var18_5;
                PingSpoof.e = new String[8];
                PingSpoof.k = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[4];
                var3_15 = 0;
                var4_16 = "AntiKnockBack\u00ff4\u008bA\u00ae\u00ba7\"\u00fb>\u00d1\u00d4\u0090\n";
                var5_17 = "AntiKnockBack\u00ff4\u008bA\u00ae\u00ba7\"\u00fb>\u00d1\u00d4\u0090\n".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "pF\u0014M@\u009c\u00d4lj\u00a0\u00b1\u0007\u00c0\u00dfe?";
                    var5_17 = "pF\u0014M@\u009c\u00d4lj\u00a0\u00b1\u0007\u00c0\u00dfe?".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        PingSpoof.g = var6_14;
        PingSpoof.i = new Integer[4];
        var26_22 = new KProperty[1];
        6116608465009340248L ^ var20;
        3631368912909219429L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(PingSpoof.class, "delay", "getDelay()I", 0));
        PingSpoof.b = var26_22;
        PingSpoof.X = new PingSpoof(var24_2);
        7809071195949794407L ^ var20;
        4878083677671805687L ^ var20;
        3338024961860219372L ^ var20;
        6473796358744498770L ^ var20;
        PingSpoof.P = SettingFactory.o(PingSpoof.X, "delay", 100, new IntRange(1, 29500), var22Fixall, null, null, 24, null);
        PingSpoof.s = new ConcurrentHashMap<K, V>();
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x182D;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PingSpoof", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            PingSpoof.e[n11] = PingSpoof.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PingSpoof.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PingSpoof" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B89;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PingSpoof", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PingSpoof.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PingSpoof.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PingSpoof" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PingSpoof.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PingSpoof.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

