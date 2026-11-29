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

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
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
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil75;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public abstract class ReflectionUtil05 {
    @NotNull
    private final String F;
    @NotNull
    private final String y;
    private static String[] n;
    private static final long b;
    private static final String[] d;
    private static final String[] f;
    private static final Map h;

    public ReflectionUtil05(@NotNull String name, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x4FAFE5E24183L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil05.a("a", (int)12502, (long)(0x35FFD198BD3AFFE5L ^ a10))));
        this.F = name;
        this.y = ReflectionUtil99.s.G((String)((Object)ReflectionUtil05.a("a", (int)21532, (long)(0x45CF3E4BCDAD1B28L ^ a10))) + this.F, l10, new Object[0]);
    }

    @NotNull
    public final String h() {
        return this.F;
    }

    public abstract void T(long var1, @NotNull LiteralArgumentBuilder var3);

    public final void k(long a10, @NotNull CommandDispatcher dispatcher) {
        long l10 = (a10 = b ^ a10) ^ 0x2712DDD58C2BL;
        Intrinsics.checkNotNullParameter(dispatcher, (String)((Object)ReflectionUtil05.a("a", (int)554, (long)(0x1156DC2C71AC0E1EL ^ a10))));
        LiteralArgumentBuilder literalArgumentBuilder = LiteralArgumentBuilder.literal((String)this.F);
        Intrinsics.checkNotNull(literalArgumentBuilder);
        this.T(l10, literalArgumentBuilder);
        dispatcher.register(literalArgumentBuilder);
    }

    @NotNull
    public final RequiredArgumentBuilder k(@NotNull String name, int a10, char a11, @NotNull ArgumentType type, short a12) {
        RequiredArgumentBuilder requiredArgumentBuilder;
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        CallSite callSite = ReflectionInterop.a("A", (long)-3354448963281256581L, (long)l10);
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil05.a("a", (int)20354, (long)(0x5B995F9AF717FCC3L ^ l10))));
        Intrinsics.checkNotNullParameter(type, (String)((Object)ReflectionUtil05.a("a", (int)20971, (long)(0x3E15D791C5F462ABL ^ l10))));
        CallSite callSite2 = callSite;
        try {
            RequiredArgumentBuilder requiredArgumentBuilder2 = RequiredArgumentBuilder.argument((String)name, (ArgumentType)type);
            requiredArgumentBuilder = requiredArgumentBuilder2;
            Intrinsics.checkNotNullExpressionValue(requiredArgumentBuilder2, (String)((Object)ReflectionUtil05.a("a", (int)2219, (long)(0x3FAF469E3A803BE7L ^ l10))));
            if (ReflectionInterop.a("A", (long)-3317580206591716193L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-3357340143722372775L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return requiredArgumentBuilder;
    }

    @NotNull
    public final LiteralArgumentBuilder t(long a10, @NotNull String name) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil05.a("a", (int)20354, (long)(0x5B99684CB532153DL ^ a10))));
        LiteralArgumentBuilder literalArgumentBuilder = LiteralArgumentBuilder.literal((String)name);
        Intrinsics.checkNotNullExpressionValue(literalArgumentBuilder, (String)((Object)ReflectionUtil05.a("a", (int)811, (long)(0xABCE50249715997L ^ a10))));
        return literalArgumentBuilder;
    }

    public final void O(@NotNull String msg, long a10) {
        long l10 = a10 = b ^ a10;
        long l11 = l10 ^ 0x138E14EAD191L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x6F9E96E7225CL;
        int n13 = (int)(l12 >>> 32);
        int n14 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(msg, (String)((Object)ReflectionUtil05.a("a", (int)8294, (long)(0x43F7C9F0CEE33B3L ^ a10))));
        this.n(n10, ReflectionUtil75.W(n13, n14, msg), n11, (char)n12);
    }

    public final void n(int a10, @NotNull Text msg, int a11, char a12) {
        block9: {
            MinecraftClient minecraftClient;
            MutableText mutableText;
            block6: {
                short s10;
                int n10;
                int n11;
                block7: {
                    int n12;
                    block8: {
                        long l10;
                        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
                        long l12 = l11 ^ 0x53A8ECDFC1C4L;
                        long l13 = l11 ^ 0x40D019CE5F07L;
                        long l14 = l11 ^ 0x624293332FD4L;
                        n12 = (int)(l14 >>> 48);
                        n11 = (int)(l14 << 16 >>> 48);
                        n10 = (int)(l14 << 32 >>> 32);
                        long l15 = l11 ^ 0x6A1798C5AD97L;
                        int n13 = (int)(l15 >>> 32);
                        int n14 = (int)(l15 << 32 >>> 48);
                        int n15 = (int)(l15 << 48 >>> 48);
                        long l16 = l11 ^ 0x7CC6E25FD3F6L;
                        Intrinsics.checkNotNullParameter(msg, (String)((Object)ReflectionUtil05.a("a", (int)9643, (long)(0x37CBF2ABAA651BC2L ^ l10))));
                        mutableText = ReflectionUtil75.Q(l16, ReflectionUtil75.e(n13, ReflectionUtil75.f(l12), (short)n14, ">", (char)n15), " ");
                        CallSite callSite = ReflectionInterop.a("A", (long)6655692515912577620L, (long)l10);
                        mutableText.append(msg);
                        CallSite callSite2 = callSite;
                        try {
                            try {
                                try {
                                    minecraftClient = Mc.H((short)n12, (short)n11, n10);
                                    if (callSite2 == null) break block6;
                                    s10 = minecraftClient.isOnThread();
                                    if (a10 < 0) break block7;
                                    if (s10 == false) break block8;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                Mc.f(l13).sendMessage((Text)mutableText, false);
                                if (callSite2 != null) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            ReflectionInterop.a("A", (Object)new int[1], (long)6638792361750011802L, (long)l10);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    s10 = (short)n12;
                }
                minecraftClient = Mc.H(s10, (short)n11, n10);
            }
            minecraftClient.executeSync(() -> ReflectionUtil05.G(mutableText));
        }
    }

    private static final void G(MutableText mutableText) {
        long l10 = b ^ 0x647BF379A748L;
        long l11 = l10 ^ 0x787FB717D96EL;
        Mc.f(l11).sendMessage((Text)mutableText, false);
    }

    public static void B(String[] stringArray) {
        n = stringArray;
    }

    public static String[] C() {
        return n;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil05.b = KeyCombiner.a(3648848425474150401L, 7784880821278546741L, MethodHandles.lookup().lookupClass()).a(99680400898470L);
                var9 = ReflectionUtil05.b ^ 396933257800L;
                ReflectionUtil05.h = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (Object)new String[5], (long)-6400082354903935201L, (long)var9);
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
                var7_3 = new String[9];
                var5_4 = 0;
                var4_5 = "\u000b*\u00f8\u0019\u00da\u00eb\u00f0 K\u0007a6\u00c16\u008f\u0099\u00ad|%\tH{\u00f6\u00e8Bp_\u00e8t?d\u0010wW\u00c1\u0013\u00fd\u009e\u00ba\u00b4 N\u00cef\u0012M6gg\u00a1\u00b6\u00f4\u00a8nt\u00cf%/<l\u00dc\u0012\u00f4\u00f66/Z\u001e\u00ef_\"D\u0004\u0010m\u00a2V\u00a3\u0089\u00fc\u001c\u0098z\u00ad\u000e\u00f2\u00e2m\u0001=\u00107/\u0082\u0086\u0087\u00db+v8\u001aZ{Q\u00eb\u00ac\u0088\u0010Q\u00e1\u0093\rU\u00da\n:\u008cT\u0019Fs\u009f1(\u00107\u0001\u0098\u00de\u0095\u0014\u00bd\u00e9\u008b\u00eb:\u00d6\n\u00fc\u00bb9 \u0084k\u00e2\u00c3~b9P(Qp=3\u00c7E\u0099\u00d3p\u00e2\u0081(\u001d\\3\u00a0\u00b3\u0099\u00e4IyvU";
                var6_6 = "\u000b*\u00f8\u0019\u00da\u00eb\u00f0 K\u0007a6\u00c16\u008f\u0099\u00ad|%\tH{\u00f6\u00e8Bp_\u00e8t?d\u0010wW\u00c1\u0013\u00fd\u009e\u00ba\u00b4 N\u00cef\u0012M6gg\u00a1\u00b6\u00f4\u00a8nt\u00cf%/<l\u00dc\u0012\u00f4\u00f66/Z\u001e\u00ef_\"D\u0004\u0010m\u00a2V\u00a3\u0089\u00fc\u001c\u0098z\u00ad\u000e\u00f2\u00e2m\u0001=\u00107/\u0082\u0086\u0087\u00db+v8\u001aZ{Q\u00eb\u00ac\u0088\u0010Q\u00e1\u0093\rU\u00da\n:\u008cT\u0019Fs\u009f1(\u00107\u0001\u0098\u00de\u0095\u0014\u00bd\u00e9\u008b\u00eb:\u00d6\n\u00fc\u00bb9 \u0084k\u00e2\u00c3~b9P(Qp=3\u00c7E\u0099\u00d3p\u00e2\u0081(\u001d\\3\u00a0\u00b3\u0099\u00e4IyvU".length();
                var3_7 = 40;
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
                    var7_3[var5_4++] = ReflectionUtil05.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u001c\u0015\u009b\u00fa\u00b5O\u00c7\u00c796T\u00b5=\u00fa9\u00d1 j\u00ca\u00d8_\u00d8\u00e8\u00dc\u00f6}g\u00c7F\u00ba\u00de\u0000\u00e37\u00ca\u00e2/\u0006\u00f6\u00dc\u00ef\u00d9w\u00c5\u00f8\u0084\u00a2\u001f\u00aa";
                    var6_6 = "\u001c\u0015\u009b\u00fa\u00b5O\u00c7\u00c796T\u00b5=\u00fa9\u00d1 j\u00ca\u00d8_\u00d8\u00e8\u00dc\u00f6}g\u00c7F\u00ba\u00de\u0000\u00e37\u00ca\u00e2/\u0006\u00f6\u00dc\u00ef\u00d9w\u00c5\u00f8\u0084\u00a2\u001f\u00aa".length();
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
                    var7_3[var5_4++] = ReflectionUtil05.a(var8_9).intern();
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
        ReflectionUtil05.d = var7_3;
        ReflectionUtil05.f = new String[9];
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6366;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil05", exception);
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
            ReflectionUtil05.f[n11] = ReflectionUtil05.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil05.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil05.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

