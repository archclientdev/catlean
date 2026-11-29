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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.Internal02;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionInterop;
import su.catlean.ConfigParser;

public final class LambdaFn13
implements ArgumentType {
    @NotNull
    public static final Internal02 I;
    @NotNull
    private static final Collection X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @NotNull
    public ModuleBase w(long a10, @NotNull StringReader reader) throws CommandSyntaxException {
        ModuleBase k92;
        block5: {
            block4: {
                long l10 = (a10 = a ^ a10) ^ 0x2B5A01C28457L;
                CallSite callSite = ReflectionInterop.a("A", (long)-8582136628240666547L, (long)a10);
                Intrinsics.checkNotNullParameter(reader, (String)((Object)LambdaFn13.a("c", (int)21394, (long)(0x60756067424DC449L ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        if (callSite2 != false) break block4;
                        String string = reader.readString();
                        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)LambdaFn13.a("c", (int)21148, (long)(0x2206470E1ECA4541L ^ a10))));
                        k92 = ConfigParser.w.k(l10, string);
                        if (k92 != null) break block5;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)-8618360404653907290L, (long)a10);
                    }
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)-8618360404653907290L, (long)a10);
                }
            }
            throw new DynamicCommandExceptionType(LambdaFn13::s).create((Object)reader.readString());
        }
        return k92;
    }

    @NotNull
    public CompletableFuture listSuggestions(@NotNull CommandContext context, @NotNull SuggestionsBuilder builder) {
        long l10 = a ^ 0x394E89297C62L;
        long cfr_ignored_0 = 0x482FD214EDCF5E84L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, (String)((Object)LambdaFn13.a("c", (int)8099, (long)(0x62F4596EE706CFA2L ^ l10))));
        CompletableFuture completableFuture = CommandSource.suggestMatching(ConfigParser.w.r().stream().map(arg_0 -> LambdaFn13.z(LambdaFn13::f, arg_0)), (SuggestionsBuilder)builder);
        long cfr_ignoredFixall = 0x11CC6448AF54A11CL ^ l10;
        Intrinsics.checkNotNullExpressionValue(completableFuture, "suggest(...)");
        return completableFuture;
    }

    @NotNull
    public Collection getExamples() {
        return X;
    }

    private static final Message s(Object object) {
        long l10 = a ^ 0x3D3427FE5CDAL;
        long l11 = l10 ^ 0x75991A4A8333L;
        long cfr_ignored_0 = 0x4003DF3532CF51CDL ^ l10;
        Object[] objectArray = new Object[1];
        Intrinsics.checkNotNull(object);
        objectArray[0] = object;
        return (Message)Text.literal((String)ReflectionUtil99.s.G("commands.bind.not-exist", l11, objectArray));
    }

    private static final String f(ModuleBase k92) {
        return k92.D();
    }

    private static final String z(Function1 function1, Object object) {
        return (String)function1.invoke(object);
    }

    private static final String l(ModuleBase k92) {
        return k92.D();
    }

    private static final String W(Function1 function1, Object object) {
        return (String)function1.invoke(object);
    }

    public Object parse(StringReader p02) {
        long l10 = a ^ 0x55C291C467DCL;
        long l11 = l10 ^ 0x6BA0F204EE5BL;
        return this.w(l11, p02);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn13.a = KeyCombiner.a(6080453924961719505L, 3570344266610385674L, MethodHandles.lookup().lookupClass()).a(209634789260994L);
                    var16 = LambdaFn13.a ^ 105417964310844L;
                    LambdaFn13.d = new HashMap<K, V>(13);
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var16 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var16 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[7];
                    var12_4 = 0;
                    var11_5 = "\u0089-\u0093I\u00c9P\u00f0\b$\u00d0\u00b3l\u00fb\u00cc\u0006f\u0018\u0019\u00b6\u0082\u0093B\u00ef\u00001\u0002\u0012\u00bc\u00f1,>\u0018\u00ba\u00ea\u00d4\u008c[\u0005\b\\>\u0010\u00deg\u008d\u00d2la\u00bcZ~\u001f~\u00aa\u00c4\u0019\u00ae\u009a('\u00b24\u0093\u00f2\u0016t\u00ff\u00d2>\u00d3\u00eb\u00b5\u0098A\u0080e\u00e6&6B\\\u00bb\u00cb\u00f2\u00b3d\u0083/0\u00e6\u0099\u00ac\u00b0\u00df7WM)[ \u00a2+,.\u00c2\u00db\u0094\u00bd\u00a5\u00b5\u00f6*\u008e\u009c(\u0003<\u0095\u00c5f\u00da\u00c4\u0083XA\u00dd\u00b1\u00b2\u0098\u00f63t";
                    var13_6 = "\u0089-\u0093I\u00c9P\u00f0\b$\u00d0\u00b3l\u00fb\u00cc\u0006f\u0018\u0019\u00b6\u0082\u0093B\u00ef\u00001\u0002\u0012\u00bc\u00f1,>\u0018\u00ba\u00ea\u00d4\u008c[\u0005\b\\>\u0010\u00deg\u008d\u00d2la\u00bcZ~\u001f~\u00aa\u00c4\u0019\u00ae\u009a('\u00b24\u0093\u00f2\u0016t\u00ff\u00d2>\u00d3\u00eb\u00b5\u0098A\u0080e\u00e6&6B\\\u00bb\u00cb\u00f2\u00b3d\u0083/0\u00e6\u0099\u00ac\u00b0\u00df7WM)[ \u00a2+,.\u00c2\u00db\u0094\u00bd\u00a5\u00b5\u00f6*\u008e\u009c(\u0003<\u0095\u00c5f\u00da\u00c4\u0083XA\u00dd\u00b1\u00b2\u0098\u00f63t".length();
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
                        var14_3[var12_4++] = LambdaFn13.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00c3c\u00ea\u00db\u00da\u00c6\u00c8\u00b3\fM\u0099\u0092M0Ky \u000b[5\u00ba\u00d2\u00d3\u00c2\u00bcq\u008b\n&a5\u00c2+\u00b1I\u00aeY[\u00fc\u00a5\u00a8\u0089\b,\u00d6\u008f\u00c0m7";
                        var13_6 = "\u00c3c\u00ea\u00db\u00da\u00c6\u00c8\u00b3\fM\u0099\u0092M0Ky \u000b[5\u00ba\u00d2\u00d3\u00c2\u00bcq\u008b\n&a5\u00c2+\u00b1I\u00aeY[\u00fc\u00a5\u00a8\u0089\b,\u00d6\u008f\u00c0m7".length();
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
                        var14_3[var12_4++] = LambdaFn13.a(var15_9).intern();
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
            LambdaFn13.b = var14_3;
            LambdaFn13.c = new String[7];
            var2_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var16 >>> 56);
            for (var3_11 = 1; var3_11 < 8; ++var3_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var3_11] = (byte)(var16 << var3_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var4_13 = 2820869623055931538L;
        var6_14 = var2_10.doFinal(new byte[]{(byte)(var4_13 >>> 56), (byte)(var4_13 >>> 48), (byte)(var4_13 >>> 40), (byte)(var4_13 >>> 32), (byte)(var4_13 >>> 24), (byte)(var4_13 >>> 16), (byte)(var4_13 >>> 8), (byte)var4_13});
        ** while (true)
        var0_12 = ((long)var6_14[0] & 255L) << 56 | ((long)var6_14[1] & 255L) << 48 | ((long)var6_14[WatermarkWidget] & 255L) << 40 | ((long)var6_14[3] & 255L) << 32 | ((long)var6_14[4] & 255L) << 24 | ((long)var6_14[5] & 255L) << 16 | ((long)var6_14[6] & 255L) << 8 | (long)var6_14[7] & 255L;
        LambdaFn13.I = new Internal02(null);
        var18_15 = ConfigParser.w.r().stream().map((Function<Object, String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, W(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Ljava/lang/String;)((Function1<ModuleBase, String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, l(su.catlean.ModuleBase ), (Lsu/catlean/ModuleBase;)Ljava/lang/String;)())).limit(var0_12).toList();
        Intrinsics.checkNotNullExpressionValue(var18_15, (String)LambdaFn13.a("c", (int)6923, (long)(3407577119046395479L ^ var16)));
        LambdaFn13.X = var18_15;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1E5E;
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
                throw new RuntimeException("su/catlean/LambdaFn13", exception);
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
            LambdaFn13.c[n11] = LambdaFn13.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn13.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn13.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

