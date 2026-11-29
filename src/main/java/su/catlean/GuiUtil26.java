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
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil158;
import su.catlean.AbstractScreen;
import su.catlean.SettingBase;

public final class GuiUtil26
extends AbstractScreen {
    @NotNull
    private final SettingBase i;
    private static final long c;
    private static final String[] h;
    private static final String[] r;
    private static final Map s;

    public GuiUtil26(@NotNull SettingBase setting, long a10) {
        long l10 = (a10 = c ^ a10) ^ 0x5F462AFEF848L;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil26.c("k", (int)3171, (long)(0x647CB8701905A536L ^ a10))));
        super((String)((Object)GuiUtil26.c("k", (int)22979, (long)(0x6873ADD807797094L ^ a10))), l10);
        this.i = setting;
    }

    @NotNull
    public final SettingBase N() {
        return this.i;
    }

    @Override
    @NotNull
    protected List t(long l10) {
        DefaultedRegistry defaultedRegistry = Registries.ENTITY_TYPE;
        Intrinsics.checkNotNullExpressionValue(defaultedRegistry, (String)((Object)GuiUtil26.c("k", (int)18432, (long)(0x3F229D2CADFEBBCL ^ l10))));
        return CollectionsKt.toList((Iterable)defaultedRegistry);
    }

    @NotNull
    protected String W(@NotNull EntityType item, long a10) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)GuiUtil26.c("k", (int)26166, (long)(0x5070B21C6F670703L ^ a10))));
        String string = item.getName().getString();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)GuiUtil26.c("k", (int)9204, (long)(0x2158045F33F142C0L ^ a10))));
        return string;
    }

    protected boolean F(@NotNull EntityType item, long a10) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)GuiUtil26.c("k", (int)2022, (long)(0x7E195D6F8370C4B9L ^ a10))));
        return ((ReflectionUtil158)this.i.B()).L().contains(item);
    }

    public void S(@NotNull DrawContext context, float x10, long a10, float y10, @NotNull EntityType entity) {
        Item item;
        block5: {
            block4: {
                a10 = c ^ a10;
                CallSite callSite = ReflectionInterop.a("A", (long)-1479519442670065294L, (long)a10);
                Intrinsics.checkNotNullParameter(context, (String)((Object)GuiUtil26.c("k", (int)5336, (long)(0x639626BEA5DA6701L ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    SpawnEggItem spawnEggItem;
                    try {
                        Intrinsics.checkNotNullParameter(entity, (String)((Object)GuiUtil26.c("k", (int)9201, (long)(0x46CED6C3AFB502AL ^ a10))));
                        if (callSite2 != null || (spawnEggItem = SpawnEggItem.forEntity((EntityType)entity)) == null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    item = (Item)spawnEggItem;
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            item = Items.BARRIER;
        }
        Item item2 = item;
        Intrinsics.checkNotNull(item2);
        Item item3 = item2;
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x10 + 8.0f, y10);
        context.drawItem(item3.getDefaultStack(), 0, 0);
        context.getMatrices().popMatrix();
    }

    protected void D(int a10, @NotNull EntityType item, int a11, byte a12) {
        block6: {
            boolean bl2;
            EntityType entityType;
            List list;
            block4: {
                List list2;
                block5: {
                    long l10 = ((long)a10 << 32 | (long)a11 << 40 >>> 32 | (long)a12 << 56 >>> 56) ^ c;
                    CallSite callSite = ReflectionInterop.a("A", (long)2759203171112068175L, (long)l10);
                    Intrinsics.checkNotNullParameter(item, (String)((Object)GuiUtil26.c("k", (int)26166, (long)(0x5070A7427589D8D4L ^ l10))));
                    CallSite callSite2 = callSite;
                    list2 = ((ReflectionUtil158)this.i.B()).L();
                    boolean bl3 = false;
                    try {
                        try {
                            list = list2;
                            entityType = item;
                            if (callSite2 != null) break block4;
                            if (!list.contains(entityType)) break block5;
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
                entityType = item;
            }
            bl2 = list.add(entityType);
        }
    }

    @Override
    public String Z(Object item, long a10) {
        long l10 = a10 ^ 0x762DCE839905L;
        return this.W((EntityType)item, l10);
    }

    @Override
    public boolean d(long a10, Object item) {
        long l10 = a10 ^ 0xFAACE6E4420L;
        return this.F((EntityType)item, l10);
    }

    @Override
    public void h(DrawContext context, float x10, float y10, Object component, long a10) {
        long l10 = a10 ^ 0x39F717BE0FC4L;
        this.S(context, x10, l10, y10, (EntityType)component);
    }

    @Override
    public void C(int a10, short a11, Object item, int a12) {
        long l10 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
        long l11 = l10 ^ 0x10F31AACE4B1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 40);
        int n12 = (int)(l11 << 56 >>> 56);
        this.D(n10, (EntityType)item, n11, (byte)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                GuiUtil26.c = KeyCombiner.a(-2602608850233322056L, 4785740707672239061L, MethodHandles.lookup().lookupClass()).a(6052063077680L);
                GuiUtil26.s = new HashMap<K, V>(13);
                var0 = GuiUtil26.c ^ 42643270353986L;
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
                var6_5 = "\u00c0\u00e91.\u00a8sK\u00ad\u001f\u0017\u00ee\u00ab\u00bd\u00ecU\u00a0\u0010\u00c1\u0081=\u0019,\u00cc\u00db\u001c\u00fdS \u0000\u00a8\u00d6c\u0004 ,\u00e3\u0013\u00f6r\u00c4\u009d\u00f2\u00adL\u00b0\u008f\u00ec\u00c8\u00d8o_\u00b6\u0018>`..\u00a8K\u00a0\u001a2\u0094\u00d0z*\u0010v+\u00c7b\u00e0\u00aa6\u0086\u00f8\u009b0X\u009d\u00d4\u00e1\u00d0\u0018(\u00a1\u00cbS\u00b3\u0015\u0095N\u0091gA \u00bd:\u0007B\u00c1\u0013A\u00eavyd\u00aa\u0010>w\u0015 \u00de\u0005S!\u00c9\u00d8\u00c2\u0087\u00d2\u00c7qo";
                var8_6 = "\u00c0\u00e91.\u00a8sK\u00ad\u001f\u0017\u00ee\u00ab\u00bd\u00ecU\u00a0\u0010\u00c1\u0081=\u0019,\u00cc\u00db\u001c\u00fdS \u0000\u00a8\u00d6c\u0004 ,\u00e3\u0013\u00f6r\u00c4\u009d\u00f2\u00adL\u00b0\u008f\u00ec\u00c8\u00d8o_\u00b6\u0018>`..\u00a8K\u00a0\u001a2\u0094\u00d0z*\u0010v+\u00c7b\u00e0\u00aa6\u0086\u00f8\u009b0X\u009d\u00d4\u00e1\u00d0\u0018(\u00a1\u00cbS\u00b3\u0015\u0095N\u0091gA \u00bd:\u0007B\u00c1\u0013A\u00eavyd\u00aa\u0010>w\u0015 \u00de\u0005S!\u00c9\u00d8\u00c2\u0087\u00d2\u00c7qo".length();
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
                    var9_3[var7_4++] = GuiUtil26.c(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "=D\u00e8\u00ef\u00e1cuH>\u00eb[-\u00eb\u0012D$\u0018\u0006\u001a\u00eds\u00d1D\u00c2?\u0083\u00e2\u00b9\u00f5\u0017\u00bbCm\u0010s(f\u007fPl\u00b0";
                    var8_6 = "=D\u00e8\u00ef\u00e1cuH>\u00eb[-\u00eb\u0012D$\u0018\u0006\u001a\u00eds\u00d1D\u00c2?\u0083\u00e2\u00b9\u00f5\u0017\u00bbCm\u0010s(f\u007fPl\u00b0".length();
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
                    var9_3[var7_4++] = GuiUtil26.c(var10_9).intern();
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
        GuiUtil26.h = var9_3;
        GuiUtil26.r = new String[8];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x19F2;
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
                throw new RuntimeException("su/catlean/GuiUtil26", exception);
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
            GuiUtil26.r[n11] = GuiUtil26.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return r[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil26.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil26.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

