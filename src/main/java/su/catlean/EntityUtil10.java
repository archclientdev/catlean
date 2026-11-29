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
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EntityUtil03;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil116;
import su.catlean.ReflectionInterop;

public final class EntityUtil10 {
    @NotNull
    private final List e;
    private static String c;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map f;

    public EntityUtil10(@NotNull List items, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(items, (String)((Object)EntityUtil10.a("j", (int)27608, (long)(0x34B673AC8B349C2BL ^ a10))));
        this.e = items;
    }

    @NotNull
    public final List U() {
        return this.e;
    }

    @NotNull
    public final Vec3d G(long l10) {
        Object object2;
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x7FF88E64AF65L;
        long l13 = l11 ^ 0x7B9CED19D8DBL;
        CallSite callSite = ReflectionInterop.a("A", (long)-5494638021594076679L, (long)l10);
        try {
            if (this.e.isEmpty()) {
                Vec3d vec3d = Vec3d.ZERO;
                Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil10.a("j", (int)18090, (long)(0x5F5BBB621CEE0655L ^ l10))));
                return vec3d;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        double d10 = 0.0;
        double d11 = 0.0;
        double d12 = 0.0;
        block2: for (Object object2 : this.e) {
            do {
                ItemEntity itemEntity = (ItemEntity)object2;
                d10 += RenderUtil.E.w(itemEntity.lastX, l12, EntityUtil03.R((long)l13, (Entity)((Entity)itemEntity)).x);
                d11 += RenderUtil.E.w(itemEntity.lastY, l12, EntityUtil03.R((long)l13, (Entity)((Entity)itemEntity)).y);
                d12 += RenderUtil.E.w(itemEntity.lastZ, l12, EntityUtil03.R((long)l13, (Entity)((Entity)itemEntity)).z);
                if (callSite != null) continue block2;
                object2 = this.e;
            } while (l10 <= 0L);
        }
        int n10 = object2.size();
        return new Vec3d(d10 / (double)n10, d11 / (double)n10 + 0.7, d12 / (double)n10);
    }

    @NotNull
    public final List O(long l10) {
        Iterator iterator22;
        block17: {
            Map map;
            Object object;
            CallSite callSite;
            Object object2;
            boolean bl2;
            Iterator iterator3;
            Iterator iterator4;
            block14: {
                l10 = a ^ l10;
                iterator4 = this.e;
                boolean bl3 = false;
                iterator4 = new ReflectionUtil116((Iterable)((Object)iterator4));
                Integer n10 = 0;
                boolean bl4 = false;
                iterator3 = iterator4;
                bl2 = false;
                Iterator iterator5 = iterator3;
                object2 = new LinkedHashMap();
                boolean bl5 = false;
                Iterator iterator6 = iterator5.sourceIterator();
                callSite = ReflectionInterop.a("A", (long)-4427518805421598520L, (long)l10);
                block8: while (iterator6.hasNext()) {
                    object = iterator6.next();
                    Object k10 = iterator5.keyOf(object);
                    Object object3 = object2.get(k10);
                    do {
                        Integer n11;
                        boolean bl6;
                        Object t10;
                        Object v10;
                        CallSite callSite2;
                        block16: {
                            block15: {
                                Object v11 = object3;
                                try {
                                    try {
                                        try {
                                            map = object2;
                                            callSite2 = callSite;
                                            if (l10 > 0L) {
                                                if (callSite2 == null) break block14;
                                                callSite2 = k10;
                                            }
                                            v10 = v11;
                                            t10 = object;
                                            if (v11 != null) break block15;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl6 = object2.containsKey(k10);
                                        if (callSite == null) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl6) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl6 = true;
                                break block16;
                            }
                            bl6 = false;
                        }
                        boolean bl7 = bl6;
                        Object t11 = t10;
                        Object v12 = v10;
                        CallSite callSite3 = callSite2;
                        Map map2 = map;
                        boolean bl8 = false;
                        try {
                            n11 = bl7 ? n10 : v12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ItemEntity itemEntity = (ItemEntity)t11;
                        int n12 = ((Number)n11).intValue();
                        boolean bl9 = false;
                        Integer n13 = n12 + itemEntity.getStack().getCount();
                        map2.put(callSite3, n13);
                        if (callSite != null) continue block8;
                        object3 = new int[3];
                    } while (l10 <= 0L);
                    ReflectionInterop.a("A", object3, (long)-4428236542491557584L, (long)l10);
                    break;
                }
                map = object2;
            }
            iterator4 = map;
            boolean bl10 = false;
            Iterator iterator7 = iterator4;
            iterator3 = new ArrayList(iterator4.size());
            bl2 = false;
            block10: for (Iterator iterator22 : iterator7.entrySet()) {
                do {
                    object2 = (Map.Entry)((Object)iterator22);
                    iterator22 = iterator3;
                    Object object4 = object2;
                    if (callSite != null) {
                        Iterator iterator8 = iterator22;
                        boolean bl11 = false;
                        object = (String)object4.getKey();
                        int n14 = ((Number)object4.getValue()).intValue();
                        iterator8.add((CallSite)((Object)(object + (String)((Object)EntityUtil10.a("j", (int)23849, (long)(0x84A27E8CC6F6CE5L ^ l10))) + n14)));
                        if (callSite != null) continue block10;
                    }
                    break block17;
                    iterator22 = iterator3;
                } while (l10 <= 0L);
            }
        }
        return (List)((Object)iterator22);
    }

    @NotNull
    public final List h() {
        return this.e;
    }

    @NotNull
    public final EntityUtil10 f(long a10, byte a11, @NotNull List items) {
        long l10 = (a10 << 8 | (long)a11 << 56 >>> 56) ^ a;
        long l11 = l10 ^ 0x418C2CD3E817L;
        Intrinsics.checkNotNullParameter(items, (String)((Object)EntityUtil10.a("j", (int)15092, (long)(0x1E554B3FE33448EAL ^ l10))));
        return new EntityUtil10(items, l11);
    }

    public static EntityUtil10 n(long l10, EntityUtil10 cf2, List list, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x3F84545D18ACL;
        long l12 = l11 >>> 8;
        int n11 = (int)(l11 << 56 >>> 56);
        if ((n10 & 1) != 0) {
            list = cf2.e;
        }
        return cf2.f(l12, (byte)n11, list);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x699CB0462F9DL;
        long cfr_ignored_0 = 0x35A2A72C8FDA4434L ^ l10;
        return "ItemCluster(items=" + this.e + ")";
    }

    public int hashCode() {
        return ((Object)this.e).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block16: {
            block17: {
                Object object;
                String string;
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                long l10 = a ^ 0x42CE2A3E4EB8L;
                                string = "ayd0bb";
                                try {
                                    try {
                                        object = this;
                                        if (string == null) break block12;
                                        if (object != other) break block13;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return true;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            object = other;
                        }
                        try {
                            try {
                                if (string == null) break block14;
                                if (object instanceof EntityUtil10) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    object = other;
                }
                EntityUtil10 cf2 = (EntityUtil10)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.e, cf2.e);
                        if (string == null) break block16;
                        if (bl2) break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    public static void v(String string) {
        c = string;
    }

    public static String e() {
        return c;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                EntityUtil10.a = KeyCombiner.a(5265289817994236157L, 8174213243984317752L, MethodHandles.lookup().lookupClass()).a(61627254116663L);
                var9 = EntityUtil10.a ^ 59291359210563L;
                EntityUtil10.f = new HashMap<K, V>(13);
                ReflectionInterop.a("A", "ayd0bb", (long)-9164024817380232918L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[5];
                var5_4 = 0;
                var4_5 = "5%\u00d2\u00dd\u0085\u00a1M\u00ad0\u00cbi$F\u0096k2\u00e2@'>\u00d0\u008f}\u00e0(\u00e0\u00cf,o\u00bbK\u00b1\t>\u00c19\u0097\n\u00a4\u0002jL(<\u00ec\u0013>_\u00f1\u008b\u00e8\u00db@\u00bd\u0007[\u001e\u00183\u00b6\u00b5\u008a~#\u0097\u0010;\u00adt-\u00ec\b\u00e4\u00c1\u00a1G9\u00dc\u00a4{'\u00db";
                var6_6 = "5%\u00d2\u00dd\u0085\u00a1M\u00ad0\u00cbi$F\u0096k2\u00e2@'>\u00d0\u008f}\u00e0(\u00e0\u00cf,o\u00bbK\u00b1\t>\u00c19\u0097\n\u00a4\u0002jL(<\u00ec\u0013>_\u00f1\u008b\u00e8\u00db@\u00bd\u0007[\u001e\u00183\u00b6\u00b5\u008a~#\u0097\u0010;\u00adt-\u00ec\b\u00e4\u00c1\u00a1G9\u00dc\u00a4{'\u00db".length();
                var3_7 = 24;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = EntityUtil10.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "y\u00fez\u0086\u00b2!z\u00d7\u009f_X\u00f4\u00c5\u0007\u00f9\u00a3\u0010\u00f7\u00ae\u00f3\u00a8\u00ce\u00e1n[\u0085])\u00aeE\u00d5\u0098\u00f6";
                    var6_6 = "y\u00fez\u0086\u00b2!z\u00d7\u009f_X\u00f4\u00c5\u0007\u00f9\u00a3\u0010\u00f7\u00ae\u00f3\u00a8\u00ce\u00e1n[\u0085])\u00aeE\u00d5\u0098\u00f6".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = EntityUtil10.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        EntityUtil10.b = var7_3;
        EntityUtil10.d = new String[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x726B;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil10", exception);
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
            EntityUtil10.d[n11] = EntityUtil10.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil10.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

