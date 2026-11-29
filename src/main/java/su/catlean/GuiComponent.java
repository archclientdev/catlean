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

import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.SettingBase;

public abstract class GuiComponent {
    @NotNull
    private final SettingBase T;
    private float f;
    private float D;
    private float G;
    private float d;
    private static boolean u;
    private static final long b;
    private static final String e;

    public GuiComponent(long a10, @NotNull SettingBase setting) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(setting, e);
        this.T = setting;
        this.G = 116.0f;
        this.d = 13.0f;
    }

    @NotNull
    public SettingBase t() {
        return this.T;
    }

    public final float i() {
        return this.f;
    }

    public final void T(float f10) {
        this.f = f10;
    }

    public final float R() {
        return this.D;
    }

    public final void K(float f10) {
        this.D = f10;
    }

    public final float L() {
        return this.G;
    }

    public final void u(float f10) {
        this.G = f10;
    }

    public final float l() {
        return this.d;
    }

    public final void H(float f10) {
        this.d = f10;
    }

    public abstract void v(@NotNull DrawContext var1, long var2, char var4, int var5, int var6, float var7);

    public abstract void d(double var1, double var3, long var5, int var7);

    public abstract void x(double var1, double var3, int var5);

    public abstract void Z(long var1, int var3);

    public abstract void G(long var1, char var3);

    public abstract boolean i(int var1, int var2, int var3, double var4, double var6, double var8);

    public abstract void e();

    public static void J(boolean bl2) {
        u = bl2;
    }

    public static boolean K() {
        return u;
    }

    public static boolean M() {
        boolean bl2 = GuiComponent.K();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw GuiComponent.b(numberFormatException);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(3515238246440725893L, 8995510002278126496L, MethodHandles.lookup().lookupClass()).a(58700946180249L);
        long l10 = b ^ 0x74DA7235157CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u001e\u0004\u0086\u00c3\u00e6\u00cf-\u001f".getBytes("ISO-8859-1"));
                e = GuiComponent.a(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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

