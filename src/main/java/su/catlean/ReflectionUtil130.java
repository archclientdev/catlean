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

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.MacroConfig;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ChatMacro;
import su.catlean.SettingMacro;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ItemMacro;
import su.catlean.Internal41;

public final class ReflectionUtil130
implements Internal41 {
    @NotNull
    private final Json h;
    @NotNull
    private final File J;
    public List Z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil130(char a10, int a11, @NotNull Json json, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil130.a("t", (int)14230, (long)(0xDAA7A8119642157L ^ l10))));
        this.h = json;
        this.J = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil130.a("t", (int)15744, (long)(0x13F861C3A897AB43L ^ l10))));
    }

    @NotNull
    public final List V(long l10) {
        l10 = a ^ l10;
        try {
            List list = this.Z;
            if (list != null) {
                return list;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil130.a("t", (int)22578, (long)(0x5897BC4BF4B745E4L ^ l10))));
        return null;
    }

    public final void O(@NotNull List list, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)ReflectionUtil130.a("t", (int)16550, (long)(0x2B82E57624592544L ^ a10))));
        this.Z = list;
    }

    @Override
    public void N(long l10) {
        List list;
        ReflectionUtil130 rr2;
        long l11;
        block5: {
            Object object;
            block4: {
                l11 = l10 ^ 0x6CD346166C7AL;
                try {
                    rr2 = this;
                    if (!this.J.createNewFile()) break block4;
                    list = new ArrayList();
                    break block5;
                }
                catch (Exception exception) {
                    throw new Exception();
                }
            }
            ReflectionUtil130 rr3 = rr2;
            try {
                Object object2 = this.h;
                Object object3 = FilesKt.readText$default(this.J, null, 1, null);
                boolean bl2 = false;
                ((Json)object2).getSerializersModule();
                object = (MacroConfig)((Json)object2).decodeFromString(MacroConfig.C.U(), (String)object3);
                object3 = object2 = (List)new ArrayList();
                ReflectionUtil130 rr4 = rr3;
                bl2 = false;
                object3.addAll(((MacroConfig)object).U());
                object3.addAll(((MacroConfig)object).G());
                object3.addAll(((MacroConfig)object).D());
                rr2 = rr4;
                object = object2;
            }
            catch (Exception exception) {
                rr2 = rr3;
                Mc.T().warn((String)((Object)ReflectionUtil130.a("t", (int)15860, (long)(0x20C022C265EF6991L ^ l10))));
                object = new ArrayList();
            }
            list = object;
        }
        rr2.O(list, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void i(long var1Fixall) {
        EnumHolder135 = var1Fixall;
        Proxy = EnumHolder135 ^ 108051564953450L;
        var3_2 = (int)(Proxy >>> 48);
        var4_3 = (int)(Proxy << 16 >>> 32);
        var5_4 = (int)(Proxy << 48 >>> 48);
        var6_5 = EnumHolder135 ^ 64807537142783L;
        var9_6 = this.h;
        var12_7 = this.V(var6_5);
        var21_8 /* !! */  = this.J;
        var13_9 = false;
        var14_11 = var12_7;
        var8_14 = ReflectionInterop.a("A", (long)-25804542452460048L, (long)var1Fixall);
        var15_15 = new ArrayList<E>();
        var16_17 = false;
        block6: for (Object var18_22 : var14_11) {
            block12: {
                block13: {
                    try {
                        ShaderManager /* !! */  = var18_22;
                        while (true) {
                            Internal36 /* !! */  = ShaderManager /* !! */  instanceof ChatMacro;
                            if (var1Fixall <= 0L) break block12;
                            if (var8_14 != false) break block13;
                            if (!Internal36 /* !! */ ) continue block6;
                            break;
                        }
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new Exception();
                    }
                    var15_15.add(var18_22);
                }
                Internal36 /* !! */  = var8_14;
            }
            if (!Internal36 /* !! */ ) continue;
            ShaderManager /* !! */  = (T)new int[4];
            if (var1Fixall <= 0L) ** continue;
            ReflectionInterop.a("A", ShaderManager /* !! */ , (long)-25053922713125859L, (long)var1Fixall);
            break;
        }
        var10_24 = TypeIntrinsics.asMutableList((List)var15_15);
        var13_10 = this.V(var6_5);
        var14_12 = false;
        var15_15 = var13_10;
        var16_18 = new ArrayList<E>();
        var17_20 = false;
        block8: for (E EnumHolder136 : var15_15) lbl-1000:
        // WatermarkWidget sources

        {
            while (true) {
                block14: {
                    block15: {
                        var19_27 = EnumHolder136 /* !! */ ;
                        try {
                            EnumHolder137 /* !! */  = var19_27 instanceof ItemMacro;
                            if (var1Fixall <= 0L) break block14;
                            if (var8_14 != false) break block15;
                            if (!EnumHolder137 /* !! */ ) continue block8;
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new Exception();
                        }
                        var16_18.add(var19_27);
                    }
                    EnumHolder137 /* !! */  = var8_14;
                }
                if (!EnumHolder137 /* !! */ ) continue block8;
                break;
            }
            break;
        }
        EnumHolder136 /* !! */  = var21_8 /* !! */ ;
        var11_25 = TypeIntrinsics.asMutableList((List)var16_18);
        ** while (var1Fixall <= 0L)
lbl71:
        // 1 sources

        var14_13 = this.V(var6_5);
        var21_8 /* !! */  = EnumHolder136 /* !! */ ;
        var15_16 = false;
        var16_18 = var14_13;
        var17_21 = new ArrayList<E>();
        var18_23 = false;
        block10: for (E RenderUtil08 : var16_18) lbl-1000:
        // WatermarkWidget sources

        {
            while (true) {
                block16: {
                    block17: {
                        var20_28 = RenderUtil08 /* !! */ ;
                        try {
                            ItemUtil10 /* !! */  = var20_28 instanceof SettingMacro;
                            if (var1Fixall < 0L) break block16;
                            if (var8_14 != false) break block17;
                            if (!ItemUtil10 /* !! */ ) continue block10;
                        }
                        catch (NumberFormatException v10) {
                            throw new Exception();
                        }
                        var17_21.add(var20_28);
                    }
                    ItemUtil10 /* !! */  = var8_14;
                }
                if (!ItemUtil10 /* !! */ ) continue block10;
                break;
            }
            break;
        }
        RenderUtil08 /* !! */  = var21_8 /* !! */ ;
        var12_7 = TypeIntrinsics.asMutableList((List)var17_21);
        ** while (var1Fixall < 0L)
lbl101:
        // 1 sources

        var10_24 = new MacroConfig((List)var12_7, (char)var3_2, var4_3, (List)var10_24, (char)var5_4, var11_25);
        var11_26 = false;
        var9_6.getSerializersModule();
        FilesKt.writeText$default(RenderUtil08 /* !! */ , var9_6.encodeToString(MacroConfig.C.U(), var10_24), null, WatermarkWidget, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil130.a = KeyCombiner.a(8027519178411110907L, 5375138188594018938L, MethodHandles.lookup().lookupClass()).a(171921198888891L);
                ReflectionUtil130.d = new HashMap<K, V>(13);
                var0 = ReflectionUtil130.a ^ 110204067671440L;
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
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "T\u00fa\u00b0\u001c\u00c4\u0004\u00cb\u00ab<#\u000e\u0011\u00da]X\u00d0\u0010M\u0002\u00ca7A_\u00e1M\u00f2\u0015\u00f6\u00f5>W\u008eSX\u00fck\u00d9`\u001d\u00e2O\u0003\u00c98\u0000R']\u0004\u00c4\u00d6\u00f8\u0015\u00c5O\u00b9\u00e6\u00ea\u008f\u00b7i\u001b\u00d0\u001a\u0088L\u009e\u0096\u00a2\u00c3,~\u0087\u008fa4i\u00e5\u0083\u00fb\u00f1\u00a0\"\u000fG#\\\u00f1\u00df+\u0005J\u00bd\u00afP\u009e\u0003\u00e4'}z\u0088(>\u001ct\u00fe#\u00ddQ\u00dc\u0004@@\u009b\u000fKZ\u0082@\u000b\u0085";
                var8_6 = "T\u00fa\u00b0\u001c\u00c4\u0004\u00cb\u00ab<#\u000e\u0011\u00da]X\u00d0\u0010M\u0002\u00ca7A_\u00e1M\u00f2\u0015\u00f6\u00f5>W\u008eSX\u00fck\u00d9`\u001d\u00e2O\u0003\u00c98\u0000R']\u0004\u00c4\u00d6\u00f8\u0015\u00c5O\u00b9\u00e6\u00ea\u008f\u00b7i\u001b\u00d0\u001a\u0088L\u009e\u0096\u00a2\u00c3,~\u0087\u008fa4i\u00e5\u0083\u00fb\u00f1\u00a0\"\u000fG#\\\u00f1\u00df+\u0005J\u00bd\u00afP\u009e\u0003\u00e4'}z\u0088(>\u001ct\u00fe#\u00ddQ\u00dc\u0004@@\u009b\u000fKZ\u0082@\u000b\u0085".length();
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
                    var9_3[var7_4++] = ReflectionUtil130.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0002\u0006\t\u00ab1 F\u00f7EQ|tF\u0004\u00c7\u00a22\u00dd\u0012\u00ce\u00d3\u00d4\u00f6(\u0080\u008d\u00e1.=\u00e2\u00ce\u00e0\u0010\u0091g\u00c0\u0082N\u0003\u00a2\u00cf%\u0090\u000b'9\u00e9\u001ek";
                    var8_6 = "\u0002\u0006\t\u00ab1 F\u00f7EQ|tF\u0004\u00c7\u00a22\u00dd\u0012\u00ce\u00d3\u00d4\u00f6(\u0080\u008d\u00e1.=\u00e2\u00ce\u00e0\u0010\u0091g\u00c0\u0082N\u0003\u00a2\u00cf%\u0090\u000b'9\u00e9\u001ek".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = ReflectionUtil130.a(var10_9).intern();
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
        ReflectionUtil130.b = var9_3;
        ReflectionUtil130.c = new String[5];
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5558;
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
                throw new RuntimeException("su/catlean/ReflectionUtil130", exception);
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
            ReflectionUtil130.c[n11] = ReflectionUtil130.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil130.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil130" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil130.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

