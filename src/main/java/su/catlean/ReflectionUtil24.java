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

import JsonUtil24.netty.channel.Channel;
import JsonUtil24.netty.channel.ChannelHandler;
import JsonUtil24.netty.channel.ChannelInitializer;
import JsonUtil24.netty.channel.ChannelPipeline;
import JsonUtil24.netty.channel.socket.SocketChannel;
import JsonUtil24.netty.handler.flow.FlowControlHandler;
import JsonUtil24.netty.handler.proxy.ProxyHandler;
import JsonUtil24.netty.handler.proxy.Socks4ProxyHandler;
import JsonUtil24.netty.handler.proxy.Socks5ProxyHandler;
import JsonUtil24.netty.handler.timeout.ReadTimeoutHandler;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.InetSocketAddress;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.handler.NetworkStateTransitions;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil122;
import su.catlean.ReflectionInterop;
import su.catlean.Proxy;

public final class ReflectionUtil24
extends ChannelInitializer {
    final Proxy s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    c4(Proxy v12) {
        this.s = v12;
    }

    protected void S(long a10, SocketChannel ch2) {
        block6: {
            ProxyHandler proxyHandler;
            a10 = a ^ a10;
            CallSite callSite = ReflectionInterop.a("A", (long)-8984769557345258864L, (long)a10);
            Intrinsics.checkNotNullParameter(ch2, (String)((Object)ReflectionUtil24.a("m", (int)20031, (long)(0x26413169C147C1E1L ^ a10))));
            CallSite callSite2 = callSite;
            ChannelHandler[] channelHandlerArray = new ChannelHandler[]{new FlowControlHandler()};
            ChannelPipeline channelPipeline = ch2.pipeline().addLast(channelHandlerArray).addLast((String)((Object)ReflectionUtil24.a("m", (int)18708, (long)(0x3C9BEE74241CC6C8L ^ a10))), (ChannelHandler)new ReadTimeoutHandler((int)e)).addLast((String)((Object)ReflectionUtil24.a("m", (int)1811, (long)(0x4B366EA4077A08CCL ^ a10))), (ChannelHandler)new NetworkStateTransitions.InboundConfigurer()).addLast((String)((Object)ReflectionUtil24.a("m", (int)25055, (long)(0x538E5CCED309EE02L ^ a10))), (ChannelHandler)new NetworkStateTransitions.OutboundConfigurer());
            channelHandlerArray = new ChannelHandler[1];
            try {
                ChannelHandler[] channelHandlerArray2 = channelHandlerArray;
                int n10 = 0;
                proxyHandler = this.s.k() ? (ProxyHandler)new Socks4ProxyHandler(new InetSocketAddress(this.s.W(), this.s.b()), this.s.R()) : (ProxyHandler)new Socks5ProxyHandler(new InetSocketAddress(this.s.W(), this.s.b()), this.s.R(), this.s.M());
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            channelHandlerArray2[n10] = proxyHandler;
            ChannelPipeline channelPipeline2 = channelPipeline.addLast(channelHandlerArray);
            channelHandlerArray = new ChannelHandler[1];
            try {
                channelHandlerArray[0] = new ReflectionUtil122();
                channelPipeline2.addLast(channelHandlerArray);
                Object object = callSite2;
                if (a10 >= 0L) {
                    if (object != null) break block6;
                    object = new int[4];
                }
                ReflectionInterop.a("A", (Object)object, (long)-8988134984702082824L, (long)a10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public void initChannel(Channel p02) {
        long l10 = a ^ 0xE86AE166EB0L;
        long l11 = l10 ^ 0x3F2EA563ECDFL;
        this.S(l11, (SocketChannel)p02);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil24.a = KeyCombiner.a(5351023420384583779L, 3297363249018226224L, MethodHandles.lookup().lookupClass()).a(239430673440879L);
                    ReflectionUtil24.d = new HashMap<K, V>(13);
                    var5 = ReflectionUtil24.a ^ 20258180974660L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[4];
                    var12_4 = 0;
                    var11_5 = "\u00a0\u00cd\u009cd& \u00a4\u00d0:\u00f5+\u00d2\u00b7O\u0091\u00e0.x\u00d5\u00b7\u00df\u0094\u00f7\u0019\u00f6\u00d3\u009e^\u0091\u007f\u0096\u009b4I\u001f\u008d\u0085O\u00d1\u00ed(\u00d7\u00d8FK0\u0000\u0014_\u008a\u00f1\u00f9\u00afE\u00a5\u008f|\u0095\u00a7Da~b\u00d3\u00ff\u0018\u0002\u00ab\u0006\u00a9\u0094\u008b(\u00cf\u00a8\u00cc0\u009a\u0016H\u00d6";
                    var13_6 = "\u00a0\u00cd\u009cd& \u00a4\u00d0:\u00f5+\u00d2\u00b7O\u0091\u00e0.x\u00d5\u00b7\u00df\u0094\u00f7\u0019\u00f6\u00d3\u009e^\u0091\u007f\u0096\u009b4I\u001f\u008d\u0085O\u00d1\u00ed(\u00d7\u00d8FK0\u0000\u0014_\u008a\u00f1\u00f9\u00afE\u00a5\u008f|\u0095\u00a7Da~b\u00d3\u00ff\u0018\u0002\u00ab\u0006\u00a9\u0094\u008b(\u00cf\u00a8\u00cc0\u009a\u0016H\u00d6".length();
                    var10_7 = 40;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil24.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00f39\u00f6{\u00e2O+\u00d6\u00da\u00ff9\u00cfjR\u001b\u000e(\u00b4*\u00d2/\u000e\u00ed\u00c0\u008a\u0017'!Ll\u00af\u0010\u00f8\u0001b\u00de\u00e4\u0093\u00d2\u00ad\u00c8\u0002\u0088(\u00fc\u00a8\u00b4a\u00d1\u008d*\u00cel\u00f6,=c";
                        var13_6 = "\u00f39\u00f6{\u00e2O+\u00d6\u00da\u00ff9\u00cfjR\u001b\u000e(\u00b4*\u00d2/\u000e\u00ed\u00c0\u008a\u0017'!Ll\u00af\u0010\u00f8\u0001b\u00de\u00e4\u0093\u00d2\u00ad\u00c8\u0002\u0088(\u00fc\u00a8\u00b4a\u00d1\u008d*\u00cel\u00f6,=c".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil24.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl51:
                    // 1 sources

                    ** continue;
                }
            }
            ReflectionUtil24.b = var14_3;
            ReflectionUtil24.c = new String[4];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -5769320996568906441L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil24.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xDB3;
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
                throw new RuntimeException("su/catlean/ReflectionUtil24", exception);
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
            ReflectionUtil24.c[n11] = ReflectionUtil24.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil24.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil24.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

