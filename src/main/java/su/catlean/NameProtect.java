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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.network.PlayerListEntry;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil02;
import su.catlean.api.event.events.render.StringDecomposerEvent;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.EnumHolder142;
import su.catlean.LambdaFn37;
import su.catlean.LambdaFn41;

public final class NameProtect
extends ModuleBase {
    @NotNull
    public static final NameProtect s;
    static final KProperty[] V;
    @NotNull
    private static final LambdaFn37 T;
    @NotNull
    private static final LambdaFn41 o;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private NameProtect(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x33165122AE86L;
        long cfr_ignored_0 = 0x3DC3D9BB38B5204L ^ l10;
        super(l11, "name-protect", CategoryRegistry.V(), null, 4, null);
    }

    @NotNull
    public final String L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x72434A184FECL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)T.k((short)n10, this, V[0], (short)n11, n12);
    }

    @NotNull
    public final EnumHolder142 j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2D715BF12460L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder142)((Object)o.k((short)n10, this, V[1], (short)n11, n12));
    }

    @Flow
    private final void m(StringDecomposerEvent stringDecomposerEvent) {
        long l10 = b ^ 0x48DD4280AE8BL;
        long l11 = l10 ^ 0x37897CA89AEFL;
        stringDecomposerEvent.setString(this.H(stringDecomposerEvent.getString(), l11));
    }

    @NotNull
    public final String H(@NotNull String text, long a10) {
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block8: {
            long l15 = a10 = b ^ a10;
            l14 = l15 ^ 0x57AA4DD3C0FAL;
            l13 = l15 ^ 0xE8CC4AE366EL;
            long l16 = l15 ^ 0x6640F6CD48B3L;
            long l17 = l15 ^ 0x7EE4F56FBF49L;
            l12 = l15 ^ 0x6E897791BB99L;
            l11 = l15 ^ 0x8985C3AAB76L;
            l10 = l15 ^ 0x3986921257D7L;
            try {
                try {
                    Intrinsics.checkNotNullParameter(text, (String)((Object)NameProtect.b("l", (int)4148, (long)(0x2FA9CB63376CA03DL ^ a10))));
                    if (this.O(l17) && this.Z(l16)) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return text;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        String string = null;
        String string2 = Mc.f(l13).getGameProfile().name();
        Intrinsics.checkNotNullExpressionValue(string2, (String)((Object)NameProtect.b("l", (int)7031, (long)(0x37FE4685C296AB79L ^ a10))));
        string = StringsKt.replace$default(text, string2, this.L(l14), false, 4, null);
        if (this.j(l11) != EnumHolder142.ONLY_SELF) {
            Collection collection = Mc.Y(l12).getPlayerList();
            Intrinsics.checkNotNullExpressionValue(collection, (String)((Object)NameProtect.b("l", (int)3809, (long)(0x536B7E5799453EE1L ^ a10))));
            Iterable iterable = collection;
            boolean bl2 = false;
            for (Object t10 : iterable) {
                block10: {
                    PlayerListEntry playerListEntry;
                    block9: {
                        playerListEntry = (PlayerListEntry)t10;
                        boolean bl3 = false;
                        try {
                            if (a10 < 0L) break;
                            if (s.j(l11) == EnumHolder142.ALL) break block9;
                            String string3 = playerListEntry.getProfile().name();
                            Intrinsics.checkNotNullExpressionValue(string3, (String)((Object)NameProtect.b("l", (int)4981, (long)(0x4B14054782372379L ^ a10))));
                            if (!EntityUtil02.n.p(l10, string3)) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    String string4 = playerListEntry.getProfile().name();
                    Intrinsics.checkNotNullExpressionValue(string4, (String)((Object)NameProtect.b("l", (int)4981, (long)(0x4B14054782372379L ^ a10))));
                    string = StringsKt.replace$default(string, string4, s.L(l14), false, 4, null);
                }
                if (a10 >= 0L) continue;
                break;
            }
        }
        return string;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        NameProtect.b = KeyCombiner.a(8237964422573550845L, 155517584922449539L, MethodHandles.lookup().lookupClass()).a(127363705712826L);
                        EnumHolder135 = var20 = NameProtect.b ^ 44868417541408L;
                        var22Fixall = EnumHolder135 ^ 84693655183578L;
                        var24_2 = EnumHolder135 ^ 34950924764997L;
                        var26_3 = EnumHolder135 ^ 67422088592348L;
                        NameProtect.e = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[12];
                        var16_7 = 0;
                        var15_8 = "0\u00ab\u0010\u0087\u00de\u00df\u0090\u0095\u00baj\u00a0\u00a7:1\u001c\"0[\u00fa2v\u001c\u000e4\u008b\u0086x\u00bc\u00bd\u00a5\u0010l\u00f9\u00c7\u00c0\u00b4\u009c\u0013\u00c8\u00eci\b\u00b8YU\u0016\u0088\u0000t\u0003\u00b6\u00e8K\u00cdo)\u00f1\u00ef9\u0099\u00e54J\u0012\u00a1\u0018O\u00cf\u00c2\u00e1B\u008e\u000f\u00d6[\t\u00b4\b\u00d8\u00a0\u00c2\u00c8\u00ef\u00f0)\u00d3\u0000\u00a0\u0080\u00c6\u0010\u00c7\u008c\u009f\u00d7vV\u008b\u00cek\u00c5\u00bb[t\u0081\u0093\u00c3\u0010\u0013\u00ea\u00e5\u00f0\u0005\u0011\u00d7\u00bf,\u0092\u00d6#\u00cd|\u00cfI\u0018fI\u0018\u00b8g\u00d0\u0099\u0087>\u00e0\u00fb`\u008b\u00ad\u009c\u0086\u00a97a\f\u00b8\u00957\u00b8\u0010>e\u0003\u009bo58\u00d7\u0010\u00e7\u00e8\u00dd\u00f2>\u00fe\u0092\u0018\u0086\u00b2\u00da0\u0091\u008d\u00d6\u00cf\u00c0\u0001\u00df\u00c2\u00b3\u00e6g\u0004\u00e2\u00d3\u0090[\u0007\u0098J7\u0010\u00b1\u0005,\u00e0\u0096\u00f7M\u00fe\u0085\u00de4wpD\u00173(\u00f5\u00f8H\u009fH\r\u00de3\u0006\u0090\u0017=]\u00ccv\u00b2\u009c6gU=Vl\u00b4k\u00d4N\u00f7?\t\u00e8\u00d9\u00a3PL\u00cb\u00f6\u008a\u00b4j";
                        var17_9 = "0\u00ab\u0010\u0087\u00de\u00df\u0090\u0095\u00baj\u00a0\u00a7:1\u001c\"0[\u00fa2v\u001c\u000e4\u008b\u0086x\u00bc\u00bd\u00a5\u0010l\u00f9\u00c7\u00c0\u00b4\u009c\u0013\u00c8\u00eci\b\u00b8YU\u0016\u0088\u0000t\u0003\u00b6\u00e8K\u00cdo)\u00f1\u00ef9\u0099\u00e54J\u0012\u00a1\u0018O\u00cf\u00c2\u00e1B\u008e\u000f\u00d6[\t\u00b4\b\u00d8\u00a0\u00c2\u00c8\u00ef\u00f0)\u00d3\u0000\u00a0\u0080\u00c6\u0010\u00c7\u008c\u009f\u00d7vV\u008b\u00cek\u00c5\u00bb[t\u0081\u0093\u00c3\u0010\u0013\u00ea\u00e5\u00f0\u0005\u0011\u00d7\u00bf,\u0092\u00d6#\u00cd|\u00cfI\u0018fI\u0018\u00b8g\u00d0\u0099\u0087>\u00e0\u00fb`\u008b\u00ad\u009c\u0086\u00a97a\f\u00b8\u00957\u00b8\u0010>e\u0003\u009bo58\u00d7\u0010\u00e7\u00e8\u00dd\u00f2>\u00fe\u0092\u0018\u0086\u00b2\u00da0\u0091\u008d\u00d6\u00cf\u00c0\u0001\u00df\u00c2\u00b3\u00e6g\u0004\u00e2\u00d3\u0090[\u0007\u0098J7\u0010\u00b1\u0005,\u00e0\u0096\u00f7M\u00fe\u0085\u00de4wpD\u00173(\u00f5\u00f8H\u009fH\r\u00de3\u0006\u0090\u0017=]\u00ccv\u00b2\u009c6gU=Vl\u00b4k\u00d4N\u00f7?\t\u00e8\u00d9\u00a3PL\u00cb\u00f6\u008a\u00b4j".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = NameProtect.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00011\u00f3O\u00d6\u009b\u00d7MB\u00b7\u0015\u0006\u00d1uY\u00f0\u00d2+<hp\u00c3\u00d8\u00be8q]R\u00a4\u00c0\u00acpT~\u0084\r\u00b6\u00f5\u00a5\u009f\u00cb\u0095\u0002\u00f8\u00c2\u0083\u00053\u00eb8`\u0013I2\u0086e\u0089S\u0099y\u0018O\u00fc4\u00a5uBJ\u00f4\u00d3z@r'\u00f7y&\u009e\u00a1\u00a5K";
                            var17_9 = "\u00011\u00f3O\u00d6\u009b\u00d7MB\u00b7\u0015\u0006\u00d1uY\u00f0\u00d2+<hp\u00c3\u00d8\u00be8q]R\u00a4\u00c0\u00acpT~\u0084\r\u00b6\u00f5\u00a5\u009f\u00cb\u0095\u0002\u00f8\u00c2\u0083\u00053\u00eb8`\u0013I2\u0086e\u0089S\u0099y\u0018O\u00fc4\u00a5uBJ\u00f4\u00d3z@r'\u00f7y&\u009e\u00a1\u00a5K".length();
                            var14_10 = 24;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = NameProtect.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                NameProtect.c = var18_6;
                NameProtect.d = new String[12];
                var1_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_14 = 1; var2_14 < 8; ++var2_14) {
                    v10 = v10;
                    v10[var2_14] = (byte)(var20 << var2_14 * 8 >>> 56);
                }
                var1_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_15 = new long[WatermarkWidget];
                var4_16 = 0;
                var5_17 = "\u00fa\u0011\u00d1\u00d8\u009d}\u00ca\u00c1<\fQ\u00e6\u00b8\u00a9A\u00a1";
                var6_18 = "\u00fa\u0011\u00d1\u00d8\u009d}\u00ca\u00c1<\fQ\u00e6\u00b8\u00a9A\u00a1".length();
                var3_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var0_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var3_19 < var6_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
            v11 = var4_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var1_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        var28_23 = new KProperty[WatermarkWidget];
        7079999126082332315L ^ var20;
        1902354239258687772L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(NameProtect.class, "name", "getName()Ljava/lang/String;", 0));
        2497556660455994067L ^ var20;
        8710536459424821948L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(NameProtect.class, "replace", "getReplace()Lsu/catlean/EnumHolder142;", 0));
        NameProtect.V = var28_23;
        NameProtect.s = new NameProtect(var22Fixall);
        4930349362672811548L ^ var20;
        7882661253644814422L ^ var20;
        NameProtect.T = SettingFactory.P(NameProtect.s, "name", var24_2, "catlean.su", null, null, (int)var0_15[0], null);
        8908716064416187765L ^ var20;
        NameProtect.o = SettingFactory.M((ModuleApi)NameProtect.s, "replace", EnumHolder142.FRIENDS, null, null, (int)var0_15[1], null, var26_3);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x46D;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NameProtect", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            NameProtect.d[n11] = NameProtect.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NameProtect.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NameProtect" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NameProtect.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

