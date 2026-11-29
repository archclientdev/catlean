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

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.command.CommandSource;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil168;

public final class LambdaFn27
implements ArgumentType {
    @NotNull
    public static final ReflectionUtil168 X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    @NotNull
    public String O(char a10, long a11, @NotNull StringReader reader) throws CommandSyntaxException {
        PlayerListEntry playerListEntry;
        long l10;
        block4: {
            PlayerListEntry playerListEntry2;
            block5: {
                l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
                long l11 = l10 ^ 0x1EA112CD00FCL;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 48);
                int n12 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)8305855687929252847L, (long)l10);
                Intrinsics.checkNotNullParameter(reader, (String)((Object)LambdaFn27.a("y", (int)3532, (long)(0x6D2E4301FB63F964L ^ l10))));
                CallSite callSite2 = callSite;
                String string = reader.readString();
                ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler();
                Intrinsics.checkNotNull(clientPlayNetworkHandler);
                playerListEntry2 = clientPlayNetworkHandler.getPlayerList().stream().filter(arg_0 -> LambdaFn27.p(arg_0 -> LambdaFn27.U(string, arg_0), arg_0)).findFirst().orElse(null);
                try {
                    try {
                        playerListEntry = playerListEntry2;
                        if (callSite2 != false) break block4;
                        if (playerListEntry != null) break block5;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)8308796782278245672L, (long)l10);
                    }
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)8308796782278245672L, (long)l10);
                }
            }
            playerListEntry = playerListEntry2;
        }
        String string = playerListEntry.getProfile().name();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)LambdaFn27.a("y", (int)24831, (long)(0x15AA22651BD89454L ^ l10))));
        return string;
    }

    @NotNull
    public CompletableFuture listSuggestions(@NotNull CommandContext context, @NotNull SuggestionsBuilder builder) {
        long l10 = a ^ 0x5CECF12B8FAEL;
        long l11 = l10 ^ 0x360FB7BB5B07L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x1D7FC86074879A2FL ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
        long cfr_ignoredFixall = 0x54F1364A130226A6L ^ l10;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler();
        Intrinsics.checkNotNull(clientPlayNetworkHandler);
        CompletableFuture completableFuture = CommandSource.suggestMatching(clientPlayNetworkHandler.getPlayerList().stream().map(arg_0 -> LambdaFn27.b(x::i, arg_0)), (SuggestionsBuilder)builder);
        long cfr_ignored_2 = 0x54193E7B3BE4FD76L ^ l10;
        Intrinsics.checkNotNullExpressionValue(completableFuture, "suggest(...)");
        return completableFuture;
    }

    @NotNull
    public List T(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ a;
        long l12 = l11 ^ 0x3B816B013FBFL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler();
        Intrinsics.checkNotNull(clientPlayNetworkHandler);
        List<String> list = clientPlayNetworkHandler.getPlayerList().stream().map(arg_0 -> LambdaFn27.M(x::Y, arg_0)).limit(e).toList();
        Intrinsics.checkNotNullExpressionValue(list, (String)((Object)LambdaFn27.a("y", (int)13333, (long)(0x6AC2C54B4B627FFCL ^ l11))));
        return list;
    }

    private static final boolean U(String string, PlayerListEntry playerListEntry) {
        return Intrinsics.areEqual(string, playerListEntry.getProfile().name());
    }

    private static final boolean p(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final String i(PlayerListEntry playerListEntry) {
        return playerListEntry.getProfile().name();
    }

    private static final String b(Function1 function1, Object object) {
        return (String)function1.invoke(object);
    }

    private static final String Y(PlayerListEntry playerListEntry) {
        return playerListEntry.getProfile().name();
    }

    private static final String M(Function1 function1, Object object) {
        return (String)function1.invoke(object);
    }

    public Object parse(StringReader p02) {
        long l10 = a ^ 0x727FD840A0CCL;
        long l11 = l10 ^ 0x3F94BAF6D2E9L;
        int n10 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        return this.O((char)n10, l12, p02);
    }

    public Collection getExamples() {
        long l10 = a ^ 0x38375D5312ECL;
        long l11 = l10 ^ 0x50FC46295F8AL;
        int n10 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        return this.T((byte)n10, l12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    x.a = KeyCombiner.a(7943805172829858761L, 8518266309136423394L, MethodHandles.lookup().lookupClass()).a(2480141504016L);
                    x.d = new HashMap<K, V>(13);
                    var5 = x.a ^ 133729025869199L;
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
                    var11_5 = "\u00f5\u00ean\u0015z\u00faYY\u00b1.W\u00dc\u00b5\u00f1\u00b1D\u00beV\u00e8hC\u00ef\u00ca\u0082\u00d3\u0018\u00e7\u0093\u00d8\u00bbG\u0082\u0018\u00e9[\u00bd\u00d0\u008e\u0089\u00fb\u00d5-\u00b7\u000f-n\u00d9\u000b\u00d12T\u0007x\u001d\u00e1p\u0089\u0010\u00d8\u00de\u0091\u00fd\u00be\u0018\u00bd]\u0001\u00e2\u00fb\u00c0\u00b0\u00e1XD \u0084\u001fI\f\u0099\u00db$\u0007\u00e5\u00bb\u00bcM\u00d9\u001e\u000e3\u00f7\u00eb\u0081D\u0099\u0019\u00c9>%\u00b0B\u00c58%K%";
                    var13_6 = "\u00f5\u00ean\u0015z\u00faYY\u00b1.W\u00dc\u00b5\u00f1\u00b1D\u00beV\u00e8hC\u00ef\u00ca\u0082\u00d3\u0018\u00e7\u0093\u00d8\u00bbG\u0082\u0018\u00e9[\u00bd\u00d0\u008e\u0089\u00fb\u00d5-\u00b7\u000f-n\u00d9\u000b\u00d12T\u0007x\u001d\u00e1p\u0089\u0010\u00d8\u00de\u0091\u00fd\u00be\u0018\u00bd]\u0001\u00e2\u00fb\u00c0\u00b0\u00e1XD \u0084\u001fI\f\u0099\u00db$\u0007\u00e5\u00bb\u00bcM\u00d9\u001e\u000e3\u00f7\u00eb\u0081D\u0099\u0019\u00c9>%\u00b0B\u00c58%K%".length();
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
                        var14_3[var12_4++] = LambdaFn27.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "X\u00e3\u00e2(\u00f5\u00d3\u0012\u00ae\n\u00a77 ~\u0005+q\u0010\u00df<\u008c>\u008ck\u00ce\u00eaD?u\u00c0@\u00aem\u0091";
                        var13_6 = "X\u00e3\u00e2(\u00f5\u00d3\u0012\u00ae\n\u00a77 ~\u0005+q\u0010\u00df<\u008c>\u008ck\u00ce\u00eaD?u\u00c0@\u00aem\u0091".length();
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
                        var14_3[var12_4++] = LambdaFn27.a(var15_9).intern();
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
            x.b = var14_3;
            x.c = new String[6];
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
        var2_12 = 1455293803928642860L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        x.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        x.X = new ReflectionUtil168(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x68F;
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
                throw new RuntimeException("su/catlean/LambdaFn27", exception);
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
            x.c[n11] = LambdaFn27.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn27.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn27" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(x.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

