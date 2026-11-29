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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.J05z9;
import su.catlean.AutoActionBase;
import su.catlean.InteractUtil;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn40;

public final class WorldUtil03
extends AutoActionBase {
    @NotNull
    public static final WorldUtil03 K;
    static final /* synthetic */ KProperty[] Q;
    @NotNull
    private static final LambdaFn40 C;
    private static final long c;
    private static final String[] e;
    private static final String[] k;
    private static final Map m;
    private static final long[] q;
    private static final Integer[] s;
    private static final Map y;

    private WorldUtil03(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x5C8F557D18ADL;
        super((String)((Object)WorldUtil03.c("n", (int)969, (long)(0x3BB3B006F84B2C1CL ^ l10))), l11, CategoryRegistry.V(), 0, false, (int)WorldUtil03.f("q", (int)10814, (long)(0x3B3A54D44209E11L ^ l10)), null);
    }

    private final J05z9 T(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x639E4CDAE1ACL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (J05z9)C.k((short)n10, this, Q[0], (short)n11, n12);
    }

    private final void n(short s10, int n10, char c10, J05z9 kq2) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x6EBD7FE538EL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        C.P(this, n11, Q[0], (short)n12, kq2, (short)n13);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void v(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [16[DOLOOP]], but top level block is 17[WHILELOOP]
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
    public final boolean W(@NotNull BlockPos pos, long a10) {
        boolean bl2;
        long l10 = a10 = c ^ a10;
        long l11 = l10 ^ 0x7A5A701C8C49L;
        long l12 = l10 ^ 0x67958E5DEC98L;
        long l13 = l10 ^ 0x7D8E5529A56EL;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x265E8EB323DDL;
        CallSite callSite = ReflectionInterop.a("A", (long)8605400181595389909L, (long)a10);
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil03.c("n", (int)28175, (long)(0x3DBB82ACB599ABA6L ^ a10))));
        CallSite callSite2 = callSite;
        try {
            bl2 = InteractUtil.j.T(n10, pos, this.p(l12), this.c(), this.G(l14), n11, this.f(l11));
            if (ReflectionInterop.a("A", (long)8639873563330835084L, (long)a10) == null) {
                void var12_9;
                ReflectionInterop.a("A", (int)(++var12_9), (long)8576858694274889577L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8580369114078757855L, (long)a10);
        }
        return bl2;
    }

    @Override
    @NotNull
    protected List W(long l10) {
        long l11 = l10 ^ 0x34B38B0A4809L;
        return this.T(l11).G();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        WorldUtil03.c = KeyCombiner.a(-2143448289859692675L, 7836571808159748616L, MethodHandles.lookup().lookupClass()).a(124682857606898L);
                        EnumHolder135 = var20 = WorldUtil03.c ^ 14348083052287L;
                        Proxy = EnumHolder135 ^ 105056786752179L;
                        var22Fixall = (int)(Proxy >>> 48);
                        var23_2 = (int)(Proxy << 16 >>> 48);
                        var24_3 = (int)(Proxy << 32 >>> 32);
                        ShaderManager = EnumHolder135 ^ 12228919964855L;
                        var25_4 = (int)(ShaderManager >>> 48);
                        var26_5 = (int)(ShaderManager << 16 >>> 32);
                        var27_6 = (int)(ShaderManager << 48 >>> 48);
                        Internal36 = EnumHolder135 ^ 57712698711759L;
                        var28_7 = (int)(Internal36 >>> 32);
                        var29_8 = (int)(Internal36 << 32 >>> 48);
                        var30_9 = (int)(Internal36 << 48 >>> 48);
                        WorldUtil03.m = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[9];
                        var16_13 = 0;
                        var15_14 = "\u00f3D\u00e9\u009bBj\u0089^|p\u008fc\u00c3/\u00c6`p\u00c0\u0094\u00cb\u00dd`\u00d8\u00bb \u00b7\u0011\u00e1K\u0002\u00f7\u0017\u00fb\u00fe\u0094\u00d0\u008ac\u0019\u00ee\u00a6\u00b9\u00c1\u00aac\u00a09\u0084\u00a9\u00f5\u00a4k\u0099\\\u000f`` b)\u00c0^\u008f\u00d4V\u00a0S\u00af\u00d0\u009e\u00e2\b\u0089\u00d9\u00fa\u008f\u0099\u00ec\"3#\u00942X\u00b4\u009co6\f\u00d2\u00102L\u00f3%z\u0013\u00c1\u00c7B(\u00b3l\u008a\u0002\u00a4\u00d9\u0018\u00d7\u007f&\u0089s\u00ab\u00a2\u00a0\u00fe!\u00fe\u00f0\u000fih\u00dac\u00e8\u00a4#%\u00c8\u009a= >\u001f\u0004\u0000\u00acb\u00ce\u0002u\u00d0\u00c9\u00a2\u00e5a\u00b1i\u00c6\u00ed;\u00c5ft\u00c6\u008d\"\u0011\u0098\u00e1\u00b3\u00d3Cl(;<\u00ecu\u0092\u00e6\u00b3oT\\\u0090\u00f8E\u00bd\u00dd>\u00f7\u0018\u00a6\u00e2\u0005\u0087\u00e1eN0\u00c5\u00ae\n\r\u0096\b2\u00d3]\u00f0P\u0001dv";
                        var17_15 = "\u00f3D\u00e9\u009bBj\u0089^|p\u008fc\u00c3/\u00c6`p\u00c0\u0094\u00cb\u00dd`\u00d8\u00bb \u00b7\u0011\u00e1K\u0002\u00f7\u0017\u00fb\u00fe\u0094\u00d0\u008ac\u0019\u00ee\u00a6\u00b9\u00c1\u00aac\u00a09\u0084\u00a9\u00f5\u00a4k\u0099\\\u000f`` b)\u00c0^\u008f\u00d4V\u00a0S\u00af\u00d0\u009e\u00e2\b\u0089\u00d9\u00fa\u008f\u0099\u00ec\"3#\u00942X\u00b4\u009co6\f\u00d2\u00102L\u00f3%z\u0013\u00c1\u00c7B(\u00b3l\u008a\u0002\u00a4\u00d9\u0018\u00d7\u007f&\u0089s\u00ab\u00a2\u00a0\u00fe!\u00fe\u00f0\u000fih\u00dac\u00e8\u00a4#%\u00c8\u009a= >\u001f\u0004\u0000\u00acb\u00ce\u0002u\u00d0\u00c9\u00a2\u00e5a\u00b1i\u00c6\u00ed;\u00c5ft\u00c6\u008d\"\u0011\u0098\u00e1\u00b3\u00d3Cl(;<\u00ecu\u0092\u00e6\u00b3oT\\\u0090\u00f8E\u00bd\u00dd>\u00f7\u0018\u00a6\u00e2\u0005\u0087\u00e1eN0\u00c5\u00ae\n\r\u0096\b2\u00d3]\u00f0P\u0001dv".length();
                        var14_16 = 24;
                        var13_17 = -1;
lbl36:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_17;
                            RenderUtil08 = var15_14.substring(ReflectionUtil157, ReflectionUtil157 + var14_16);
                            ItemUtil10 = -1;
                            break block13;
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = WorldUtil03.c(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "\u00c1p\u0093v3\u00b9\u00efB\u00d1#\u00c0c\u0097Q~\u0099l\u00ed\u00c7o\u00ab\u001bSZ\u0011q\u0003aO*\u00b4\u0001`\u0018\u00df\u000e$8E\u0015\\wq\u00b9\u00bb~\u0016\u000b\u0013\u00c0FN/\u0080\u00daV\u0094\u00fd\u0089\n}\u00c6\u00e1L!\u0090p\u00b4\u008a\u0082K\u007f\u00a5\u00da\u0006\u00fd\u00fe\u00efx\u00bb\u00e57*\u00dd\u0084\u00d6\u00a5\u0011\u00f6\u0006\u00df\u00e2\u00bb\u0017T\u00c3\u000b\u0007\u00b6\u0005el\u00a7\u0012\u0096V\u00ec='\u0017Q\\\u0013va\u00ba\u0088\u000bNfC\u0082\u00f9\u0097\"\u0015\u0081d1";
                            var17_15 = "\u00c1p\u0093v3\u00b9\u00efB\u00d1#\u00c0c\u0097Q~\u0099l\u00ed\u00c7o\u00ab\u001bSZ\u0011q\u0003aO*\u00b4\u0001`\u0018\u00df\u000e$8E\u0015\\wq\u00b9\u00bb~\u0016\u000b\u0013\u00c0FN/\u0080\u00daV\u0094\u00fd\u0089\n}\u00c6\u00e1L!\u0090p\u00b4\u008a\u0082K\u007f\u00a5\u00da\u0006\u00fd\u00fe\u00efx\u00bb\u00e57*\u00dd\u0084\u00d6\u00a5\u0011\u00f6\u0006\u00df\u00e2\u00bb\u0017T\u00c3\u000b\u0007\u00b6\u0005el\u00a7\u0012\u0096V\u00ec='\u0017Q\\\u0013va\u00ba\u0088\u000bNfC\u0082\u00f9\u0097\"\u0015\u0081d1".length();
                            var14_16 = 32;
                            var13_17 = -1;
lbl50:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_17;
                                RenderUtil08 = var15_14.substring(v10, v10 + var14_16);
                                ItemUtil10 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl55:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = WorldUtil03.c(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl67:
                        // 1 sources

                        ** continue;
                    }
                }
                WorldUtil03.e = var18_12;
                WorldUtil03.k = new String[9];
                WorldUtil03.y = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v13 = v13;
                    v13[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[3];
                var3_22 = 0;
                var4_23 = "\u0018\u00e8Q\u00ed\u00dc\u0086]\u00da\u00f6\u00b9\u00be\u0011\u00ca\u00a2\u0003\u00e7+\u00a9Lt\u00ab\u00f2\u00ab7";
                var5_24 = "\u0018\u00e8Q\u00ed\u00dc\u0086]\u00da\u00f6\u00b9\u00be\u0011\u00ca\u00a2\u0003\u00e7+\u00a9Lt\u00ab\u00f2\u00ab7".length();
                var2_25 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl89:
                // 1 sources

                while (true) {
                    var6_21[v14] = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
                    if (var2_25 < var5_24) ** continue;
                    break block16;
                    break;
                }
            }
            var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
            v14 = var3_22++;
            var8_27 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            ** while (true)
        }
        WorldUtil03.q = var6_21;
        WorldUtil03.s = new Integer[3];
        var31_29 = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(WorldUtil03.class, (String)WorldUtil03.c("n", (int)26960, (long)(3675695315935958934L ^ var20)), (String)WorldUtil03.c("n", (int)22351, (long)(4686698940543871361L ^ var20)), 0))};
        WorldUtil03.Q = var31_29;
        WorldUtil03.K = new WorldUtil03((short)var22Fixall, (short)var23_2, var24_3);
        v15 = WorldUtil03.K;
        v16 = WorldUtil03.c("n", (int)19478, (long)(283433560988005076L ^ var20));
        var31_29 = new Block[1];
        Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, (String)WorldUtil03.c("n", (int)8919, (long)(1998006817553832976L ^ var20)));
        WorldUtil03.C = SettingFactory.K(v15, var28_7, (String)v16, new J05z9((short)var25_4, var26_5, CollectionsKt.mutableListOf(var31_29), (char)var27_6), null, (short)var29_8, null, (char)var30_9, (int)WorldUtil03.f("q", (int)21632, (long)(2642313119303774655L ^ var20)), null);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x339B;
        if (k[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])m.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WorldUtil03", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            WorldUtil03.k[n11] = WorldUtil03.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil03.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/WorldUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2862;
        if (s[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = q[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])y.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    y.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WorldUtil03", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WorldUtil03.s[n11] = n12;
        }
        return s[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WorldUtil03.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/WorldUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil03.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WorldUtil03.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

