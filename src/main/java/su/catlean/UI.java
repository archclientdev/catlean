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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.EnumHolder55;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder121;
import su.catlean.EnumHolder156;
import su.catlean.LambdaFn41;

public final class UI
extends ModuleBase {
    @NotNull
    public static final UI e;
    static final KProperty[] T;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final LambdaFn41 b;
    @NotNull
    private static final LambdaFn41 t;
    private static boolean S;
    private static final long c;
    private static final String[] d;
    private static final String[] f;
    private static final Map g;

    private UI(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1AAF32A73484L;
        long cfr_ignored_0 = 0x7D52F1B803F929FCL ^ l10;
        super(l11, "UI", CategoryRegistry.V(), null, 4, null);
    }

    @NotNull
    public final EnumHolder121 S(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6CB89B872A5BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder121)((Object)W.k((short)n10, this, T[0], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder156 M(char c10, short s10, int n10) {
        EnumHolder156 z52;
        block4: {
            boolean bl2;
            long l10;
            block6: {
                block5: {
                    l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
                    long l11 = l10 ^ 0x64A94E7EE0DEL;
                    int n11 = (int)(l11 >>> 48);
                    int n12 = (int)(l11 << 16 >>> 48);
                    int n13 = (int)(l11 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)1406122167738650432L, (long)l10);
                    try {
                        try {
                            z52 = (EnumHolder156)((Object)b.k((short)n11, this, T[1], (short)n12, n13));
                            if (ReflectionInterop.a("A", (long)1428958657977718462L, (long)l10) != null) break block4;
                            if (callSite == false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)1416394390174622326L, (long)l10);
        }
        return z52;
    }

    @NotNull
    public final EnumHolder55 p(short s10, int n10, short s11) {
        EnumHolder55 ge2;
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x40C61C260A95L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)-478920318807052001L, (long)l10);
        try {
            ge2 = (EnumHolder55)((Object)t.k((short)n11, this, T[WatermarkWidget], (short)n12, n13));
            if (callSite != false) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-475981588095092001L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return ge2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        UI.c = KeyCombiner.a(4052358122364609005L, 311834234511702939L, MethodHandles.lookup().lookupClass()).a(25695999748096L);
                        EnumHolder135 = var20 = UI.c ^ 112148246078358L;
                        var22Fixall = EnumHolder135 ^ 45694542318702L;
                        var24_2 = EnumHolder135 ^ 135405798879238L;
                        Proxy = EnumHolder135 ^ 120237895804543L;
                        var26_3 = (int)(Proxy >>> 56);
                        var27_4 = (int)(Proxy << 8 >>> 32);
                        var28_5 = (int)(Proxy << 40 >>> 40);
                        UI.g = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)-7519918583858435025L, (long)var20);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[10];
                        var16_9 = 0;
                        var15_10 = "\u00b7\u00c4\u000f\r\u008f\u00ea\u00a4e\u00bc\u00a7h\u00e6E\u00cfD\u00cb\u00c3\u00fc'\u00c0\u0017u?\u00e7\u0010}\u00bf\u00dd\u00fd$\u00b9 \u0092Y1\u00ec=\u00f3\u00ed\u0017D\u0018\u00a2\u00c3\u000b\u00da\u00d0\u00de.m\u00b2\u0004x\u009a\u00e4k\u0001@\u0084\u0087\u001c\u0087Y\u00f8]\u008f\u00181/\u0010\u0087\u00a6\u0007\u0002O*\u0086\u0088\u00e0\u00af#\u00e8\u00f9gX\u00cb\u009a34\u00dc\u009f\u0080\u00a2N\u00a75\u0087\u0016n\u0006)\u00a6\u00f8%\u00ca\u00a5\u00e7z\u00d3\u00cd\u00d4\u0094\u0005\u00bf\u00c8\u00e3x\u00cb\u00af0\u0006B\u00bd\u0082\u00cb\u00bb\u00dav\\\u009d\u00c8\u009a\u00b93:\u00db\u00a9*+\u00fa \u0098\u00a3\u0016\u00d5\u00b48\u001e+ \u00ef\u00bal=f\u00f2aw\u00f1J\u0006\u00ef\u00b2\u00c5d=\u00af\u00d4\u001d\u00e1{\u0019t4\u00b6xH&[\u0090S\u00ab\u0012\u008f\u009c\u0082\u00a4\u00ffSh!)\u00a3\u0091!\u00e4\u0082\u00a2|\u00b7\u00eaK\u00c1S~\u00f2\u00fb\u009d\u001an]*y\u00e7\u00a05\u00ec\u00fb\u0097o \u00b4\u00f5\u00f8[\u00ed\bX\u00ec\u00a3\u0089\u00d9\u0007\u00e1+\u00f2pK\u00eft\u0001\u00a8o\u00dboB\u00c1\u00a2V\u00acC\u00a0\u00dc\u0018\u0004*\u00f6\u008e<y\u00c1\u0012\u00e4\u00b03\u00da\u00a5\u00f9\u00c8y\u00ef`\u00e3Z#\u00ea\u00e0\u00a38'\u0015)\u00a4\u0096XI\u00c1\u00b7Al}\u0002s*\u0007\u00f4\u00cb\u00fe\u0093\u0011\u00e2\u00e6\u00d0\u00fa},\u00b4\u00b5c`|\u00a4\u0004m\u00f4\u00d66f\u00ee>\u00bb:F\u00f7\u0015\u00fd\u00a4\u00cd\u001a\u001bi\u00d1\u00bc1\u001e";
                        var17_11 = "\u00b7\u00c4\u000f\r\u008f\u00ea\u00a4e\u00bc\u00a7h\u00e6E\u00cfD\u00cb\u00c3\u00fc'\u00c0\u0017u?\u00e7\u0010}\u00bf\u00dd\u00fd$\u00b9 \u0092Y1\u00ec=\u00f3\u00ed\u0017D\u0018\u00a2\u00c3\u000b\u00da\u00d0\u00de.m\u00b2\u0004x\u009a\u00e4k\u0001@\u0084\u0087\u001c\u0087Y\u00f8]\u008f\u00181/\u0010\u0087\u00a6\u0007\u0002O*\u0086\u0088\u00e0\u00af#\u00e8\u00f9gX\u00cb\u009a34\u00dc\u009f\u0080\u00a2N\u00a75\u0087\u0016n\u0006)\u00a6\u00f8%\u00ca\u00a5\u00e7z\u00d3\u00cd\u00d4\u0094\u0005\u00bf\u00c8\u00e3x\u00cb\u00af0\u0006B\u00bd\u0082\u00cb\u00bb\u00dav\\\u009d\u00c8\u009a\u00b93:\u00db\u00a9*+\u00fa \u0098\u00a3\u0016\u00d5\u00b48\u001e+ \u00ef\u00bal=f\u00f2aw\u00f1J\u0006\u00ef\u00b2\u00c5d=\u00af\u00d4\u001d\u00e1{\u0019t4\u00b6xH&[\u0090S\u00ab\u0012\u008f\u009c\u0082\u00a4\u00ffSh!)\u00a3\u0091!\u00e4\u0082\u00a2|\u00b7\u00eaK\u00c1S~\u00f2\u00fb\u009d\u001an]*y\u00e7\u00a05\u00ec\u00fb\u0097o \u00b4\u00f5\u00f8[\u00ed\bX\u00ec\u00a3\u0089\u00d9\u0007\u00e1+\u00f2pK\u00eft\u0001\u00a8o\u00dboB\u00c1\u00a2V\u00acC\u00a0\u00dc\u0018\u0004*\u00f6\u008e<y\u00c1\u0012\u00e4\u00b03\u00da\u00a5\u00f9\u00c8y\u00ef`\u00e3Z#\u00ea\u00e0\u00a38'\u0015)\u00a4\u0096XI\u00c1\u00b7Al}\u0002s*\u0007\u00f4\u00cb\u00fe\u0093\u0011\u00e2\u00e6\u00d0\u00fa},\u00b4\u00b5c`|\u00a4\u0004m\u00f4\u00d66f\u00ee>\u00bb:F\u00f7\u0015\u00fd\u00a4\u00cd\u001a\u001bi\u00d1\u00bc1\u001e".length();
                        var14_12 = 24;
                        var13_13 = -1;
lbl29:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_13;
                            EnumHolder137 = var15_10.substring(EnumHolder136, EnumHolder136 + var14_12);
                            ReflectionUtil157 = -1;
                            break block16;
                            break;
                        }
lbl34:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = UI.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "\u009d\u0004\u00a3y\u00acol8\u00fbJ\u0081\u00e8W\u00d1\u00c0'b\u00ed\u000b\u00fa\u00a9\u00ef\u008e\u00dd0\u0097\u00d6\u00f4|C\u00a6N\u00e5\u001dh\u00bc\u00fb\u00d5\u008c&\u0093!\u00e5\u0007!L\u0018\u00e8H\u0080z:Xc\u00e7~\u0005z \u00fbA\u00dd\u00ef\u00d4o\u00cc\u00f3\u0007\u00e7\u0086\u000e\u00d0\n";
                            var17_11 = "\u009d\u0004\u00a3y\u00acol8\u00fbJ\u0081\u00e8W\u00d1\u00c0'b\u00ed\u000b\u00fa\u00a9\u00ef\u008e\u00dd0\u0097\u00d6\u00f4|C\u00a6N\u00e5\u001dh\u00bc\u00fb\u00d5\u008c&\u0093!\u00e5\u0007!L\u0018\u00e8H\u0080z:Xc\u00e7~\u0005z \u00fbA\u00dd\u00ef\u00d4o\u00cc\u00f3\u0007\u00e7\u0086\u000e\u00d0\n".length();
                            var14_12 = 24;
                            var13_13 = -1;
lbl43:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_13;
                                EnumHolder137 = var15_10.substring(RenderUtil08, RenderUtil08 + var14_12);
                                ReflectionUtil157 = 0;
                                break block16;
                                break;
                            }
                            break;
                        }
lbl48:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = UI.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block17;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl60:
                        // 1 sources

                        ** continue;
                    }
                }
                UI.d = var18_8;
                UI.f = new String[10];
                var1_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var2_16 = 1; var2_16 < 8; ++var2_16) {
                    v11 = v11;
                    v11[var2_16] = (byte)(var20 << var2_16 * 8 >>> 56);
                }
                var1_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var0_17 = new long[3];
                var4_18 = 0;
                var5_19 = "\u001ar`\u009f\u00c2n\u00d0^\u00f9\u009f\u0097?AutoAuth\u00e5\u0099\u00b2Q\u0086\u00f7t@*U";
                var6_20 = "\u001ar`\u009f\u00c2n\u00d0^\u00f9\u009f\u0097?AutoAuth\u00e5\u0099\u00b2Q\u0086\u00f7t@*U".length();
                var3_21 = 0;
                while (true) {
                    break block18;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    var0_17[v12] = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
                    if (var3_21 < var6_20) ** continue;
                    break block19;
                    break;
                }
            }
            var7_22 = var5_19.substring(var3_21, var3_21 += 8).getBytes("ISO-8859-1");
            v12 = var4_18++;
            var8_23 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
            var10_24 = var1_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            ** while (true)
        }
        var29_25 = new KProperty[3];
        try {
            5792154738326791320L ^ var20;
            4777062841606332357L ^ var20;
            var29_25[0] = Reflection.property1(new PropertyReference1Impl(UI.class, "moduleMode", "getModuleMode()Lsu/catlean/EnumHolder121;", 0));
            8654390173552802739L ^ var20;
            916489176188223697L ^ var20;
            var29_25[1] = Reflection.property1(new PropertyReference1Impl(UI.class, "moduleText", "getModuleText()Lsu/catlean/EnumHolder156;", 0));
            4283875027289019113L ^ var20;
            7039779435960143651L ^ var20;
            var29_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(UI.class, "linesMode", "getLinesMode()Lsu/catlean/client/features/modules/utility/misc/ui/UI$Lines;", 0));
            UI.T = var29_25;
            UI.e = new UI(var22Fixall);
            8333916487126812692L ^ var20;
            UI.W = SettingFactory.M((ModuleApi)UI.e, "module-mode", EnumHolder121.DEFAULT, null, null, (int)var0_17[WatermarkWidget], null, var24_2);
            8386621256026162836L ^ var20;
            UI.b = SettingFactory.M((ModuleApi)UI.e, "module-text", EnumHolder156.CENTER, null, null, (int)var0_17[0], null, var24_2);
            1761855792650479366L ^ var20;
            UI.t = SettingFactory.M((ModuleApi)UI.e, "lines-mode", EnumHolder55.NEW, null, null, (int)var0_17[0], null, var24_2);
            if (UI.e.E((byte)var26_3, var27_4, var28_5).y() == -1) {
                UI.e.E((byte)var26_3, var27_4, var28_5).Z((int)var0_17[1]);
            }
        }
        catch (NumberFormatException v13) {
            throw new NumberFormatException();
        }
    }

    public static void Y(boolean bl2) {
        S = bl2;
    }

    public static boolean L() {
        return S;
    }

    public static boolean h() {
        boolean bl2 = UI.L();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw UI.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6B7A;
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
                throw new RuntimeException("su/catlean/UI", exception);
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
            UI.f[n11] = UI.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = UI.a(n10, l10);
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
            throw new RuntimeException("su/catlean/UI" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UI.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

