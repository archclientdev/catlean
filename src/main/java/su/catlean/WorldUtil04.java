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
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.IClientService;

public final class WorldUtil04
implements IClientService {
    @NotNull
    public static final WorldUtil04 s;
    @NotNull
    private static final ConcurrentHashMap C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private WorldUtil04() {
    }

    public final boolean p(long a10, @NotNull BlockPos bp2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(bp2, (String)((Object)WorldUtil04.a("z", (int)14957, (long)(0x40AEDDA87A6C2EFFL ^ a10))));
        return C.containsKey(bp2);
    }

    public final void K(@NotNull BlockPos pos, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil04.a("z", (int)15326, (long)(0x6669BEE390AD9180L ^ a10))));
        ((Map)C).put(pos, Mc.Z());
    }

    public final void T(long a10, @NotNull BlockPos pos) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil04.a("z", (int)27342, (long)(0x2F81184C6813BD0L ^ a10))));
        C.remove(pos);
    }

    @Flow(priority=10)
    private final void G(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = a ^ 0x669BDCE7C2E1L;
        long l11 = l10 ^ 0x29E6BC95019EL;
        Iterator iterator2 = C.entrySet().iterator();
        String string = "[Lsu.catlean.ModuleBase;@6c33da7a";
        while (iterator2.hasNext()) {
            block3: {
                long l12 = ((Number)iterator2.next().getValue()).longValue();
                try {
                    if (string == null) break block3;
                    if (Mc.Z() - l12 <= (long)(EntityUtil28.h(EntityUtil28.o, null, 1, l11, null) * 3)) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                iterator2.remove();
            }
            if (string != null) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(1537766985338992264L, 3476831044524027462L, MethodHandles.lookup().lookupClass()).a(98445880176191L);
        d = new HashMap(13);
        long l10 = a ^ 0x4860BEEB8219L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = ">$\u0017\u00c7 \u00e7_\u0080.\u00c0\u00f0\u00cb\u000e\u008d+y\u0010\u0001\u008c\u00f6\u00a1\u00b8\u0010\u00e6R\u00e8\u0089D\u00dae\u0010\u009b\u00a2\u0010\u00be\u00bbM\u00bf\u00a4v\u00aeIM4\u0018z\u00b9\u009c\u008a\u00f5";
        int n11 = ">$\u0017\u00c7 \u00e7_\u0080.\u00c0\u00f0\u00cb\u000e\u008d+y\u0010\u0001\u008c\u00f6\u00a1\u00b8\u0010\u00e6R\u00e8\u0089D\u00dae\u0010\u009b\u00a2\u0010\u00be\u00bbM\u00bf\u00a4v\u00aeIM4\u0018z\u00b9\u009c\u008a\u00f5".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = WorldUtil04.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                s = new WorldUtil04();
                C = new ConcurrentHashMap();
                return;
            }
            n12 = string.charAt(n13);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5998;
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
                throw new RuntimeException("su/catlean/WorldUtil04", exception);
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
            WorldUtil04.c[n11] = WorldUtil04.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil04.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil04.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

