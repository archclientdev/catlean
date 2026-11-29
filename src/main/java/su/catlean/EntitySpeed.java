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
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.EventPlayerTravel;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class EntitySpeed
extends ModuleBase {
    @NotNull
    public static final EntitySpeed b;
    static final /* synthetic */ KProperty[] W;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final LambdaFn33 J;
    @NotNull
    private static final LambdaFn33 Y;
    @NotNull
    private static final LambdaFn33 o;
    private static int v;
    private static float r;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private EntitySpeed(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x45F0BAC313C8L;
        long cfr_ignored_0 = 0xF12BC1C2CF301E6L ^ l10;
        super(l11, "entity-speed", CategoryRegistry.c(), null, 4, null);
    }

    private final boolean j(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x7BB399EF1AB1L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n11, this, W[0], (short)n12, n13);
    }

    private final float K(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x47B041CD5EC6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n10, this, W[1], (short)n11, n12)).floatValue();
    }

    private final boolean i(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1B3A3D1DF80BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, W[WatermarkWidget], (short)n11, n12);
    }

    private final float c(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3D3E50E255ADL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, W[3], (short)n11, n12)).floatValue();
    }

    private final float t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x14CF15D1C869L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Y.k((short)n10, this, W[4], (short)n11, n12)).floatValue();
    }

    private final float R(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6C7A16A6A010L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, W[5], (short)n11, n12)).floatValue();
    }

    @Override
    public void n(long l10) {
        v = 0;
        r = 0.0f;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    public final void g(@NotNull EventPlayerTravel ReflectionUtil46) {
        block77: {
            block79: {
                block78: {
                    block75: {
                        block76: {
                            block74: {
                                block71: {
                                    block72: {
                                        block69: {
                                            block67: {
                                                block68: {
                                                    block65: {
                                                        block66: {
                                                            block64: {
                                                                block62: {
                                                                    block63: {
                                                                        block60: {
                                                                            block59: {
                                                                                block58: {
                                                                                    EnumHolder135 = var2_2 = EntitySpeed.c ^ 24095128671481L;
                                                                                    Proxy = EnumHolder135 ^ 40022610041848L;
                                                                                    var4_3 = (int)(Proxy >>> 48);
                                                                                    var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                    var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                    var7_6 = EnumHolder135 ^ 75306613415501L;
                                                                                    ShaderManager = EnumHolder135 ^ 113177304788638L;
                                                                                    var9_7 = (int)(ShaderManager >>> 48);
                                                                                    var10_8 = (int)(ShaderManager << 16 >>> 48);
                                                                                    var11_9 = (int)(ShaderManager << 32 >>> 32);
                                                                                    var12_10 = EnumHolder135 ^ 15447995708213L;
                                                                                    var14_11 = EnumHolder135 ^ 103868339315681L;
                                                                                    Internal36 = EnumHolder135 ^ 42497110519623L;
                                                                                    var16_12 = (int)(Internal36 >>> 32);
                                                                                    var17_13 = (int)(Internal36 << 32 >>> 48);
                                                                                    var18_14 = (int)(Internal36 << 48 >>> 48);
                                                                                    var19_15 = EnumHolder135 ^ 138484224266591L;
                                                                                    var21_16 = EnumHolder135 ^ 56990683557453L;
                                                                                    var23_17 = EnumHolder135 ^ 66108233014831L;
                                                                                    576732350718701749L ^ var2_2;
                                                                                    Intrinsics.checkNotNullParameter(ReflectionUtil46, "ev");
                                                                                    var25_18 = false;
                                                                                    try {
                                                                                        try {
                                                                                            ReflectionUtil156 = Mc.H((short)var9_7, (short)var10_8, var11_9);
                                                                                            if (var25_18) break block58;
                                                                                            if (ReflectionUtil156.player != null) {
                                                                                            }
                                                                                            ** GOTO lbl51
                                                                                        }
                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ReflectionUtil156 = Mc.H((short)var9_7, (short)var10_8, var11_9);
                                                                                    }
                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    if (ReflectionUtil156.world != null) break block59;
lbl51:
                                                                                    // WatermarkWidget sources

                                                                                    return;
                                                                                }
                                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (Mc.f(var7_6).getControllingVehicle() == null) {
                                                                                    return;
                                                                                }
                                                                            }
                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            var26_19 = ItemUtil10;
                                                                            try {
                                                                                block61: {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v10 = Mc.i((char)var4_3, var5_4, (short)var6_5).isChunkLoaded((int)this.W(var19_15, var26_19).getX() >> 4, (int)this.W(var19_15, var26_19).getZ() >> 4);
                                                                                                if (var25_18) break block60;
                                                                                                if (v10 == 0) break block61;
                                                                                            }
                                                                                            catch (NumberFormatException v11) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            cfr_temp_0 = this.W(var19_15, var26_19).getY() - -60.0;
                                                                                            v10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                            if (var25_18) break block62;
                                                                                        }
                                                                                        catch (NumberFormatException v12) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (v10 >= 0) break block63;
                                                                                    }
                                                                                    catch (NumberFormatException v13) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v10 = this.i(var23_17);
                                                                            }
                                                                            catch (NumberFormatException v14) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (var25_18) break block62;
                                                                            if (v10 == 0) break block63;
                                                                        }
                                                                        catch (NumberFormatException v15) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        return;
                                                                    }
                                                                    v10 = var26_19.horizontalCollision;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (var25_18) break block64;
                                                                        if (v10 == 0) {
                                                                        }
                                                                        ** GOTO lbl138
                                                                    }
                                                                    catch (NumberFormatException v16) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v10 = Mc.f((long)var7_6).horizontalCollision;
                                                                }
                                                                catch (NumberFormatException v17) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (var25_18) break block65;
                                                                    if (v10 == 0) break block66;
                                                                }
                                                                catch (NumberFormatException v18) {
                                                                    throw new NumberFormatException();
                                                                }
lbl138:
                                                                // WatermarkWidget sources

                                                                EntitySpeed.r = 0.0f;
                                                            }
                                                            catch (NumberFormatException v19) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v10 = (cfr_tempFixall = this.t(var21_16) - 1.0f) == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                    }
                                                    try {
                                                        if (var25_18) break block67;
                                                        if (v10 != 0) break block68;
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v10 = 1;
                                                    break block67;
                                                }
                                                v10 = 0;
                                            }
                                            try {
                                                if (v10 == 0) {
                                                    ReflectionUtil165.E.a(this.t(var21_16));
                                                }
                                            }
                                            catch (NumberFormatException v21) {
                                                throw new NumberFormatException();
                                            }
                                            5954184728149408358L ^ var2_2;
                                            var27_20 = MovementEngine.H(MovementEngine.v, this.r(var12_10), false, 0.0f, 0.0f, 0.0f, 30, var14_11, null);
                                            var28_21 = var26_19.getX() + var27_20[0];
                                            var30_22 = var26_19.getZ() + var27_20[1];
                                            try {
                                                block70: {
                                                    try {
                                                        try {
                                                            try {
                                                                v22 = Mc.i((char)var4_3, var5_4, (short)var6_5).isChunkLoaded((int)var28_21 >> 4, (int)var30_22 >> 4);
                                                                if (var25_18) break block69;
                                                                if (v22 == 0) break block70;
                                                            }
                                                            catch (NumberFormatException v23) {
                                                                throw new NumberFormatException();
                                                            }
                                                            cfr_temp_2 = this.W(var19_15, var26_19).getY() - -60.0;
                                                            v22 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                            if (var25_18) break block71;
                                                        }
                                                        catch (NumberFormatException v24) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (v22 >= 0) break block72;
                                                    }
                                                    catch (NumberFormatException v25) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v22 = this.i(var23_17);
                                            }
                                            catch (NumberFormatException v26) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (var25_18) break block71;
                                            if (v22 == 0) break block72;
                                        }
                                        catch (NumberFormatException v27) {
                                            throw new NumberFormatException();
                                        }
                                        return;
                                    }
                                    v22 = MovementEngine.v.Y(var16_12, (short)var17_13, (short)var18_14);
                                }
                                try {
                                    block73: {
                                        try {
                                            if (v22 == 0) break block73;
                                            var26_19.setVelocity(var27_20[0], var26_19.getVelocity().getY(), var27_20[1]);
                                            if (!var25_18) break block74;
                                        }
                                        catch (NumberFormatException v28) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var26_19.setVelocity(0.0, var26_19.getVelocity().getY(), 0.0);
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                            }
                            var32_23 = EntitySpeed.v;
                            try {
                                try {
                                    EntitySpeed.v = var32_23 + 1;
                                    if (var25_18) break block75;
                                    5129973054443500598L ^ var2_2;
                                    if (var32_23 <= 50) break block76;
                                }
                                catch (NumberFormatException v30) {
                                    throw new NumberFormatException();
                                }
                                EntitySpeed.v = 0;
                            }
                            catch (NumberFormatException v31) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil46.cancel();
                    }
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block77;
                            if (!var25_18) break block78;
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                        v33 = false;
                        break block79;
                    }
                    catch (NumberFormatException v34) {
                        throw new NumberFormatException();
                    }
                }
                v33 = true;
            }
            ReflectionInterop.a("A", (boolean)v33, (long)2129905352583804578L, (long)var2_2);
        }
    }

    @Flow
    public final void e(@NotNull ReceivePacket e10) {
        long l10 = c ^ 0x8B1B118E134L;
        Intrinsics.checkNotNullParameter(e10, "e");
        boolean bl2 = true;
        try {
            if (e10.getPacket() instanceof PlayerPositionLookS2CPacket) {
                r = 0.0f;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            if (!bl2) {
                ReflectionInterop.a("A", (Object)new int[5], (long)2929208432447580957L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final float r(long l10) {
        float f10;
        float f11;
        float f12;
        long l11;
        block7: {
            EntitySpeed oh2;
            long l12;
            block6: {
                float f13;
                long l13 = l10 = c ^ l10;
                long l14 = l13 ^ 0x72EA25E5071EL;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                l12 = l13 ^ 0x3467ECE84802L;
                l11 = l13 ^ 0x6523AAACBDBFL;
                long l15 = l13 ^ 0x4EE9FDC74369L;
                float f14 = f13 = r + (20.0f - this.K(l15)) / this.c(l12);
                boolean bl2 = false;
                r = f14;
                CallSite callSite = ReflectionInterop.a("A", (long)2740877836321342477L, (long)l10);
                double d10 = f13 / 100.0f;
                double d11 = this.c(l12);
                f12 = (float)Math.min(d10, d11);
                try {
                    try {
                        oh2 = this;
                        if (callSite == false) break block6;
                        if (oh2.j((short)n10, (short)n11, n12)) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    oh2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            f12 = oh2.c(l12);
        }
        try {
            f11 = f12;
            f10 = v > EntitySpeed.c("a", (int)7491, (long)(0x32AA777D9E1B8DAFL ^ l10)) ? this.R(l11) : 0.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        f12 = f11 + f10;
        return f12;
    }

    private static final boolean S() {
        long l10 = c ^ 0x16EBF945AB1DL;
        long l11 = l10 ^ 0x5FA84D9C4371L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return b.j((short)n10, (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntitySpeed.c = KeyCombiner.a(2520411024982516506L, 5452984267534949431L, MethodHandles.lookup().lookupClass()).a(119136024604572L);
                        EnumHolder135 = var20 = EntitySpeed.c ^ 110532630752330L;
                        var22Fixall = EnumHolder135 ^ 104640251983939L;
                        var24_2 = EnumHolder135 ^ 12269048317012L;
                        var26_3 = EnumHolder135 ^ 131565333849342L;
                        EntitySpeed.f = new HashMap<K, V>(13);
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
                        var18_6 = new String[20];
                        var16_7 = 0;
                        var15_8 = "\u0081\u00b1\u00dc\u00fa\u00ec$5<\u0014\u0082i\u00b7\u00c6OXb\u00fe\u00b37Z\u00d8\u001c\u0000\u009f\u00a5\u0080\u00a2g\u0003a\u00f3Tfy\u00d6\u0004\u0010\u0085\u00aau(\u00a5,\u00b1V^\u00f5\"w\u0096Gv\u00d6\u008dd\u00fb\u00e5\u00cet\u00e0\u00e05\u00dd\u0087\u00e6\u00c0C2\u00f4\u00aao\u00f9\u00ee\u00daZ\u00c7\u00c5`\u00ee\rQ([\u00d2\u0006\u001f\u0087`5\u0088\u008f\u00dcY\u00de\u00cd\u00fe\u00b5\u00e7\u00b4j\u00d4A/Ed\u00895\u0098\u00c1r-4\u00e2\u0090/;t\u008b5I\u00e1\u00f3\u0010#\u000f\u0099\u008e\u00d3I\u00d2\u0001]\u000e\u000e\u00f8\u009e\n\u00c31\u0010\u000f-Hz\u00117\u00dd#,R\u00d6\u00af\u00bb\u00c4\u0098\r\u0018\u00fd;\u00a2\u00bb\u0011\u00b9\u00b7\u0003\u0098A|\u00bb\u0098\u00c5\u009d\u00baT\u00dd\u0011\u00f9X\u00a9/\u0086\u0010\u008c>e\u00e3Ic\u00ed\u00eag\u00bc\u001fb#\u00f6\u00c3\u00c0\u0010kvV\u008d\u00b4\u00acQ\u00ca1J7F\u00ef\u008d/\u00b1 \u0018\u00f4\u00ae\u00f1\u0094}6\u00f7k_\u00db\u00ad\u00c8\u00cd\u0016\u0087L\u0088\u00f1c\u00be\u00d6#\u00b6/\u00ed\u00a4\u0081\u00c5\u00eb\u00beQ \u009e\u00a6r\u0087\u00f9\u00e5\u00df\u00e4#\u00d6\u00bca\u008f\u0084\u00e4\u00da\u0084\u00cd\u001e\u00bf\u008a\u00908\u00eb\u0083?\u0006Rw\u00bd\u008f%\u0010\u0098|\u00b9\u00be\u0007\u00a4e8/D\u00d0\u00933\u0004\u00d2\u0017(\u00aaC\u00d4+\u0081]A\u0003\u00aaPV\u0018K\u008b\u0091\u00ea\nEA\u00ca\u00e8a.>\"\u0081]\u009b\u00d5X\u0088\u00eaI[z!`$\u00be\u0017\u0010\u00a2\u00b98\u008e\u008f\u00dc\u001f\u00e7\u00e1^\u00ea]\u0084\u00b1\u0011\u00c1\u0010\u00a6\u00f4\u00dd\u00d7\u0090B\u00c2\u00cbZ!\u00ad+\u00dc\u001bOC(\u00ac\u00b2\u00b9\u00a7a\u00124P4\u00e3\u00a3a\u0004\u00dd=?\u00b9\u0081M=\u0094\u00e2\u0007\u008e\u009af\u001d\u00ba*<\u00b3\u00baLHV\u00cf9\u00f6\u00012\u0018[n\u00e6\u00bd\u00ca>C\u0012\\\u009agLw*\u009e\u0017\u001c\u0089\u00fdmZ\u00c2\u0093\u0003 p\u00f7\u00f6\u0007\u00c2<>\u0080\u00b4\u001c\u001b\u00a8\n\u00f6dj\u00cd\u001d\u00ecPt\u000f\u00bc\u00ed3?\u00e9L\u0092L\u0091k \u00ca\u000b!\u00de\u0087\u00e87\u009a\u00c0P8\u0099\u0002\u00aaK\u00d6\u00d7\u00ea\u00e3\u00faP$\u0095\u00e4\u00a6\u0082\\B\u00b1\u008b\u00d8\u00d2";
                        var17_9 = "\u0081\u00b1\u00dc\u00fa\u00ec$5<\u0014\u0082i\u00b7\u00c6OXb\u00fe\u00b37Z\u00d8\u001c\u0000\u009f\u00a5\u0080\u00a2g\u0003a\u00f3Tfy\u00d6\u0004\u0010\u0085\u00aau(\u00a5,\u00b1V^\u00f5\"w\u0096Gv\u00d6\u008dd\u00fb\u00e5\u00cet\u00e0\u00e05\u00dd\u0087\u00e6\u00c0C2\u00f4\u00aao\u00f9\u00ee\u00daZ\u00c7\u00c5`\u00ee\rQ([\u00d2\u0006\u001f\u0087`5\u0088\u008f\u00dcY\u00de\u00cd\u00fe\u00b5\u00e7\u00b4j\u00d4A/Ed\u00895\u0098\u00c1r-4\u00e2\u0090/;t\u008b5I\u00e1\u00f3\u0010#\u000f\u0099\u008e\u00d3I\u00d2\u0001]\u000e\u000e\u00f8\u009e\n\u00c31\u0010\u000f-Hz\u00117\u00dd#,R\u00d6\u00af\u00bb\u00c4\u0098\r\u0018\u00fd;\u00a2\u00bb\u0011\u00b9\u00b7\u0003\u0098A|\u00bb\u0098\u00c5\u009d\u00baT\u00dd\u0011\u00f9X\u00a9/\u0086\u0010\u008c>e\u00e3Ic\u00ed\u00eag\u00bc\u001fb#\u00f6\u00c3\u00c0\u0010kvV\u008d\u00b4\u00acQ\u00ca1J7F\u00ef\u008d/\u00b1 \u0018\u00f4\u00ae\u00f1\u0094}6\u00f7k_\u00db\u00ad\u00c8\u00cd\u0016\u0087L\u0088\u00f1c\u00be\u00d6#\u00b6/\u00ed\u00a4\u0081\u00c5\u00eb\u00beQ \u009e\u00a6r\u0087\u00f9\u00e5\u00df\u00e4#\u00d6\u00bca\u008f\u0084\u00e4\u00da\u0084\u00cd\u001e\u00bf\u008a\u00908\u00eb\u0083?\u0006Rw\u00bd\u008f%\u0010\u0098|\u00b9\u00be\u0007\u00a4e8/D\u00d0\u00933\u0004\u00d2\u0017(\u00aaC\u00d4+\u0081]A\u0003\u00aaPV\u0018K\u008b\u0091\u00ea\nEA\u00ca\u00e8a.>\"\u0081]\u009b\u00d5X\u0088\u00eaI[z!`$\u00be\u0017\u0010\u00a2\u00b98\u008e\u008f\u00dc\u001f\u00e7\u00e1^\u00ea]\u0084\u00b1\u0011\u00c1\u0010\u00a6\u00f4\u00dd\u00d7\u0090B\u00c2\u00cbZ!\u00ad+\u00dc\u001bOC(\u00ac\u00b2\u00b9\u00a7a\u00124P4\u00e3\u00a3a\u0004\u00dd=?\u00b9\u0081M=\u0094\u00e2\u0007\u008e\u009af\u001d\u00ba*<\u00b3\u00baLHV\u00cf9\u00f6\u00012\u0018[n\u00e6\u00bd\u00ca>C\u0012\\\u009agLw*\u009e\u0017\u001c\u0089\u00fdmZ\u00c2\u0093\u0003 p\u00f7\u00f6\u0007\u00c2<>\u0080\u00b4\u001c\u001b\u00a8\n\u00f6dj\u00cd\u001d\u00ecPt\u000f\u00bc\u00ed3?\u00e9L\u0092L\u0091k \u00ca\u000b!\u00de\u0087\u00e87\u009a\u00c0P8\u0099\u0002\u00aaK\u00d6\u00d7\u00ea\u00e3\u00faP$\u0095\u00e4\u00a6\u0082\\B\u00b1\u008b\u00d8\u00d2".length();
                        var14_10 = 40;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = EntitySpeed.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00e9\u00a0\u00d5[ \u0002\u009a\u0017^\u00e3\u00f8\u00e4\u0081-\u00f4\u008e\u00c1\u009e\u00b1D\u00ea\u0015\u0085\u00e3//\u0089\u0099.e\u00dd\u00d3\u0018\u0093@^^J\u0016Y\u00d4\u00e1\u00d4\u0093m\u00e9\u00bc|Z)\u00fc\u009c\u001c\u00d0\u00c6\u0007\u00b6";
                            var17_9 = "\u00e9\u00a0\u00d5[ \u0002\u009a\u0017^\u00e3\u00f8\u00e4\u0081-\u00f4\u008e\u00c1\u009e\u00b1D\u00ea\u0015\u0085\u00e3//\u0089\u0099.e\u00dd\u00d3\u0018\u0093@^^J\u0016Y\u00d4\u00e1\u00d4\u0093m\u00e9\u00bc|Z)\u00fc\u009c\u001c\u00d0\u00c6\u0007\u00b6".length();
                            var14_10 = 32;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = EntitySpeed.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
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
                EntitySpeed.d = var18_6;
                EntitySpeed.e = new String[20];
                EntitySpeed.k = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[9];
                var3_16 = 0;
                var4_17 = "k\u00d06Y]\u00f6\u00e5\u00fe3=G\n\u008d\u008d\u00d93$]\u0002(\u00de\u00fc\u00c0\u0096\u0015L\u00ae\u00b6\u00bcU\u000bd\u008b\u0010\u00bf\u00dfC\u0098%z]\u00e1\u00ed\u00f8\u0095\u00c6\u00ae%\u00b8\u0090\u008e`\u00d1\u00ba\r\u00be";
                var5_18 = "k\u00d06Y]\u00f6\u00e5\u00fe3=G\n\u008d\u008d\u00d93$]\u0002(\u00de\u00fc\u00c0\u0096\u0015L\u00ae\u00b6\u00bcU\u000bd\u008b\u0010\u00bf\u00dfC\u0098%z]\u00e1\u00ed\u00f8\u0095\u00c6\u00ae%\u00b8\u0090\u008e`\u00d1\u00ba\r\u00be".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "?f\u00fc\u009a\u0094\u00d7>\u0080\u001e\u00b2J9z\u00a2\u00ea\u00dc";
                    var5_18 = "?f\u00fc\u009a\u0094\u00d7>\u0080\u001e\u00b2J9z\u00a2\u00ea\u00dc".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        EntitySpeed.g = var6_15;
        EntitySpeed.i = new Integer[9];
        6362146459695950179L ^ var20;
        var28_23 = new KProperty[6];
        3454094132701157813L ^ var20;
        4504097440531915796L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(EntitySpeed.class, "accelerate", "getAccelerate()Z", 0));
        6421038433349394392L ^ var20;
        5869652345942208123L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(EntitySpeed.class, "accelerateFactor", "getAccelerateFactor()F", 0));
        4179740654164180132L ^ var20;
        5001140587398950812L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(EntitySpeed.class, "stopunloaded", "getStopunloaded()Z", 0));
        8630400864336780468L ^ var20;
        677637172907725288L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(EntitySpeed.class, "speed", "getSpeed()F", 0));
        7242932025604784013L ^ var20;
        6317423259967827797L ^ var20;
        var28_23[4] = Reflection.property1(new PropertyReference1Impl(EntitySpeed.class, "timer", "getTimer()F", 0));
        5426315144939099639L ^ var20;
        5111645862996900830L ^ var20;
        var28_23[5] = Reflection.property1(new PropertyReference1Impl(EntitySpeed.class, "jitter", "getJitter()F", 0));
        EntitySpeed.W = var28_23;
        EntitySpeed.b = new EntitySpeed(var26_3);
        688458904602886637L ^ var20;
        1931672193548559836L ^ var20;
        EntitySpeed.m = SettingFactory.R(EntitySpeed.b, "accelerate", true, null, null, 12, var24_2, null);
        2603495871846465116L ^ var20;
        1599802322567113640L ^ var20;
        EntitySpeed.x = SettingFactory.g(EntitySpeed.b, "accelerate-factor", 9.0f, RangesKt.rangeTo(0.0f, 20.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)(), 8, var22Fixall, null);
        5610004111041515989L ^ var20;
        5717447724333431015L ^ var20;
        EntitySpeed.I = SettingFactory.R(EntitySpeed.b, "stop-unloaded", true, null, null, 12, var24_2, null);
        1670689053031907536L ^ var20;
        8050362849733556614L ^ var20;
        EntitySpeed.J = SettingFactory.g(EntitySpeed.b, "speed", 0.77f, RangesKt.rangeTo(0.1f, 5.0f), null, null, 24, var22Fixall, null);
        5117909222442440058L ^ var20;
        3040323380538578073L ^ var20;
        EntitySpeed.Y = SettingFactory.g(EntitySpeed.b, "timer", 1.0f, RangesKt.rangeTo(0.1f, 5.0f), null, null, 24, var22Fixall, null);
        3949752891522067591L ^ var20;
        3040323380538578073L ^ var20;
        EntitySpeed.o = SettingFactory.g(EntitySpeed.b, "jitter", 0.05f, RangesKt.rangeTo(0.0f, 0.5f), null, null, 24, var22Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4EEA;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/EntitySpeed", exception);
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
            EntitySpeed.e[n11] = EntitySpeed.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntitySpeed.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntitySpeed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3726;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntitySpeed", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntitySpeed.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntitySpeed.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntitySpeed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntitySpeed.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntitySpeed.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

