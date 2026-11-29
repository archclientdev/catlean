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
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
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
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder15;
import su.catlean.ReflectionUtil27;
import su.catlean.PacketPayload;
import su.catlean.KeyCombiner;
import su.catlean.Internal21;
import su.catlean.JsonUtil36;
import su.catlean.ReflectionUtil109;
import su.catlean.ReflectionInterop;
import su.catlean.CatleanPacket;

public final class SocketHelper
extends JsonUtil36 {
    private final Selector Y;
    private final SocketChannel a;
    @Nullable
    private EnumHolder15 e;
    @Nullable
    private Integer I;
    @Nullable
    private ByteBuffer p;
    private final ByteBuffer c;
    private static final long d;
    private static final String[] i;
    private static final String[] j;
    private static final Map k;
    private static final long m;

    public SocketHelper(int a10, @NotNull String name, short a11, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ d;
        Intrinsics.checkNotNullParameter(name, (String)((Object)SocketHelper.b("m", (int)25714, (long)(0x69214F3D211348FAL ^ l10))));
        this.Y = Selector.open();
        this.a = SocketChannel.open(UnixDomainSocketAddress.Flight(name));
        CallSite callSite = ReflectionInterop.a("A", (long)826770111928803378L, (long)l10);
        this.c = ByteBuffer.allocate(4);
        this.a.configureBlocking(false);
        this.a.register(this.Y, 1);
        CallSite callSite2 = callSite;
        try {
            ThreadsKt.thread$default(true, false, null, (String)((Object)SocketHelper.b("m", (int)22970, (long)(0x26FB7308F2697530L ^ l10))), 0, () -> SocketHelper.g(this), (int)m, null);
            if (callSite2 != false) {
                ReflectionInterop.a("A", (Object)new int[5], (long)824930117666064585L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)858167706981958403L, (long)l10);
        }
    }

    private final void e(long l10) {
        block8: {
            l10 = d ^ l10;
            SocketHelper p_2 = this;
            CallSite callSite = ReflectionInterop.a("A", (long)7739668422219466988L, (long)l10);
            try {
                Object object = p_2;
                boolean bl2 = false;
                block4: while (((SocketHelper)object).Y.select() > 0) {
                    try {
                        ((SocketHelper)object).Y.selectedKeys().removeIf(arg_0 -> SocketHelper.R(arg_0 -> SocketHelper.m((SocketHelper)object, arg_0), arg_0));
                        do {
                            CallSite callSite2 = callSite;
                            if (l10 >= 0L) {
                                if (callSite2 == false) break block8;
                                callSite2 = callSite;
                            }
                            if (callSite2 != false) continue block4;
                        } while (l10 < 0L);
                        break;
                    }
                    catch (Throwable throwable) {
                        throw ReflectionInterop.a("A", (Object)throwable, (long)7749797510549168999L, (long)l10);
                    }
                }
                object = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (Throwable throwable) {
                Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
            }
        }
    }

    @Override
    protected void N(long a10, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, (String)((Object)SocketHelper.b("m", (int)7537, (long)(0x76828A0B84AFB12FL ^ a10))));
        SocketHelper p_2 = this;
        try {
            Object object = p_2;
            boolean bl2 = false;
            object = Result.constructor-impl(((SocketHelper)object).a.write(buffer));
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
    }

    @Override
    public void E() {
        SocketHelper p_2 = this;
        try {
            Object object = p_2;
            boolean bl2 = false;
            ((SocketHelper)object).a.close();
            ((SocketHelper)object).Y.close();
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final t D(ReadableByteChannel var1Fixall, long var2_2) {
        block36: {
            block37: {
                block31: {
                    block32: {
                        block33: {
                            block34: {
                                block35: {
                                    block26: {
                                        block27: {
                                            block28: {
                                                block29: {
                                                    block30: {
                                                        EnumHolder135 = var2_2 = SocketHelper.d ^ var2_2;
                                                        var4_3 = EnumHolder135 ^ 40249418006885L;
                                                        var6_4 = EnumHolder135 ^ 111173742510128L;
                                                        var8_5 = ReflectionInterop.a("A", (long)-5353048119932576003L, (long)var2_2);
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        Proxy = this;
                                                                        if (var8_5 != false) break block26;
                                                                        if (Proxy.e != null) break block27;
                                                                    }
                                                                    catch (NumberFormatException ShaderManager) {
                                                                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-5393145308548252212L, (long)var2_2);
                                                                    }
                                                                    Internal36 = this;
                                                                    if (var2_2 <= 0L) break block28;
                                                                    ReflectionUtil156 /* !! */  = var1Fixall;
                                                                    if (var8_5 == false) {
                                                                    }
                                                                    break block29;
                                                                }
                                                                catch (NumberFormatException EnumHolder136) {
                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5393145308548252212L, (long)var2_2);
                                                                }
                                                                if (Internal36.R(var6_4, ReflectionUtil156 /* !! */ )) break block30;
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-5393145308548252212L, (long)var2_2);
                                                            }
                                                            return null;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-5393145308548252212L, (long)var2_2);
                                                        }
                                                    }
                                                    RenderUtil08 = this;
                                                    ReflectionUtil156 /* !! */  = CollectionsKt.getOrNull(EnumHolder15.o(), Internal21.y(this.c.getInt(0)));
                                                }
                                                RenderUtil08.e = (EnumHolder15)ReflectionUtil156 /* !! */ ;
                                                Internal36 = this;
                                            }
                                            Internal36.c.clear();
                                        }
                                        Proxy = this;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (var2_2 < 0L || var8_5 != false) break block31;
                                                    if (Proxy.I != null) break block32;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-5393145308548252212L, (long)var2_2);
                                                }
                                                v10 = this;
                                                if (var8_5 != false) break block33;
                                            }
                                            catch (NumberFormatException v11) {
                                                throw ReflectionInterop.a("A", (Object)v11, (long)-5393145308548252212L, (long)var2_2);
                                            }
                                            if (var2_2 < 0L) break block34;
                                            if (v10.R(var6_4, var1Fixall)) break block35;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw ReflectionInterop.a("A", (Object)v12, (long)-5393145308548252212L, (long)var2_2);
                                        }
                                        return null;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw ReflectionInterop.a("A", (Object)v13, (long)-5393145308548252212L, (long)var2_2);
                                    }
                                }
                                this.I = Internal21.y(this.c.getInt(0));
                                v14 = this;
                            }
                            v15 = this.I;
                            Intrinsics.checkNotNull(v15);
                            v14.p = ByteBuffer.allocate(v15);
                            v10 = this;
                        }
                        v10.c.clear();
                    }
                    v16 = this.p;
                    Intrinsics.checkNotNull(v16);
                    var1Fixall.read(v16);
                    Proxy = this;
                }
                try {
                    try {
                        v17 = Proxy.p;
                        v18 = v17;
                        Intrinsics.checkNotNull(v17);
                        v19 = var8_5;
                        if (var2_2 > 0L) {
                            if (v19 != false) break block36;
                            if (!v18.hasRemaining()) break block37;
                        }
                        ** GOTO lbl105
                    }
                    catch (NumberFormatException v20) {
                        throw ReflectionInterop.a("A", (Object)v20, (long)-5393145308548252212L, (long)var2_2);
                    }
                    return null;
                }
                catch (NumberFormatException v21) {
                    throw ReflectionInterop.a("A", (Object)v21, (long)-5393145308548252212L, (long)var2_2);
                }
            }
            v18 = this.p;
        }
        try {
            try {
                v19 = var8_5;
lbl105:
                // WatermarkWidget sources

                if (v19 != false) ** GOTO lbl115
                v22 = v18;
                if (v18 == null) ** GOTO lbl115
            }
            catch (NumberFormatException v23) {
                throw ReflectionInterop.a("A", (Object)v23, (long)-5393145308548252212L, (long)var2_2);
            }
            v18 = v22.flip();
        }
        catch (NumberFormatException v24) {
            throw ReflectionInterop.a("A", (Object)v24, (long)-5393145308548252212L, (long)var2_2);
        }
lbl115:
        // 3 sources

        v25 = this.e;
        Intrinsics.checkNotNull((Object)v25);
        var10_6 = ReflectionUtil109.K();
        v26 = this.p;
        Intrinsics.checkNotNull(v26);
        v27 = Charsets.UTF_8.decode(v26).toString();
        Intrinsics.checkNotNullExpressionValue(v27, (String)SocketHelper.b("m", (int)12537, (long)(3920897478483321535L ^ var2_2)));
        var11_7 = v27;
        var12_8 = false;
        var10_6.getSerializersModule();
        var9_9 = new CatleanPacket(v25, var4_3, (PacketPayload)var10_6.decodeFromString(PacketPayload.j.Q(), var11_7));
        this.e = null;
        this.I = null;
        this.p = null;
        return var9_9;
    }

    private final boolean R(long l10, ReadableByteChannel readableByteChannel) {
        boolean bl2;
        block4: {
            block5: {
                l10 = d ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)5551761010669792911L, (long)l10);
                readableByteChannel.read(this.c);
                CallSite callSite2 = callSite;
                try {
                    try {
                        bl2 = this.c.hasRemaining();
                        if (callSite2 == false) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5615933293713704196L, (long)l10);
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5615933293713704196L, (long)l10);
                }
            }
            this.c.flip();
            bl2 = true;
        }
        return bl2;
    }

    private static final Unit g(SocketHelper p_2) {
        long l10 = d ^ 0x1115352EFFE5L;
        long l11 = l10 ^ 0x3AC83CEA95DFL;
        p_2.e(l11);
        return Unit.INSTANCE;
    }

    private static final boolean m(SocketHelper p_2, SelectionKey selectionKey) {
        boolean bl2;
        block4: {
            block5: {
                block7: {
                    t t10;
                    long l10;
                    int n10;
                    block6: {
                        long l11;
                        long l12 = l11 = d ^ 0x2A0DC3A63301L;
                        long l13 = l12 ^ 0x3F816F5D14C2L;
                        n10 = (int)(l13 >>> 32);
                        l10 = l13 << 32 >>> 32;
                        long l14 = l12 ^ 0x7CFC26F58790L;
                        boolean bl3 = true;
                        try {
                            bl2 = selectionKey.isReadable();
                            if (!bl3) break block4;
                            if (!bl2) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8480325978642218332L, (long)l11);
                        }
                        SocketChannel socketChannel = p_2.a;
                        long cfr_ignored_0 = 0x44C96C9F20CB5C0BL ^ l11;
                        Intrinsics.checkNotNullExpressionValue(socketChannel, "socket");
                        t t11 = p_2.D(socketChannel, l14);
                        try {
                            t10 = t11;
                            if (!bl3) break block6;
                            if (t10 == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8480325978642218332L, (long)l11);
                        }
                        t10 = t11;
                    }
                    t t12 = t10;
                    boolean bl4 = false;
                    ReflectionUtil27.P.I(t12, n10, l10);
                    return true;
                }
                return false;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean R(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    SocketHelper.d = KeyCombiner.a(5996837639241851337L, 8310751259409611737L, MethodHandles.lookup().lookupClass()).a(193072421926223L);
                    SocketHelper.k = new HashMap<K, V>(13);
                    var5 = SocketHelper.d ^ 87350740083473L;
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
                    var14_3 = new String[5];
                    var12_4 = 0;
                    var11_5 = "\u00a9\u009dr9\u00fc\u00e5\u00bc\u00957\u00d1\u009c\u00a6\u00a4\u009f\u00e8Z \u00e1-|\u00be2\u0099K\u00be\u00e0\u0097\u001f\u0004\u00d4i\u0018\u00a7NTL*\u00e214@L\u00ff\u00ae\u00f1{\u009b\u008220\u00fd\u00be\u0083\u00b1\u0011I\u001a\u00d7\b]5\u008c\u00a7\u00b5\u007fK\u001d\u00ed\u00c7~\u00bb\u00bf\u008e6\u0080\u00025.\u00d0z\u00a9E\u00c4Z\u00d2p\u009c\u00e9\u00b7\u00d8T\u00a6X\u00a2\u00fa\u00d7@\u00ee";
                    var13_6 = "\u00a9\u009dr9\u00fc\u00e5\u00bc\u00957\u00d1\u009c\u00a6\u00a4\u009f\u00e8Z \u00e1-|\u00be2\u0099K\u00be\u00e0\u0097\u001f\u0004\u00d4i\u0018\u00a7NTL*\u00e214@L\u00ff\u00ae\u00f1{\u009b\u008220\u00fd\u00be\u0083\u00b1\u0011I\u001a\u00d7\b]5\u008c\u00a7\u00b5\u007fK\u001d\u00ed\u00c7~\u00bb\u00bf\u008e6\u0080\u00025.\u00d0z\u00a9E\u00c4Z\u00d2p\u009c\u00e9\u00b7\u00d8T\u00a6X\u00a2\u00fa\u00d7@\u00ee".length();
                    var10_7 = 16;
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
                        var14_3[var12_4++] = SocketHelper.b(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00b9\u0090;&L\u00ces\u009f\u00a5\u0093oT\u00a9o\u00d3\u00fa\u0010\u00d9N\f\u001b3\u00ab\n\u00dc\u00e4V\u00fe3\u000fD\u0095\u0087";
                        var13_6 = "\u00b9\u0090;&L\u00ces\u009f\u00a5\u0093oT\u00a9o\u00d3\u00fa\u0010\u00d9N\f\u001b3\u00ab\n\u00dc\u00e4V\u00fe3\u000fD\u0095\u0087".length();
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
                        var14_3[var12_4++] = SocketHelper.b(var15_9).intern();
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
            SocketHelper.i = var14_3;
            SocketHelper.j = new String[5];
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
        var2_12 = 3224423429400801410L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        SocketHelper.m = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x26D6;
        if (j[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SocketHelper", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = i[n11].getBytes("ISO-8859-1");
            SocketHelper.j[n11] = SocketHelper.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return j[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SocketHelper.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SocketHelper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SocketHelper.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

