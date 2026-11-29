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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.Notifications;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder137;

public final class ItemUtil07 {
    private static ModuleBase[] j;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public static final void u(@NotNull ModuleBase $this$notify, @NotNull Object m10, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x26A83BE21C57L;
        Intrinsics.checkNotNullParameter($this$notify, (String)((Object)ItemUtil07.a("g", (int)13151, (long)(0x6D7C66E7888D37FFL ^ a10))));
        Intrinsics.checkNotNullParameter(m10, "m");
        ItemUtil07.i($this$notify, m10.toString(), null, 0, null, (int)ItemUtil07.b("e", (int)9882, (long)(0xA355E24961D48DAL ^ a10)), l10, null);
    }

    public static final void K(@NotNull ModuleBase $this$notify, long a10, @NotNull String message, @NotNull EnumHolder137 type, int timeout, @Nullable ItemStack item) {
        long l10 = (a10 = a ^ a10) ^ 0x5A371C000254L;
        Intrinsics.checkNotNullParameter($this$notify, (String)((Object)ItemUtil07.a("g", (int)808, (long)(0x2F2154EB2715F680L ^ a10))));
        Intrinsics.checkNotNullParameter(message, (String)((Object)ItemUtil07.a("g", (int)31204, (long)(0x17F263A1275D8C4DL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)type, (String)((Object)ItemUtil07.a("g", (int)10981, (long)(0x4FD15C823456DF46L ^ a10))));
        Notifications.e.R($this$notify.g(), l10, message, timeout, type, item);
    }

    public static /* synthetic */ void i(ModuleBase k92, String string, EnumHolder137 v62, int n10, ItemStack itemStack, int n11, long l10, Object object) {
        int n12;
        long l11;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    block9: {
                        l11 = (l10 = a ^ l10) ^ 0x276A4B7A6D56L;
                        callSite = ReflectionInterop.a("A", (long)-95378042924007766L, (long)l10);
                        try {
                            n12 = n11 & WatermarkWidget;
                            if (callSite != null) break block8;
                            if (n12 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        v62 = EnumHolder137.INFO;
                    }
                    n12 = n11 & 4;
                }
                try {
                    if (callSite != null) break block10;
                    if (n12 == 0) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = WatermarkWidget;
            }
            n12 = n11 & ItemUtil07.b("e", (int)7448, (long)(0x60912D805E40F2D1L ^ l10));
        }
        if (n12 != 0) {
            itemStack = null;
        }
        try {
            ItemUtil07.K(k92, l11, string, v62, n10, itemStack);
            if (l10 >= 0L && ReflectionInterop.a("A", (long)-132976476873688243L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-137161602760023424L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static final void b(@NotNull ModuleBase $this$message, long a10, @NotNull Object m10) {
        long l10 = (a10 = a ^ a10) ^ 0x21AAF969AD95L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter($this$message, (String)((Object)ItemUtil07.a("g", (int)808, (long)(0x2F2114EDD2598280L ^ a10))));
        Intrinsics.checkNotNullParameter(m10, "m");
        ItemUtil07.F($this$message, n10, n11, m10.toString(), false, WatermarkWidget, null, n12);
    }

    public static final void O(@NotNull ModuleBase $this$message, long a10, @NotNull String message, boolean chat) {
        block16: {
            MinecraftClient minecraftClient;
            Text text;
            block13: {
                Object object;
                CallSite callSite;
                int n10;
                int n11;
                int n12;
                long l10;
                block11: {
                    block12: {
                        long l11 = a10 = a ^ a10;
                        l10 = l11 ^ 0x4EF2D0F90B7AL;
                        long l12 = l11 ^ 0x6C605A047BA9L;
                        n12 = (int)(l12 >>> 48);
                        n11 = (int)(l12 << 16 >>> 48);
                        n10 = (int)(l12 << 32 >>> 32);
                        long l13 = l11 ^ 0x2EF763C6868DL;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)589254201219844138L, (long)a10);
                        Intrinsics.checkNotNullParameter($this$message, (String)((Object)ItemUtil07.a("g", (int)808, (long)(0x2F211A0C76ECF089L ^ a10))));
                        callSite = callSite2;
                        try {
                            try {
                                object = message;
                                if (callSite != null) break block11;
                                Intrinsics.checkNotNullParameter(object, (String)((Object)ItemUtil07.a("g", (int)5887, (long)(0x2AA3B3464FE76554L ^ a10))));
                                if (!chat) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Mc.Y(l13).sendChatMessage(message);
                            return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    String string = message;
                    Formatting formatting = Formatting.GRAY;
                    String string2 = ((Object)StringsKt.trim((CharSequence)$this$message.g())).toString();
                    Formatting formatting2 = Formatting.GOLD;
                    Formatting formatting3 = Formatting.GRAY;
                    object = Formatting.GREEN + (String)((Object)ItemUtil07.a("g", (int)19348, (long)(0x18953E7618A6B831L ^ a10))) + formatting3 + "[" + formatting2 + string2 + formatting + (String)((Object)ItemUtil07.a("g", (int)30174, (long)(0x2DBDF6137A4867AL ^ a10))) + string;
                }
                Text text2 = Text.Flight((String)object);
                Intrinsics.checkNotNullExpressionValue(text2, (String)((Object)ItemUtil07.a("g", (int)30296, (long)(0x1B8C6CD6A3BB05F1L ^ a10))));
                text = text2;
                try {
                    short s10;
                    block14: {
                        block15: {
                            try {
                                try {
                                    s10 = (short)n12;
                                    if (a10 > 0L) {
                                        minecraftClient = Mc.H(s10, (short)n11, n10);
                                        if (callSite != null) break block13;
                                        s10 = (short)(minecraftClient.isOnThread() ? 1 : 0);
                                    }
                                    if (a10 <= 0L) break block14;
                                    if (s10 == 0) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                Mc.f(l10).sendMessage(text, false);
                                if (callSite == null) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        s10 = (short)n12;
                    }
                    minecraftClient = Mc.H(s10, (short)n11, n10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            minecraftClient.executeSync(() -> ItemUtil07.i(text));
        }
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void F(ModuleBase k92, int n10, int n11, String string, boolean bl2, int n12, Object object, int n13) {
        boolean bl3;
        long l10;
        block3: {
            boolean bl4;
            block2: {
                void var7_8;
                long l11 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)var7_8 << 48 >>> 48) ^ a;
                l10 = l11 ^ 0x2F4B5DDCDF9CL;
                CallSite callSite = ReflectionInterop.a("A", (long)5363330767193361001L, (long)l11);
                try {
                    void var5_6;
                    bl4 = var5_6 & WatermarkWidget;
                    if (callSite != null) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        ItemUtil07.O(k92, l10, string, bl3);
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public static final String P(@NotNull ModuleBase $this$i18n, short a, short a, int a, @NotNull String message, @NotNull Object[] args, boolean common) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[DOLOOP]], but top level block is 4[SIMPLE_IF_TAKEN]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ String r(ModuleBase k92, String string, Object[] objectArray, boolean bl2, int n10, long l10, Object object) {
        boolean bl3;
        int n11;
        int n12;
        int n13;
        block3: {
            boolean bl4;
            block2: {
                long l11;
                long l12 = (l11 = a ^ l11) ^ 0x4A89C4C0FD5EL;
                n13 = (int)(l12 >>> 48);
                n12 = (int)(l12 << 16 >>> 48);
                n11 = (int)(l12 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-6082612953293968495L, (long)l11);
                try {
                    void var4_5;
                    bl4 = var4_5 & 4;
                    if (callSite != null) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        return ItemUtil07.P(k92, (short)n13, (short)n12, n11, string, objectArray, bl3);
    }

    private static final void i(Text text) {
        long l10 = a ^ 0x59793E8A2AE9L;
        long l11 = l10 ^ 0x1492CCB6B53CL;
        Mc.f(l11).sendMessage(text, false);
    }

    public static void t(ModuleBase[] k9Array) {
        j = k9Array;
    }

    public static ModuleBase[] x() {
        return j;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ItemUtil07.a = KeyCombiner.a(6867675214096836643L, 8206658955752354749L, MethodHandles.lookup().lookupClass()).a(213561694012697L);
                        var20 = ItemUtil07.a ^ 72404321320764L;
                        ItemUtil07.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-6698080519075381357L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[12];
                        var16_4 = 0;
                        var15_5 = "Q4\u00b7[rW '\u00ca\u00bc\u00a7I\u00d7>\u00e5\u0018\u0010\u007f\u00f64,z\u00d1`_\u00a6\u009f\u00cev\u0081\u007f\u001d\u0016\u0010?`\u0092\u00ab\u00b9B\u00ae\u0006\u00146\u00d3\u00ec\u00e7Y\u00d9 \u0010d\u00f7A%\u00e4\u0090\u001b\t>\u009e\u00ed\u0080\u0081\u00eb-\u00d0`\u00e1\u00d5\u00ad\u00fb\u00e1\u00e9\u0002`\t\"{\u00bfy\u0003\u008c\u00d0yD\u0096\u0006\u00c6\u00e4\u0084\u008fZ7\u00a30\u00f60M\u00fb\u00f0Bqm\u00f3\u0018\u00b4^\u009c=\u00b9\u0090I}\u00e1\u00d7\u00e5!>|\u0015#\u00ab\u009b:\u0005\\e\u00d4^\u00a8\u008f\u00d1.\u009eU\u00b3g\u00fc3-\u008aB\u0096\u001a^G\u008e<R\u009e\u0090\u00f2{x\u008c=\u0000WP\u0019\u009cD\u001f \u00abiL\u0001kj\u0012\u00dcE\u00d2\u00f7N^]&i\u00c6\u0012%\u00bd\u00f6\u000f\u0010SJ\u0016h\u00c9\u009d\u00f70`\u0010{\u00a7!\u00f0\u00b2\u0092\u00e6\u00d5 \u00a1\u00fc\u0001\u00a0\u00bcW\u000e\u0010\u0095\u00a8\u00adA'\u001d\u00e0R\u00fd\u00a7\u008d^\u0007\u00cf\u00cb\u00d1\u0010A\u00149\u001ai\u0087\u009cSSPJ\f.\u001aw\u00af\u0010\u00c8[&\u00e4@\u00ec\u000f\u00b2k\u00a5\u00be\u00c5\u008c\u00a3%\u00a8";
                        var17_6 = "Q4\u00b7[rW '\u00ca\u00bc\u00a7I\u00d7>\u00e5\u0018\u0010\u007f\u00f64,z\u00d1`_\u00a6\u009f\u00cev\u0081\u007f\u001d\u0016\u0010?`\u0092\u00ab\u00b9B\u00ae\u0006\u00146\u00d3\u00ec\u00e7Y\u00d9 \u0010d\u00f7A%\u00e4\u0090\u001b\t>\u009e\u00ed\u0080\u0081\u00eb-\u00d0`\u00e1\u00d5\u00ad\u00fb\u00e1\u00e9\u0002`\t\"{\u00bfy\u0003\u008c\u00d0yD\u0096\u0006\u00c6\u00e4\u0084\u008fZ7\u00a30\u00f60M\u00fb\u00f0Bqm\u00f3\u0018\u00b4^\u009c=\u00b9\u0090I}\u00e1\u00d7\u00e5!>|\u0015#\u00ab\u009b:\u0005\\e\u00d4^\u00a8\u008f\u00d1.\u009eU\u00b3g\u00fc3-\u008aB\u0096\u001a^G\u008e<R\u009e\u0090\u00f2{x\u008c=\u0000WP\u0019\u009cD\u001f \u00abiL\u0001kj\u0012\u00dcE\u00d2\u00f7N^]&i\u00c6\u0012%\u00bd\u00f6\u000f\u0010SJ\u0016h\u00c9\u009d\u00f70`\u0010{\u00a7!\u00f0\u00b2\u0092\u00e6\u00d5 \u00a1\u00fc\u0001\u00a0\u00bcW\u000e\u0010\u0095\u00a8\u00adA'\u001d\u00e0R\u00fd\u00a7\u008d^\u0007\u00cf\u00cb\u00d1\u0010A\u00149\u001ai\u0087\u009cSSPJ\f.\u001aw\u00af\u0010\u00c8[&\u00e4@\u00ec\u000f\u00b2k\u00a5\u00be\u00c5\u008c\u00a3%\u00a8".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ItemUtil07.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00c5\u00e8\u00bb\u00b71\u0098\u009b\u00bb\u0004\u00de6\u00a2^#\u0091\u0097(\u00c9\u00bbT\u0011\u00cch~\u008d!,\u00acY\u001a\u00b9\u001a\u008dN/\u00a8\u0014\u00f5q\u00d7<\u00f9c\u00d54\u0004\u00d5Y\u001c\u001b\u00a0@\u0018\u00a2\u00c0(]";
                            var17_6 = "\u00c5\u00e8\u00bb\u00b71\u0098\u009b\u00bb\u0004\u00de6\u00a2^#\u0091\u0097(\u00c9\u00bbT\u0011\u00cch~\u008d!,\u00acY\u001a\u00b9\u001a\u008dN/\u00a8\u0014\u00f5q\u00d7<\u00f9c\u00d54\u0004\u00d5Y\u001c\u001b\u00a0@\u0018\u00a2\u00c0(]".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ItemUtil07.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ItemUtil07.b = var18_3;
                ItemUtil07.c = new String[12];
                ItemUtil07.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00ca\u00c0\u00f5\u009d~\u00e1\u009dS\t\u00ab\u00db*\u0097cI]";
                var5_15 = "\u00ca\u00c0\u00f5\u009d~\u00e1\u009dS\t\u00ab\u00db*\u0097cI]".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ItemUtil07.e = var6_12;
        ItemUtil07.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7AD2;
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
                throw new RuntimeException("su/catlean/ItemUtil07", exception);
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
            ItemUtil07.c[n11] = ItemUtil07.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemUtil07.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1039;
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
                throw new RuntimeException("su/catlean/ItemUtil07", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemUtil07.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemUtil07.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtil07.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtil07.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

