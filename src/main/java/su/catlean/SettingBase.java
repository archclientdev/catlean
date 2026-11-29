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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.Internal11;
import su.catlean.KeyCombiner;
import su.catlean.SettingGroup;
import su.catlean.ReflectionInterop;

public abstract class SettingBase {
    @NotNull
    public static final Internal11 m;
    @NotNull
    private final String a;
    private final Object A;
    private Object r;
    @Nullable
    private SettingGroup o;
    @NotNull
    private Function0 U;
    @NotNull
    private final String v;
    @NotNull
    private static final Json P;
    private static boolean w;
    private static final long c;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] p;
    private static final Integer[] q;
    private static final Map t;

    public SettingBase(@NotNull String id2, long a10, Object defaultValue, Object value, @Nullable SettingGroup group, @NotNull Function0 visible) {
        block9: {
            int n10;
            Collection collection;
            Object object;
            int n11;
            Object object2;
            StringBuilder stringBuilder;
            StringBuilder stringBuilder2;
            block6: {
                a10 = c ^ a10;
                Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingBase.a("e", (int)14799, (long)(0x4AAC1E75EC3D71EBL ^ a10))));
                Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingBase.a("e", (int)17982, (long)(0x35FF36805D8B8E14L ^ a10))));
                this.a = id2;
                this.A = defaultValue;
                this.r = value;
                this.o = group;
                this.U = visible;
                stringBuilder = stringBuilder2 = new StringBuilder();
                SettingBase zf2 = this;
                boolean bl2 = false;
                object2 = new String[]{"-"};
                object2 = StringsKt.split$default((CharSequence)this.a, (String[])object2, false, 0, (int)SettingBase.c("o", (int)27469, (long)(0x2BD79B198106460L ^ a10)), null);
                n11 = 0;
                object = object2;
                collection = new ArrayList();
                boolean bl3 = false;
                Iterator iterator2 = object.iterator();
                while (iterator2.hasNext()) {
                    boolean bl4;
                    Object t10;
                    block7: {
                        block8: {
                            t10 = iterator2.next();
                            String string = (String)t10;
                            boolean bl5 = false;
                            try {
                                n10 = ((CharSequence)string).length();
                                if (a10 < 0L) break block6;
                                if (a10 < 0L) break block7;
                                if (n10 <= 0) break block8;
                                bl4 = true;
                                break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl4 = false;
                    }
                    if (a10 >= 0L) {
                        if (!bl4) continue;
                        bl4 = collection.add(t10);
                    }
                    if (a10 > 0L) continue;
                    break;
                }
                object2 = (List)collection;
                n10 = 0;
            }
            n11 = n10;
            object = object2.iterator();
            while (object.hasNext()) {
                collection = object.next();
                String string = (String)((Object)collection);
                boolean bl6 = false;
                stringBuilder.append(" ");
                String string2 = string.substring(0, 1);
                Intrinsics.checkNotNullExpressionValue(string2, (String)((Object)SettingBase.a("e", (int)8904, (long)(0x63FB71E6011BEAE4L ^ a10))));
                String string3 = string2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string3, (String)((Object)SettingBase.a("e", (int)27703, (long)(0x51C3E480FFAAA412L ^ a10))));
                stringBuilder.append(string3);
                String string4 = string.substring(1);
                Intrinsics.checkNotNullExpressionValue(string4, (String)((Object)SettingBase.a("e", (int)21560, (long)(0x2759A1DD7AE1C11L ^ a10))));
                String string5 = string4.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string5, (String)((Object)SettingBase.a("e", (int)13423, (long)(0x72BAF9A21631FC40L ^ a10))));
                stringBuilder.append(string5);
                if (a10 > 0L) {
                    if (a10 >= 0L) continue;
                    break;
                }
                break block9;
            }
            zf2.v = stringBuilder2.toString();
        }
    }

    public SettingBase(String string, Object object, Object object2, long l10, SettingGroup pj2, Function0 function0, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = c ^ l10) ^ 0x23865C0B4533L;
        if ((n10 & 4) != 0) {
            object2 = object;
        }
        if ((n10 & SettingBase.c("o", (int)618, (long)(0x5D6231B0821128BEL ^ l10))) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingBase.c("o", (int)2884, (long)(0x57121581EC3FA193L ^ l10))) != 0) {
            function0 = SettingBase::u;
        }
        this(string, l11, object, object2, pj2, function0);
    }

    @NotNull
    public final String M() {
        return this.a;
    }

    public final Object x() {
        return this.A;
    }

    public final Object B() {
        return this.r;
    }

    public final void v(Object object) {
        this.r = object;
    }

    @Nullable
    public final SettingGroup s() {
        return this.o;
    }

    public final void F(@Nullable SettingGroup pj2) {
        this.o = pj2;
    }

    @NotNull
    public final Function0 U() {
        return this.U;
    }

    public final void R(long a10, @NotNull Function0 function0) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(function0, (String)((Object)SettingBase.a("e", (int)27633, (long)(0x68804ADC9A0C87B2L ^ a10))));
        this.U = function0;
    }

    @NotNull
    public final String m() {
        return this.v;
    }

    public final Object k(short a10, @Nullable Object thisRef, @NotNull KProperty property, short a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ c;
        Intrinsics.checkNotNullParameter(property, (String)((Object)SettingBase.a("e", (int)17003, (long)(0x2A3E363181640E21L ^ l10))));
        return this.r;
    }

    public final void P(@Nullable Object thisRef, int a10, @NotNull KProperty property, short a11, Object value, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        Intrinsics.checkNotNullParameter(property, (String)((Object)SettingBase.a("e", (int)17284, (long)(0x41B0FDC7934EBFD7L ^ l10))));
        this.r = value;
    }

    public final void r() {
        this.r = this.A;
    }

    public abstract void n(long var1, @NotNull String var3);

    private static final boolean u() {
        return true;
    }

    private static final Unit O(JsonBuilder jsonBuilder) {
        long l10 = c ^ 0x433E22DA499L;
        long cfr_ignored_0 = 0x7EAF81B00AE81568L ^ l10;
        Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        jsonBuilder.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public static final Json K() {
        return P;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        SettingBase.c = KeyCombiner.a(5496421510020723761L, 1505722003139531583L, MethodHandles.lookup().lookupClass()).a(232304899755745L);
                        var20 = SettingBase.c ^ 128240564911970L;
                        SettingBase.g = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)-2401587725817557065L, (long)var20);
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
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "\u00f8\u00fafA5k<\u0094Y~\u00cdq\u00d9\u00a9\u00cdUgophP\u00f0\\\u008a\u000bkZS}\u00b2G\f stfP.\u00d8\u00dat\u0005\u009c\u001d0\u0089hh\u00c1Qf\u00a4\u00ad\u00e2\u009d\u00f5\u0014\u0099\u00ccw\u00f6\u00f8\u008a\u0006\u00cb\u0018\f[$X\u0099\u00a8\u00dd\u00a3-\u00fa\u00c6qle#\u00daX\u00fdzlI\u00e7\u000b70\u00a9\u00b8:A\u00dfZ\u00bf\u008b\u001b\u0012\u0018\u00f6\u00b5V\u00cbQ_.\u00b4G\u00cb}\u0088#\u00fd\u00f6\u008d\u0085\f\u0084!\u00f5\u00ea\u00de8\u00e1\u0090n\u0010o\u001fI\u008f\u00b8\u00ee@\u0097\u0085\u0018\u00d7\u00ef\u00a3#\u008a\u00b7\u00b3\u00e6[I]jG\u00ea/\u00b5\u00ed&\u00b5:\u00ae\u00a2'Y 6)\u0092\u0098\u009a\u00fe,|Q\u00e6\u00fd\u00e4\u00cdm2\u009a\u00b5\u009e\u00d4\u00b0P\u0004\u0002\by\u000b\u00b1\u0087\u001a=AutoGapple\u0010cb\u00bb\u009f\u001d\u00cc\u00fa\u00bd2\u0005j\u0010\u0019\u008e\u00dc\u00c3\u0010L\u009cA\u009e\u0093J\u00b5\n\u00ff\r\n\u00a0\u00f2s\u00c0y";
                        var17_6 = "\u00f8\u00fafA5k<\u0094Y~\u00cdq\u00d9\u00a9\u00cdUgophP\u00f0\\\u008a\u000bkZS}\u00b2G\f stfP.\u00d8\u00dat\u0005\u009c\u001d0\u0089hh\u00c1Qf\u00a4\u00ad\u00e2\u009d\u00f5\u0014\u0099\u00ccw\u00f6\u00f8\u008a\u0006\u00cb\u0018\f[$X\u0099\u00a8\u00dd\u00a3-\u00fa\u00c6qle#\u00daX\u00fdzlI\u00e7\u000b70\u00a9\u00b8:A\u00dfZ\u00bf\u008b\u001b\u0012\u0018\u00f6\u00b5V\u00cbQ_.\u00b4G\u00cb}\u0088#\u00fd\u00f6\u008d\u0085\f\u0084!\u00f5\u00ea\u00de8\u00e1\u0090n\u0010o\u001fI\u008f\u00b8\u00ee@\u0097\u0085\u0018\u00d7\u00ef\u00a3#\u008a\u00b7\u00b3\u00e6[I]jG\u00ea/\u00b5\u00ed&\u00b5:\u00ae\u00a2'Y 6)\u0092\u0098\u009a\u00fe,|Q\u00e6\u00fd\u00e4\u00cdm2\u009a\u00b5\u009e\u00d4\u00b0P\u0004\u0002\by\u000b\u00b1\u0087\u001a=AutoGapple\u0010cb\u00bb\u009f\u001d\u00cc\u00fa\u00bd2\u0005j\u0010\u0019\u008e\u00dc\u00c3\u0010L\u009cA\u009e\u0093J\u00b5\n\u00ff\r\n\u00a0\u00f2s\u00c0y".length();
                        var14_7 = 32;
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
                            var18_3[var16_4++] = SettingBase.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ccKc\u00b4\u009a\u0013\u00b4\u0082\u00eb\b\u00b2\u000eG\u00ca\u0094\u009c(\u00ea\u00a9\u00b7b\u0017\u0099A]h\u00b9\u0097,QV`\u00d3\u00a67\u0005\u009eQ\u00b2\u00e72U$\u00af\u00b4\u0011\u00d2\u008faM\u00b2\\!\u0080\u00de\u00a2\u00b0";
                            var17_6 = "\u00ccKc\u00b4\u009a\u0013\u00b4\u0082\u00eb\b\u00b2\u000eG\u00ca\u0094\u009c(\u00ea\u00a9\u00b7b\u0017\u0099A]h\u00b9\u0097,QV`\u00d3\u00a67\u0005\u009eQ\u00b2\u00e72U$\u00af\u00b4\u0011\u00d2\u008faM\u00b2\\!\u0080\u00de\u00a2\u00b0".length();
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
                            var18_3[var16_4++] = SettingBase.a(var19_9).intern();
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
                SettingBase.e = var18_3;
                SettingBase.f = new String[10];
                SettingBase.t = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00d6}\u00acyq*<\u00fdy\u0088;\u0013e\t\u00aa\u0005v\u008dvWww:\u0010";
                var5_15 = "\u00d6}\u00acyq*<\u00fdy\u0088;\u0013e\t\u00aa\u0005v\u008dvWww:\u0010".length();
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
        SettingBase.p = var6_12;
        SettingBase.q = new Integer[3];
        SettingBase.m = new Internal11(null);
        SettingBase.P = JsonKt.Json$default(null, (Function1<JsonBuilder, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, O(kotlinx.serialization.json.JsonBuilder ), (Lkotlinx/serialization/json/JsonBuilder;)Lkotlin/Unit;)(), 1, null);
    }

    public static void u(boolean bl2) {
        w = bl2;
    }

    public static boolean h() {
        return w;
    }

    public static boolean f() {
        boolean bl2 = SettingBase.h();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw SettingBase.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E5D;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SettingBase", exception);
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
            SettingBase.f[n11] = SettingBase.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SettingBase.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x195C;
        if (q[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = p[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SettingBase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SettingBase.q[n11] = n12;
        }
        return q[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SettingBase.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/SettingBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SettingBase.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

