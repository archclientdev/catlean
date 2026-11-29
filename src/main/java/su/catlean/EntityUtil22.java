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
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

final class EntityUtil22 {
    @NotNull
    private final Entity T;
    private final float y;
    private final double D;
    private final double m;
    private final double K;
    private int b;
    private static final long a = KeyCombiner.a(1152286790050992047L, 8791464011594756683L, MethodHandles.lookup().lookupClass()).a(110694992355561L);
    private static final String c;
    private static final long d;

    public EntityUtil22(long a10, @NotNull Entity entity, float hp2, double posX, double posY, double posZ, int ticks) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(entity, c);
        CallSite callSite = ReflectionInterop.a("A", (long)-8015441022235198830L, (long)a10);
        CallSite callSite2 = callSite;
        try {
            this.T = entity;
            this.y = hp2;
            this.D = posX;
            this.m = posY;
            this.K = posZ;
            this.b = ticks;
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-8054734055613312116L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public EntityUtil22(Entity entity, float f10, double d10, double d11, double d12, int n10, long l10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x6544044FC0E6L;
        if ((n11 & (int)d) != 0) {
            n10 = 0;
        }
        this(l11, entity, f10, d10, d11, d12, n10);
    }

    @NotNull
    public final Entity Q() {
        return this.T;
    }

    public final float J() {
        return this.y;
    }

    public final double w() {
        return this.D;
    }

    public final double Z() {
        return this.m;
    }

    public final double C() {
        return this.K;
    }

    public final int I() {
        return this.b;
    }

    public final void T(int n10) {
        this.b = n10;
    }

    public final float c(long l10) {
        float f10;
        long l11 = (l10 = a ^ l10) ^ 0x3BD761EB12BDL;
        CallSite callSite = ReflectionInterop.a("A", (long)3435765649315333631L, (long)l10);
        try {
            f10 = RenderUtil.E.j(l11, RangesKt.coerceAtLeast((float)this.b - 1.0f, 0.0f), this.b);
            if (ReflectionInterop.a("A", (long)3432166290029292235L, (long)l10) == null) {
                ReflectionInterop.a("A", "lli03b", (long)3409605362936100895L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x380EFDF3D46BL;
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
        byte[] byArray3 = cipher.doFinal(":\u008e\u0090\u001e\u00da\u00a8]\u00fc".getBytes("ISO-8859-1"));
        c = EntityUtil22.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = 2381460537807009028L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                d = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                return;
            }
            byArray5 = byArray5;
            byArray5[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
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
}

