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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.AbstractScreen;

public final class LambdaFn34
extends AbstractScreen {
    @NotNull
    private final List J;
    @NotNull
    private final Function1 Z;
    private static final long c;
    private static final String[] h;
    private static final String[] i;
    private static final Map r;

    public LambdaFn34(@NotNull List list, char a10, @NotNull Function1 clickAction, long a11) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ c;
        long l11 = l10 ^ 0x2A376E29E4F8L;
        Intrinsics.checkNotNullParameter(list, (String)((Object)LambdaFn34.c("o", (int)3721, (long)(0xBFD0EC51ADE238L ^ l10))));
        Intrinsics.checkNotNullParameter(clickAction, (String)((Object)LambdaFn34.c("o", (int)24736, (long)(0x1304678D33EE8C10L ^ l10))));
        super((String)((Object)LambdaFn34.c("o", (int)2045, (long)(0x47B1B02068E1EB4FL ^ l10))), l11);
        this.J = list;
        this.Z = clickAction;
    }

    @NotNull
    public final List T() {
        return this.J;
    }

    @NotNull
    public final Function1 N() {
        return this.Z;
    }

    @Override
    @NotNull
    protected List t(long l10) {
        DefaultedRegistry defaultedRegistry = Registries.ITEM;
        Intrinsics.checkNotNullExpressionValue(defaultedRegistry, (String)((Object)LambdaFn34.c("o", (int)32206, (long)(0xC7B3D67FD08727L ^ l10))));
        return CollectionsKt.toList((Iterable)defaultedRegistry);
    }

    @NotNull
    protected String E(long a10, @NotNull Item item) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)LambdaFn34.c("o", (int)3396, (long)(0x7C7B5A00C8C6188FL ^ a10))));
        String string = item.getName().getString();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)LambdaFn34.c("o", (int)6500, (long)(0x7EE87D23AF8A0CADL ^ a10))));
        return string;
    }

    protected boolean Q(@NotNull Item item, long a10) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)LambdaFn34.c("o", (int)12765, (long)(0x55CF5C8369A5274L ^ a10))));
        return this.J.contains(item);
    }

    public void i(int a10, @NotNull DrawContext context, int a11, char a12, float x10, float y10, @NotNull Item item) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        Intrinsics.checkNotNullParameter(context, (String)((Object)LambdaFn34.c("o", (int)11662, (long)(0x6B7079A525C8E62BL ^ l10))));
        Intrinsics.checkNotNullParameter(item, (String)((Object)LambdaFn34.c("o", (int)12765, (long)(0x55CF7BD7F757A7EL ^ l10))));
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x10 + 8.0f, y10);
        context.drawItem(item.getDefaultStack(), 0, 0);
        context.getMatrices().popMatrix();
    }

    protected void k(int a10, @NotNull Item item, short a11, int a12) {
        block6: {
            boolean bl2;
            Item item2;
            List list;
            block4: {
                List list2;
                block5: {
                    long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
                    CallSite callSite = ReflectionInterop.a("A", (long)6522221626095851654L, (long)l10);
                    Intrinsics.checkNotNullParameter(item, (String)((Object)LambdaFn34.c("o", (int)12765, (long)(0x55C988BB19E2AA5L ^ l10))));
                    this.Z.invoke(item);
                    list2 = this.J;
                    boolean bl3 = false;
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            list = list2;
                            item2 = item;
                            if (callSite2 != null) break block4;
                            if (!list.contains(item2)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = list2.remove(item);
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                list = list2;
                item2 = item;
            }
            bl2 = list.add(item2);
        }
    }

    @Override
    public String Z(Object item, long a10) {
        long l10 = a10 ^ 0x467CF9788E04L;
        return this.E(l10, (Item)item);
    }

    @Override
    public boolean d(long a10, Object item) {
        long l10 = a10 ^ 0x6CC08159872FL;
        return this.Q((Item)item, l10);
    }

    @Override
    public void h(DrawContext context, float x10, float y10, Object component, long a10) {
        long l10 = a10 ^ 0x499263505442L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        this.i(n10, context, n11, (char)n12, x10, y10, (Item)component);
    }

    @Override
    public void C(int a10, short a11, Object item, int a12) {
        long l10 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
        long l11 = l10 ^ 0x17ED30B022D1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.k(n10, (Item)item, (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                LambdaFn34.c = KeyCombiner.a(8253704210890327685L, 3126701364737748226L, MethodHandles.lookup().lookupClass()).a(256122481591681L);
                LambdaFn34.r = new HashMap<K, V>(13);
                var0 = LambdaFn34.c ^ 28350380387291L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "\u00b5\u00dc\u007f=\u00dd\u00e5K\u000e\u009c\u0018\u00f4\u00a2\u00894\u00f5\u00c0\u0018\u00c2\u008b,\u008b<|\u0091\u0086\u0010j\u00ed3\u00e1Ru\u00c34ps\u0012\u00b0\u008d\u00f1\u0010\u0010\u00e3\u00b3\u009f\u00a2\u001bi\u0094\u00d4+W\u0095*\u00ee\u00c9\t\u00ff \u009bkiS\u00ccI\u00af\u00eb0\u009a\u00a4\u00a5@\u00dbV\u008352\u00ab6\u0001\u00d4\u00f6\u00e3\u00beP_R\u00a4\u00c7\u0006<\u0010\u00c0#1\u00fd.\u00a8\u00ba\u00fb\u0081\u00c3:\u00d7<\u0018\"M \u00db\u0015\u00e1\u00a8C\u0004j\u0016\u00e3\u001f4\u0003\u00ed\u00cek\u00d7\u00b1\u00c3\u000f\u0004\u0011\u00c5l\u007f\u00bdr$\u00c4Jw0\u0011";
                var8_6 = "\u00b5\u00dc\u007f=\u00dd\u00e5K\u000e\u009c\u0018\u00f4\u00a2\u00894\u00f5\u00c0\u0018\u00c2\u008b,\u008b<|\u0091\u0086\u0010j\u00ed3\u00e1Ru\u00c34ps\u0012\u00b0\u008d\u00f1\u0010\u0010\u00e3\u00b3\u009f\u00a2\u001bi\u0094\u00d4+W\u0095*\u00ee\u00c9\t\u00ff \u009bkiS\u00ccI\u00af\u00eb0\u009a\u00a4\u00a5@\u00dbV\u008352\u00ab6\u0001\u00d4\u00f6\u00e3\u00beP_R\u00a4\u00c7\u0006<\u0010\u00c0#1\u00fd.\u00a8\u00ba\u00fb\u0081\u00c3:\u00d7<\u0018\"M \u00db\u0015\u00e1\u00a8C\u0004j\u0016\u00e3\u001f4\u0003\u00ed\u00cek\u00d7\u00b1\u00c3\u000f\u0004\u0011\u00c5l\u007f\u00bdr$\u00c4Jw0\u0011".length();
                var5_7 = 16;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = LambdaFn34.c(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00ecc`\u00e6>\u0013\u0007\u00d3\u00b3\u0016\u0085C\u00e1$\u00c8x\u0010\u009d\u0014\u00d4\u00d1\u0085\u0015\u00fc\u00f2\u008f\u00b0\u00db\u00b5\u0084O\u00a2\u00e9";
                    var8_6 = "\u00ecc`\u00e6>\u0013\u0007\u00d3\u00b3\u0016\u0085C\u00e1$\u00c8x\u0010\u009d\u0014\u00d4\u00d1\u0085\u0015\u00fc\u00f2\u008f\u00b0\u00db\u00b5\u0084O\u00a2\u00e9".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = LambdaFn34.c(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        LambdaFn34.h = var9_3;
        LambdaFn34.i = new String[8];
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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

    private static String c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x40A6;
        if (i[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])r.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn34", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = h[n11].getBytes("ISO-8859-1");
            LambdaFn34.i[n11] = LambdaFn34.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn34.c(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn34" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn34.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

