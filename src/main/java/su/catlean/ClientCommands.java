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
import java.util.ArrayList;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.FileUtil;
import su.catlean.Internal12;
import su.catlean.ServiceConfig;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionInterop;

public final class ClientCommands
implements ArgumentType {
    @NotNull
    public static final Internal12 h;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long i;

    @NotNull
    public String i(long a10, @NotNull StringReader reader) throws CommandSyntaxException {
        String string;
        block7: {
            String string2;
            block8: {
                long l10 = (a10 = a ^ a10) ^ 0x3FD8039AA9BCL;
                CallSite callSite = ReflectionInterop.a("A", (long)-1020764992019212856L, (long)a10);
                Intrinsics.checkNotNullParameter(reader, (String)((Object)ClientCommands.a("j", (int)6263, (long)(0x2F80E32CE37862E1L ^ a10))));
                CallSite callSite2 = callSite;
                String string3 = reader.readString();
                Intrinsics.checkNotNullExpressionValue(string3, (String)((Object)ClientCommands.a("j", (int)26544, (long)(0x134CC180D5521D27L ^ a10))));
                string2 = string3;
                Iterable iterable = FileUtil.S.H().T(l10);
                boolean bl2 = false;
                Iterable iterable2 = iterable;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, (int)ClientCommands.b("d", (int)2013, (long)(0x2A45251EE56F49ABL ^ a10))));
                boolean bl3 = false;
                block4: for (Object t10 : iterable2) {
                    ServiceConfig hs2 = (ServiceConfig)t10;
                    Collection collectioPhaseWidget = collection;
                    boolean bl4 = false;
                    try {
                        string = hs2.b();
                        if (a10 < 0L) break block7;
                        collectioPhaseWidget.add(string);
                        while (callSite2 != false) {
                            if (callSite2 != false) continue block4;
                            if (a10 <= 0L) continue;
                            break block4;
                        }
                        break block8;
                    }
                    catch (CommandSyntaxException commandSyntaxException) {
                        throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)-1066827194623057413L, (long)a10);
                    }
                }
                try {
                    if (!((List)collection).contains(string2)) {
                        throw new DynamicCommandExceptionType(ClientCommands::U).create((Object)string2);
                    }
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)-1066827194623057413L, (long)a10);
                }
            }
            string = string2;
        }
        return string;
    }

    @NotNull
    public CompletableFuture listSuggestions(@NotNull CommandContext context, @NotNull SuggestionsBuilder builder) {
        Iterable<String> iterable;
        long l10;
        block2: {
            l10 = a ^ 0x541D1E40E613L;
            long l11 = l10 ^ 0x173529B90AF3L;
            long cfr_ignored_0 = 0x22E813ACE3F7B18DL ^ l10;
            Intrinsics.checkNotNullParameter(context, "context");
            long cfr_ignoredFixall = 0x65AB370612D123FAL ^ l10;
            Intrinsics.checkNotNullParameter(builder, "builder");
            Iterable iterable2 = FileUtil.S.H().T(l11);
            boolean bl2 = false;
            Iterable iterable3 = iterable2;
            long cfr_ignored_2 = 0x1E30E96B67846267L ^ l10;
            Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
            boolean bl3 = false;
            boolean bl4 = false;
            for (Object t10 : iterable3) {
                iterable = collection;
                ServiceConfig hs2 = (ServiceConfig)t10;
                if (!bl3) {
                    Iterable<String> iterable4 = iterable;
                    boolean bl5 = false;
                    iterable4.add(hs2.b());
                    if (!bl3) continue;
                    break;
                }
                break block2;
            }
            iterable = (List)collection;
        }
        CompletableFuture completableFuture = CommandSource.suggestMatching((Iterable)iterable, (SuggestionsBuilder)builder);
        long cfr_ignored_3 = 0x6A42270FF2B3A8D2L ^ l10;
        Intrinsics.checkNotNullExpressionValue(completableFuture, "suggest(...)");
        return completableFuture;
    }

    @NotNull
    public List f(char c10, short s10, int n10) {
        Collection<Object> collection3;
        long l10;
        block3: {
            l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
            long l11 = l10 ^ 0x5C593AB4AD04L;
            Iterable iterable = FileUtil.S.H().T(l11);
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, (int)ClientCommands.b("d", (int)3935, (long)(0x1E30A2077489C590L ^ l10))));
            CallSite callSite = ReflectionInterop.a("A", (long)-761706313064099472L, (long)l10);
            boolean bl3 = false;
            block0: for (Collection<Object> collection3 : iterable2) {
                do {
                    Collection<Object> collection4 = collection3;
                    collection3 = collectioPhaseWidget;
                    ServiceConfig hs2 = (ServiceConfig)((Object)collection4);
                    if (callSite != false) {
                        Collection<Object> collection5 = collection3;
                        boolean bl4 = false;
                        collection5.add(hs2.b());
                        if (callSite != false) continue block0;
                    }
                    break block3;
                    collection3 = collectioPhaseWidget;
                } while (s10 < 0);
            }
        }
        List list = ((List)collection3).stream().limit(i).toList();
        Intrinsics.checkNotNullExpressionValue(list, (String)((Object)ClientCommands.a("j", (int)15105, (long)(0x2D4287224A4A452AL ^ l10))));
        return list;
    }

    private static final Message U(Object object) {
        long l10 = a ^ 0x24CC46C6C33AL;
        long l11 = l10 ^ 0x319111DF9B69L;
        long cfr_ignored_0 = 0x3CB586932639370EL ^ l10;
        Object[] objectArray = new Object[1];
        Intrinsics.checkNotNull(object);
        objectArray[0] = object;
        return (Message)Text.literal((String)ReflectionUtil99.s.G("commands.config.not-exist", l11, objectArray));
    }

    public Object parse(StringReader p02) {
        long l10 = a ^ 0x7F9343A5CCD1L;
        long l11 = l10 ^ 0x3E02F723C0FL;
        return this.i(l11, p02);
    }

    public Collection getExamples() {
        long l10 = a ^ 0x24B9F2E4233DL;
        long l11 = l10 ^ 0x3B4BA71DD75BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return this.f((char)n10, (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            ClientCommands.a = KeyCombiner.a(8657826707825897594L, 7758165063515634284L, MethodHandles.lookup().lookupClass()).a(62203132084600L);
                            ClientCommands.d = new HashMap<K, V>(13);
                            var16 = ClientCommands.a ^ 132948578106224L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[7];
                            var23_4 = 0;
                            var22_5 = "\u0013\u0007 Nj\u00b6\u008e@\u00c3p\u0083I\u0081v%\u00d8 \u00fe\u00b7nZ\u0019x\u0094\u00e3\u00b6\u0013;8\u00d1h\u0017\u0011`<\u0006\u00929k\u0004\u00c26\u00cbBg\u00e16\u00b1\u00a50\u00fa\u00c3\u00d93\u00d1\u0017\u0081n\u008d\u007fQ\u00c4\u008d\u00f6q7\u0093\u000fan>\u009ap\u0091`\u0093ZY\u00f0\u0017\u00ca\u0093\u00ae\u00d8\u0017\u00a7[B\u00a6q\u001a\u00aa[\u0085R\u00f6(\u00b9\u0010\u0098!\u00bd\u0012f\u00e1&.[\u0013\u00d9\u00d5\u0092'\u008du\u0010L\u00ad^:\u00b1!\u00c2#>D\u00c3\u009d%\u00f3q\u00bd";
                            var24_6 = "\u0013\u0007 Nj\u00b6\u008e@\u00c3p\u0083I\u0081v%\u00d8 \u00fe\u00b7nZ\u0019x\u0094\u00e3\u00b6\u0013;8\u00d1h\u0017\u0011`<\u0006\u00929k\u0004\u00c26\u00cbBg\u00e16\u00b1\u00a50\u00fa\u00c3\u00d93\u00d1\u0017\u0081n\u008d\u007fQ\u00c4\u008d\u00f6q7\u0093\u000fan>\u009ap\u0091`\u0093ZY\u00f0\u0017\u00ca\u0093\u00ae\u00d8\u0017\u00a7[B\u00a6q\u001a\u00aa[\u0085R\u00f6(\u00b9\u0010\u0098!\u00bd\u0012f\u00e1&.[\u0013\u00d9\u00d5\u0092'\u008du\u0010L\u00ad^:\u00b1!\u00c2#>D\u00c3\u009d%\u00f3q\u00bd".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ClientCommands.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "e:\u001f\u00b6\u0007\b\u00c8\u0000&\u00a0.\u009b9D}\u00e7\u00b3cl\u00f0\u0017\u00ee`RU\u00efP\u0082!9\u00e1\u0089 9zA\u0094jd\u00df\u00e2\u00d6!\u00a4g\u00a4\u0019\u00e0\u009b\u00d6`\u00fc\u00ebd\u001eqT\u00afr\u0093`\u00a0Ej$";
                                var24_6 = "e:\u001f\u00b6\u0007\b\u00c8\u0000&\u00a0.\u009b9D}\u00e7\u00b3cl\u00f0\u0017\u00ee`RU\u00efP\u0082!9\u00e1\u0089 9zA\u0094jd\u00df\u00e2\u00d6!\u00a4g\u00a4\u0019\u00e0\u009b\u00d6`\u00fc\u00ebd\u001eqT\u00afr\u0093`\u00a0Ej$".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ClientCommands.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    ClientCommands.b = var25_3;
                    ClientCommands.c = new String[7];
                    ClientCommands.g = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[WatermarkWidget];
                    var8_13 = 0;
                    var9_14 = "\u00b3\r\u00eb\u0010\u00b6\u008f\u00af\u00c8\u00d1R'E3\u00f3\u00f5B";
                    var10_15 = "\u00b3\r\u00eb\u0010\u00b6\u008f\u00af\u00c8\u00d1R'E3\u00f3\u00f5B".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl73:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            ClientCommands.e = var11_12;
            ClientCommands.f = new Integer[WatermarkWidget];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl99:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = 1734373729087091308L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ClientCommands.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        ClientCommands.h = new Internal12(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xA4C;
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
                throw new RuntimeException("su/catlean/ClientCommands", exception);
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
            ClientCommands.c[n11] = ClientCommands.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ClientCommands.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ClientCommands" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3EA8;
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
                throw new RuntimeException("su/catlean/ClientCommands", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ClientCommands.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ClientCommands.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ClientCommands" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClientCommands.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClientCommands.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

