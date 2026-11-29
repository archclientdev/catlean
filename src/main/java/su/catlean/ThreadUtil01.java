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

import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil02;
import su.catlean.FileUtil;
import su.catlean.KeyCombiner;
import su.catlean.Internal23;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionInterop;

public final class ThreadUtil01
implements ArgumentType {
    @NotNull
    public static final Internal23 R;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    @NotNull
    public String o(byte a10, int a11, @NotNull StringReader reader, int a12) throws CommandSyntaxException {
        long l10 = ((long)a10 << 56 | (long)a11 << 32 >>> 8 | (long)a12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x6365952829D0L;
        Intrinsics.checkNotNullParameter(reader, (String)((Object)ThreadUtil01.a("c", (int)27290, (long)(0x439ADD45E2170AL ^ l10))));
        String string = reader.readString();
        try {
            Intrinsics.checkNotNull(string);
            if (!EntityUtil02.n.p(l11, string)) {
                throw new DynamicCommandExceptionType(ThreadUtil01::f).create((Object)string);
            }
        }
        catch (CommandSyntaxException commandSyntaxException) {
            throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)5467899235251521601L, (long)l10);
        }
        return string;
    }

    @NotNull
    public CompletableFuture listSuggestions(@NotNull CommandContext context, @NotNull SuggestionsBuilder builder) {
        long l10 = a ^ 0x5EB05265C58DL;
        long l11 = l10 ^ 0x345A4B6127F3L;
        long cfr_ignored_0 = 0x51FE450EB42278D2L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
        long cfr_ignoredFixall = 0x7ACD928D49421F19L ^ l10;
        Intrinsics.checkNotNullParameter(builder, "builder");
        CompletableFuture completableFuture = CommandSource.suggestMatching((Iterable)FileUtil.S.L().j(l11), (SuggestionsBuilder)builder);
        long cfr_ignored_2 = 0x7B879C30CB5109E6L ^ l10;
        Intrinsics.checkNotNullExpressionValue(completableFuture, "suggest(...)");
        return completableFuture;
    }

    @NotNull
    public List C(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x762717CC927BL;
        List list = FileUtil.S.L().j(l11).stream().limit(e).toList();
        Intrinsics.checkNotNullExpressionValue(list, (String)((Object)ThreadUtil01.a("c", (int)26901, (long)(0x50D926888BD588DEL ^ l10))));
        return list;
    }

    private static final Message f(Object object) {
        long l10 = a ^ 0x3C5477EF7D4DL;
        long l11 = l10 ^ 0x3D04AB336A5L;
        long cfr_ignored_0 = 0x6ECAE9D64624F1DEL ^ l10;
        Object[] objectArray = new Object[1];
        Intrinsics.checkNotNull(object);
        objectArray[0] = object;
        return (Message)Text.literal((String)ReflectionUtil99.s.G("commands.friend.not-exist", l11, objectArray));
    }

    public Object parse(StringReader p02) {
        long l10 = a ^ 0x3568A71845CL;
        long l11 = l10 ^ 0x26E1B363CE3FL;
        int n10 = (int)(l11 >>> 56);
        int n11 = (int)(l11 << 8 >>> 32);
        int n12 = (int)(l11 << 40 >>> 40);
        return this.o((byte)n10, n11, p02, n12);
    }

    public Collection getExamples() {
        long l10 = a ^ 0x4350DE74578DL;
        long l11 = l10 ^ 0x75C7E24D81B1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.C(n10, n11, (char)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ThreadUtil01.a = KeyCombiner.a(7478801731193661256L, 2952463092369954833L, MethodHandles.lookup().lookupClass()).a(118180615424430L);
                    ThreadUtil01.d = new HashMap<K, V>(13);
                    var5 = ThreadUtil01.a ^ 89292999670392L;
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
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "\u00bd\"&\u0090\u00b4`[M\u0098\u00c8\u00d5C\u0098\u0099|\u00ff\u00a0\u00d4\u00ec\u008e\u00caH\u00d5\u0080oe\u00e8.)\u00d8\u00b6\u00d0 \u00f5Sa\u00f2yH\u0084'\u00b4\u00ac\u00d8\u00c9z\u000b7\u0081\u00e8\u0098G\u0097\u007f\u00e7(&7N%\u00a2\u00e2\u00ee\u00bb\u0004\u0010\u00bc\u0083\u00e4S_\u009e,\u00fdS\u0014{\u00a7\u00e5\u00ba\u00f7\u00930\u0088o^\u00a6_~\u00c3\u008a/3\u00bd<=\u00a77\b_I\u00ae\u00c5\u00c9\u00c91\u0097\"\u00b8\u0089B\u00f2#\u00c0>\u00aeh\u00f1\u00c1\u00eem\u00939\u00a3\u00fa\u000e\u00d4n\u0085\u008c\u00f0";
                    var13_6 = "\u00bd\"&\u0090\u00b4`[M\u0098\u00c8\u00d5C\u0098\u0099|\u00ff\u00a0\u00d4\u00ec\u008e\u00caH\u00d5\u0080oe\u00e8.)\u00d8\u00b6\u00d0 \u00f5Sa\u00f2yH\u0084'\u00b4\u00ac\u00d8\u00c9z\u000b7\u0081\u00e8\u0098G\u0097\u007f\u00e7(&7N%\u00a2\u00e2\u00ee\u00bb\u0004\u0010\u00bc\u0083\u00e4S_\u009e,\u00fdS\u0014{\u00a7\u00e5\u00ba\u00f7\u00930\u0088o^\u00a6_~\u00c3\u008a/3\u00bd<=\u00a77\b_I\u00ae\u00c5\u00c9\u00c91\u0097\"\u00b8\u0089B\u00f2#\u00c0>\u00aeh\u00f1\u00c1\u00eem\u00939\u00a3\u00fa\u000e\u00d4n\u0085\u008c\u00f0".length();
                    var10_7 = 32;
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
                        var14_3[var12_4++] = ThreadUtil01.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00c3[9p\u00d4\u00c5\u00c7vG\u00c1\u00e4\u00ad\u00ecye)\u0010\u00db\u0016\u00f7\u001a\u009b\u00f3t\u00ab\u00c6\u0007\u009a\u0096O/S\u0093";
                        var13_6 = "\u00c3[9p\u00d4\u00c5\u00c7vG\u00c1\u00e4\u00ad\u00ecye)\u0010\u00db\u0016\u00f7\u001a\u009b\u00f3t\u00ab\u00c6\u0007\u009a\u0096O/S\u0093".length();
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
                        var14_3[var12_4++] = ThreadUtil01.a(var15_9).intern();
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
            ThreadUtil01.b = var14_3;
            ThreadUtil01.c = new String[6];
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
        var2_12 = -3138630125695605285L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ThreadUtil01.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ThreadUtil01.R = new Internal23(null);
    }

    private static CommandSyntaxException a(CommandSyntaxException commandSyntaxException) {
        return commandSyntaxException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x37F6;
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
                throw new RuntimeException("su/catlean/ThreadUtil01", exception);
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
            ThreadUtil01.c[n11] = ThreadUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ThreadUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ThreadUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ThreadUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

