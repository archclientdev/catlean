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

import JsonUtil24.netty.bootstrap.Bootstrap;
import JsonUtil24.netty.channel.ChannelHandler;
import JsonUtil24.netty.channel.ChannelPipeline;
import JsonUtil24.netty.channel.EventLoopGroup;
import JsonUtil24.netty.channel.nio.NioEventLoopGroup;
import JsonUtil24.netty.channel.socket.nio.NioSocketChannel;
import JsonUtil24.netty.handler.proxy.ProxyHandler;
import JsonUtil24.netty.handler.proxy.Socks4ProxyHandler;
import JsonUtil24.netty.handler.proxy.Socks5ProxyHandler;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.InetSocketAddress;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.NetworkSide;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.PanelScreen;
import su.catlean.api.event.events.network.AddHandlersEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.FileUtil;
import su.catlean.ReflectionUtil24;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil98;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Proxy;

public final class ThreadUtil02 {
    @NotNull
    public static final ThreadUtil02 p;
    @Nullable
    private static Proxy V;
    @NotNull
    private static n E;
    private static boolean x;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;

    private ThreadUtil02() {
    }

    @NotNull
    public final List E(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x5BAAF977F0C5L;
        int n11 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        return FileUtil.S.o().O(n11, l12).H();
    }

    @Nullable
    public final Proxy u() {
        return V;
    }

    public final void T(@Nullable Proxy v12) {
        V = v12;
    }

    @Flow
    private final void b(PlayerUpdateEvent playerUpdateEvent) {
        block9: {
            n n10;
            long l10;
            block10: {
                boolean bl2;
                long l11;
                long l12;
                block8: {
                    long l13 = l12 = a ^ 0x795B72D29381L;
                    l11 = l13 ^ 0x77719F8E2AB7L;
                    long l14 = l13 ^ 0x7E5C8D3EC3B4L;
                    int n11 = (int)(l14 >>> 48);
                    int n12 = (int)(l14 << 16 >>> 48);
                    int n13 = (int)(l14 << 32 >>> 32);
                    l10 = l13 ^ 0x7E61DE8B5D61L;
                    long l15 = l13 ^ 0x4B1A1F9B56C9L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-5742737076722269806L, (long)l12);
                    try {
                        try {
                            try {
                                bl2 = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).currentScreen instanceof PanelScreen;
                                if (callSite == null) break block8;
                                if (!bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5710954049082443372L, (long)l12);
                            }
                            n10 = E;
                            if (callSite == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5710954049082443372L, (long)l12);
                        }
                        bl2 = n10.s(l15, (int)ThreadUtil02.b("a", (int)21461, (long)(0x4139D47B7F278473L ^ l12)));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5710954049082443372L, (long)l12);
                    }
                }
                try {
                    if (!bl2) break block9;
                    this.l(l11);
                    n10 = E;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5710954049082443372L, (long)l12);
                }
            }
            n10.S(l10);
        }
    }

    @Flow
    private final void h(AddHandlersEvent addHandlersEvent) {
        block12: {
            ProxyHandler proxyHandler;
            AddHandlersEvent addHandlersEvent2;
            Proxy v12;
            long l10;
            block13: {
                Proxy v13;
                l10 = a ^ 0x1064ABCF90CAL;
                CallSite callSite = ReflectionInterop.a("A", (long)-5546505983605603623L, (long)l10);
                try {
                    if (callSite == null) break block12;
                    v13 = V;
                    if (v13 == null) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5479204321876657441L, (long)l10);
                }
                Proxy v14 = v13;
                boolean bl2 = false;
                Proxy v15 = V;
                Intrinsics.checkNotNull(v15);
                v12 = v15;
                boolean bl3 = false;
                try {
                    try {
                        try {
                            try {
                                if (callSite == null || addHandlersEvent.getSide() != NetworkSide.CLIENTBOUND) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5479204321876657441L, (long)l10);
                            }
                            addHandlersEvent2 = addHandlersEvent;
                            if (callSite == null) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5479204321876657441L, (long)l10);
                        }
                        if (addHandlersEvent2.getLocal()) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5479204321876657441L, (long)l10);
                    }
                    addHandlersEvent2 = addHandlersEvent.getPipeline().get();
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5479204321876657441L, (long)l10);
                }
            }
            ChannelPipeline channelPipeline = (ChannelPipeline)addHandlersEvent2;
            if (channelPipeline == null) break block12;
            ChannelHandler[] channelHandlerArray = new ChannelHandler[1];
            try {
                ChannelHandler[] channelHandlerArray2 = channelHandlerArray;
                int n10 = 0;
                proxyHandler = v12.k() ? (ProxyHandler)new Socks4ProxyHandler(new InetSocketAddress(v12.W(), v12.b()), v12.R()) : (ProxyHandler)new Socks5ProxyHandler(new InetSocketAddress(v12.W(), v12.b()), v12.R(), v12.M());
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5479204321876657441L, (long)l10);
            }
            channelHandlerArray2[n10] = proxyHandler;
            channelPipeline.addFirst(channelHandlerArray);
        }
    }

    public final boolean d(@NotNull Proxy proxy, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x3D7840946690L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(proxy, (String)((Object)ThreadUtil02.a("w", (int)15674, (long)(0x233CE94F4E72B59CL ^ a10))));
        return this.E(n10, (short)n11, (short)n12).remove(proxy);
    }

    public final boolean Z(long a10, @NotNull Proxy proxy) {
        long l10 = (a10 = a ^ a10) ^ 0x45B659396B9EL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(proxy, (String)((Object)ThreadUtil02.a("w", (int)26441, (long)(0x22A00ACFE25D62E2L ^ a10))));
        return this.E(n10, (short)n11, (short)n12).add(proxy);
    }

    public final void l(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x74285B4DD9A3L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x2DCE31D75089L;
        int n13 = (int)(l13 >>> 48);
        int n14 = (int)(l13 << 16 >>> 32);
        int n15 = (int)(l13 << 48 >>> 48);
        Iterable iterable = this.E(n10, (short)n11, (short)n12);
        boolean bl2 = false;
        int n16 = 0;
        for (Object t10 : iterable) {
            int n17;
            block4: {
                int n18 = n16++;
                try {
                    if (l10 <= 0L) break;
                    n17 = n18;
                    if (l10 < 0L) break block4;
                    if (n17 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5123479334454709809L, (long)l10);
                }
                n17 = n18;
            }
            Proxy v12 = (Proxy)t10;
            int n19 = n17;
            boolean bl3 = false;
            p.f((char)n13, v12, n14, (char)n15, n19);
            if (l10 >= 0L) continue;
            break;
        }
    }

    private final void f(char c10, Proxy v12, int n10, char c11, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ a;
        long l11 = System.currentTimeMillis();
        v12.j((int)ThreadUtil02.b("a", (int)1643, (long)(0x3B0B9DB87993ABF1L ^ l10)));
        new Thread(() -> ThreadUtil02.f(n11, v12, l11)).start();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private static final void f(int var0, Proxy var1Fixall, long var2_2) {
        var4_3 = ThreadUtil02.a ^ 115097887191017L;
        EnumHolder135 = ReflectionInterop.a("A", (long)875284902419742202L, (long)var4_3);
        Thread.sleep(ThreadUtil02.h * (long)var0);
        var6_4 = EnumHolder135;
        try {
            block10: {
                block9: {
                    var7_5 = new NioEventLoopGroup();
                    var8_6 = new Bootstrap();
                    ((Bootstrap)((Bootstrap)var8_6.group((EventLoopGroup)var7_5)).channel(NioSocketChannel.class)).handler((ChannelHandler)new ReflectionUtil24(var1Fixall));
                    var9_8 = var8_6.connect((String)ThreadUtil02.a("w", (int)31070, (long)(1247062228454079225L ^ var4_3)), (int)ThreadUtil02.b("a", (int)21444, (long)(3553342031964354569L ^ var4_3))).sync();
                    var9_8.await();
                    if (var6_4 == null) break block9;
                    try {
                        block11: {
                            if (!var9_8.isSuccess()) ** GOTO lbl29
                            break block11;
                            catch (Exception Proxy) {
                                throw ReflectionInterop.a("A", (Object)Proxy, (long)925081229045270012L, (long)var4_3);
                            }
                        }
                        var1Fixall.j((int)(Mc.Z() - var2_2));
                    }
                    catch (Exception ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)925081229045270012L, (long)var4_3);
                    }
                }
                try {
                    if (var6_4 != null) break block10;
lbl29:
                    // WatermarkWidget sources

                    var1Fixall.j(-1);
                }
                catch (Exception Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)925081229045270012L, (long)var4_3);
                }
            }
            var7_5.shutdownGracefully();
        }
        catch (Exception var8_7) {
            var1Fixall.j(-1);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(2012890607631342366L, 7003490772173987995L, MethodHandles.lookup().lookupClass()).a(76506611480639L);
        long l10 = a ^ 0xCD500209FDEL;
        long l11 = l10 ^ 0xA0280934C56L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        d = new HashMap(13);
        ReflectionInterop.a("A", (boolean)false, (long)-4770114885986012572L, (long)l10);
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
        int n13 = 0;
        String string = "\u00c6\u00da\u00a5\u000bX\u001fv(\u00af1\u00c9\u0086\u00bc\u00ddU\u009e\u0019\u001a\u00d0%K\u00d04I\u00e4\u0080\u0080\u00ba\u00f2\u00eb7D\u0010\u00e1\u00ff \u0012m9$WatermarkWidget\u001a\u00bc\r\u0002\u00a7\u0013-\u007f\u0010H\u00f8BI\u00ec\u00f1L%l\u008a\u00abW\u00d3\u00a0\u00a6\u00ba";
        int n14 = "\u00c6\u00da\u00a5\u000bX\u001fv(\u00af1\u00c9\u0086\u00bc\u00ddU\u009e\u0019\u001a\u00d0%K\u00d04I\u00e4\u0080\u0080\u00ba\u00f2\u00eb7D\u0010\u00e1\u00ff \u0012m9$WatermarkWidget\u001a\u00bc\r\u0002\u00a7\u0013-\u007f\u0010H\u00f8BI\u00ec\u00f1L%l\u008a\u00abW\u00d3\u00a0\u00a6\u00ba".length();
        int n15 = 32;
        int n16 = -1;
        while (true) {
            int n17 = ++n16;
            byte[] byArray3 = cipher.doFinal(string.substring(n17, n17 + n15).getBytes("ISO-8859-1"));
            stringArray[n13++] = ThreadUtil02.a(byArray3).intern();
            if ((n16 += n15) >= n14) break;
            n15 = string.charAt(n16);
        }
        b = stringArray;
        c = new String[3];
        g = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        for (int i11 = 1; i11 < 8; ++i11) {
            byArray5 = byArray5;
            byArray5[i11] = (byte)(l10 << i11 * 8 >>> 56);
        }
        cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n18 = 0;
        String string2 = "\u00bf\u000b\u00ab\u00e8\b*X4>\u00a2\u001fv+E\u009e,\n#\u00bf\u00c1\u009c\u00a9\u0015\u00f6";
        int n19 = "\u00bf\u000b\u00ab\u00e8\b*X4>\u00a2\u001fv+E\u009e,\n#\u00bf\u00c1\u009c\u00a9\u0015\u00f6".length();
        int n20 = 0;
        do {
            byte[] byArray6 = string2.substring(n20, n20 += 8).getBytes("ISO-8859-1");
            int n21 = n18++;
            long l12 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l12 >>> 56), (byte)(l12 >>> 48), (byte)(l12 >>> 40), (byte)(l12 >>> 32), (byte)(l12 >>> 24), (byte)(l12 >>> 16), (byte)(l12 >>> 8), (byte)l12});
            lArray[n21] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n20 < n19);
        e = lArray;
        f = new Integer[3];
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l10 >>> 56);
        int n22 = 1;
        while (true) {
            if (n22 >= 8) {
                cipher3.init(WatermarkWidget, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
                long l13 = 7685080892040250684L;
                byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l13 >>> 56), (byte)(l13 >>> 48), (byte)(l13 >>> 40), (byte)(l13 >>> 32), (byte)(l13 >>> 24), (byte)(l13 >>> 16), (byte)(l13 >>> 8), (byte)l13});
                h = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
                p = new ThreadUtil02();
                E = new ReflectionUtil98((char)n10, n11, (char)n12);
                return;
            }
            byArray9 = byArray9;
            byArray9[n22] = (byte)(l10 << n22 * 8 >>> 56);
            ++n22;
        }
    }

    public static void W(boolean bl2) {
        x = bl2;
    }

    public static boolean h() {
        return x;
    }

    public static boolean p() {
        boolean bl2 = ThreadUtil02.h();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ThreadUtil02.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xEA2;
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
                throw new RuntimeException("su/catlean/ThreadUtil02", exception);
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
            ThreadUtil02.c[n11] = ThreadUtil02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ThreadUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ThreadUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x66C9;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ThreadUtil02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ThreadUtil02.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ThreadUtil02.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ThreadUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ThreadUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ThreadUtil02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

