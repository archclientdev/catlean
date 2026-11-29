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

import com.google.common.collect.Lists;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.PostTickEvent;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.LambdaFn11;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.IClientService;

public final class HDhNpc
implements IClientService {
    @NotNull
    public static final HDhNpc Z;
    @NotNull
    private static AtomicBoolean f;
    @NotNull
    private static ExecutorService u;
    @NotNull
    private static List l;
    private static String U;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private HDhNpc() {
    }

    @NotNull
    public final AtomicBoolean O() {
        return f;
    }

    public final void Y(long a10, @NotNull AtomicBoolean atomicBoolean) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(atomicBoolean, (String)((Object)HDhNpc.a("k", (int)26133, (long)(0x96AE250071FCFA3L ^ a10))));
        f = atomicBoolean;
    }

    @NotNull
    public final ExecutorService d() {
        return u;
    }

    public final void u(long a10, @NotNull ExecutorService executorService) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(executorService, (String)((Object)HDhNpc.a("k", (int)27470, (long)(0x3E9105541B34B96DL ^ a10))));
        u = executorService;
    }

    @NotNull
    public final List x() {
        return l;
    }

    public final void m(@NotNull List list, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)HDhNpc.a("k", (int)27470, (long)(0x3E91090618462C1FL ^ a10))));
        l = list;
    }

    @Flow(priority=20)
    private final void Q(TickEvent tickEvent) {
        f.set(true);
    }

    @Flow(priority=-20)
    private final void l(PostTickEvent postTickEvent) {
        f.set(false);
    }

    public final boolean q(long l10, int n10) {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ a;
                    long l12 = l11 ^ 0x2914645A02E8L;
                    int n11 = (int)(l12 >>> 48);
                    int n12 = (int)(l12 << 16 >>> 48);
                    int n13 = (int)(l12 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)8164100928459174285L, (long)l11);
                    try {
                        try {
                            try {
                                bl2 = Mc.H((short)n11, (short)n12, n13).isOnThread();
                                if (callSite == null) break block6;
                                if (bl2) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = f.get();
                            if (callSite == null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block6;
            }
            bl2 = false;
        }
        return bl2;
    }

    @Flow(priority=20)
    public final void G(@NotNull PlayerUpdateEvent e10) {
        long l10 = a ^ 0x4A2D1206DD91L;
        long l11 = l10 ^ 0x73784A554862L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(e10, "e");
        ArrayList arrayList = Lists.newArrayList((Iterable)Mc.i((char)n10, n11, (short)n12).getPlayers());
        long cfr_ignored_0 = 0x67E56DCCCCF78CL ^ l10;
        Intrinsics.checkNotNullExpressionValue(arrayList, "newArrayList(...)");
        l = arrayList;
    }

    public final void I(int delay, @NotNull Function0 runnable, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(runnable, (String)((Object)HDhNpc.a("k", (int)24269, (long)(0x709A9CCC33E9023BL ^ a10))));
        boolean bl2 = false;
        this.d().execute(new LambdaFn11(delay, runnable));
    }

    public static void U(HDhNpc u12, int n10, Function0 function0, int n11, long l10, Object object) {
        int n12;
        CallSite callSite;
        block5: {
            block6: {
                l10 = a ^ l10;
                callSite = ReflectionInterop.a("A", (long)-4794646004286538316L, (long)l10);
                try {
                    n12 = n11 & 1;
                    if (callSite == null) break block5;
                    if (n12 == 0) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 0;
            }
            Intrinsics.checkNotNullParameter(function0, (String)((Object)HDhNpc.a("k", (int)19030, (long)(0x37A26077F7A5A244L ^ l10))));
            n12 = 0;
        }
        n11 = n12;
        try {
            u12.d().execute(new LambdaFn11(n10, function0));
            if (l10 > 0L && callSite == null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-4817521763963797857L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                HDhNpc.a = KeyCombiner.a(3950228142087856728L, 6851459868329042448L, MethodHandles.lookup().lookupClass()).a(51117684542891L);
                var9 = HDhNpc.a ^ 139448187392780L;
                HDhNpc.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", "HDhNpc", (long)4620331409202076092L, (long)var9);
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
                var7_3 = new String[6];
                var5_4 = 0;
                var4_5 = "\u0090\u00ba\u00f8\u0091\u0018ou$\u00f4*\u009c\u0002\u00c2Ew3H\u0012\u0088\u00b0%\u00aa\u001e\u0080$\u0005\u0089\u00c0\u00a3`\u00afe8NA\u0002\u00ae\u00bf\u008c\u00b4k\u0015\u00eb\u00b6\u0096\u0002\u0001\u00d5\u00a9D\u0093\u00ef\u00f3\u0010\u0083\u0018\u00cf\u00d9\u0019\u00f6\u00cc\u008eF\u0090m\u00b6\u00c7\u00f5<\u00fb\u0083\u0006\u00a6\u00c3\u00d1\u00a9\u0011a\u0099\f\u00e2\u00d6\u009eu\u00d0w\u009a\u00fc\u00ae J\u00c7\u0018\u00b3\u00a6((\u0085\b\u00b6g\u00ea\u00e5\u0014\u00be|R\u0003&\u001f\u00a2\u00d3\u00edjv\u00d8P\u00d0\u00eaZ\u00be\u0092 \u00c8\u0003F\u00c2\u0010\u00efl\u00bc\u0089\u009b\u0006\u008a\u00fb\u00c1\u00ea\u0002\u0083\u00f3\fb\u0017\u00d6&\u00a7\u00e6\u00a4\u00ef,\u00ae\u00b5\u00bf\u00e3";
                var6_6 = "\u0090\u00ba\u00f8\u0091\u0018ou$\u00f4*\u009c\u0002\u00c2Ew3H\u0012\u0088\u00b0%\u00aa\u001e\u0080$\u0005\u0089\u00c0\u00a3`\u00afe8NA\u0002\u00ae\u00bf\u008c\u00b4k\u0015\u00eb\u00b6\u0096\u0002\u0001\u00d5\u00a9D\u0093\u00ef\u00f3\u0010\u0083\u0018\u00cf\u00d9\u0019\u00f6\u00cc\u008eF\u0090m\u00b6\u00c7\u00f5<\u00fb\u0083\u0006\u00a6\u00c3\u00d1\u00a9\u0011a\u0099\f\u00e2\u00d6\u009eu\u00d0w\u009a\u00fc\u00ae J\u00c7\u0018\u00b3\u00a6((\u0085\b\u00b6g\u00ea\u00e5\u0014\u00be|R\u0003&\u001f\u00a2\u00d3\u00edjv\u00d8P\u00d0\u00eaZ\u00be\u0092 \u00c8\u0003F\u00c2\u0010\u00efl\u00bc\u0089\u009b\u0006\u008a\u00fb\u00c1\u00ea\u0002\u0083\u00f3\fb\u0017\u00d6&\u00a7\u00e6\u00a4\u00ef,\u00ae\u00b5\u00bf\u00e3".length();
                var3_7 = 16;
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
                    var7_3[var5_4++] = HDhNpc.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00cf\u00cd\u009aY\u00b1\u00d0g\u007f)\n9k<\u0084\u00a6\t\u008c\u00b8\u0089\u008cj\u00ffb\u00e8f\u00e81\u00c3K\u00d2\u0086\u00eb\f\u00f6@\u00e1\u00e8.\u00aa\u0001*oO\u0084\u00ed\u00ecG\u0011\u0010\u00f2\u009c\u00b9\u0011\u009f\u0003\u00c2\u00b0\u0017x\u00bd\u00df\u00ec\u00d6$\u00dd";
                    var6_6 = "\u00cf\u00cd\u009aY\u00b1\u00d0g\u007f)\n9k<\u0084\u00a6\t\u008c\u00b8\u0089\u008cj\u00ffb\u00e8f\u00e81\u00c3K\u00d2\u0086\u00eb\f\u00f6@\u00e1\u00e8.\u00aa\u0001*oO\u0084\u00ed\u00ecG\u0011\u0010\u00f2\u009c\u00b9\u0011\u009f\u0003\u00c2\u00b0\u0017x\u00bd\u00df\u00ec\u00d6$\u00dd".length();
                    var3_7 = 48;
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
                    var7_3[var5_4++] = HDhNpc.a(var8_9).intern();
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
        HDhNpc.b = var7_3;
        HDhNpc.c = new String[6];
        HDhNpc.Z = new HDhNpc();
        HDhNpc.f = new AtomicBoolean(false);
        ReflectionUtil157 = Executors.newVirtualThreadPerTaskExecutor();
        3579937944902788057L ^ var9;
        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "newVirtualThreadPerTaskExecutor(...)");
        HDhNpc.u = ReflectionUtil157;
        HDhNpc.l = CollectionsKt.emptyList();
    }

    public static void F(String string) {
        U = string;
    }

    public static String p() {
        return U;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5419;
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
                throw new RuntimeException("su/catlean/HDhNpc", exception);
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
            HDhNpc.c[n11] = HDhNpc.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HDhNpc.a(n10, l10);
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
            throw new RuntimeException("su/catlean/HDhNpc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HDhNpc.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

