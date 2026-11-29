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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.ItemUtil04;
import su.catlean.ItemUtil;
import su.catlean.TimingMode;
import su.catlean.LambdaFn09;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder58;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Blink;
import su.catlean.EnumHolder86;
import su.catlean.InteractUtil;
import su.catlean.PacketUtil02;
import su.catlean.Category;
import su.catlean.SettingGroup;
import su.catlean.EnumHolder104;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.EnumHolder135;
import su.catlean.EnumHolder143;
import su.catlean.InputManager;
import su.catlean.BoxShrinker;
import su.catlean.SpeedMine;
import su.catlean.AutoMend;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public abstract class AutoActionBase
extends ModuleBase {
    static final KProperty[] t;
    private final int U;
    private boolean g;
    @NotNull
    private final LambdaFn41 X;
    @NotNull
    private final LambdaFn29 f;
    @NotNull
    private final LambdaFn29 T;
    @NotNull
    private final BooleanSetting w;
    @NotNull
    private final BooleanSetting M;
    @NotNull
    private final LambdaFn41 L;
    @NotNull
    private final LambdaFn41 N;
    @NotNull
    private final LambdaFn41 I;
    @NotNull
    private final LambdaFn33 S;
    @NotNull
    private final LambdaFn33 u;
    @NotNull
    private final LambdaFn36 d;
    @NotNull
    private final BooleanSetting J;
    @NotNull
    private final BooleanSetting r;
    @NotNull
    private final BooleanSetting o;
    @NotNull
    private final BooleanSetting R;
    @NotNull
    private final LambdaFn41 Y;
    @NotNull
    private final LambdaFn41 x;
    @NotNull
    private final BooleanSetting v;
    @NotNull
    private final LambdaFn43 O;
    @NotNull
    private final LambdaFn43 i;
    @NotNull
    private final ReflectionUtil84 b;
    private int n;
    private static int l;
    private static final long CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final String[] EnumHolder53;
    private static final Map ODEWc;
    private static final long[] PolygonRenderPass;
    private static final Integer[] jb;
    private static final Map AutoActionBase;

    public AutoActionBase(@NotNull String id2, @NotNull Category category, long a10, int priority, boolean withRange) {
        long l10 = a10 = CrystalDamageCalc ^ a10;
        long l11 = l10 ^ 0xB72B0EB87EBL;
        long l12 = l10 ^ 0x5D61DD9904FDL;
        long l13 = l10 ^ 0x35354340B2F1L;
        long l14 = l10 ^ 0x3854B57AD2E8L;
        long l15 = l10 ^ 0x1E38AC2FCEDEL;
        long l16 = l10 ^ 0x7809BC90353AL;
        long l17 = l10 ^ 0x2C0A55D8092DL;
        long l18 = l10 ^ 0x1A4704DFF40FL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)AutoActionBase.b("d", (int)24958, (long)(0x5FA27EA951A6A907L ^ a10))));
        Intrinsics.checkNotNullParameter(category, (String)((Object)AutoActionBase.b("d", (int)22906, (long)(0x29773B7F16501133L ^ a10))));
        super(l13, id2, category, null, 4, null);
        this.U = priority;
        this.g = withRange;
        this.X = SettingFactory.M((ModuleApi)this, (String)((Object)AutoActionBase.b("d", (int)11363, (long)(0x262A98E042B86472L ^ a10))), TimingMode.Vanilla, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), null, l15);
        this.f = SettingFactory.o(this, (String)((Object)AutoActionBase.b("d", (int)1171, (long)(0x75E6A969E28A4CF5L ^ a10))), (int)AutoActionBase.e("s", (int)18873, (long)(0x176ACB1864B5BF3AL ^ a10)), new IntRange(WatermarkWidget, (int)AutoActionBase.e("s", (int)906, (long)(0x766AFE656A2AF505L ^ a10))), l11, null, () -> AutoActionBase.p(this), (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), null);
        this.T = SettingFactory.o(this, (String)((Object)AutoActionBase.b("d", (int)624, (long)(0x3B8960D4D5AF4A02L ^ a10))), 0, new IntRange(0, (int)AutoActionBase.e("s", (int)17983, (long)(0x67C0C94FCB0130B8L ^ a10))), l11, null, () -> AutoActionBase.u(this), (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), null);
        this.w = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)17079, (long)(0x79CFAB6C21D08AC0L ^ a10))), true, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), l17, null);
        this.M = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)12735, (long)(0x432C9EC1415F79D2L ^ a10))), false, null, () -> AutoActionBase.l(this), 4, l17, null);
        this.L = SettingFactory.M((ModuleApi)this, (String)((Object)AutoActionBase.b("d", (int)32576, (long)(0x3641D280215F370AL ^ a10))), EnumHolder86.Normal, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), null, l15);
        this.N = SettingFactory.M((ModuleApi)this, (String)((Object)AutoActionBase.b("d", (int)12634, (long)(0x346134C8ED09F92AL ^ a10))), EnumHolder122.Strict, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), null, l15);
        this.I = SettingFactory.M((ModuleApi)this, (String)((Object)AutoActionBase.b("d", (int)4251, (long)(0x306DBBA661BFD8EFL ^ a10))), EnumHolder58.Silent, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), null, l15);
        this.S = SettingFactory.g(this, (String)((Object)AutoActionBase.b("d", (int)16786, (long)(0x6021C69B312A09E4L ^ a10))), 4.0f, RangesKt.rangeTo(WatermarkWidget.0f, 10.0f), null, () -> AutoActionBase.T(this), (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), l16, null);
        this.u = SettingFactory.g(this, (String)((Object)AutoActionBase.b("d", (int)30682, (long)(0x18D73DE057B2BFA0L ^ a10))), 4.0f, RangesKt.rangeTo(WatermarkWidget.0f, 10.0f), null, () -> AutoActionBase.N(this), (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), l16, null);
        this.d = SettingFactory.G(this, (String)((Object)AutoActionBase.b("d", (int)25178, (long)(0x3B3843CE7728AA04L ^ a10))), EnumHolder108.BOOLS, null, l14, 4, null);
        this.J = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)5265, (long)(0x73430E157376DCEDL ^ a10))), false, this.d(l12), null, (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), l17, null);
        this.r = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)14146, (long)(0x30152145DD8FF23L ^ a10))), false, this.d(l12), null, (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), l17, null);
        this.o = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)20743, (long)(0x133739F9DB6C9954L ^ a10))), false, this.d(l12), null, (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), l17, null);
        this.R = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)26725, (long)(0x2124BEE9D79E201EL ^ a10))), false, this.d(l12), null, (int)AutoActionBase.e("s", (int)2686, (long)(0x3E70657DED81FCEDL ^ a10)), l17, null);
        this.Y = SettingFactory.M((ModuleApi)this, (String)((Object)AutoActionBase.b("d", (int)30502, (long)(0x55F83E9BC0ABF66L ^ a10))), EnumHolder143.BOTH, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), null, l15);
        this.x = SettingFactory.M((ModuleApi)this, (String)((Object)AutoActionBase.b("d", (int)31757, (long)(0x2AA8E1FA13F345BL ^ a10))), EnumHolder104.Fade, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), null, l15);
        this.v = SettingFactory.R(this, (String)((Object)AutoActionBase.b("d", (int)30839, (long)(0x50AA29766FA7303BL ^ a10))), false, null, null, (int)AutoActionBase.e("s", (int)23309, (long)(0x7E33B22F62F2AD89L ^ a10)), l17, null);
        ModuleApi il2 = this;
        CallSite callSite = AutoActionBase.b("d", (int)23697, (long)(0x16C7B4676E4C94DEL ^ a10));
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)AutoActionBase.b("d", (int)8895, (long)(0x1B9D36262985EAD3L ^ a10))));
        this.O = SettingFactory.F(il2, (String)((Object)callSite), color, null, () -> AutoActionBase.r(this), 4, l18, null);
        ModuleApi il3 = this;
        CallSite callSite2 = AutoActionBase.b("d", (int)1961, (long)(0x57B3576329E8CFF0L ^ a10));
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)AutoActionBase.b("d", (int)17153, (long)(0x198C8481C3430B17L ^ a10))));
        this.i = SettingFactory.F(il3, (String)((Object)callSite2), color2, null, () -> AutoActionBase.M(this), 4, l18, null);
        this.b = new ReflectionUtil84();
    }

    public AutoActionBase(String string, long l10, Category p52, int object, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6DE56222AD6CL;
        if ((n10 & 4) != 0) {
            object = AutoActionBase.e("s", (int)23644, (long)(0x3495C644419DE5C9L ^ l10));
        }
        if ((n10 & AutoActionBase.e("s", (int)2686, (long)(0x3E700220DABDB3EAL ^ l10))) != 0) {
            bl2 = true;
        }
        this(string, p52, l11, (int)object, bl2);
    }

    public final int Y() {
        return this.U;
    }

    private final TimingMode V(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x13DFA765EFB2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (TimingMode)((Object)this.X.k((short)n10, this, t[0], (short)n11, n12));
    }

    private final void n(TimingMode ds2, long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x369E44C3C04L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.X.P(this, n10, t[0], (short)n11, (Object)ds2, (short)n12);
    }

    private final int R(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0xC0085215D06L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)this.f.k((short)n12, this, t[1], (short)n13, n14)).intValue();
    }

    private final void u(long l10, int n10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2C842BD4FBBBL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        this.f.P(this, n11, t[1], (short)n12, n10, (short)n13);
    }

    private final int w(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7775F71F704BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)this.T.k((short)n10, this, t[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final void I(int n10, long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x584C2F82B714L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        this.T.P(this, n11, t[WatermarkWidget], (short)n12, n10, (short)n13);
    }

    protected final boolean A(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x80F9A463AFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.w.k((short)n10, this, t[3], (short)n11, n12);
    }

    protected final void P(boolean bl2, char a10, char a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x58946BED33E9L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.w.P(this, n10, t[3], (short)n11, bl2, (short)n12);
    }

    protected final boolean U(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x4B8AC3F451D8L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.M.k((short)n12, this, t[4], (short)n13, n14);
    }

    protected final void E(long a10, boolean bl2) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x2E53B210EE4L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        this.M.P(this, n10, t[4], (short)n11, bl2, (short)n12);
    }

    @NotNull
    protected final EnumHolder86 K(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4663AFFB0BC9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder86)((Object)this.L.k((short)n10, this, t[5], (short)n11, n12));
    }

    protected final void R(@NotNull EnumHolder86 m72, long a10) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x77F78F2E8D4AL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter((Object)m72, (String)((Object)AutoActionBase.b("d", (int)27153, (long)(0x45DF8ADBC0B7C445L ^ a10))));
        this.L.P(this, n10, t[5], (short)n11, (Object)m72, (short)n12);
    }

    @NotNull
    protected final EnumHolder122 p(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x58EA54D98A1FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder122)((Object)this.N.k((short)n10, this, t[AutoActionBase.e("s", (int)18873, (long)(0x176AC2E8F6156E75L ^ l10))], (short)n11, n12));
    }

    protected final void Z(@NotNull EnumHolder122 st2, long a10) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x296C6F77FA2L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter((Object)st2, (String)((Object)AutoActionBase.b("d", (int)27153, (long)(0x45DFFFBA896E36ADL ^ a10))));
        this.N.P(this, n10, t[AutoActionBase.e("s", (int)18873, (long)(0x176A92FCF7022BD2L ^ a10))], (short)n11, (Object)st2, (short)n12);
    }

    @NotNull
    protected final EnumHolder58 M(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x179BD89EE9ACL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder58)((Object)this.I.k((short)n10, this, t[AutoActionBase.e("s", (int)2238, (long)(0x2E6CF33AB944CCC2L ^ l10))], (short)n11, n12));
    }

    protected final void B(@NotNull EnumHolder58 gt2, long a10) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x29DAD77F0742L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter((Object)gt2, (String)((Object)AutoActionBase.b("d", (int)19659, (long)(0x2934DFDAB7936887L ^ a10))));
        this.I.P(this, n10, t[AutoActionBase.e("s", (int)16206, (long)(0x4ADE9F7985F0A5CDL ^ a10))], (short)n11, (Object)gt2, (short)n12);
    }

    protected final float G(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x19215437455AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)this.S.k((short)n10, this, t[AutoActionBase.e("s", (int)5818, (long)(0x517AFC8E26077E26L ^ l10))], (short)n11, n12)).floatValue();
    }

    protected final void E(long a10, float f10) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x240234DA098CL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        this.S.P(this, n10, t[AutoActionBase.e("s", (int)2686, (long)(0x3E701A0D8C1B1E2BL ^ a10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    protected final float f(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4525AA98EACEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)this.u.k((short)n10, this, t[AutoActionBase.e("s", (int)17276, (long)(0x64D246342BF30472L ^ l10))], (short)n11, n12)).floatValue();
    }

    protected final void v(int a10, float f10, int a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x9B6C4F2F85CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.u.P(this, n10, t[AutoActionBase.e("s", (int)7919, (long)(0x3CD141446DA17B7BL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    @NotNull
    protected final SettingGroup d(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6C34EFEBDC6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)this.d.k((short)n10, this, t[AutoActionBase.e("s", (int)20909, (long)(0x509D78408A9BC19AL ^ l10))], (short)n11, n12);
    }

    protected final boolean r(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x1160E29171C9L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.J.k((short)n11, this, t[AutoActionBase.e("s", (int)25449, (long)(0x2D817EA26058BF79L ^ l10))], (short)n12, n13);
    }

    protected final boolean v(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4CC1755BF26FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.r.k((short)n10, this, t[AutoActionBase.e("s", (int)30305, (long)(0x348E4CF9ED73A9C0L ^ l10))], (short)n11, n12);
    }

    protected final boolean x(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1BD5A08A79AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.o.k((short)n10, this, t[AutoActionBase.e("s", (int)52, (long)(0x57F7FF06117B0A6FL ^ l10))], (short)n11, n12);
    }

    protected final boolean L(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4B8EC3EA9130L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.R.k((short)n10, this, t[AutoActionBase.e("s", (int)24184, (long)(0x5F1385BA6E29E28DL ^ l10))], (short)n11, n12);
    }

    @NotNull
    protected final EnumHolder143 k(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x210A13F389CFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder143)((Object)this.Y.k((short)n10, this, t[AutoActionBase.e("s", (int)29701, (long)(0x3D83C3845925D002L ^ l10))], (short)n11, n12));
    }

    protected final void D(@NotNull EnumHolder143 vr2, long a10) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x2AE28DB026D5L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter((Object)vr2, (String)((Object)AutoActionBase.b("d", (int)27153, (long)(0x45DFD7CEC2296FDAL ^ a10))));
        this.Y.P(this, n10, t[AutoActionBase.e("s", (int)29701, (long)(0x3D83C204545FCF02L ^ a10))], (short)n11, (Object)vr2, (short)n12);
    }

    @NotNull
    protected final EnumHolder104 Q(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1A6F19B6A971L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder104)((Object)this.x.k((short)n10, this, t[AutoActionBase.e("s", (int)15464, (long)(0x31C5C8579A88B8C4L ^ l10))], (short)n11, n12));
    }

    protected final void b(long a10, @NotNull EnumHolder104 py2) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x37D18501238BL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter((Object)py2, (String)((Object)AutoActionBase.b("d", (int)27153, (long)(0x45DFCAFDCA986A84L ^ a10))));
        this.x.P(this, n10, t[AutoActionBase.e("s", (int)15464, (long)(0x31C5EF8195068224L ^ a10))], (short)n11, (Object)py2, (short)n12);
    }

    protected final boolean S(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1AC1DD7DB247L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4CF27607D047BE95L ^ l10;
        return (Boolean)this.v.k((short)n10, this, t[17], (short)n11, n12);
    }

    @NotNull
    protected final Color H(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0xDA0403AA5C0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)this.O.k((short)n10, this, t[AutoActionBase.e("s", (int)1452, (long)(0x6364EECE442C0DA3L ^ l10))], (short)n11, n12);
    }

    @NotNull
    protected final Color j(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x10C32FBB24B2L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)this.i.k((short)n11, this, t[AutoActionBase.e("s", (int)828, (long)(0x77A0347E1A900A44L ^ l10))], (short)n12, n13);
    }

    @NotNull
    protected final ReflectionUtil84 C() {
        return this.b;
    }

    @Flow
    protected final void T(@NotNull ReceivePacket e10) {
        block8: {
            boolean bl2;
            long l10;
            block7: {
                long l11;
                long l12 = l11 = CrystalDamageCalc ^ 0x5AFF46C25C72L;
                l10 = l12 ^ 0x2955D2A39D8DL;
                long l13 = l12 ^ 0x4F6BAD8009F1L;
                Intrinsics.checkNotNullParameter(e10, "e");
                String string = "[I@16b7e04a";
                try {
                    try {
                        bl2 = e10.getPacket() instanceof OpenScreenS2CPacket;
                        if (string == null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (UnsupportedOperationException unsupportedOperationException) {
                        throw new UnsupportedOperationException();
                    }
                    long cfr_ignored_0 = 0x417DB4D4D6B2B1A4L ^ l11;
                    bl2 = this.b.C(250, l13);
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
            }
            try {
                if (!bl2) {
                    VN0csc.G((Packet)new CloseHandledScreenC2SPacket(((OpenScreenS2CPacket)e10.getPacket()).getSyncId()), l10);
                    e10.cancel();
                }
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                throw new UnsupportedOperationException();
            }
        }
    }

    protected final boolean L(@NotNull List positions, boolean async, boolean ignoreStrict, short a10, int a11, int a12, @NotNull List blocks, boolean invertSelection) {
        Collection<Object> collection;
        Collection<Object> collection22;
        AutoActionBase kr2;
        List list;
        boolean bl2;
        boolean bl3;
        long l10;
        block3: {
            long l11 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ CrystalDamageCalc;
            l10 = l11 ^ 0x4EA9DDFDD45EL;
            Intrinsics.checkNotNullParameter(positions, (String)((Object)AutoActionBase.b("d", (int)6100, (long)(0x306B68568FD10781L ^ l11))));
            CallSite callSite = ReflectionInterop.a("A", (long)-1149845304859981542L, (long)l11);
            Intrinsics.checkNotNullParameter(blocks, (String)((Object)AutoActionBase.b("d", (int)31267, (long)(0x7D17446A91B6A2EL ^ l11))));
            CallSite callSite2 = callSite;
            Iterable iterable = blocks;
            bl3 = ignoreStrict;
            bl2 = async;
            list = positions;
            kr2 = this;
            boolean bl4 = false;
            Iterable iterable2 = iterable;
            Collection collection3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, (int)AutoActionBase.e("s", (int)17983, (long)(0x67C0956FE49C68F4L ^ l11))));
            boolean bl5 = false;
            block0: for (Collection<Object> collection22 : iterable2) {
                do {
                    Collection<Object> collection4 = collection22;
                    collection22 = collection3;
                    Block block = (Block)collection4;
                    if (callSite2 != null) {
                        collection = collection22;
                        boolean bl6 = false;
                        Item item = block.asItem();
                        Intrinsics.checkNotNullExpressionValue(item, (String)((Object)AutoActionBase.b("d", (int)6579, (long)(0xA52D32E19BA099FL ^ l11))));
                        collection.add(item);
                        if (callSite2 != null) continue block0;
                    }
                    break block3;
                    collection22 = collection3;
                } while (a12 < 0);
            }
        }
        collection = (List)collection22;
        return kr2.J(list, bl2, bl3, (List)collection, invertSelection, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static boolean X(AutoActionBase var0, List var1Fixall, boolean var2_2, int var3_3, byte var4_4, int var5_5, boolean var6_6, List var7_7, boolean var8_8, int var9_9, Object var10_10) {
        block20: {
            block21: {
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                block14: {
                                    block15: {
                                        EnumHolder135 = var11_11 = ((long)var3_3 << 32 | (long)var4_4 << 56 >>> 32 | (long)var5_5 << 40 >>> 40) ^ AutoActionBase.ab;
                                        var13_12 = EnumHolder135 ^ 30919321666705L;
                                        Proxy = EnumHolder135 ^ 106840772575201L;
                                        var15_13 = (int)(Proxy >>> 48);
                                        var16_14 = (int)(Proxy << 16 >>> 32);
                                        var17_15 = (int)(Proxy << 48 >>> 48);
                                        var18_16 = ReflectionInterop.a("A", (long)-1332917768420420464L, (long)var11_11);
                                        try {
                                            if (var10_10 != null) {
                                                throw new UnsupportedOperationException((String)AutoActionBase.b("d", (int)32759, (long)(1408067929904804394L ^ var11_11)));
                                            }
                                        }
                                        catch (UnsupportedOperationException ShaderManager) {
                                            throw new UnsupportedOperationException();
                                        }
                                        try {
                                            Internal36 = var9_9 & WatermarkWidget;
                                            ReflectionUtil156 = var18_16;
                                            if (var5_5 >= 0) {
                                                if (ReflectionUtil156 == null) break block14;
                                                if (Internal36 == 0) break block15;
                                            }
                                            ** GOTO lbl36
                                        }
                                        catch (UnsupportedOperationException EnumHolder136) {
                                            throw new UnsupportedOperationException();
                                        }
                                        var2_2 = false;
                                    }
                                    Internal36 = var9_9 & 4;
                                }
                                try {
                                    ReflectionUtil156 = var18_16;
lbl36:
                                    // WatermarkWidget sources

                                    if (var3_3 > 0) {
                                        if (ReflectionUtil156 == null) break block16;
                                        if (Internal36 == 0) break block17;
                                    }
                                    ** GOTO lbl51
                                }
                                catch (UnsupportedOperationException EnumHolder137) {
                                    throw new UnsupportedOperationException();
                                }
                                var6_6 = false;
                            }
                            Internal36 = var9_9 & AutoActionBase.e("s", (int)2686, (long)(4499187073957869867L ^ var11_11));
                        }
                        try {
                            ReflectionUtil156 = var18_16;
lbl51:
                            // WatermarkWidget sources

                            if (var3_3 >= 0) {
                                if (ReflectionUtil156 == null) break block18;
                                if (Internal36 == 0) break block19;
                            }
                            ** GOTO lbl66
                        }
                        catch (UnsupportedOperationException ReflectionUtil157) {
                            throw new UnsupportedOperationException();
                        }
                        var7_7 = var0.W(var13_12);
                    }
                    Internal36 = var9_9 & AutoActionBase.e("s", (int)15464, (long)(3586471217186410275L ^ var11_11));
                }
                try {
                    ReflectionUtil156 = var18_16;
lbl66:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == null) break block20;
                    if (Internal36 == 0) break block21;
                }
                catch (UnsupportedOperationException RenderUtil08) {
                    throw new UnsupportedOperationException();
                }
                var8_8 = false;
            }
            Internal36 = (int)var0.L(var1Fixall, var2_2, var6_6, (short)var15_13, var16_14, var17_15, var7_7, var8_8);
        }
        return (boolean)Internal36;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    protected final boolean J(@NotNull List positions, boolean async, boolean ignoreStrict, @NotNull List blocks, boolean invertSelection, long a) {
        block28: {
            block26: {
                block27: {
                    block24: {
                        block25: {
                            EnumHolder135 = a = AutoActionBase.ab ^ a;
                            Proxy = EnumHolder135 ^ 95402405372103L;
                            var8_7 = (int)(Proxy >>> 32);
                            var9_8 = (int)(Proxy << 32 >>> 48);
                            var10_9 = (int)(Proxy << 48 >>> 48);
                            ShaderManager = EnumHolder135 ^ 87495752059460L;
                            var11_10 = (int)(ShaderManager >>> 56);
                            var12_11 = (int)(ShaderManager << 8 >>> 32);
                            var13_12 = (int)(ShaderManager << 40 >>> 40);
                            var14_13 = EnumHolder135 ^ 88289822128368L;
                            var16_14 = EnumHolder135 ^ 58165719115529L;
                            Internal36 = ReflectionInterop.a("A", (long)-4161420785056432337L, (long)a);
                            Intrinsics.checkNotNullParameter(positions, (String)AutoActionBase.b("d", (int)2822, (long)(1584502851517984052L ^ a)));
                            Intrinsics.checkNotNullParameter(blocks, (String)AutoActionBase.b("d", (int)10187, (long)(7497667028710949328L ^ a)));
                            var18_15 = Internal36;
                            try {
                                ReflectionUtil156 = this.n;
                                if (var18_15 == null) break block24;
                                if (ReflectionUtil156 <= 0) break block25;
                            }
                            catch (UnsupportedOperationException EnumHolder136) {
                                throw new UnsupportedOperationException();
                            }
                            var19_16 = this.n;
                            this.n = var19_16 + -1;
                            return false;
                        }
                        ReflectionUtil156 = (int)positions.isEmpty();
                    }
                    try {
                        try {
                            if (var18_15 == null) break block26;
                            if (ReflectionUtil156 == 0) break block27;
                        }
                        catch (UnsupportedOperationException EnumHolder137) {
                            throw new UnsupportedOperationException();
                        }
                        return false;
                    }
                    catch (UnsupportedOperationException ReflectionUtil157) {
                        throw new UnsupportedOperationException();
                    }
                }
                ReflectionUtil156 = this.R((byte)var11_10, var12_11, var13_12);
            }
            var19_17 = ReflectionUtil156;
            var20_18 = 0;
            block20: for (BlockPos var22_20 : positions) {
                do {
                    block32: {
                        block33: {
                            block31: {
                                block29: {
                                    try {
                                        block30: {
                                            try {
                                                try {
                                                    try {
                                                        RenderUtil08 = var19_17;
                                                        ItemUtil10 = var18_15;
                                                        if (a > 0L) {
                                                            if (ItemUtil10 == null) break block28;
                                                            ItemUtil10 = var18_15;
                                                        }
                                                        if (a > 0L) {
                                                            if (ItemUtil10 == null) break block29;
                                                        }
                                                        ** GOTO lbl95
                                                    }
                                                    catch (UnsupportedOperationException v10) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    if (a <= 0L) break block29;
                                                    if (RenderUtil08 > 0) break block30;
                                                }
                                                catch (UnsupportedOperationException v11) {
                                                    throw new UnsupportedOperationException();
                                                }
                                                if (var18_15 != null) break block20;
                                            }
                                            catch (UnsupportedOperationException v12) {
                                                throw new UnsupportedOperationException();
                                            }
                                        }
                                        v13 = this.U(var8_7, (short)var9_8, var22_20, var10_9, blocks, async, ignoreStrict, invertSelection);
                                    }
                                    catch (UnsupportedOperationException v14) {
                                        throw new UnsupportedOperationException();
                                    }
                                }
                                try {
                                    ItemUtil10 = var18_15;
lbl95:
                                    // WatermarkWidget sources

                                    if (ItemUtil10 == null) break block31;
                                    if (!v13) continue block20;
                                }
                                catch (UnsupportedOperationException v15) {
                                    throw new UnsupportedOperationException();
                                }
                                v13 = true;
                            }
                            var20_18 = v13;
                            try {
                                try {
                                    if (a < 0L) break block32;
                                    v16 = this;
                                    if (var18_15 == null) break block33;
                                    if (v16.V(var14_13) != TimingMode.Instant) continue;
                                }
                                catch (UnsupportedOperationException v17) {
                                    throw new UnsupportedOperationException();
                                }
                                --var19_17;
                                v16 = this;
                            }
                            catch (UnsupportedOperationException v18) {
                                throw new UnsupportedOperationException();
                            }
                        }
                        v16.n = this.w(var16_14);
                    }
                    if (var18_15 != null) continue block20;
                } while (a < 0L);
            }
            RenderUtil08 = var20_18;
        }
        return (boolean)RenderUtil08;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static boolean J(AutoActionBase var0, List var1Fixall, long var2_2, boolean var4_3, boolean var5_4, List var6_5, boolean var7_6, int var8_7, Object var9_8) {
        block20: {
            block21: {
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                block14: {
                                    block15: {
                                        EnumHolder135 = var2_2 = AutoActionBase.ab ^ var2_2;
                                        var10_9 = EnumHolder135 ^ 104218262806443L;
                                        var12_10 = EnumHolder135 ^ 72249192360662L;
                                        var14_11 = ReflectionInterop.a("A", (long)1045647470637643666L, (long)var2_2);
                                        try {
                                            if (var9_8 != null) {
                                                throw new UnsupportedOperationException((String)AutoActionBase.b("d", (int)1194, (long)(7657384822716787222L ^ var2_2)));
                                            }
                                        }
                                        catch (UnsupportedOperationException Proxy) {
                                            throw new UnsupportedOperationException();
                                        }
                                        try {
                                            ShaderManager = var8_7 & WatermarkWidget;
                                            Internal36 = var14_11;
                                            if (var2_2 >= 0L) {
                                                if (Internal36 == null) break block14;
                                                if (ShaderManager == 0) break block15;
                                            }
                                            ** GOTO lbl32
                                        }
                                        catch (UnsupportedOperationException ReflectionUtil156) {
                                            throw new UnsupportedOperationException();
                                        }
                                        var4_3 = false;
                                    }
                                    ShaderManager = var8_7 & 4;
                                }
                                try {
                                    Internal36 = var14_11;
lbl32:
                                    // WatermarkWidget sources

                                    if (var2_2 > 0L) {
                                        if (Internal36 == null) break block16;
                                        if (ShaderManager == 0) break block17;
                                    }
                                    ** GOTO lbl47
                                }
                                catch (UnsupportedOperationException EnumHolder136) {
                                    throw new UnsupportedOperationException();
                                }
                                var5_4 = false;
                            }
                            ShaderManager = var8_7 & AutoActionBase.e("s", (int)2686, (long)(4499155683976108585L ^ var2_2));
                        }
                        try {
                            Internal36 = var14_11;
lbl47:
                            // WatermarkWidget sources

                            if (var2_2 >= 0L) {
                                if (Internal36 == null) break block18;
                                if (ShaderManager == 0) break block19;
                            }
                            ** GOTO lbl62
                        }
                        catch (UnsupportedOperationException EnumHolder137) {
                            throw new UnsupportedOperationException();
                        }
                        var6_5 = var0.h(var10_9);
                    }
                    ShaderManager = var8_7 & AutoActionBase.e("s", (int)15464, (long)(3586501507221416993L ^ var2_2));
                }
                try {
                    Internal36 = var14_11;
lbl62:
                    // WatermarkWidget sources

                    if (Internal36 == null) break block20;
                    if (ShaderManager == 0) break block21;
                }
                catch (UnsupportedOperationException ReflectionUtil157) {
                    throw new UnsupportedOperationException();
                }
                var7_6 = false;
            }
            ShaderManager = (int)var0.J(var1Fixall, var4_3, var5_4, var6_5, var7_6, var12_10);
        }
        return (boolean)ShaderManager;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean U(int var1Fixall, short var2_2, BlockPos var3_3, int var4_4, List var5_5, boolean var6_6, boolean var7_7, boolean var8_8) {
        block84: {
            block101: {
                block102: {
                    block108: {
                        block106: {
                            block107: {
                                block105: {
                                    block103: {
                                        block104: {
                                            block92: {
                                                block93: {
                                                    block98: {
                                                        block99: {
                                                            block100: {
                                                                block94: {
                                                                    block96: {
                                                                        block97: {
                                                                            block95: {
                                                                                block90: {
                                                                                    block87: {
                                                                                        block88: {
                                                                                            block85: {
                                                                                                block86: {
                                                                                                    block83: {
                                                                                                        block82: {
                                                                                                            block81: {
                                                                                                                block79: {
                                                                                                                    block80: {
                                                                                                                        block78: {
                                                                                                                            block77: {
                                                                                                                                EnumHolder135 = var9_9 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var4_4 << 48 >>> 48) ^ AutoActionBase.ab;
                                                                                                                                var11_10 = EnumHolder135 ^ 9294911274050L;
                                                                                                                                var13_11 = EnumHolder135 ^ 64082297239468L;
                                                                                                                                var15_12 = EnumHolder135 ^ 139891291568222L;
                                                                                                                                var17_13 = EnumHolder135 ^ 6051118857375L;
                                                                                                                                var19_14 = EnumHolder135 ^ 7484774011060L;
                                                                                                                                var21_15 = EnumHolder135 ^ 60010718995540L;
                                                                                                                                var23_16 = EnumHolder135 ^ 134382321927094L;
                                                                                                                                Proxy = EnumHolder135 ^ 119375988236569L;
                                                                                                                                var25_17 = (int)(Proxy >>> 32);
                                                                                                                                var26_18 = (int)(Proxy << 32 >>> 56);
                                                                                                                                var27_19 = (int)(Proxy << 40 >>> 40);
                                                                                                                                var28_20 = EnumHolder135 ^ 20133653655598L;
                                                                                                                                var30_21 = EnumHolder135 ^ 9576404447437L;
                                                                                                                                var32_22 = EnumHolder135 ^ 47036429440717L;
                                                                                                                                var34_23 = EnumHolder135 ^ 104132592248524L;
                                                                                                                                var36_24 = EnumHolder135 ^ 99825003822880L;
                                                                                                                                ShaderManager = EnumHolder135 ^ 92793716917302L;
                                                                                                                                var38_25 = (int)(ShaderManager >>> 32);
                                                                                                                                var39_26 = (int)(ShaderManager << 32 >>> 48);
                                                                                                                                var40_27 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                var41_28 = EnumHolder135 ^ 78089747242993L;
                                                                                                                                var43_29 = EnumHolder135 ^ 128835157989468L;
                                                                                                                                var45_30 = EnumHolder135 ^ 30868697939017L;
                                                                                                                                var47_31 = EnumHolder135 ^ 95105504675666L;
                                                                                                                                var49_32 = EnumHolder135 ^ 95446094244530L;
                                                                                                                                var51_33 = EnumHolder135 ^ 5695764244393L;
                                                                                                                                var53_34 = EnumHolder135 ^ 13401843137116L;
                                                                                                                                var55_35 = EnumHolder135 ^ 26252471349009L;
                                                                                                                                var57_36 = EnumHolder135 ^ 69157170125857L;
                                                                                                                                Internal36 = EnumHolder135 ^ 16685222834524L;
                                                                                                                                var59_37 = (int)(Internal36 >>> 48);
                                                                                                                                var60_38 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                var61_39 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                var62_40 = EnumHolder135 ^ 80863053965829L;
                                                                                                                                var64_41 = EnumHolder135 ^ 98459248467495L;
                                                                                                                                var66_42 = EnumHolder135 ^ 81302438684485L;
                                                                                                                                var68_43 = EnumHolder135 ^ 109863329541198L;
                                                                                                                                var70_44 = ReflectionInterop.a("A", (long)-8893494750801429117L, (long)var9_9);
                                                                                                                                try {
                                                                                                                                    if (!var8_8) break block77;
                                                                                                                                    ReflectionUtil156 = ItemUtil.I.J(var21_15, (ItemUtil04)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/item/ItemStack;)Z, E(java.util.List net.minecraft.item.ItemStack ), (Lnet/minecraft/item/ItemStack;)Z)((List)var5_5));
                                                                                                                                    break block78;
                                                                                                                                }
                                                                                                                                catch (UnsupportedOperationException EnumHolder136) {
                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            ReflectionUtil156 = ItemUtil.I.o(var15_12, var5_5);
                                                                                                                        }
                                                                                                                        var71_45 = ReflectionUtil156;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                EnumHolder137 = var71_45.y();
                                                                                                                                ReflectionUtil157 = var70_44;
                                                                                                                                if (var4_4 > 0) {
                                                                                                                                    if (ReflectionUtil157 == null) break block79;
                                                                                                                                    if (EnumHolder137) break block80;
                                                                                                                                }
                                                                                                                                ** GOTO lbl80
                                                                                                                            }
                                                                                                                            catch (UnsupportedOperationException RenderUtil08) {
                                                                                                                                throw new UnsupportedOperationException();
                                                                                                                            }
                                                                                                                            return false;
                                                                                                                        }
                                                                                                                        catch (UnsupportedOperationException ItemUtil10) {
                                                                                                                            throw new UnsupportedOperationException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    EnumHolder137 = this.u(var68_43);
                                                                                                                }
                                                                                                                try {
                                                                                                                    ReflectionUtil157 = var70_44;
lbl80:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (ReflectionUtil157 == null) break block81;
                                                                                                                    if (!EnumHolder137) break block82;
                                                                                                                }
                                                                                                                catch (UnsupportedOperationException v10) {
                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                }
                                                                                                                EnumHolder137 = false;
                                                                                                            }
                                                                                                            return EnumHolder137;
                                                                                                        }
                                                                                                        try {
                                                                                                            v11 = InteractUtil.j;
                                                                                                            v12 = var3_3;
                                                                                                            v13 = var71_45.I();
                                                                                                            v14 = var7_7 != false ? EnumHolder122.Vanilla : this.p(var41_28);
                                                                                                        }
                                                                                                        catch (UnsupportedOperationException v15) {
                                                                                                            throw new UnsupportedOperationException();
                                                                                                        }
                                                                                                        var72_46 = InteractUtil.o(v11, v12, v13, v14, var25_17, this.K(var64_41), this.c(), this.G(var19_14), this.f(var36_24), this.U, this.M(var11_10), null, this.U(var38_25, (short)var39_26, var40_27), (int)AutoActionBase.e("s", (int)20766, (long)(7413375746065337162L ^ var9_9)), (byte)var26_18, var27_19, null);
                                                                                                        try {
                                                                                                            v16 = var72_46;
                                                                                                            if (var70_44 == null) break block83;
                                                                                                            if (v16 == null) break block84;
                                                                                                        }
                                                                                                        catch (UnsupportedOperationException v17) {
                                                                                                            throw new UnsupportedOperationException();
                                                                                                        }
                                                                                                        v16 = var72_46;
                                                                                                    }
                                                                                                    var73_47 = v16;
                                                                                                    var74_48 = false;
                                                                                                    var75_49 = this.m(var3_3, var66_42);
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (var1Fixall <= 0 || var75_49 == null) break block85;
                                                                                                            v18 = this.t(var75_49, var43_29);
                                                                                                            if (var70_44 == null) break block86;
                                                                                                        }
                                                                                                        catch (UnsupportedOperationException v19) {
                                                                                                            throw new UnsupportedOperationException();
                                                                                                        }
                                                                                                        if (v18) {
                                                                                                        }
                                                                                                        ** GOTO lbl140
                                                                                                    }
                                                                                                    catch (UnsupportedOperationException v20) {
                                                                                                        throw new UnsupportedOperationException();
                                                                                                    }
                                                                                                    v21 = PlayerInteractEntityC2SPacket.attack((Entity)((Entity)Mc.f(var47_31)), (boolean)Mc.f(var47_31).isSneaking());
                                                                                                    Intrinsics.checkNotNullExpressionValue(v21, (String)AutoActionBase.b("d", (int)4806, (long)(5482763339523814998L ^ var9_9)));
                                                                                                    var76_50 = v21;
                                                                                                    try {
                                                                                                        PacketUtil02.Q(var49_32, var76_50, var75_49.getId());
                                                                                                        VN0csc.G((Packet)var76_50, var34_23);
                                                                                                        Mc.f(var47_31).swingHand(Hand.MAIN_HAND);
                                                                                                        if (var2_2 >= 0 || var70_44 != null) break block85;
lbl140:
                                                                                                        // WatermarkWidget sources

                                                                                                        v18 = false;
                                                                                                    }
                                                                                                    catch (UnsupportedOperationException v22) {
                                                                                                        throw new UnsupportedOperationException();
                                                                                                    }
                                                                                                }
                                                                                                return v18;
                                                                                            }
                                                                                            try {
                                                                                                block89: {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                v23 = this.A(var55_35);
                                                                                                                v24 = var70_44;
                                                                                                                if (var2_2 <= 0) {
                                                                                                                    if (v24 == null) break block87;
                                                                                                                    if (!v23) break block88;
                                                                                                                }
                                                                                                                ** GOTO lbl193
                                                                                                            }
                                                                                                            catch (UnsupportedOperationException v25) {
                                                                                                                throw new UnsupportedOperationException();
                                                                                                            }
                                                                                                            if (var1Fixall < 0) break block88;
                                                                                                            if (this.V(var53_34) != TimingMode.Instant) break block89;
                                                                                                        }
                                                                                                        catch (UnsupportedOperationException v26) {
                                                                                                            throw new UnsupportedOperationException();
                                                                                                        }
                                                                                                        InputManager.Z.o(var72_46, var30_21);
                                                                                                        if (var70_44 != null) break block88;
                                                                                                    }
                                                                                                    catch (UnsupportedOperationException v27) {
                                                                                                        throw new UnsupportedOperationException();
                                                                                                    }
                                                                                                }
                                                                                                InputManager.Z.l(var23_16, var72_46);
                                                                                            }
                                                                                            catch (UnsupportedOperationException v28) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                        }
                                                                                        v23 = var6_6;
                                                                                    }
                                                                                    try {
                                                                                        block91: {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        v24 = var70_44;
lbl193:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (var2_2 <= 0) {
                                                                                                            if (v24 == null) break block90;
                                                                                                            if (v23) break block91;
                                                                                                        }
                                                                                                        ** GOTO lbl233
                                                                                                    }
                                                                                                    catch (UnsupportedOperationException v29) {
                                                                                                        throw new UnsupportedOperationException();
                                                                                                    }
                                                                                                    v30 = this;
                                                                                                    v31 = var70_44;
                                                                                                    if (var1Fixall > 0) {
                                                                                                        if (v31 == null) break block92;
                                                                                                    }
                                                                                                    ** GOTO lbl339
                                                                                                }
                                                                                                catch (UnsupportedOperationException v32) {
                                                                                                    throw new UnsupportedOperationException();
                                                                                                }
                                                                                                if (v30.A(var55_35)) break block93;
                                                                                            }
                                                                                            catch (UnsupportedOperationException v33) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                        }
                                                                                        v23 = this.A(var55_35);
                                                                                    }
                                                                                    catch (UnsupportedOperationException v34) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        v24 = var70_44;
lbl233:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (v24 == null) break block94;
                                                                                                        if (!v23) break block95;
                                                                                                    }
                                                                                                    catch (UnsupportedOperationException v35) {
                                                                                                        throw new UnsupportedOperationException();
                                                                                                    }
                                                                                                    v23 = this.U(var38_25, (short)var39_26, var40_27);
                                                                                                    if (var2_2 >= 0 || var70_44 == null) break block94;
                                                                                                }
                                                                                                catch (UnsupportedOperationException v36) {
                                                                                                    throw new UnsupportedOperationException();
                                                                                                }
                                                                                                if (!v23) break block95;
                                                                                            }
                                                                                            catch (UnsupportedOperationException v37) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                            v38 = this;
                                                                                            v39 = var53_34;
                                                                                            if (var1Fixall < 0) break block96;
                                                                                            v40 /* !! */  = v38.V(v39);
                                                                                            if (var70_44 == null) break block97;
                                                                                        }
                                                                                        catch (UnsupportedOperationException v41) {
                                                                                            throw new UnsupportedOperationException();
                                                                                        }
                                                                                        if (v40 /* !! */  == TimingMode.Instant) {
                                                                                        }
                                                                                        break block95;
                                                                                    }
                                                                                    catch (UnsupportedOperationException v42) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                    InputManager.Z.I(var13_11, var73_47.B().M(), var73_47.B().C());
                                                                                }
                                                                                catch (UnsupportedOperationException v43) {
                                                                                    throw new UnsupportedOperationException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                v40 /* !! */  = var72_46;
                                                                                if (var2_2 > 0) break block97;
                                                                                if (var70_44 == null) break block98;
                                                                                v40 /* !! */  = v40 /* !! */ .D().invoke();
                                                                            }
                                                                            catch (UnsupportedOperationException v44) {
                                                                                throw new UnsupportedOperationException();
                                                                            }
                                                                        }
                                                                        v38 = this;
                                                                        v39 = var55_35;
                                                                    }
                                                                    v23 = v38.A(v39);
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (!v23) break block99;
                                                                            v45 = this;
                                                                            if (var2_2 > 0 || var70_44 == null) break block100;
                                                                        }
                                                                        catch (UnsupportedOperationException v46) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        if (!v45.U(var38_25, (short)var39_26, var40_27)) break block99;
                                                                    }
                                                                    catch (UnsupportedOperationException v47) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                    v45 = this;
                                                                }
                                                                catch (UnsupportedOperationException v48) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                            }
                                                            try {
                                                                if (v45.V(var53_34) == TimingMode.Instant) {
                                                                    InputManager.Z.I(var13_11, Mc.f(var47_31).getYaw(), Mc.f(var47_31).getPitch());
                                                                }
                                                            }
                                                            catch (UnsupportedOperationException v49) {
                                                                throw new UnsupportedOperationException();
                                                            }
                                                        }
                                                        v50 = var72_46;
                                                    }
                                                    v50.L(var45_30, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, e(), ()Lkotlin/Unit;)());
                                                }
                                                v30 = this;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v31 = var70_44;
lbl339:
                                                            // WatermarkWidget sources

                                                            if (v31 == null) break block101;
                                                            if (v30.k(var57_36) == EnumHolder143.NONE) break block102;
                                                        }
                                                        catch (UnsupportedOperationException v51) {
                                                            throw new UnsupportedOperationException();
                                                        }
                                                        v52 = LambdaFn09.A;
                                                        v53 = var3_3;
                                                        v54 = this;
                                                        if (var70_44 == null) break block103;
                                                    }
                                                    catch (UnsupportedOperationException v55) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    if (v54.S(var51_33)) {
                                                    }
                                                    break block104;
                                                }
                                                catch (UnsupportedOperationException v56) {
                                                    throw new UnsupportedOperationException();
                                                }
                                                v57 = RenderUtil.E.e(var32_22, ColorPalette.I.O(), 1.0f);
                                                break block105;
                                            }
                                            catch (UnsupportedOperationException v58) {
                                                throw new UnsupportedOperationException();
                                            }
                                        }
                                        v54 = this;
                                    }
                                    v57 = v54.j((char)var59_37, (short)var60_38, var61_39);
                                }
                                try {
                                    try {
                                        v59 = this;
                                        if (var70_44 == null) break block106;
                                        if (v59.S(var51_33)) {
                                        }
                                        break block107;
                                    }
                                    catch (UnsupportedOperationException v60) {
                                        throw new UnsupportedOperationException();
                                    }
                                    v61 = RenderUtil.E.e(var32_22, ColorPalette.I.O(), 1.0f);
                                    break block108;
                                }
                                catch (UnsupportedOperationException v62) {
                                    throw new UnsupportedOperationException();
                                }
                            }
                            v59 = this;
                        }
                        v61 = v59.H(var28_20);
                    }
                    v52.u(v53, v57, v61, var62_40, this.Q(var17_13), this.k(var57_36));
                }
                AutoMend.W.C().a();
                v30 = this;
            }
            v30.EnumHolder10.a();
            return true;
        }
        return false;
    }

    static boolean m(AutoActionBase kr2, BlockPos blockPos, List list, boolean bl2, boolean bl3, long l10, boolean bl4, int n10, Object object) {
        boolean bl5;
        block5: {
            int n11;
            int n12;
            int n13;
            block6: {
                long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7A7F131CDB6L;
                n13 = (int)(l11 >>> 32);
                n12 = (int)(l11 << 32 >>> 48);
                n11 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-6102666961076694434L, (long)l10);
                try {
                    if (object != null) {
                        throw new UnsupportedOperationException((String)((Object)AutoActionBase.b("d", (int)11040, (long)(0x1ADE800DB8EE040L ^ l10))));
                    }
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                try {
                    bl5 = n10 & AutoActionBase.e("s", (int)15464, (long)(0x31C5CA70897349EDL ^ l10));
                    if (callSite == null) break block5;
                    if (!bl5) break block6;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                bl4 = false;
            }
            bl5 = kr2.U(n13, (short)n12, blockPos, n11, list, bl2, bl3, bl4);
        }
        return bl5;
    }

    protected boolean t(@NotNull Entity crystal, long a10) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = a10 ^ 0x16C74968B412L;
                CallSite callSite = ReflectionInterop.a("A", (long)2076019275172046303L, (long)a10);
                Intrinsics.checkNotNullParameter(crystal, (String)((Object)AutoActionBase.b("d", (int)16762, (long)(0x3F88CAB4F984BDAEL ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    bl2 = this.u(l10);
                    if (callSite2 == null) break block2;
                    if (bl2) break block3;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private final Entity m(BlockPos blockPos, long l10) {
        Object v22;
        block3: {
            long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x752D4CB307C9L;
            int n10 = (int)(l11 >>> 48);
            int n11 = (int)(l11 << 16 >>> 32);
            int n12 = (int)(l11 << 48 >>> 48);
            List list = Mc.i((char)n10, n11, (short)n12).getNonSpectatingEntities(Entity.class, new Box(blockPos));
            Intrinsics.checkNotNullExpressionValue(list, (String)((Object)AutoActionBase.b("d", (int)26898, (long)(0x42CF4EBE36DC48B9L ^ l10))));
            Iterable iterable = list;
            boolean bl2 = false;
            Iterator iterator2 = iterable.iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)4737143512914016429L, (long)l10);
            block0: while (iterator2.hasNext()) {
                v22 = iterator2.next();
                block1: while (true) {
                    Object var11_10;
                    Object v32 = var11_10 = v22;
                    do {
                        Entity entity = v32;
                        boolean bl3 = false;
                        if (!(entity instanceof EndCrystalEntity)) continue block0;
                        v22 = var11_10;
                        if (l10 <= 0L) continue block1;
                    } while (callSite == null);
                    break;
                }
                break block3;
            }
            v22 = null;
        }
        return v22;
    }

    protected final boolean E(long a10, @NotNull BlockPos bp2) {
        boolean bl2;
        block4: {
            block5: {
                Box box;
                Class<LivingEntity> clazz;
                ClientWorld clientWorld;
                long l10 = a10 = CrystalDamageCalc ^ a10;
                long l11 = l10 ^ 0x3AF6B4C63752L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 32);
                int n12 = (int)(l11 << 48 >>> 48);
                long l12 = l10 ^ 0x322154200C3AL;
                CallSite callSite = ReflectionInterop.a("A", (long)8153478189100566582L, (long)a10);
                Intrinsics.checkNotNullParameter(bp2, (String)((Object)AutoActionBase.b("d", (int)30312, (long)(0x40D5233B91D3E71FL ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    clientWorld = Mc.i((char)n10, n11, (short)n12);
                    clazz = LivingEntity.class;
                    box = BoxShrinker.M.Z(l12) ? new Box(bp2).expand(-1.0E-12, 0.0, -1.0E-12) : new Box(bp2);
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                try {
                    List list = clientWorld.getNonSpectatingEntities(clazz, box);
                    Intrinsics.checkNotNullExpressionValue(list, (String)((Object)AutoActionBase.b("d", (int)13069, (long)(0x122AED8A5A592206L ^ a10))));
                    bl2 = ((Collection)list).isEmpty();
                    if (callSite2 == null) break block4;
                    if (bl2) break block5;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                bl2 = true;
                break block4;
            }
            bl2 = false;
        }
        return bl2;
    }

    @NotNull
    protected List W(long l10) {
        Block[] blockArray = new Block[]{Blocks.OBSIDIAN, Blocks.ENDER_CHEST, Blocks.NETHERITE_BLOCK, Blocks.RESPAWN_ANCHOR};
        return CollectionsKt.listOf(blockArray);
    }

    @NotNull
    protected List h(long l10) {
        return CollectionsKt.emptyList();
    }

    @NotNull
    protected EnumHolder135 c() {
        return EnumHolder135.ONLY_CRYSTALS;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    protected boolean u(long var1Fixall) {
        block48: {
            block49: {
                block46: {
                    block47: {
                        block44: {
                            block45: {
                                block42: {
                                    block43: {
                                        block40: {
                                            block41: {
                                                EnumHolder135 = var1Fixall = AutoActionBase.ab ^ var1Fixall;
                                                Proxy = EnumHolder135 ^ 114197816420866L;
                                                var3_2 = (int)(Proxy >>> 48);
                                                var4_3 = (int)(Proxy << 16 >>> 32);
                                                var5_4 = (int)(Proxy << 48 >>> 48);
                                                var6_5 = EnumHolder135 ^ 89714432353495L;
                                                var8_6 = EnumHolder135 ^ 69460903283063L;
                                                var10_7 = EnumHolder135 ^ 96622035089322L;
                                                var12_8 = EnumHolder135 ^ 67288735927035L;
                                                var14_9 = EnumHolder135 ^ 130848205700177L;
                                                var16_10 = EnumHolder135 ^ 64310013503908L;
                                                var18_11 = ReflectionInterop.a("A", (long)5383662989491057574L, (long)var1Fixall);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                ShaderManager = Mc.r(var6_5).isBreakingBlock();
                                                                if (var18_11 == null) break block40;
                                                                if (!ShaderManager) break block41;
                                                            }
                                                            catch (UnsupportedOperationException Internal36) {
                                                                throw new UnsupportedOperationException();
                                                            }
                                                            ShaderManager = this.r((char)var3_2, var4_3, (char)var5_4);
                                                            ReflectionUtil156 = var18_11;
                                                            if (var1Fixall > 0L) {
                                                                if (ReflectionUtil156 == null) break block40;
                                                            }
                                                            ** GOTO lbl56
                                                        }
                                                        catch (UnsupportedOperationException EnumHolder136) {
                                                            throw new UnsupportedOperationException();
                                                        }
                                                        if (!ShaderManager) break block41;
                                                    }
                                                    catch (UnsupportedOperationException EnumHolder137) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    return true;
                                                }
                                                catch (UnsupportedOperationException ReflectionUtil157) {
                                                    throw new UnsupportedOperationException();
                                                }
                                            }
                                            ShaderManager = Blink.B.Z(var10_7);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        ReflectionUtil156 = var18_11;
lbl56:
                                                        // WatermarkWidget sources

                                                        if (ReflectionUtil156 == null) break block42;
                                                        if (!ShaderManager) break block43;
                                                    }
                                                    catch (UnsupportedOperationException RenderUtil08) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    ShaderManager = this.L(var12_8);
                                                    ItemUtil10 = var18_11;
                                                    if (var1Fixall >= 0L) {
                                                        if (ItemUtil10 == null) break block42;
                                                    }
                                                    ** GOTO lbl92
                                                }
                                                catch (UnsupportedOperationException v10) {
                                                    throw new UnsupportedOperationException();
                                                }
                                                if (!ShaderManager) break block43;
                                            }
                                            catch (UnsupportedOperationException v11) {
                                                throw new UnsupportedOperationException();
                                            }
                                            return true;
                                        }
                                        catch (UnsupportedOperationException v12) {
                                            throw new UnsupportedOperationException();
                                        }
                                    }
                                    ShaderManager = Mc.f(var8_6).isUsingItem();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                ItemUtil10 = var18_11;
lbl92:
                                                // WatermarkWidget sources

                                                if (ItemUtil10 == null) break block44;
                                                if (!ShaderManager) break block45;
                                            }
                                            catch (UnsupportedOperationException v13) {
                                                throw new UnsupportedOperationException();
                                            }
                                            ShaderManager = this.v(var16_10);
                                            v14 = var18_11;
                                            if (var1Fixall > 0L) {
                                                if (v14 == null) break block44;
                                            }
                                            ** GOTO lbl126
                                        }
                                        catch (UnsupportedOperationException v15) {
                                            throw new UnsupportedOperationException();
                                        }
                                        if (!ShaderManager) break block45;
                                    }
                                    catch (UnsupportedOperationException v16) {
                                        throw new UnsupportedOperationException();
                                    }
                                    return true;
                                }
                                catch (UnsupportedOperationException v17) {
                                    throw new UnsupportedOperationException();
                                }
                            }
                            ShaderManager = SpeedMine.m.A().get();
                        }
                        try {
                            try {
                                v14 = var18_11;
lbl126:
                                // WatermarkWidget sources

                                if (var1Fixall > 0L) {
                                    if (v14 == null) break block46;
                                    if (!ShaderManager) break block47;
                                }
                                ** GOTO lbl148
                            }
                            catch (UnsupportedOperationException v18) {
                                throw new UnsupportedOperationException();
                            }
                            return true;
                        }
                        catch (UnsupportedOperationException v19) {
                            throw new UnsupportedOperationException();
                        }
                    }
                    ShaderManager = MovementEngine.v.Z();
                }
                try {
                    try {
                        try {
                            try {
                                v14 = var18_11;
lbl148:
                                // WatermarkWidget sources

                                if (v14 == null) break block48;
                                if (!ShaderManager) break block49;
                            }
                            catch (UnsupportedOperationException v20) {
                                throw new UnsupportedOperationException();
                            }
                            ShaderManager = this.x(var14_9);
                            if (var18_11 == null) break block48;
                        }
                        catch (UnsupportedOperationException v21) {
                            throw new UnsupportedOperationException();
                        }
                        if (!ShaderManager) break block49;
                    }
                    catch (UnsupportedOperationException v22) {
                        throw new UnsupportedOperationException();
                    }
                    return true;
                }
                catch (UnsupportedOperationException v23) {
                    throw new UnsupportedOperationException();
                }
            }
            ShaderManager = false;
        }
        return ShaderManager;
    }

    private static final boolean p(AutoActionBase kr2) {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0xF7107284FDBL;
        long l11 = l10 ^ 0x2E5E8D7B52B4L;
        try {
            bl2 = kr2.V(l11) == TimingMode.Instant;
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw new UnsupportedOperationException();
        }
        return bl2;
    }

    private static final boolean u(AutoActionBase kr2) {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x5110C5AFC4D6L;
        long l11 = l10 ^ 0x703F4FFCD9B9L;
        try {
            bl2 = kr2.V(l11) == TimingMode.Instant;
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw new UnsupportedOperationException();
        }
        return bl2;
    }

    private static final boolean l(AutoActionBase kr2) {
        boolean bl2;
        block8: {
            block7: {
                AutoActionBase kr3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = CrystalDamageCalc ^ 0x6308F3260DD8L;
                    l10 = l12 ^ 0x4227797510B7L;
                    long l13 = l12 ^ 0x59F74456C5FAL;
                    String string = "[I@16b7e04a";
                    try {
                        try {
                            kr3 = kr2;
                            if (string == null) break block6;
                            if (!kr3.A(l13)) break block7;
                        }
                        catch (UnsupportedOperationException unsupportedOperationException) {
                            throw new UnsupportedOperationException();
                        }
                        kr3 = kr2;
                    }
                    catch (UnsupportedOperationException unsupportedOperationException) {
                        throw new UnsupportedOperationException();
                    }
                }
                try {
                    if (kr3.V(l10) != TimingMode.Instant) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean T(AutoActionBase kr2) {
        return kr2.g;
    }

    private static final boolean N(AutoActionBase kr2) {
        return kr2.g;
    }

    private static final boolean r(AutoActionBase kr2) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = CrystalDamageCalc ^ 0x520232D7CE14L;
                long l11 = l10 ^ 0x7A33C29C8E8EL;
                String string = "[I@16b7e04a";
                try {
                    bl2 = kr2.S(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean M(AutoActionBase kr2) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = CrystalDamageCalc ^ 0x22D13445AA12L;
                long l11 = l10 ^ 0xAE0C40EEA88L;
                String string = "[I@16b7e04a";
                try {
                    bl2 = kr2.S(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean E(List list, ItemStack itemStack) {
        boolean bl2;
        block8: {
            block7: {
                String string;
                block6: {
                    long l10 = CrystalDamageCalc ^ 0xF178CDB32D9L;
                    long cfr_ignored_0 = 0x4F6A6F6DDCA8BAFAL ^ l10;
                    Intrinsics.checkNotNullParameter(itemStack, "it");
                    string = "[I@16b7e04a";
                    try {
                        try {
                            bl2 = itemStack.getItem() instanceof BlockItem;
                            if (string == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (UnsupportedOperationException unsupportedOperationException) {
                            throw new UnsupportedOperationException();
                        }
                        bl2 = list.contains(itemStack.getItem());
                    }
                    catch (UnsupportedOperationException unsupportedOperationException) {
                        throw new UnsupportedOperationException();
                    }
                }
                try {
                    if (string == null) break block8;
                    if (bl2) break block7;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final Unit e() {
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoActionBase.ab = KeyCombiner.a(-7558830959492380865L, 9023571142978546088L, MethodHandles.lookup().lookupClass()).a(233521468195852L);
                        var20 = AutoActionBase.ab ^ 20113815482362L;
                        AutoActionBase.hb = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)5506137319584060636L, (long)var20);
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
                        var18_3 = new String[80];
                        var16_4 = 0;
                        var15_5 = "+\u00d6\u00b9B\u00cfVx<S\u00cd\u00d2\u00c4\u0088\u000f\fU\u00c4\u00eb\u009e\u00f7I\u0015\u00a4\u00f5\u0010w\u00c6S:\u00f1\u00d4K\u0017'\f\u0005h\u00d2\u00ba\u0002\u0095\u0010\u00f5\u007f\u00e9\u00b5\u00da+\u00de\u00ff\u00a7\u00b8NP)\u0090\u00f1\u00e5 \u00a3VY}b}\u0094\u0094\u008dK<\u0082-_\f\u00814\u008f\u00c4\u00ce\u00dfTl\u00c0=\u00be\u00f5\u0011KO\u00b3D\u0018g\u00a4q\u00b7\u0085G\u0098\u0007yL\u00d0\u00b7\u00bc\u00caJ\u001a\u00db\u00d3?wQ\u00d2x\u00c1(<#.\u00a7\u0007\u008cv\\\\*kX\u00d5\u00e3e\u00f8\u0019Tu[F\u0089\u008a8\u00ed\u00b6\u00ef\u00ee&3J\u001a\u00c7-\f\u00d5\u001b\u00e8\"Q\u0018R\u000e\u00b9\u00b2fyr\u00d7\u001fD\u0013iS\u00d3\u0004\u00c6\u0001\u00f2\u001f\u00b5>\u00a6\u00d0?0t\u00d0y\u00aa\u00d6J\u0017T\t\u001b$^\u00e8o\u001a\u009c\u0091f>-\u0092\u008c\u009f\u00dd\u0094h\u00e8\u00d6hul\u008cF\u00f5\u0015\u009d\u0095\u00da\u00bc\b\u00f1C\u00ad\u009f\u00b0h\u009a\u00f4\u0010\u00a2\u00df\u00b6\u0082\u0080\u00b6U\u0003\u0089\u00b5\u00a0\u00d1\u00d0:\u00c0\u00d4\u0010=\u00b5\u00ef>)\u001f~\u00d1.\u00117\u0013[\u00c6d\u00bc\u0018\b=^\u000e\u001a\u0000\u00e9\u0096WD]E\u00e4`Rj\u00f8\u0097#\u00e4{\u00f6I\"\u0018\u00e7\u0014X\bt\u00a4\u0087\u00f9$\f\u0015\u00f0\u001f\u000b;N\u00a4J\u0015\u00f6\u00b2NT\u00b7\u0018\u008bq&\u00f8\u008bU\u00be\u008b\u00c9\u00f6C/\u00d8y\u00a2\u0084\u001b\u00b6\u00bd\u0012I\u00bf!F\u0010\u00ce\u0088\u00f7\u00fc\u00da\\\u00da\u00f48U\u00f0'\u00bb\u000b\u0089H(\u00ab0\u0098\u00db\u00a4\u00b0=:{Fp\u0000lO\u001a\u00ce\u00d6hY\u00f9\u00da\u00cb\u001b\u009f\u0083\u00d0\u00da\u00f1\rQ\u0083)\u001a\u00c6\u009a\u00a6~cB\u00c5@\u009b\u00b4?\u00b1\u008d\u00eb\u00ae\u00f6\u00b9,&MA\u00dc<\r\t%!rWS\u00bc\u00a1]\u0004\u00ddB\u00e03\u00a1\u00dd5\u00f9\u0083p\u00a6\u0085Z8\u00e3\u00e9z\u0080\u00b2\u007f\u00a0\u00b3\u009e\u009a#\u00fcd\u00cd\u00ad\u00d7\u00cf\u0083#\u00a6U\u00cd\u0014\u00ca(80G8\u0086\u00d3\u00a4\u00d3A\u0017j\u0000\u0016\\R+\u00fdO\u00fd]L\u00a3\u00c7\u00a3\u00f9J\u0001\u0002\u00fe\u0014\u00ebk\u0006\u00c6\u0093\u0018\u008d\u00eb,\u008a\u0010\u001a\u0005\u0095W\u00e2\u00a66\u0000De!\u00fd\u00ae\u008a\u00c6\u000f ~\u00ff\u00db\u00a0r\\\u00c9\u00a9\u001d\u00f1\u00daLt\u009aF\u0000\u00e5\u0090\u00f6\u009e}\u00b8\u0001\u00fa\u00bcY}\u00f8\u00b74\u0094\u00a1H\u0006\u00ef;\u0084+\u00a7h\u00ef\u00ea\u0094\u00a9:\u00ca\u0097Y{\u00e4\u0087\t\u0087\u00a3|\u00fa\u00a7\u00e7\u00fe\u009fB\u00aeA6\u00d3s\u00dan!\u0090\u00f8\n\u00fc\u00ebr\u0080\u0094\u00da\u001dVG\u00c2%s^\u00858\u0083\u0007\u00b5\u00a9\u00e1\u0098\u00b1\u0080O@\u00a2]D9\u00e3\u00aa\u00e4f\u0010\u00e6j\u00a5\u001bzIX\u00af\u00dc\u00e7l#)\u00da\u0015\n\u0010\u00ef\u0014\u00e8:\u00910\u00e1j\u0014\u008e\u00fcU\u00e8\u00fd\u009d](\u00b3\u00ae\u00f95\u00cd\u00ef\u00fd\u0082m*\u00a3\u00c7\u00b2\u008bD\u00c3\u00c6\u00d43\n\u00f5\u00cd#\u00a4\u00c9\u00a9\u00e9\u00cb\u00dcB\u00ae\ro\u001a\u00e5\u00ce@\u0007)\u00be\u0018#,M\u00e9\u00ca\u0087|\u00e4\u00d2\u0094 \u00d7\u0007s7\u0002u\u00e5\u00f2\u00e6\u00db\u009f\u0087`\u0010\u00b1\b\u00e5\u00f4o\u00e9=H\u00db\u0091\u00ec\u00b7%_\u00e4\u0015\u0018I6?\u00dc\u009e\u0004\u00e6G\u00c9\r\u00d2\u00df\u0095n\u008f\u009cY\u00c5\u00ff\u00f7\u0087\u00cb,W\u0018\u009f\u0094D\u0012\u000f\u00a7\u00da!\u00a0\u00e87\u00ce\u0017+d\u0090\u008c\"\u001d\u0007\u0082\u008d\u008a@ (\u00d8\u0097\u0013L\u0096\u00e0\u0084r\u009e\\a\u0099\u00feI\u000e\u009e\u00f48\u00ed\u0000\u00f61|\u001d\u0084\u009a}\\\u00d7\u00bb\n \u00f9E\u00152]+\u00f5\u00ff:\u00d3k\u00a4J\u007f\u00f9\u00f1s\u00b1\u001d0\u00dd\u00d6C*y\u007f\u009f'R\u0018\u0010\u0088\u0010.\u001aV\u0092\u0013a\n\u0097\u0003\u00f0\u000f24\u00de\u0081\u00d7 \u00d3A\u00a74v\u0016\u0091=F\u00f6Qil4\u0001@\u00fb\u00f6\u00d1523]\u009883\u00b4\u00a1/\u00bc6\u00fd\u0018\u009a\u00c1..\u00da\u001c\\\u00c4\u00f4\u0000\u00d6)\u0090\u00b7\t\u001c\u00bf\u00aa\u0011-\u00b1-\u0002u\u0010V03\u00b6\u00c4\u00f8\u00a0}\u00ad_\u008c\u0014Pc\u0001\u00ce\u0010FX\u00a8;M%v~\u00ee\u00c1\u00b7\u008b\u00d5=\u00e6\u00eb\u0010\u0005\u00c7\u00b0\u00d2\u009e\u0004y\u00df\u0002*\u0097\u00bbM|\u008c\u00ca\u0010\u00b3\u0093\u00f9\u00f4M\u0001\u00d12X\u0089\u0085a\u00ff\u0012\b\u0016\u0018\u0001\u0004eHhg\u00a6\u00d4TY\u00da4\u0081\u00b1\u0002\u0086\u00a6\u001c\u00f5\u00f8\u008c\u00d0\u00aao \u0094\u00d4\u001aB\u00a5\u00bf\u0012\u0085\u00e3f+6`Y3\u0010\u00b6#-B\u00ca\u00ea\r\u0097\u0015\u00ca\u00bd'\u00f1\u00013}\u0010w\u0016\u00e8\u008dv\u0000\u0017\u001b\"A\u00a1\u000b\u00bb\u0014\u008c\u00ae(\u00ce94\u001bD\u001b\u00f4\u00fa\u0088\u0007\u0090e*a\u00c27A\u00ce\u00aen]\u0087(\u0015\u00a0}@\u0094\u00f5\u00bbR\u00ea \u000fS\u0097\u00e9V\u0080^8\u0088o\u00d8p\u00fd\u00d0\u00b3Z\u0010\u0085\u00f8%gK\u00e8\u00c7\u00f1\u0090\u0096&\u00f2M\u0093E\u007f\\`\\#i\u00ec\u00a9\u001d<\u00e4f)\u00b1\u00e8\n\u00a7\bU-\u0087\u0017\u00d1\u000f\u008b\u00ea\u00cd[\u00a705\u0095\u0010V\u0019\u00ea\u00da\u00ed\u0007K\u008d\u00fa\u008e\u00c5?#\u00d4M\u00f6(\u00b92z\u00c0\u00fc\u00de\u00b6\u00ea q\u00a82\u00d6\u00b2/\u00c99\u00a4\u00c50+)\u00d3>,\u00ae\u00b1\u00ba;P\u0005\u00bfE\u00dc\u00eeh\u00c6\u00f7\u00a8\u0084\u0018\u00d8\u0017\u00c1\u0012\u0082\u001d\u00ee\u001a\u00e9\u0004\u008a0\u0095uR\u00bd\u00111\u00fa\u00fb\u0086\u00e6\u009a\u0081\u0010I<\u00ea\t;,\u00ad\u001dfX\u0093\u0084d\u0096,\u00e6\u0088}\u0000.\u00e3\u0007\u00d2\u009d\u00d4\u0083>k\u00d2\u00c8$E\u0081\u00c1^\u00bf\u00fa\f\u000b\f\u00a5\u00c4\u0081=,\u00ce\u0095!\u00a2\t\u00ab\u00c2nv\u0018I\u00f0\u00fb5\u00ff\u0018fg\u00b0\u00df\u0005\u0083%f\u0016\u00a1G7\u00e2\u009ej\u008a\u000f\r_\u00a8\u00e4\u00d6h}^M\u00c19\u00ad90C\u000bi>\u00be\u00a1\u00d1\u00d3\u00c9d\u00dc\u0002\u0085\u00a0\u00f1\u0016\u0082\u00b8\u00d3I^dzC(\u001b_\u00ba3H\u00b60Sj\u00ceV\u00be\u00a6\u0080\u0083c\u00a4\u0017\u00b1\u0095n><\u0016!\u00c1\u00b0q(\u008c\u0011\u0094\u00c4\u00f8\u0000\u00d2\u0010\u00dcM\u0095\u0088K\u00a9l\u0001j\u00cdf&\u00b4W\u00c2\u009b \u00a3P[|\u00d4\\\u001e\u0081\u0094\u00ee\u0012\u00a2sb\u0083\u00c2\u00ef\u0010\u00d5\u00dbD\u0001+\u0019!n\u00d8\u00ecq\u00e7\u008d\u00e48:\u00be\u00be\u00f9\u00ae'\u00d2\u00b8\u00fc\fk\u00fe\u0091H\u00bbt/^\u00d7\u000b\u0018\b\u00b5>\u0014\u00dc\u00e5\u00f5\u00a7\u0082\u00feI3m(\u001f\u00df\u0007\u00e1\u00e7W\u0004~\u00c5a\u008e)\u0003\u008d\u0016\u0001\u00a2a;\u00d0\u00f2 z\u009f.\u0086\u00a6{\u000f~M\u00b1\u00f4be\t\u0081\u00c5\u00bd\u00f03\u0085\u0017n\u00e3:\t\u009a3V\u00c6\u00072\f\u0018\u00a0|\u00c0]WatermarkWidget/\u00b2\u00ea\u00c2\u001e\u0090\u00f9Q\u00f9:\u00ed\"\u0094h)\u008d\u0089\u00d5m(\u0002L+\u0088i-\u00df\u0081\u00c6\u00b0\u009aIlL\u00fa\u0087\u00b9\u00ca\u0005kvB\u001e\u00b5\u008bR\u00a9\u008a\u0080S\u007ff\u00e0\u001e\u00d8\u00af\u00a2\u00f8h\u00f4\u0010M\"\u0088]x\u00b9\u0094\u0010\u00de\u008d\u00f8\u00ad\u0084%;\u00b5 \u008b\u0019\u008a\u0089\u00b1\u00cc0\u009c\u00e1,\u0013\u00888\u00d9\u00d7\u008c\"zN\u00fc\u008a\u0015\u00c2s\u009bHU\u00a8reQV8\u008a\u00dc\u008b\u0017\u0004whMs\u00f4\u009aa\u00d8\u00d6\u0007\u00b6\u00acbD\u00a5\u008fvY|\u00c8\u0017\u00fd:\u00df\"\u00cc<A\t\u00b6g^\u00c8jC\u00dd\\\u00d4\u008e7\u0003\u008b\u00dbM\u00d5\u00e2\u00ac\u00b1P0X\u00101\u00a8\u00a6E|h.\\\u000f\u00a0#7\u00e63\u00af1\u0018\u00e2:o\u00cb\u007fno\u008a\u00bb\u00e4Q\u009b\u0092\u0018\u008b\u0098rk,\u0096/\u00e0\u0091\u00d3\u0010]\u00ec@-\u00ec\u0088\u00c6=J0~}~{\u0086\u0018 \u00af\u0006\u0089\u001c4\u00d7\u001c\u00b3\u00c5\u00caH\u0092\u00da\u00a1r\f\u00aa\u000b\u0011\u000b!\u0098\u0093\u00b2L\u00f7\u0089R\u008c\u0003\u00ee$0@\u0087\u0089\u0099\tNXi\u00da\u00c6T\u00fe\u00e5O\u0017\u0013\u0007\u00c3\u00b64aS\u0093\u00bf,g\u0097\u00a6ih\u001d\u0098Y \r\u008e\u0011\n\u00d8R[G\u0019\u00a2\u000e=\u009a\u00a2 \u00e8\u0007{Y\u00ca,\u008a\u00a1\u00051Pc4m\u0089\u0096/\u00dfjkA?N7\u0011\u00a3\u00df\u00bc\u00f8\u0005U\u0016\u0088\u00e2\n\u0093L\u001c\u00d5aN-\u00a8\u001e\u00e0T@i\u00c7\u0090H\u000e\u00bc/\u0085\u0094W\u00f1\u00d0\u00f6\u001c\u001c\u00062\u009c\u008d\u00b2\u0017\u00f3\u00f6v\u0011\u0002\u00b5\u00a9{\u00dc\u00b2\u0089\u0017=6\u00f1\u00f3Y\u00acz\u00c8S\u00a2m\u00bc\u00f5N\u00ee\u00c0\u009a\u00fa\u00d8\u00cf\u0092\u00dc\u00e1O>\u001e\u00d3\u0094>\u00bc\u00f1_\u0010f\u0092f}\u008d\u0090c\u0097Et\u000f\u00b8\u0096\u00e58\u00f1\u0095\u0088\u00f2[\u007f\u00e5\u00a4r\u00a9\u0082\u0017\u00cc\u00fa\u00fa\u0085\u0000\u0082\u00fd\u00de[\u00e0B\u0005\u001a\t\u00e1_\r0g\u008bh\u0094F|D\u00f4\u0090m\u00f4(\u00b8\\O\u00ee@y\u0089<S,0)\u00de\u0011>\u00d9\u00a2\"mA\u00c7\u00ff\u00b8\u00c9\u00e5\u009a\u00f56\u00a6.\u00e0\u00a4f\b7\u0088\u00c9?1c\u0018@\u0011\u0081\u00e1\t\u00cd\u00e5\u00c1\u00ca\u00e9\u00a7\u0016\u00d8\u00cfqw\u00dc\u00de\u007f\b\u00b0iN\u00b6 \u0093\u00e4u\u009b\u00ad.\u001dh\u00f2m\u001c)\u00cap\u00b5\u0087\u00eab^_\u00e1\u00bc\u0010aK\u00b5\u00e8.\u0090\u009bBG ^_\u00f6<\u00c3\u0019\u0093\u0086#\u00ef\u00c2\u00ca2T\u0019\u00ff,5\u008e\u00bd\u00bca\u0083~~\\\u00fcmGm\u0099{\u0010Zw\u00c5\u00a6\u0011(\u00a1\u00b9\u0093\u00b7\u00e9\u00d2\u00df\u001b5\u00bc\u0010+[B\u00f4\u00e1T\u00f5\u001c@P\f\b\u0016\u00c5\u0000i\u0010\u008d\u0002I\u0017\f\u00f1\u001f\u00cc\u0016U\u00c3\u001d\u00d2!]U\u0010\u0090\u00abh\u00b6\u00cf0\fZ\u00fd\u00c2\u000f\u00a3d,\u0093H8\u00a6I\u008c\u00ef>?M\u00c3\u009f\u00c6!\u008cn\u00de\u00b8\u0007\u008a|\u0090VU\u00ac\u00ae9\u00bdBwH2mwd]\u00b6$;\u00fe\u00ddP\u0014n\u0081\u0083\u00cc\u00d0\u00f8p\u00ed\u00c5\u0081\u0006\u00ac\u00a7\u000e\u00ac\u00b7\u0010\u008d\u00ea\u009b7\u008f\u009c/\u0017\u00c9\u00cc\u0003\u001e\u00a2$\u001bX\u0018\r]8\u00b4&\u00f4\u0011\u00f8\u00a7\u00d1\u00a1\u001c+=\u00dd\r\u007f\u00a2\u00d3\"-\u00c0f\u00118~\\\u00d9%\u00b8P\u00a6\u0017\u00ba\u00b4\u00cd\u0099?22\u00af|\u00cc\u00fd\u009ed\u00c9L\u00e3m\u0084\u00f4\u00b8\u0082e\u00a3J\u0090\u00c0Ju\u00bd\u00dc.\u00ee\u00fe\u00e8\u008bk\u000b$\u008c\u0097\u0007l\u001bH\u00da\u00bc\u00b5\u00ac \\\u00bc~\u0000@W\u00bd\u00b6\u00dfeg\u00a1\u00fc\u0016\u0084\u00e5\u0081=\u0004\u00aem\u0007\u00e7\u0082\u00ec\u0093\u00d5\u001e\u00c7k\u00c8\t\u0018\b\u0083\u00ca7\u0001\u000e3/\u00853Yf\u0012Ky\b\u00a9\u0007\t\u00ea\u00a2\u00beY\u00f9\u0018=\u0087\u00c1Twa\u00ab\n\u008b\u008f\u00c3\u00ff:\u00f4\u00c3d\u00bd\u00ad[\u00be0\u00a5<\u008a\u0018\u00a30\u00e6\u00b9}\u0093T\u00eaj\u008aq\n\u0004Q\u00bf\u00ccFK\u000b\u00f0\u0007!\u00a9\u001b";
                        var17_6 = "+\u00d6\u00b9B\u00cfVx<S\u00cd\u00d2\u00c4\u0088\u000f\fU\u00c4\u00eb\u009e\u00f7I\u0015\u00a4\u00f5\u0010w\u00c6S:\u00f1\u00d4K\u0017'\f\u0005h\u00d2\u00ba\u0002\u0095\u0010\u00f5\u007f\u00e9\u00b5\u00da+\u00de\u00ff\u00a7\u00b8NP)\u0090\u00f1\u00e5 \u00a3VY}b}\u0094\u0094\u008dK<\u0082-_\f\u00814\u008f\u00c4\u00ce\u00dfTl\u00c0=\u00be\u00f5\u0011KO\u00b3D\u0018g\u00a4q\u00b7\u0085G\u0098\u0007yL\u00d0\u00b7\u00bc\u00caJ\u001a\u00db\u00d3?wQ\u00d2x\u00c1(<#.\u00a7\u0007\u008cv\\\\*kX\u00d5\u00e3e\u00f8\u0019Tu[F\u0089\u008a8\u00ed\u00b6\u00ef\u00ee&3J\u001a\u00c7-\f\u00d5\u001b\u00e8\"Q\u0018R\u000e\u00b9\u00b2fyr\u00d7\u001fD\u0013iS\u00d3\u0004\u00c6\u0001\u00f2\u001f\u00b5>\u00a6\u00d0?0t\u00d0y\u00aa\u00d6J\u0017T\t\u001b$^\u00e8o\u001a\u009c\u0091f>-\u0092\u008c\u009f\u00dd\u0094h\u00e8\u00d6hul\u008cF\u00f5\u0015\u009d\u0095\u00da\u00bc\b\u00f1C\u00ad\u009f\u00b0h\u009a\u00f4\u0010\u00a2\u00df\u00b6\u0082\u0080\u00b6U\u0003\u0089\u00b5\u00a0\u00d1\u00d0:\u00c0\u00d4\u0010=\u00b5\u00ef>)\u001f~\u00d1.\u00117\u0013[\u00c6d\u00bc\u0018\b=^\u000e\u001a\u0000\u00e9\u0096WD]E\u00e4`Rj\u00f8\u0097#\u00e4{\u00f6I\"\u0018\u00e7\u0014X\bt\u00a4\u0087\u00f9$\f\u0015\u00f0\u001f\u000b;N\u00a4J\u0015\u00f6\u00b2NT\u00b7\u0018\u008bq&\u00f8\u008bU\u00be\u008b\u00c9\u00f6C/\u00d8y\u00a2\u0084\u001b\u00b6\u00bd\u0012I\u00bf!F\u0010\u00ce\u0088\u00f7\u00fc\u00da\\\u00da\u00f48U\u00f0'\u00bb\u000b\u0089H(\u00ab0\u0098\u00db\u00a4\u00b0=:{Fp\u0000lO\u001a\u00ce\u00d6hY\u00f9\u00da\u00cb\u001b\u009f\u0083\u00d0\u00da\u00f1\rQ\u0083)\u001a\u00c6\u009a\u00a6~cB\u00c5@\u009b\u00b4?\u00b1\u008d\u00eb\u00ae\u00f6\u00b9,&MA\u00dc<\r\t%!rWS\u00bc\u00a1]\u0004\u00ddB\u00e03\u00a1\u00dd5\u00f9\u0083p\u00a6\u0085Z8\u00e3\u00e9z\u0080\u00b2\u007f\u00a0\u00b3\u009e\u009a#\u00fcd\u00cd\u00ad\u00d7\u00cf\u0083#\u00a6U\u00cd\u0014\u00ca(80G8\u0086\u00d3\u00a4\u00d3A\u0017j\u0000\u0016\\R+\u00fdO\u00fd]L\u00a3\u00c7\u00a3\u00f9J\u0001\u0002\u00fe\u0014\u00ebk\u0006\u00c6\u0093\u0018\u008d\u00eb,\u008a\u0010\u001a\u0005\u0095W\u00e2\u00a66\u0000De!\u00fd\u00ae\u008a\u00c6\u000f ~\u00ff\u00db\u00a0r\\\u00c9\u00a9\u001d\u00f1\u00daLt\u009aF\u0000\u00e5\u0090\u00f6\u009e}\u00b8\u0001\u00fa\u00bcY}\u00f8\u00b74\u0094\u00a1H\u0006\u00ef;\u0084+\u00a7h\u00ef\u00ea\u0094\u00a9:\u00ca\u0097Y{\u00e4\u0087\t\u0087\u00a3|\u00fa\u00a7\u00e7\u00fe\u009fB\u00aeA6\u00d3s\u00dan!\u0090\u00f8\n\u00fc\u00ebr\u0080\u0094\u00da\u001dVG\u00c2%s^\u00858\u0083\u0007\u00b5\u00a9\u00e1\u0098\u00b1\u0080O@\u00a2]D9\u00e3\u00aa\u00e4f\u0010\u00e6j\u00a5\u001bzIX\u00af\u00dc\u00e7l#)\u00da\u0015\n\u0010\u00ef\u0014\u00e8:\u00910\u00e1j\u0014\u008e\u00fcU\u00e8\u00fd\u009d](\u00b3\u00ae\u00f95\u00cd\u00ef\u00fd\u0082m*\u00a3\u00c7\u00b2\u008bD\u00c3\u00c6\u00d43\n\u00f5\u00cd#\u00a4\u00c9\u00a9\u00e9\u00cb\u00dcB\u00ae\ro\u001a\u00e5\u00ce@\u0007)\u00be\u0018#,M\u00e9\u00ca\u0087|\u00e4\u00d2\u0094 \u00d7\u0007s7\u0002u\u00e5\u00f2\u00e6\u00db\u009f\u0087`\u0010\u00b1\b\u00e5\u00f4o\u00e9=H\u00db\u0091\u00ec\u00b7%_\u00e4\u0015\u0018I6?\u00dc\u009e\u0004\u00e6G\u00c9\r\u00d2\u00df\u0095n\u008f\u009cY\u00c5\u00ff\u00f7\u0087\u00cb,W\u0018\u009f\u0094D\u0012\u000f\u00a7\u00da!\u00a0\u00e87\u00ce\u0017+d\u0090\u008c\"\u001d\u0007\u0082\u008d\u008a@ (\u00d8\u0097\u0013L\u0096\u00e0\u0084r\u009e\\a\u0099\u00feI\u000e\u009e\u00f48\u00ed\u0000\u00f61|\u001d\u0084\u009a}\\\u00d7\u00bb\n \u00f9E\u00152]+\u00f5\u00ff:\u00d3k\u00a4J\u007f\u00f9\u00f1s\u00b1\u001d0\u00dd\u00d6C*y\u007f\u009f'R\u0018\u0010\u0088\u0010.\u001aV\u0092\u0013a\n\u0097\u0003\u00f0\u000f24\u00de\u0081\u00d7 \u00d3A\u00a74v\u0016\u0091=F\u00f6Qil4\u0001@\u00fb\u00f6\u00d1523]\u009883\u00b4\u00a1/\u00bc6\u00fd\u0018\u009a\u00c1..\u00da\u001c\\\u00c4\u00f4\u0000\u00d6)\u0090\u00b7\t\u001c\u00bf\u00aa\u0011-\u00b1-\u0002u\u0010V03\u00b6\u00c4\u00f8\u00a0}\u00ad_\u008c\u0014Pc\u0001\u00ce\u0010FX\u00a8;M%v~\u00ee\u00c1\u00b7\u008b\u00d5=\u00e6\u00eb\u0010\u0005\u00c7\u00b0\u00d2\u009e\u0004y\u00df\u0002*\u0097\u00bbM|\u008c\u00ca\u0010\u00b3\u0093\u00f9\u00f4M\u0001\u00d12X\u0089\u0085a\u00ff\u0012\b\u0016\u0018\u0001\u0004eHhg\u00a6\u00d4TY\u00da4\u0081\u00b1\u0002\u0086\u00a6\u001c\u00f5\u00f8\u008c\u00d0\u00aao \u0094\u00d4\u001aB\u00a5\u00bf\u0012\u0085\u00e3f+6`Y3\u0010\u00b6#-B\u00ca\u00ea\r\u0097\u0015\u00ca\u00bd'\u00f1\u00013}\u0010w\u0016\u00e8\u008dv\u0000\u0017\u001b\"A\u00a1\u000b\u00bb\u0014\u008c\u00ae(\u00ce94\u001bD\u001b\u00f4\u00fa\u0088\u0007\u0090e*a\u00c27A\u00ce\u00aen]\u0087(\u0015\u00a0}@\u0094\u00f5\u00bbR\u00ea \u000fS\u0097\u00e9V\u0080^8\u0088o\u00d8p\u00fd\u00d0\u00b3Z\u0010\u0085\u00f8%gK\u00e8\u00c7\u00f1\u0090\u0096&\u00f2M\u0093E\u007f\\`\\#i\u00ec\u00a9\u001d<\u00e4f)\u00b1\u00e8\n\u00a7\bU-\u0087\u0017\u00d1\u000f\u008b\u00ea\u00cd[\u00a705\u0095\u0010V\u0019\u00ea\u00da\u00ed\u0007K\u008d\u00fa\u008e\u00c5?#\u00d4M\u00f6(\u00b92z\u00c0\u00fc\u00de\u00b6\u00ea q\u00a82\u00d6\u00b2/\u00c99\u00a4\u00c50+)\u00d3>,\u00ae\u00b1\u00ba;P\u0005\u00bfE\u00dc\u00eeh\u00c6\u00f7\u00a8\u0084\u0018\u00d8\u0017\u00c1\u0012\u0082\u001d\u00ee\u001a\u00e9\u0004\u008a0\u0095uR\u00bd\u00111\u00fa\u00fb\u0086\u00e6\u009a\u0081\u0010I<\u00ea\t;,\u00ad\u001dfX\u0093\u0084d\u0096,\u00e6\u0088}\u0000.\u00e3\u0007\u00d2\u009d\u00d4\u0083>k\u00d2\u00c8$E\u0081\u00c1^\u00bf\u00fa\f\u000b\f\u00a5\u00c4\u0081=,\u00ce\u0095!\u00a2\t\u00ab\u00c2nv\u0018I\u00f0\u00fb5\u00ff\u0018fg\u00b0\u00df\u0005\u0083%f\u0016\u00a1G7\u00e2\u009ej\u008a\u000f\r_\u00a8\u00e4\u00d6h}^M\u00c19\u00ad90C\u000bi>\u00be\u00a1\u00d1\u00d3\u00c9d\u00dc\u0002\u0085\u00a0\u00f1\u0016\u0082\u00b8\u00d3I^dzC(\u001b_\u00ba3H\u00b60Sj\u00ceV\u00be\u00a6\u0080\u0083c\u00a4\u0017\u00b1\u0095n><\u0016!\u00c1\u00b0q(\u008c\u0011\u0094\u00c4\u00f8\u0000\u00d2\u0010\u00dcM\u0095\u0088K\u00a9l\u0001j\u00cdf&\u00b4W\u00c2\u009b \u00a3P[|\u00d4\\\u001e\u0081\u0094\u00ee\u0012\u00a2sb\u0083\u00c2\u00ef\u0010\u00d5\u00dbD\u0001+\u0019!n\u00d8\u00ecq\u00e7\u008d\u00e48:\u00be\u00be\u00f9\u00ae'\u00d2\u00b8\u00fc\fk\u00fe\u0091H\u00bbt/^\u00d7\u000b\u0018\b\u00b5>\u0014\u00dc\u00e5\u00f5\u00a7\u0082\u00feI3m(\u001f\u00df\u0007\u00e1\u00e7W\u0004~\u00c5a\u008e)\u0003\u008d\u0016\u0001\u00a2a;\u00d0\u00f2 z\u009f.\u0086\u00a6{\u000f~M\u00b1\u00f4be\t\u0081\u00c5\u00bd\u00f03\u0085\u0017n\u00e3:\t\u009a3V\u00c6\u00072\f\u0018\u00a0|\u00c0]WatermarkWidget/\u00b2\u00ea\u00c2\u001e\u0090\u00f9Q\u00f9:\u00ed\"\u0094h)\u008d\u0089\u00d5m(\u0002L+\u0088i-\u00df\u0081\u00c6\u00b0\u009aIlL\u00fa\u0087\u00b9\u00ca\u0005kvB\u001e\u00b5\u008bR\u00a9\u008a\u0080S\u007ff\u00e0\u001e\u00d8\u00af\u00a2\u00f8h\u00f4\u0010M\"\u0088]x\u00b9\u0094\u0010\u00de\u008d\u00f8\u00ad\u0084%;\u00b5 \u008b\u0019\u008a\u0089\u00b1\u00cc0\u009c\u00e1,\u0013\u00888\u00d9\u00d7\u008c\"zN\u00fc\u008a\u0015\u00c2s\u009bHU\u00a8reQV8\u008a\u00dc\u008b\u0017\u0004whMs\u00f4\u009aa\u00d8\u00d6\u0007\u00b6\u00acbD\u00a5\u008fvY|\u00c8\u0017\u00fd:\u00df\"\u00cc<A\t\u00b6g^\u00c8jC\u00dd\\\u00d4\u008e7\u0003\u008b\u00dbM\u00d5\u00e2\u00ac\u00b1P0X\u00101\u00a8\u00a6E|h.\\\u000f\u00a0#7\u00e63\u00af1\u0018\u00e2:o\u00cb\u007fno\u008a\u00bb\u00e4Q\u009b\u0092\u0018\u008b\u0098rk,\u0096/\u00e0\u0091\u00d3\u0010]\u00ec@-\u00ec\u0088\u00c6=J0~}~{\u0086\u0018 \u00af\u0006\u0089\u001c4\u00d7\u001c\u00b3\u00c5\u00caH\u0092\u00da\u00a1r\f\u00aa\u000b\u0011\u000b!\u0098\u0093\u00b2L\u00f7\u0089R\u008c\u0003\u00ee$0@\u0087\u0089\u0099\tNXi\u00da\u00c6T\u00fe\u00e5O\u0017\u0013\u0007\u00c3\u00b64aS\u0093\u00bf,g\u0097\u00a6ih\u001d\u0098Y \r\u008e\u0011\n\u00d8R[G\u0019\u00a2\u000e=\u009a\u00a2 \u00e8\u0007{Y\u00ca,\u008a\u00a1\u00051Pc4m\u0089\u0096/\u00dfjkA?N7\u0011\u00a3\u00df\u00bc\u00f8\u0005U\u0016\u0088\u00e2\n\u0093L\u001c\u00d5aN-\u00a8\u001e\u00e0T@i\u00c7\u0090H\u000e\u00bc/\u0085\u0094W\u00f1\u00d0\u00f6\u001c\u001c\u00062\u009c\u008d\u00b2\u0017\u00f3\u00f6v\u0011\u0002\u00b5\u00a9{\u00dc\u00b2\u0089\u0017=6\u00f1\u00f3Y\u00acz\u00c8S\u00a2m\u00bc\u00f5N\u00ee\u00c0\u009a\u00fa\u00d8\u00cf\u0092\u00dc\u00e1O>\u001e\u00d3\u0094>\u00bc\u00f1_\u0010f\u0092f}\u008d\u0090c\u0097Et\u000f\u00b8\u0096\u00e58\u00f1\u0095\u0088\u00f2[\u007f\u00e5\u00a4r\u00a9\u0082\u0017\u00cc\u00fa\u00fa\u0085\u0000\u0082\u00fd\u00de[\u00e0B\u0005\u001a\t\u00e1_\r0g\u008bh\u0094F|D\u00f4\u0090m\u00f4(\u00b8\\O\u00ee@y\u0089<S,0)\u00de\u0011>\u00d9\u00a2\"mA\u00c7\u00ff\u00b8\u00c9\u00e5\u009a\u00f56\u00a6.\u00e0\u00a4f\b7\u0088\u00c9?1c\u0018@\u0011\u0081\u00e1\t\u00cd\u00e5\u00c1\u00ca\u00e9\u00a7\u0016\u00d8\u00cfqw\u00dc\u00de\u007f\b\u00b0iN\u00b6 \u0093\u00e4u\u009b\u00ad.\u001dh\u00f2m\u001c)\u00cap\u00b5\u0087\u00eab^_\u00e1\u00bc\u0010aK\u00b5\u00e8.\u0090\u009bBG ^_\u00f6<\u00c3\u0019\u0093\u0086#\u00ef\u00c2\u00ca2T\u0019\u00ff,5\u008e\u00bd\u00bca\u0083~~\\\u00fcmGm\u0099{\u0010Zw\u00c5\u00a6\u0011(\u00a1\u00b9\u0093\u00b7\u00e9\u00d2\u00df\u001b5\u00bc\u0010+[B\u00f4\u00e1T\u00f5\u001c@P\f\b\u0016\u00c5\u0000i\u0010\u008d\u0002I\u0017\f\u00f1\u001f\u00cc\u0016U\u00c3\u001d\u00d2!]U\u0010\u0090\u00abh\u00b6\u00cf0\fZ\u00fd\u00c2\u000f\u00a3d,\u0093H8\u00a6I\u008c\u00ef>?M\u00c3\u009f\u00c6!\u008cn\u00de\u00b8\u0007\u008a|\u0090VU\u00ac\u00ae9\u00bdBwH2mwd]\u00b6$;\u00fe\u00ddP\u0014n\u0081\u0083\u00cc\u00d0\u00f8p\u00ed\u00c5\u0081\u0006\u00ac\u00a7\u000e\u00ac\u00b7\u0010\u008d\u00ea\u009b7\u008f\u009c/\u0017\u00c9\u00cc\u0003\u001e\u00a2$\u001bX\u0018\r]8\u00b4&\u00f4\u0011\u00f8\u00a7\u00d1\u00a1\u001c+=\u00dd\r\u007f\u00a2\u00d3\"-\u00c0f\u00118~\\\u00d9%\u00b8P\u00a6\u0017\u00ba\u00b4\u00cd\u0099?22\u00af|\u00cc\u00fd\u009ed\u00c9L\u00e3m\u0084\u00f4\u00b8\u0082e\u00a3J\u0090\u00c0Ju\u00bd\u00dc.\u00ee\u00fe\u00e8\u008bk\u000b$\u008c\u0097\u0007l\u001bH\u00da\u00bc\u00b5\u00ac \\\u00bc~\u0000@W\u00bd\u00b6\u00dfeg\u00a1\u00fc\u0016\u0084\u00e5\u0081=\u0004\u00aem\u0007\u00e7\u0082\u00ec\u0093\u00d5\u001e\u00c7k\u00c8\t\u0018\b\u0083\u00ca7\u0001\u000e3/\u00853Yf\u0012Ky\b\u00a9\u0007\t\u00ea\u00a2\u00beY\u00f9\u0018=\u0087\u00c1Twa\u00ab\n\u008b\u008f\u00c3\u00ff:\u00f4\u00c3d\u00bd\u00ad[\u00be0\u00a5<\u008a\u0018\u00a30\u00e6\u00b9}\u0093T\u00eaj\u008aq\n\u0004Q\u00bf\u00ccFK\u000b\u00f0\u0007!\u00a9\u001b".length();
                        var14_7 = 24;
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
                            var18_3[var16_4++] = AutoActionBase.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "`Q\u00f3\u0018\u00fa\u00b7\u00b5\u00f6@\u00e5\u0014\u00cb\u00cc\u00cf\u0081\u00e4\u0016\u0011\u001e\u00e4\u00ad\u008b\u00c5\u00edU\u00ac;\u00d8\u008aN8\u00a9)\u0096\u00b3\u00da\u00b8\u00f9\u0097_X\u00bf\u00e0j\u00e4eoh\u00b19\u0016\u00d1\u001f&x`\u00eb\u00dea\u0098\u00a5\u001f\u00e6]y\u009e8\u00f0\u0088&\u0091\u00e75\u00a7G\u0087Y\u0081\u009b\u008a\r\u00a2\u00ba`=C\u00e2\u0089\u0093\u00ca\u00af\u00fe\u0088\u00ab\u00a8\u00ad\u00ed8N\u00cf\u00e87\u00d2\u007f\u0015I\u0089\u00828\u00ea\u0094\\\u00d2\b\u00d0\u00994f`J\u008a\u00b3q\u00a9=Z\u008b@ \u00c2\u00bd`\u00f3e~ \u00d9Ia\u00bf\u0087\u00b0a\u00f8\u007f\t(\u00e5s(')\u00d2L\"\u00c1bp\u00e7\u00bf\u00ba";
                            var17_6 = "`Q\u00f3\u0018\u00fa\u00b7\u00b5\u00f6@\u00e5\u0014\u00cb\u00cc\u00cf\u0081\u00e4\u0016\u0011\u001e\u00e4\u00ad\u008b\u00c5\u00edU\u00ac;\u00d8\u008aN8\u00a9)\u0096\u00b3\u00da\u00b8\u00f9\u0097_X\u00bf\u00e0j\u00e4eoh\u00b19\u0016\u00d1\u001f&x`\u00eb\u00dea\u0098\u00a5\u001f\u00e6]y\u009e8\u00f0\u0088&\u0091\u00e75\u00a7G\u0087Y\u0081\u009b\u008a\r\u00a2\u00ba`=C\u00e2\u0089\u0093\u00ca\u00af\u00fe\u0088\u00ab\u00a8\u00ad\u00ed8N\u00cf\u00e87\u00d2\u007f\u0015I\u0089\u00828\u00ea\u0094\\\u00d2\b\u00d0\u00994f`J\u008a\u00b3q\u00a9=Z\u008b@ \u00c2\u00bd`\u00f3e~ \u00d9Ia\u00bf\u0087\u00b0a\u00f8\u007f\t(\u00e5s(')\u00d2L\"\u00c1bp\u00e7\u00bf\u00ba".length();
                            var14_7 = 128;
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
                            var18_3[var16_4++] = AutoActionBase.b(var19_9).intern();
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
                AutoActionBase.fb = var18_3;
                AutoActionBase.gb = new String[80];
                AutoActionBase.AutoActionBase = new HashMap<K, V>(13);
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
                var6_12 = new long[33];
                var3_13 = 0;
                var4_14 = "\u00fa\u009b\u00b9\u00ef\u0091Hs\u008f[ \u00e0B\u009cV\u0004\u009a\u00b1,P\u00b62n\u0000\u00fb\u00c1C>\u00c4\u00bbq\u00dc\u008e=ms\u0017\u00c7\u00ea$\u00d9K\u0087\u00f2\u00cf\u00a5\u0098\u0017\u0094\u00b7\r\u00d3U\u001a\u009f\u00d8\u0001\u0007\u00b7\u00f1\u0095\u0006m\u00e0\u00cb\u00e2\u00e2\u00a3\u00d0\u0088\u00ee*\u00afh?\u0001\"\u0090\u00cb\u0012\u0084\u0088\u00b0\u00ad\u00b4\u00ab\u0082\u00cb;\u00c9\u001a\u0007\u0005%[{\u009a[\u00d5\u0094\u00eb\u0002AW\u00bd\u00df\u00bd\u00f6\u00ac\u0011.\u00faU#TR\u00f3\u00b6\u00af{\u001d|9\u00f5T\u0081\u0088E\u00c8>\u00e7\u00db/~D\u00d0\u00a1\u0017\u0080\u00975\u001d\u00f7;K'\u00ea\u00bfv?\u0081\u00cbv\u00f7\u00d1\u00d7\u0098\u008cQ\u0014\u00e3n\u00aeV\u0018\u00f0\u0090~]\u00b8\u0095\u00ecN\u00cc\u0018M\u00b3\u00867r\u001e\u00d3\u0093\u0088f\u008a\u000b*\u00e37&\u008dq\u00bd\u00fe,r\u0085}\u001e}\u0013\u00ff\u00e0\u00c4\u0088\u0084\u0006\u00e1\u0015\u008f\u00f9Dg\u00c0\u00e4\u0096\u00b6X\u00ebG\u00b5\u00ff\u0010\f\u001cp5z\u0083\u00aa\\\u0091\u008a\u008a\u0017&\u00e3r\u0080'\u00c2\u0084\u00e9ES\u0087\u00deB";
                var5_15 = "\u00fa\u009b\u00b9\u00ef\u0091Hs\u008f[ \u00e0B\u009cV\u0004\u009a\u00b1,P\u00b62n\u0000\u00fb\u00c1C>\u00c4\u00bbq\u00dc\u008e=ms\u0017\u00c7\u00ea$\u00d9K\u0087\u00f2\u00cf\u00a5\u0098\u0017\u0094\u00b7\r\u00d3U\u001a\u009f\u00d8\u0001\u0007\u00b7\u00f1\u0095\u0006m\u00e0\u00cb\u00e2\u00e2\u00a3\u00d0\u0088\u00ee*\u00afh?\u0001\"\u0090\u00cb\u0012\u0084\u0088\u00b0\u00ad\u00b4\u00ab\u0082\u00cb;\u00c9\u001a\u0007\u0005%[{\u009a[\u00d5\u0094\u00eb\u0002AW\u00bd\u00df\u00bd\u00f6\u00ac\u0011.\u00faU#TR\u00f3\u00b6\u00af{\u001d|9\u00f5T\u0081\u0088E\u00c8>\u00e7\u00db/~D\u00d0\u00a1\u0017\u0080\u00975\u001d\u00f7;K'\u00ea\u00bfv?\u0081\u00cbv\u00f7\u00d1\u00d7\u0098\u008cQ\u0014\u00e3n\u00aeV\u0018\u00f0\u0090~]\u00b8\u0095\u00ecN\u00cc\u0018M\u00b3\u00867r\u001e\u00d3\u0093\u0088f\u008a\u000b*\u00e37&\u008dq\u00bd\u00fe,r\u0085}\u001e}\u0013\u00ff\u00e0\u00c4\u0088\u0084\u0006\u00e1\u0015\u008f\u00f9Dg\u00c0\u00e4\u0096\u00b6X\u00ebG\u00b5\u00ff\u0010\f\u001cp5z\u0083\u00aa\\\u0091\u008a\u008a\u0017&\u00e3r\u0080'\u00c2\u0084\u00e9ES\u0087\u00deB".length();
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
                    var4_14 = "\u00ee\u00f3 \u00ad\u00c8?\u000f\u00ef\u00b3\u00fe\u0087\u009f\u00e9\u0095\u00e8\u00d5";
                    var5_15 = "\u00ee\u00f3 \u00ad\u00c8?\u000f\u00ef\u00b3\u00fe\u0087\u009f\u00e9\u0095\u00e8\u00d5".length();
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
        AutoActionBase.ib = var6_12;
        AutoActionBase.jb = new Integer[33];
        6987053615362301657L ^ var20;
        var22_20 = new KProperty[20];
        5608280225640992952L ^ var20;
        5799368650039740408L ^ var20;
        var22_20[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "timing", "getTiming()Lsu/catlean/TimingMode;", 0));
        6490095073995728138L ^ var20;
        8340777590608563290L ^ var20;
        var22_20[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "blocksPerAction", "getBlocksPerAction()I", 0));
        5809693228012153531L ^ var20;
        4425572583674945392L ^ var20;
        var22_20[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "delayPerAction", "getDelayPerAction()I", 0));
        7063268579883824654L ^ var20;
        7112068179156211929L ^ var20;
        var22_20[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "rotate", "getRotate()Z", 0));
        3176770586745879285L ^ var20;
        9068075860531507219L ^ var20;
        var22_20[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "grimSilent", "getGrimSilent()Z", 0));
        8009751738694297080L ^ var20;
        3048450305444175810L ^ var20;
        var22_20[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "placeMode", "getPlaceMode()Lsu/catlean/EnumHolder86;", 0));
        2499132384449093722L ^ var20;
        3908519169811277376L ^ var20;
        2876523653266264258L ^ var20;
        var22_20[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "interact", "getInteract()Lsu/catlean/EnumHolder122;", 0));
        5394915192147389913L ^ var20;
        3907093918691058543L ^ var20;
        8092977850364641698L ^ var20;
        var22_20[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "switch", "getSwitch()Lsu/catlean/EnumHolder58;", 0));
        4499129443914291441L ^ var20;
        1866951960396868491L ^ var20;
        2756591333059867198L ^ var20;
        var22_20[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "range", "getRange()F", 0));
        4382398920334085233L ^ var20;
        7117696668657304345L ^ var20;
        410871969577976732L ^ var20;
        var22_20[9] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "wallRange", "getWallRange()F", 0));
        7476171465642202276L ^ var20;
        3329035327598736784L ^ var20;
        945544320268090538L ^ var20;
        var22_20[10] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "pauseGroup", "getPauseGroup()Lsu/catlean/SettingGroup;", 0));
        291690950475271039L ^ var20;
        1404409126958860033L ^ var20;
        2844370479697071170L ^ var20;
        var22_20[11] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "mining", "getMining()Z", 0));
        9093833309585164693L ^ var20;
        7473757246494898062L ^ var20;
        6941502302604700329L ^ var20;
        var22_20[12] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "eating", "getEating()Z", 0));
        6922691717150929253L ^ var20;
        9084908591514305217L ^ var20;
        1594238247372054398L ^ var20;
        var22_20[13] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "inventory", "getInventory()Z", 0));
        4334355612732887994L ^ var20;
        6378769991772233662L ^ var20;
        3857040312067968197L ^ var20;
        var22_20[14] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "blink", "getBlink()Z", 0));
        903801387652257897L ^ var20;
        3342031819823687182L ^ var20;
        5443353177927819304L ^ var20;
        var22_20[15] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "render", "getRender()Lsu/catlean/EnumHolder143;", 0));
        4354294682207399809L ^ var20;
        8789694909562512558L ^ var20;
        5921074369449527979L ^ var20;
        var22_20[16] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoActionBase.class, "renderAnimation", "getRenderAnimation()Lsu/catlean/EnumHolder104;", 0));
        3326780096777177669L ^ var20;
        7053222058831889306L ^ var20;
        1837129416101804584L ^ var20;
        var22_20[17] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "syncColors", "getSyncColors()Z", 0));
        7236237442895935129L ^ var20;
        4390389158600405064L ^ var20;
        3431185805645713619L ^ var20;
        var22_20[18] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "fillColor", "getFillColor()Ljava/awt/Color;", 0));
        8397778277188884722L ^ var20;
        7972242097639510697L ^ var20;
        3353967301487458367L ^ var20;
        var22_20[19] = Reflection.property1(new PropertyReference1Impl(AutoActionBase.class, "outlineColor", "getOutlineColor()Ljava/awt/Color;", 0));
        AutoActionBase.t = var22_20;
    }

    public static void r(int n10) {
        l = n10;
    }

    public static int P() {
        return l;
    }

    public static int s() {
        int n10 = AutoActionBase.P();
        try {
            if (n10 == 0) {
                return 115;
            }
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw AutoActionBase.a(unsupportedOperationException);
        }
        return 0;
    }

    private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
        return unsupportedOperationException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x61D8;
        if (EnumHolder53[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])ODEWc.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ODEWc.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoActionBase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = UniformBuffer[n11].getBytes("ISO-8859-1");
            AutoActionBase.gb[n11] = AutoActionBase.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return EnumHolder53[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoActionBase.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoActionBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5F0C;
        if (jb[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = PolygonRenderPass[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])AutoActionBase.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    AutoActionBase.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoActionBase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoActionBase.jb[n11] = n12;
        }
        return jb[n11];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoActionBase.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AutoActionBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoActionBase.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoActionBase.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

