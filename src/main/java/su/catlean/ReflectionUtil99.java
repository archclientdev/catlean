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
import java.util.Arrays;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.resource.language.I18n;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.ScreenEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder155;

public final class ReflectionUtil99 {
    @NotNull
    public static final ReflectionUtil99 s;
    @NotNull
    private static EnumHolder155 g;
    private static int T;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    private ReflectionUtil99() {
    }

    @Flow
    private final void a(ScreenEvent screenEvent) {
        long l10 = a ^ 0x19E650148FC5L;
        long l11 = l10 ^ 0x42BB35C23DC5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        int n13 = 45;
        if (!Intrinsics.areEqual(Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.language, g.P())) {
            EnumHolder155 xz2;
            Object v12;
            block6: {
                Iterable iterable = EnumHolder155.c();
                boolean bl2 = false;
                block2: for (Object t10 : iterable) {
                    v12 = t10;
                    do {
                        EnumHolder155 xz3 = v12;
                        boolean bl3 = false;
                        if (!Intrinsics.areEqual(xz3.P(), Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.language)) continue block2;
                        v12 = t10;
                    } while (n13 == 0);
                    break block6;
                }
                v12 = null;
            }
            try {
                xz2 = v12;
                if (xz2 == null) {
                    xz2 = EnumHolder155.EN;
                }
            }
            catch (IllegalFormatException illegalFormatException) {
                throw ReflectionInterop.a("A", (Object)illegalFormatException, (long)5677012224601519261L, (long)l10);
            }
            g = xz2;
        }
    }

    /*
     * Loose catch block
     */
    @NotNull
    public final String G(@NotNull String key, long a10, @NotNull Object[] args) {
        Object object;
        String string;
        block6: {
            a10 = a ^ a10;
            Intrinsics.checkNotNullParameter(key, (String)((Object)ReflectionUtil99.a("g", (int)4845, (long)(0xADBAF94B5ADB417L ^ a10))));
            Intrinsics.checkNotNullParameter(args, (String)((Object)ReflectionUtil99.a("g", (int)13935, (long)(0x7575ED66EDEB9097L ^ a10))));
            string = (String)DiscordRpcAssets.i().get(key);
            if (string != null) break block6;
            try {
                block7: {
                    string = (String)EnumHolder155.EN.i().get(key);
                    if (string != null) break block6;
                    break block7;
                    catch (IllegalFormatException illegalFormatException) {
                        throw ReflectionInterop.a("A", (Object)illegalFormatException, (long)3232670503673337481L, (long)a10);
                    }
                }
                String string2 = I18n.translate((String)key, (Object[])new Object[0]);
                string = string2;
                Intrinsics.checkNotNullExpressionValue(string2, (String)((Object)ReflectionUtil99.a("g", (int)20534, (long)(0xA94CE3ED87176CDL ^ a10))));
            }
            catch (IllegalFormatException illegalFormatException) {
                throw ReflectionInterop.a("A", (Object)illegalFormatException, (long)3232670503673337481L, (long)a10);
            }
        }
        String string3 = string;
        try {
            Object[] objectArray = Arrays.copyOf(args, args.length);
            String string4 = String.format(string3, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string4, (String)((Object)ReflectionUtil99.a("g", (int)19030, (long)(0x6400EEB0373C6CAFL ^ a10))));
            object = string4;
        }
        catch (IllegalFormatException illegalFormatException) {
            object = (String)((Object)ReflectionUtil99.a("g", (int)1364, (long)(0x6032E7F3C65623A8L ^ a10))) + string3;
        }
        return object;
    }

    /*
     * Exception decompiling
     */
    public final void i(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[UNCONDITIONALDOLOOP]], but top level block is 3[TRYBLOCK]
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
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil99.a = KeyCombiner.a(1119597678092008448L, 498791273161427140L, MethodHandles.lookup().lookupClass()).a(115470194024593L);
                    var14 = ReflectionUtil99.a ^ 49792027290430L;
                    ReflectionUtil99.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (int)0, (long)-6125886326825077213L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[8];
                    var10_4 = 0;
                    var9_5 = "\u0086\u00be\u00ec-w\u0097R\u00df\u001d\n\u0085\u00eb\u001dQ\u00ae\u00bd\u0018\u00c8pce\u0085\u00cf\u00c5\u009d\n`\u00e4\u0083\u00a4\u00a0j+k\u0090\u00ca\u0088\u0091 WatermarkWidget\u0091\u0010\u00dbG\u0080\u0094Cm\u009d:\u00bf\u00d2\u00b6\u00e9\u008f\u0011\u000f\u0098\u0018$\u000eGi<\u00a4#{\bN\u00ea\u00cd\u00a6!\u00c6Q\u00c1'\u00ba\b\u00aa\u0092F_\u0018\u00bd\u00a9\u00bbU\u00db\u00c2{\u00ab\u001a\u00f4\u008beU\u008c\u00e9\u00d1\n\u00be\u00e0\u00c1x\u00e5\u00f6\u00b4(\u009cqt\u00de\u00d2\u0016\u00a9\u00dd\u0085\u00b0\u001aW]\u001f\u00fd`\u0090\b]\u009fZ\f\u00f4@\u0097\u00f1t\u0087\u00b5\u00f2\u00c8\u001f\u00dc\u00d5\u00fc\u00bed_\u00e6\u00f7";
                    var11_6 = "\u0086\u00be\u00ec-w\u0097R\u00df\u001d\n\u0085\u00eb\u001dQ\u00ae\u00bd\u0018\u00c8pce\u0085\u00cf\u00c5\u009d\n`\u00e4\u0083\u00a4\u00a0j+k\u0090\u00ca\u0088\u0091 WatermarkWidget\u0091\u0010\u00dbG\u0080\u0094Cm\u009d:\u00bf\u00d2\u00b6\u00e9\u008f\u0011\u000f\u0098\u0018$\u000eGi<\u00a4#{\bN\u00ea\u00cd\u00a6!\u00c6Q\u00c1'\u00ba\b\u00aa\u0092F_\u0018\u00bd\u00a9\u00bbU\u00db\u00c2{\u00ab\u001a\u00f4\u008beU\u008c\u00e9\u00d1\n\u00be\u00e0\u00c1x\u00e5\u00f6\u00b4(\u009cqt\u00de\u00d2\u0016\u00a9\u00dd\u0085\u00b0\u001aW]\u001f\u00fd`\u0090\b]\u009fZ\f\u00f4@\u0097\u00f1t\u0087\u00b5\u00f2\u00c8\u001f\u00dc\u00d5\u00fc\u00bed_\u00e6\u00f7".length();
                    var8_7 = 16;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = ReflectionUtil99.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "S\u00ef\u00e1b\u00d15\u00a7\u00dbC{\u0084P0B\u0087\u00dbP\u00d0\u001d\u00b9\u000eh\u00ab\u0015\u0093\u00d1\u00d3;\u001c\u0003QGV\u0004b^\u00a0\u00c5\b\u00d3\u0014jM\f\u00d5\u00c3@,\u0010\u008d_\u00bf8\u00c6\u0088f\u00a1\u001a9\u001c\u00bf\u00c0\u00ba\u00f3\u00e5";
                        var11_6 = "S\u00ef\u00e1b\u00d15\u00a7\u00dbC{\u0084P0B\u0087\u00dbP\u00d0\u001d\u00b9\u000eh\u00ab\u0015\u0093\u00d1\u00d3;\u001c\u0003QGV\u0004b^\u00a0\u00c5\b\u00d3\u0014jM\f\u00d5\u00c3@,\u0010\u008d_\u00bf8\u00c6\u0088f\u00a1\u001a9\u001c\u00bf\u00c0\u00ba\u00f3\u00e5".length();
                        var8_7 = 48;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = ReflectionUtil99.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            ReflectionUtil99.b = var12_3;
            ReflectionUtil99.c = new String[8];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = 4021329369062279316L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil99.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ReflectionUtil99.s = new ReflectionUtil99();
        ReflectionUtil99.g = EnumHolder155.EN;
    }

    public static void p(int n10) {
        T = n10;
    }

    public static int q() {
        return T;
    }

    public static int j() {
        int n10 = ReflectionUtil99.q();
        try {
            if (n10 == 0) {
                return 45;
            }
        }
        catch (IllegalFormatException illegalFormatException) {
            throw ReflectionUtil99.a(illegalFormatException);
        }
        return 0;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xBF0;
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
                throw new RuntimeException("su/catlean/ReflectionUtil99", exception);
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
            ReflectionUtil99.c[n11] = ReflectionUtil99.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil99.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil99" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil99.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

