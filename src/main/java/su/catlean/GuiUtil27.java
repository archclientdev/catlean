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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import su.catlean.Comparator03;
import su.catlean.KeyCombiner;
import su.catlean.J05z9;
import su.catlean.ReflectionInterop;
import su.catlean.AbstractScreen;
import su.catlean.SettingBase;

public final class GuiUtil27
extends AbstractScreen {
    @NotNull
    private final SettingBase h;
    private static final long c;
    private static final String[] i;
    private static final String[] r;
    private static final Map s;

    public GuiUtil27(@NotNull SettingBase setting, int a10, char a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x4C7A02BFCDFCL;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil27.c("l", (int)10347, (long)(0x5AD3F485914EB07EL ^ l10))));
        super((String)((Object)GuiUtil27.c("l", (int)10788, (long)(0x5A7C5E5C09593235L ^ l10))), l11);
        this.h = setting;
    }

    @NotNull
    public final SettingBase g() {
        return this.h;
    }

    @Override
    @NotNull
    protected List t(long l10) {
        List list = new ArrayList();
        Collection collection = list;
        DefaultedRegistry defaultedRegistry = Registries.BLOCK;
        Intrinsics.checkNotNullExpressionValue(defaultedRegistry, (String)((Object)GuiUtil27.c("l", (int)28061, (long)(0x668198C5CBE5CAD3L ^ l10))));
        CollectionsKt.addAll(collection, (Iterable)defaultedRegistry);
        list.remove(Blocks.AIR);
        Iterable iterable = list;
        boolean bl2 = false;
        CollectionsKt.sortedWith(iterable, new Comparator03());
        return list;
    }

    @NotNull
    protected String t(long a10, @NotNull Block item) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)GuiUtil27.c("l", (int)28805, (long)(0x5431D7CFF22BED84L ^ a10))));
        String string = item.getName().getString();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)GuiUtil27.c("l", (int)27529, (long)(0x1CFD57E3985AF68CL ^ a10))));
        return string;
    }

    protected boolean g(@NotNull Block item, long a10) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)GuiUtil27.c("l", (int)28805, (long)(0x5431AB09944116AFL ^ a10))));
        return ((J05z9)this.h.B()).G().contains(item);
    }

    public void t(@NotNull DrawContext context, float x10, long a10, float y10, @NotNull Block block) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(context, (String)((Object)GuiUtil27.c("l", (int)5300, (long)(0x2EC59BF197DB066EL ^ a10))));
        Intrinsics.checkNotNullParameter(block, (String)((Object)GuiUtil27.c("l", (int)12321, (long)(0x17874301D45022FDL ^ a10))));
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x10 + 8.0f, y10);
        context.drawItem(block.asItem().getDefaultStack(), 0, 0);
        context.getMatrices().popMatrix();
    }

    protected void P(long a10, @NotNull Block item) {
        block6: {
            boolean bl2;
            Block block;
            List list;
            block4: {
                List list2;
                block5: {
                    a10 = c ^ a10;
                    CallSite callSite = ReflectionInterop.a("A", (long)-2181152742554016833L, (long)a10);
                    Intrinsics.checkNotNullParameter(item, (String)((Object)GuiUtil27.c("l", (int)26322, (long)(0x4327E6AC18EE9B36L ^ a10))));
                    CallSite callSite2 = callSite;
                    list2 = ((J05z9)this.h.B()).G();
                    boolean bl3 = false;
                    try {
                        try {
                            list = list2;
                            block = item;
                            if (callSite2 != null) break block4;
                            if (!list.contains(block)) break block5;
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
                block = item;
            }
            bl2 = list.add(block);
        }
    }

    @Override
    public String Z(Object item, long a10) {
        long l10 = a10 ^ 0x78684EA47D91L;
        return this.t(l10, (Block)item);
    }

    @Override
    public boolean d(long a10, Object item) {
        long l10 = a10 ^ 0x6140D0E2F9F6L;
        return this.g((Block)item, l10);
    }

    @Override
    public void h(DrawContext context, float x10, float y10, Object component, long a10) {
        long l10 = a10 ^ 0x389514D0F662L;
        this.t(context, x10, l10, y10, (Block)component);
    }

    @Override
    public void C(int a10, short a11, Object item, int a12) {
        long l10 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
        long l11 = l10 ^ 0x7886FC3ABF16L;
        this.P(l11, (Block)item);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                GuiUtil27.c = KeyCombiner.a(6926365679360133228L, 6572158372353651718L, MethodHandles.lookup().lookupClass()).a(41841435905236L);
                GuiUtil27.s = new HashMap<K, V>(13);
                var0 = GuiUtil27.c ^ 140641952067606L;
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
                var6_5 = "\u00d2@K\u0082Vm\u00a0n\u00d7\u00a5F\u00fby\u00e2\u00c0\f\u0010r\u00e6\u00f2u\u0012=\u00cd\u00ad\u00ecq\u00bc^`\u00ed\u00f6\u00ed\u0010k\u00d0\u00a2*\u00fcx\u00a5@ <\u00efn\u00ab\u0006\u00fa\u0012 \u00e9\u00cb(q\u0015\u00a3\u0001\u001d\u00a9\u00e5.n\u00f45\u007f\u00aa\u0005\u00ac\u00bas\u00c2\u00a7\u00aa\u00e9#\u00a7i]\u001d\u0080\u00e1s\u0010\u00c4\u009a\u00de<|t\u00ce\u00d9\u0005_a)(R55\u0018-\u00c8T8\u0002\u00110\u00cd~iu\u00f9\u00a6k\u00da)\u00baC%]!<8\u0088";
                var8_6 = "\u00d2@K\u0082Vm\u00a0n\u00d7\u00a5F\u00fby\u00e2\u00c0\f\u0010r\u00e6\u00f2u\u0012=\u00cd\u00ad\u00ecq\u00bc^`\u00ed\u00f6\u00ed\u0010k\u00d0\u00a2*\u00fcx\u00a5@ <\u00efn\u00ab\u0006\u00fa\u0012 \u00e9\u00cb(q\u0015\u00a3\u0001\u001d\u00a9\u00e5.n\u00f45\u007f\u00aa\u0005\u00ac\u00bas\u00c2\u00a7\u00aa\u00e9#\u00a7i]\u001d\u0080\u00e1s\u0010\u00c4\u009a\u00de<|t\u00ce\u00d9\u0005_a)(R55\u0018-\u00c8T8\u0002\u00110\u00cd~iu\u00f9\u00a6k\u00da)\u00baC%]!<8\u0088".length();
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
                    var9_3[var7_4++] = GuiUtil27.c(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00d1\u00e8\u00f1q\u00fd\u00bc |\u009f:\u0007\u0010\u00aaq\u00f1q\u0010`Hq,\u00d8\u00de\u00fe^W\u008c\u00d82\u0006\u00dc\u00e4\u000f";
                    var8_6 = "\u00d1\u00e8\u00f1q\u00fd\u00bc |\u009f:\u0007\u0010\u00aaq\u00f1q\u0010`Hq,\u00d8\u00de\u00fe^W\u008c\u00d82\u0006\u00dc\u00e4\u000f".length();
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
                    var9_3[var7_4++] = GuiUtil27.c(var10_9).intern();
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
        GuiUtil27.i = var9_3;
        GuiUtil27.r = new String[8];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D01;
        if (r[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])s.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil27", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = i[n11].getBytes("ISO-8859-1");
            GuiUtil27.r[n11] = GuiUtil27.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return r[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil27.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil27" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil27.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

