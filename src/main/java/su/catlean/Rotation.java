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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.SXffI;
import su.catlean.PVE4h;
import su.catlean.KeyCombiner;
import su.catlean.mixins.accessors.LocalPlayerAccessor;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Rotation {
    @NotNull
    public static final PVE4h g;
    private float d;
    private float Z;
    private boolean Y;
    @NotNull
    private SXffI D;
    private static String v;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;

    public Rotation(float yaw, float pitch, boolean grim, long a10, @NotNull SXffI moveFix) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter((Object)moveFix, (String)((Object)Rotation.a("i", (int)9672, (long)(0x690719C3C10B1234L ^ a10))));
        this.d = yaw;
        this.Z = pitch;
        this.Y = grim;
        this.D = moveFix;
    }

    public Rotation(float f10, float f11, long l10, boolean bl2, SXffI bc2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x2EADAA48EE36L;
        if ((n10 & 4) != 0) {
            bl2 = false;
        }
        if ((n10 & Rotation.b("j", (int)27498, (long)(0x12D204515DFC0EEBL ^ l10))) != 0) {
            bc2 = SXffI.NONE;
        }
        this(f10, f11, bl2, l11, bc2);
    }

    public final float M() {
        return this.d;
    }

    public final void f(float f10) {
        this.d = f10;
    }

    public final float C() {
        return this.Z;
    }

    public final void D(float f10) {
        this.Z = f10;
    }

    public final boolean l() {
        return this.Y;
    }

    public final void e(boolean bl2) {
        this.Y = bl2;
    }

    @NotNull
    public final SXffI o() {
        return this.D;
    }

    public final void W(long a10, @NotNull SXffI bc2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter((Object)bc2, (String)((Object)Rotation.a("i", (int)31774, (long)(0x5F80AF22B2D772C6L ^ a10))));
        this.D = bc2;
    }

    @NotNull
    public final Rotation I(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x2E0807AC6457L;
        long l13 = l11 ^ 0xC9A8D511484L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        double d10 = Math.pow(((Number)Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getMouseSensitivity().getValue()).doubleValue() * 0.6 + 0.WatermarkWidget, 3) * 8.0 * (double)0.15f;
        ClientPlayerEntity clientPlayerEntity = Mc.f(l12);
        Intrinsics.checkNotNull(clientPlayerEntity, (String)((Object)Rotation.a("i", (int)31586, (long)(0x7A6DED4C5040009L ^ l10))));
        float f10 = MathHelper.wrapDegrees((float)(this.d - ((LocalPlayerAccessor)clientPlayerEntity).getLastYaw()));
        ClientPlayerEntity clientPlayerEntity2 = Mc.f(l12);
        Intrinsics.checkNotNull(clientPlayerEntity2, (String)((Object)Rotation.a("i", (int)20414, (long)(0x775B5D62B0E8B4D7L ^ l10))));
        float f11 = MathHelper.wrapDegrees((float)(this.Z - ((LocalPlayerAccessor)clientPlayerEntity2).getLastPitch()));
        double d11 = (double)MathKt.roundToInt((double)f10 / d10) * d10;
        double d12 = (double)MathKt.roundToInt((double)f11 / d10) * d10;
        ClientPlayerEntity clientPlayerEntity3 = Mc.f(l12);
        Intrinsics.checkNotNull(clientPlayerEntity3, (String)((Object)Rotation.a("i", (int)20414, (long)(0x775B5D62B0E8B4D7L ^ l10))));
        this.d = ((LocalPlayerAccessor)clientPlayerEntity3).getLastYaw() + (float)d11;
        ClientPlayerEntity clientPlayerEntity4 = Mc.f(l12);
        Intrinsics.checkNotNull(clientPlayerEntity4, (String)((Object)Rotation.a("i", (int)20414, (long)(0x775B5D62B0E8B4D7L ^ l10))));
        this.Z = RangesKt.coerceIn(((LocalPlayerAccessor)clientPlayerEntity4).getLastPitch() + (float)d12, -90.0f, 90.0f);
        return this;
    }

    @NotNull
    public final Rotation e(@NotNull SXffI v10) {
        Intrinsics.checkNotNullParameter((Object)v10, "v");
        this.D = v10;
        return this;
    }

    @NotNull
    public final Rotation g(boolean v10) {
        this.Y = v10;
        return this;
    }

    public final float v() {
        return this.d;
    }

    public final float z() {
        return this.Z;
    }

    public final boolean O() {
        return this.Y;
    }

    @NotNull
    public final SXffI H() {
        return this.D;
    }

    @NotNull
    public final Rotation A(float yaw, float pitch, long a10, boolean grim, @NotNull SXffI moveFix) {
        long l10 = (a10 = a ^ a10) ^ 0x584F9330A0B8L;
        Intrinsics.checkNotNullParameter((Object)moveFix, (String)((Object)Rotation.a("i", (int)21127, (long)(0x50B39F8A87A48FFBL ^ a10))));
        return new Rotation(yaw, pitch, grim, l10, moveFix);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static Rotation e(Rotation var0, float var1Fixall, float var2_2, boolean var3_3, SXffI var4_4, long var5_5, int var7_6, Object var8_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var9_8 = (var5_5 = Rotation.a ^ var5_5) ^ 74410112825836L;
                                var11_9 = ReflectionInterop.a("A", (long)3671222997180907990L, (long)var5_5);
                                try {
                                    EnumHolder135 = var7_6 & 1;
                                    if (var11_9 != false) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.d;
                            }
                            EnumHolder135 = var7_6 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var5_5 > 0L) {
                                if (ShaderManager != false) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.Z;
                    }
                    EnumHolder135 = var7_6 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager != false) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var3_3 = var0.Y;
            }
            EnumHolder135 = var7_6 & Rotation.b("j", (int)9289, (long)(3119422731710495891L ^ var5_5));
        }
        if (EnumHolder135 != 0) {
            var4_4 = var0.D;
        }
        return var0.A(var1Fixall, var2_2, var9_8, var3_3, var4_4);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x115A6DD051F9L;
        SXffI bc2 = this.D;
        boolean bl2 = this.Y;
        float f10 = this.Z;
        float f11 = this.d;
        long cfr_ignored_0 = 0x2F2A14BDD2B68E2DL ^ l10;
        long cfr_ignoredFixall = 0x1F2D804973CF9813L ^ l10;
        long cfr_ignored_2 = 0x31196B85C34ED4D0L ^ l10;
        long cfr_ignored_3 = 0x238EBB6CBB865641L ^ l10;
        return "Rotation(yaw=" + f11 + ", pitch=" + f10 + ", grim=" + bl2 + ", moveFix=" + bc2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x1C8E417E3C73L;
        int n10 = Float.hashCode(this.d);
        long cfr_ignored_0 = 0x362ED2B25F63E7EEL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.Z);
        long cfr_ignoredFixall = 0x7616D06AB34C04ECL ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.Y);
        long cfr_ignored_2 = 0x7616D06AB34C04ECL ^ l10;
        n10 = n10 * 31 + this.D.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        Rotation qq2;
        Rotation qq3;
        block32: {
            int n10;
            block30: {
                int n11;
                block31: {
                    block28: {
                        block29: {
                            Object object;
                            block26: {
                                block27: {
                                    block24: {
                                        block25: {
                                            long l10 = a ^ 0x3E63B6E88C44L;
                                            n11 = 0;
                                            try {
                                                try {
                                                    object = this;
                                                    if (n11 != 0) break block24;
                                                    if (object != other) break block25;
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
                                            if (n11 != 0) break block26;
                                            if (object instanceof Rotation) break block27;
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
                            qq3 = (Rotation)object;
                            try {
                                try {
                                    n10 = Float.compare(this.d, qq3.d);
                                    if (n11 != 0) break block28;
                                    if (n10 == 0) break block29;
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
                        n10 = Float.compare(this.Z, qq3.Z);
                    }
                    try {
                        try {
                            if (n11 != 0) break block30;
                            if (n10 == 0) break block31;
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
                try {
                    qq2 = this;
                    if (n11 != 0) break block32;
                    n10 = qq2.Y ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != qq3.Y) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            qq2 = this;
        }
        try {
            if (qq2.D != qq3.D) {
                return false;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Rotation.a = KeyCombiner.a(8905562146105362571L, 1472435072200520148L, MethodHandles.lookup().lookupClass()).a(249210107873317L);
                        var20 = Rotation.a ^ 106890143910866L;
                        Rotation.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-9185296721040503039L, (long)var20);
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
                        var18_3 = new String[9];
                        var16_4 = 0;
                        var15_5 = "\u009d-\u00b2L\u00bd+\u00d7d\u00c9\u001d\fc\u008e\u00abM\u009c\u0090\u0082\u008d\u00ca\u00e3d\\\u00b2k\u0094\u000bJ\u00cf\u0081Mw\u0018\u0096\u00db\u00d7\u00e6\u0096\u00ab\u0007\u008c\u009e\u00a6+WatermarkWidget\u000f\u00f4(\u0004\u00c7[\u00e1\u000e\u00a6C\u00acmh\u00cf\u007f\u0017\u001e\u00a8`\u0019\u0004G\u00d9\u00d9\u00e9\u00f3\u009c\u00df8\u00caAh5\u00b2J\u00f3\u00d99=<[\u00eb\u008aS\u00bc\u00a2s7\u00bc2\u00fe\u00c87X\u00bf\u00cb\u0082$\u0090:\u0097\u00cd\u00c4e\u00b1_\u0017r\u009b\u00e0X\u00f0\u00d2K\u00b8*\u00b4^jh\u001b8\u00d9;\u00cf\u0083\u00e3\u00a3\u00e34?\u00d2\u00d7\u00e4\u00b9\u00eeD\u00ea\u00a0\u00a0l\u0002\u00de7o\u00eb\u00fcQ~l\u0088I\u00e21+r\u0018\u00c4\u0002\u00d6\u00db\u0090\u00a9v\u00b1\u0012y\u00e3Z\u00c6\u000e,\u00fePi\u0087\u00f0\u001fLy#\u0088>-\u001ah\u00be\u00e29\u001fwR\u00ae\u0085\u00bf\u00a7]WatermarkWidget\u00b6\u00ca-\u00a3\u00fd\u000b\t\u00cb\u00e9\u001b\u0084\u00e5D\u00a1\u00f8\u0098A\u00f7\u00ffMI\u00af\u00ea=T\u009bTu:\u00d25N\u00efS\u00db\u001d\u0004\u00ed\u00e1\u0015DkXyfr\u00c8\u00d3\u00c4\u009b\u00bc\u00e6HU\u0085~\u0018\u00d1z\u0081\u00b6\u00012\u00c9A\u0099<\u00fe\u00b4g]\u00bc\u0080\"\u00b9\u00aa)\u0004\u0083\u00afP\u00e1\u00e3\u00c8\u009b\u00a3\u00a7\u00e8\u001a\u00fcn\u0007\u001b\u00e7\u0003\u0006\u009e\\\u00ed\t=x\u00cb\u0082\u00df\u00ba4\u00d5.\u00cf\u009e\u00b1\u00c3\u00c8\u00e4\u00d6\u008bV\u0007\u008b\u0010r\u00d2\u00cbre\u0089tr\u0018R\u0098\u00fd\u00ad\f\u008b` \u0080\u00b42m\u00f1\u00f5\u00de\u00a0\u0082\u00b9:\u00c1:B@\u00fd\u00d8\u0005\u0018\u0088n\u00d9\u00a5Wu\u0081\u00d7 \u00fa\u00067\u00a5\u0010iy\u00a2\u00f9C+\u0096\u00df\u00d2\u0011\u00d495\u0084XC";
                        var17_6 = "\u009d-\u00b2L\u00bd+\u00d7d\u00c9\u001d\fc\u008e\u00abM\u009c\u0090\u0082\u008d\u00ca\u00e3d\\\u00b2k\u0094\u000bJ\u00cf\u0081Mw\u0018\u0096\u00db\u00d7\u00e6\u0096\u00ab\u0007\u008c\u009e\u00a6+WatermarkWidget\u000f\u00f4(\u0004\u00c7[\u00e1\u000e\u00a6C\u00acmh\u00cf\u007f\u0017\u001e\u00a8`\u0019\u0004G\u00d9\u00d9\u00e9\u00f3\u009c\u00df8\u00caAh5\u00b2J\u00f3\u00d99=<[\u00eb\u008aS\u00bc\u00a2s7\u00bc2\u00fe\u00c87X\u00bf\u00cb\u0082$\u0090:\u0097\u00cd\u00c4e\u00b1_\u0017r\u009b\u00e0X\u00f0\u00d2K\u00b8*\u00b4^jh\u001b8\u00d9;\u00cf\u0083\u00e3\u00a3\u00e34?\u00d2\u00d7\u00e4\u00b9\u00eeD\u00ea\u00a0\u00a0l\u0002\u00de7o\u00eb\u00fcQ~l\u0088I\u00e21+r\u0018\u00c4\u0002\u00d6\u00db\u0090\u00a9v\u00b1\u0012y\u00e3Z\u00c6\u000e,\u00fePi\u0087\u00f0\u001fLy#\u0088>-\u001ah\u00be\u00e29\u001fwR\u00ae\u0085\u00bf\u00a7]WatermarkWidget\u00b6\u00ca-\u00a3\u00fd\u000b\t\u00cb\u00e9\u001b\u0084\u00e5D\u00a1\u00f8\u0098A\u00f7\u00ffMI\u00af\u00ea=T\u009bTu:\u00d25N\u00efS\u00db\u001d\u0004\u00ed\u00e1\u0015DkXyfr\u00c8\u00d3\u00c4\u009b\u00bc\u00e6HU\u0085~\u0018\u00d1z\u0081\u00b6\u00012\u00c9A\u0099<\u00fe\u00b4g]\u00bc\u0080\"\u00b9\u00aa)\u0004\u0083\u00afP\u00e1\u00e3\u00c8\u009b\u00a3\u00a7\u00e8\u001a\u00fcn\u0007\u001b\u00e7\u0003\u0006\u009e\\\u00ed\t=x\u00cb\u0082\u00df\u00ba4\u00d5.\u00cf\u009e\u00b1\u00c3\u00c8\u00e4\u00d6\u008bV\u0007\u008b\u0010r\u00d2\u00cbre\u0089tr\u0018R\u0098\u00fd\u00ad\f\u008b` \u0080\u00b42m\u00f1\u00f5\u00de\u00a0\u0082\u00b9:\u00c1:B@\u00fd\u00d8\u0005\u0018\u0088n\u00d9\u00a5Wu\u0081\u00d7 \u00fa\u00067\u00a5\u0010iy\u00a2\u00f9C+\u0096\u00df\u00d2\u0011\u00d495\u0084XC".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Rotation.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00c1\u00bd\u00cd\u00d7\u0011\u00c3_\u000e[\u00fe\u00d6M<\u009f{\u0004\u0000h\u00c5rs \u00d4\u0094\u008e\u0000e/\u00e0\u001e\u0000\u00a4\u0010I\u00f8x\u00f4\u00b3\u008e\"B\u00f6\u00be\u00f0\u001e\u00b1Z\u00e9\u000b";
                            var17_6 = "\u00c1\u00bd\u00cd\u00d7\u0011\u00c3_\u000e[\u00fe\u00d6M<\u009f{\u0004\u0000h\u00c5rs \u00d4\u0094\u008e\u0000e/\u00e0\u001e\u0000\u00a4\u0010I\u00f8x\u00f4\u00b3\u008e\"B\u00f6\u00be\u00f0\u001e\u00b1Z\u00e9\u000b".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Rotation.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                Rotation.b = var18_3;
                Rotation.c = new String[9];
                Rotation.i = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "[\u001a\u00c9\u00c8\u00b0\u0085\u00b1L\u00dc?\u00b7\u00a1h\u00bf\u00b9`";
                var5_15 = "[\u001a\u00c9\u00c8\u00b0\u0085\u00b1L\u00dc?\u00b7\u00a1h\u00bf\u00b9`".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00d0\u00d9a,\u00c5\u00dc=p\u00caOP\u00bd1\u00e2\u00a4\u0082";
                    var5_15 = "\u00d0\u00d9a,\u00c5\u00dc=p\u00caOP\u00bd1\u00e2\u00a4\u0082".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        Rotation.f = var6_12;
        Rotation.h = new Integer[4];
        Rotation.g = new PVE4h(null);
    }

    public static void G(String string) {
        v = string;
    }

    public static String f() {
        return v;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D37;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/Rotation", exception);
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
            Rotation.c[n11] = Rotation.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Rotation.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Rotation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6B42;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Rotation", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rotation.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Rotation.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/Rotation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Rotation.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rotation.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

