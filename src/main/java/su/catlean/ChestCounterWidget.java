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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.state.property.Property;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;

public final class ChestCounterWidget
extends WidgetBase {
    @NotNull
    public static final ChestCounterWidget I;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;

    private ChestCounterWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x53640D76FD1FL;
        long cfr_ignored_0 = 0x79B0E22C920A2DD0L ^ l10;
        super("chest-counter-widget", l11);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x353B03A8963FL;
        long l12 = l10 ^ 0x370E370E1FB6L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)ChestCounterWidget.b("w", (int)32026, (long)(0x23B40D6A66C84506L ^ a10))));
        Pair pair = this.H(l12);
        DrawContext drawContext = context;
        ChestCounterWidget nl2 = this;
        boolean bl2 = false;
        String string = (String)((Object)ChestCounterWidget.b("w", (int)9785, (long)(0x3FA51630749B9E24L ^ a10))) + pair.getFirst() + (String)((Object)ChestCounterWidget.b("w", (int)219, (long)(0x30589E90BEB0B8C3L ^ a10))) + pair.getSecond();
        nl2.G(drawContext, l11, string);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final Pair H(long var1Fixall) {
        block18: {
            EnumHolder135 = (var1Fixall = ChestCounterWidget.c ^ var1Fixall) ^ 34960802621186L;
            var3_2 = (int)(EnumHolder135 >>> 48);
            var4_3 = (int)(EnumHolder135 << 16 >>> 32);
            var5_4 = (int)(EnumHolder135 << 48 >>> 48);
            var7_5 = 0;
            var8_6 = 0;
            var6_7 = ReflectionInterop.a("A", (long)-2282458963931868693L, (long)var1Fixall);
            try {
                block15: {
                    block16: {
                        var9_8 = EntityUtil28.o.G();
                        var10_10 = false;
                        var11_11 = var9_8;
                        var12_12 = new ArrayList<E>();
                        var13_13 = false;
                        var14_15 = var11_11.iterator();
                        while (var14_15.hasNext()) {
                            block17: {
                                var15_17 /* !! */  = var14_15.next();
                                if (var1Fixall <= 0L) break block15;
                                Proxy = var15_17 /* !! */  instanceof ChestBlockEntity;
                                if (var6_7 != null) break block16;
                                try {
                                    block20: {
                                        if (var6_7 != null) break block17;
                                        break block20;
                                        catch (Exception ShaderManager) {
                                            throw new Exception();
                                        }
                                    }
                                    if (!Proxy) continue;
                                }
                                catch (Exception Internal36) {
                                    throw new Exception();
                                }
                                var12_12.add(var15_17 /* !! */ );
                            }
                            if (var6_7 == null) continue;
                            break;
                        }
                        var9_8 = (List)var12_12;
                        if (var1Fixall < 0L) break block15;
                        Proxy = false;
                    }
                    var10_10 = Proxy;
                }
                block9: for (Collection<T> var12_12 : var9_8) {
                    while (true) {
                        block21: {
                            block22: {
                                block19: {
                                    var13_14 = (ChestBlockEntity)var12_12;
                                    var14_16 = false;
                                    ReflectionUtil156 = Mc.i((char)var3_2, var4_3, (short)var5_4).getBlockState(var13_14.getPos()).get((Property)ChestBlock.CHEST_TYPE);
                                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)ChestCounterWidget.b("w", (int)20564, (long)(4385099369576689472L ^ var1Fixall)));
                                    var15_17 /* !! */  = (ChestType)ReflectionUtil156;
                                    try {
                                        if (var6_7 != null) break block18;
                                        if (var15_17 /* !! */  != ChestType.SINGLE) break block19;
                                    }
                                    catch (Exception EnumHolder136) {
                                        throw new Exception();
                                    }
                                    var16_18 = var7_5;
                                    var7_5 = var16_18 + 1;
                                    EnumHolder137 = var6_7;
                                    if (var1Fixall < 0L) break block21;
                                    if (EnumHolder137 == null) break block22;
                                }
                                var16_18 = var8_6;
                                var8_6 = var16_18 + 1;
                            }
                            EnumHolder137 = var6_7;
                        }
                        if (EnumHolder137 == null) continue block9;
                        break;
                    }
                    break;
                }
                if (var1Fixall < 0L) ** continue;
            }
            catch (Exception var9_9) {
                // empty catch block
            }
        }
        return new Pair<Integer, Integer>(var7_5, var8_6 / WatermarkWidget);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ChestCounterWidget.c = KeyCombiner.a(-8283556763964087357L, 8123344677368568618L, MethodHandles.lookup().lookupClass()).a(126809709643890L);
                var9 = ChestCounterWidget.c ^ 27697078416207L;
                var11Fixall = var9 ^ 80999380890236L;
                ChestCounterWidget.i = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_3] = (byte)(var9 << var1_3 * 8 >>> 56);
                }
                var0_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_4 = new String[5];
                var5_5 = 0;
                var4_6 = "\u00d4\u00de`\u0095Gs\u00cc\u00c9\u0091V\u0097\u00fc$.\u008e' P.\u00b7\u0081\u00a3N\u00c4\u0081\u00b3\u008e\u0001\u00a0\u000f\u00dc\u00fbM\u00b4l/\u00b0\u00c8a}\u00da&h\u00e7\\\u00b8\u001d\u00a1J(\u00e0z\u000b\u00d7p\u00fa\u00b72\u00e6\u00019*2E/\u00bfy\u00fe.E\u00b5HM\u00b3(\u0080U]\u0015\u00ed\u00e7w\u0017o\u0092\u00cb[(\u0006P";
                var6_7 = "\u00d4\u00de`\u0095Gs\u00cc\u00c9\u0091V\u0097\u00fc$.\u008e' P.\u00b7\u0081\u00a3N\u00c4\u0081\u00b3\u008e\u0001\u00a0\u000f\u00dc\u00fbM\u00b4l/\u00b0\u00c8a}\u00da&h\u00e7\\\u00b8\u001d\u00a1J(\u00e0z\u000b\u00d7p\u00fa\u00b72\u00e6\u00019*2E/\u00bfy\u00fe.E\u00b5HM\u00b3(\u0080U]\u0015\u00ed\u00e7w\u0017o\u0092\u00cb[(\u0006P".length();
                var3_8 = 16;
                var2_9 = -1;
lbl22:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_9;
                    ReflectionUtil156 = var4_6.substring(Internal36, Internal36 + var3_8);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = ChestCounterWidget.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "\u0081\u001f\u00f3\u0090l\u00ab\u008ds\u0092\u00d4\u0094\u00aa >\u00e6\u008f\u001d!\u00f6\u00b7u\u00b7\u009a;\u0010B,W\u00d4\u00dc%\\F\u00df\u00f6\u009f\u00f1+\u00ddH8";
                    var6_7 = "\u0081\u001f\u00f3\u0090l\u00ab\u008ds\u0092\u00d4\u0094\u00aa >\u00e6\u008f\u001d!\u00f6\u00b7u\u00b7\u009a;\u0010B,W\u00d4\u00dc%\\F\u00df\u00f6\u009f\u00f1+\u00ddH8".length();
                    var3_8 = 24;
                    var2_9 = -1;
lbl36:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_9;
                        ReflectionUtil156 = var4_6.substring(EnumHolder137, EnumHolder137 + var3_8);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = ChestCounterWidget.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_10 = var0_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        ChestCounterWidget.d = var7_4;
        ChestCounterWidget.e = new String[5];
        ChestCounterWidget.I = new ChestCounterWidget(var11Fixall);
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5FAA;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ChestCounterWidget", exception);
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
            ChestCounterWidget.e[n11] = ChestCounterWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ChestCounterWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ChestCounterWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChestCounterWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

