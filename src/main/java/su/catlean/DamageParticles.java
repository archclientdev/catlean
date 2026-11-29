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
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EntityUtil22;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn43;

public final class DamageParticles
extends ModuleBase {
    @NotNull
    public static final DamageParticles Y;
    static final KProperty[] w;
    @NotNull
    private static final LambdaFn43 X;
    @NotNull
    private static final LambdaFn43 T;
    @NotNull
    private static final LambdaFn33 r;
    @NotNull
    private static final LambdaFn29 M;
    @NotNull
    private static final HashMap v;
    @NotNull
    private static final ArrayList z;
    @NotNull
    private static final DecimalFormat n;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private DamageParticles(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4CE4E9F7D937L;
        long cfr_ignored_0 = 0x102809AC14AABD01L ^ l10;
        super(l11, "damage-particles", CategoryRegistry.g(), null, 4, null);
    }

    private final Color Q(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x66E54D210D74L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)X.k((short)n10, this, w[0], (short)n11, n12);
    }

    private final Color h(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2EDCE5E7A2FEL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)T.k((short)n11, this, w[1], (short)n12, n13);
    }

    private final float W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1B0543DD995CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)r.k((short)n10, this, w[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final int S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2009E205F897L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, w[3], (short)n11, n12)).intValue();
    }

    @NotNull
    public final DecimalFormat P() {
        return n;
    }

    @Override
    public void n(long l10) {
        z.clear();
        v.clear();
    }

    @Flow
    private final void Z(PlayerUpdateEvent playerUpdateEvent) {
        block13: {
            int n10;
            long l10;
            long l11 = l10 = b ^ 0x3C5F5DF10758L;
            long l12 = l11 ^ 0x39907B41BFA8L;
            long l13 = l11 ^ 0x10684107A9EAL;
            int n11 = (int)(l13 >>> 48);
            int n12 = (int)(l13 << 16 >>> 32);
            int n13 = (int)(l13 << 48 >>> 48);
            long l14 = l11 ^ 0x70739382EC5FL;
            long l15 = l11 ^ 0x47653938E8EEL;
            Iterator iterator2 = Mc.i((char)n11, n12, (short)n13).getEntities().iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)-1185236083154237988L, (long)l10);
            while (iterator2.hasNext()) {
                float f10;
                float f11;
                float f12;
                Entity entity;
                block16: {
                    block17: {
                        float f13;
                        Object object;
                        block15: {
                            boolean bl2;
                            block14: {
                                Object t10 = iterator2.next();
                                long cfr_ignoredFixall = 0x10E9836989C09159L ^ l10;
                                Intrinsics.checkNotNullExpressionValue(t10, "next(...)");
                                entity = (Entity)t10;
                                try {
                                    try {
                                        float f14 = Mc.f(l14).distanceTo(entity) - 10.0f;
                                        n10 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                                        if (callSite != null) break block13;
                                        if (callSite != null) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n10 > 0) continue;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                try {
                                    object = entity;
                                    if (callSite != null) break block15;
                                    bl2 = object instanceof LivingEntity;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            if (!bl2) continue;
                            object = v.getOrDefault(((LivingEntity)entity).getId(), Float.valueOf(((LivingEntity)entity).getMaxHealth()));
                        }
                        try {
                            Float f15 = (Float)object;
                            f13 = f15 != null ? f15.floatValue() : 20.0f;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f12 = f13;
                        f11 = ((LivingEntity)entity).getHealth() + ((LivingEntity)entity).getAbsorptionAmount();
                        try {
                            ((Map)v).put(((LivingEntity)entity).getId(), Float.valueOf(f11));
                            f10 = f12 == f11 ? 0 : (f12 < f11 ? -1 : 1);
                            if (callSite != null) break block16;
                            if (f10 != false) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f10 = 1.0f;
                        break block16;
                    }
                    f10 = 0.0f;
                }
                try {
                    if (f10 != false && callSite == null) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                long cfr_ignored_2 = 0x5AF9D304A956B513L ^ l10;
                z.add(new EntityUtil22(entity, f11 - f12, ((LivingEntity)entity).getX() + ReflectionUtil69.H(-0.5, 0.5, false, l15, 4, null), ((LivingEntity)entity).getY() + ((LivingEntity)entity).getBoundingBox().getLengthY() / (double)WatermarkWidget.0f, ((LivingEntity)entity).getZ() + ReflectionUtil69.H(-0.5, 0.5, false, l15, 4, null), 0, l12, 32, null));
                if (callSite == null) continue;
            }
            n10 = z.removeIf(arg_0 -> DamageParticles.q(DamageParticles::I, arg_0));
        }
    }

    @Flow
    private final void Y(Render3DEvent render3DEvent) {
        long l10;
        long l11 = l10 = b ^ 0xB52A91D1DA4L;
        long l12 = l11 ^ 0x3BC69B17673CL;
        long l13 = l11 ^ 0x5F47C90AE20DL;
        long l14 = l11 ^ 0x79EBE7B55351L;
        int n10 = (int)(l14 >>> 32);
        int n11 = (int)(l14 << 32 >>> 48);
        int n12 = (int)(l14 << 48 >>> 48);
        long l15 = l11 ^ 0x177E61CC4D87L;
        int n13 = (int)(l15 >>> 48);
        int n14 = (int)(l15 << 16 >>> 32);
        int n15 = (int)(l15 << 48 >>> 48);
        long l16 = l11 ^ 0x19AB662E17EEL;
        long l17 = l11 ^ 0x5A068FF78814L;
        Iterable iterable = z;
        boolean bl2 = false;
        Iterator iterator2 = iterable.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)-760821355557822688L, (long)l10);
        while (iterator2.hasNext()) {
            Color color;
            RenderUtil gk2;
            Vec3d vec3d;
            String string;
            ProjectionUtil q12;
            float f10;
            EntityUtil22 m22;
            block11: {
                float f11;
                float f12;
                block9: {
                    float f13;
                    block10: {
                        Object t10 = iterator2.next();
                        m22 = (EntityUtil22)t10;
                        boolean bl3 = false;
                        f13 = (float)Y.S(l16) / WatermarkWidget.0f;
                        try {
                            try {
                                try {
                                    if (callSite != null) break;
                                    f12 = m22.I();
                                    f11 = f13;
                                    if (callSite != null) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!(f12 < f11)) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f10 = RangesKt.coerceIn((float)m22.I() / 4.0f, 0.0f, 1.0f);
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    f12 = 1.0f;
                    f11 = ((float)m22.I() - f13) / f13;
                }
                f10 = f12 - f11;
            }
            float f14 = f10;
            try {
                q12 = ProjectionUtil.A;
                String string2 = n.format(Float.valueOf(m22.J()));
                string = string2;
                long cfr_ignored_0 = 0x5775680301CDD726L ^ l10;
                Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
                vec3d = new Vec3d(m22.w(), m22.Z(), m22.C());
                gk2 = RenderUtil.E;
                color = m22.J() > 0.0f ? Y.Q(l13) : Y.h((char)n13, n14, (short)n15);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            long cfr_ignoredFixall = 0x1D4925B213941B32L ^ l10;
            ProjectionUtil.Q(q12, string, vec3d, n10, gk2.e(l12, color, f14), 0.0f, (char)n11, 0.0f, (short)n12, true, ReflectionUtil61.E(l17), 24, null);
            if (callSite == null) continue;
            break;
        }
    }

    private static final boolean I(EntityUtil22 m22) {
        int n10;
        block4: {
            block5: {
                long l10 = b ^ 0x420EB5F4EDDBL;
                long l11 = l10 ^ 0x50F77AC7E791L;
                long cfr_ignored_0 = 0x688541E907200EFAL ^ l10;
                Intrinsics.checkNotNullParameter(m22, "it");
                int n11 = m22.I();
                CallSite callSite = ReflectionInterop.a("A", (long)364312586618416991L, (long)l10);
                try {
                    try {
                        m22.T(n11 + 1);
                        n10 = n11;
                        if (callSite != null) break block4;
                        if (n10 < Y.S(l11)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean q(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        DamageParticles.b = KeyCombiner.a(-5761258424991710340L, 5749596056443582411L, MethodHandles.lookup().lookupClass()).a(260955305903953L);
                        EnumHolder135 = var20 = DamageParticles.b ^ 55071825104625L;
                        var22Fixall = EnumHolder135 ^ 113773813909914L;
                        var24_2 = EnumHolder135 ^ 44174433471674L;
                        var26_3 = EnumHolder135 ^ 21994724195147L;
                        var28_4 = EnumHolder135 ^ 130084693817982L;
                        DamageParticles.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[19];
                        var16_8 = 0;
                        var15_9 = "\u00f9s\u009c\u007f\u00eb\u00fc\u00d7\u0088\u0084V%EX\u008d\u00a5f\u001a\u00e4\u0004\u00cdu\u00a7#\u00af\u0017J:\u00de\"Tw\u0097\u0088\u00b1 \u007f\u0090\u001d|\u0018\u0018\u00f4$\u00d6\u0012;\u00e2t\u00e3\u00f8\u0015a\r|6Hn\u00b3\u009b\u00d5\u00e1}`\u00f7\u00858z\t<\u0007\u0093\u008c\u00eaG\u009d,\u00de\u00eb\u008e\u0083\u00b5\u00e6\u00bf\u0091fU\u00d8\u00be\u00ff\u0018\u0017Z\u009b\u0010\u00c7I\u0014\u0004\u00e6%\u0005a\u00f1\u00d8Z\u00eab\u00bct\u00eb\u00fa\u00eb\u00ae\u00c54\u0010\u009c\u00b3\u00a1i\u00adZ\u0010\u00c5f\u00c7\u0012\u00afk\u0099\u008a\u00dbG\u00ea\u008c\u009e\u00fa\u0094&\u0010\u00cep\u00b5G\u0003\u00ba\u00bfs\u0095\u00bc\u00d1\u00c7R\u00c8aD\u0010\u0002\u001a4\u00b1\u00a0\u00ee\u00ef\u001f\u001a!\u009a,\u009f\u0016\u0003\u00cc \r\u00e3\u00a8\u00ce|\u00b7\u00bc`\u00d4,\u00bbn\u000b\u00a8\u00b6[\u008e~\u00e7S\u00d8\u007f\u0095\u00b6\u001dQ\u00a7\u000eA\u00f7\u00faN\u0010}m\u0016?\bA\u009d\\4\u00a6\u0083\u001f\u0011w\u00dc\u00d8\u0010\u008d\u001c\u0005\u00d4J+\u00f2E\u0096_@Z:\u00c9\u00ad\u0098\u0010\u00a0P\u00b5\u0000\u0001)#\u00b35\u00d4\u008d\u0002{\u0018J\u00b0 \u00c1}\u00ea@\u00bb\u001f\u008b,\u00f5\u00aa\u00aeb\u0086a\u00e7D\u00ae\u00be\u0092Z\u009a\u009fO\u0087_\u00e9C\u00cdb\u0007\u00c0\u00da\u0018\u00f0\u0088U!lG\u00f6u\u008b\u00ace \u00ee\u009eg\u00afU\u0090_\u00a2\u00be\u00d6\u00a7r\u0010\u001b\u000e\u0013\u00ea\u00a8\u00ad\u000e286 1\u0005\u00a6\u0086y\u0010#\u00e9\u009eB\u00c4\u001e\u001e\u0003d\u00ad\u00a6\u00178\u00d8\u00ea\u00cf\u00107\u00b1bO\u0014\u00f5\u00f4\u00ea%\u0016/+\u00a8W\u00e2\u001f8h[S/\u0015\u0006\u00cf\u00a2H\u00ca*\u00f2\u00ec\u0015fT\u00d6\u00f3l\u00cc\u00f2n]\u0097\u00c6\u00f2U4\u00cd\u00d9\u00b7W\u00d8\u0005n\u00d7\u0098@\u0093\u00d7\u00e0\u00ed\u00c7\u0085\u009c@\u0017\u00b4\u00fc\u00f9\u008fl\u00983\u0007l\u0010%8\u00a2W@'\u00dcc\u00f1'\u00e7\u00f8LT9\u001f";
                        var17_10 = "\u00f9s\u009c\u007f\u00eb\u00fc\u00d7\u0088\u0084V%EX\u008d\u00a5f\u001a\u00e4\u0004\u00cdu\u00a7#\u00af\u0017J:\u00de\"Tw\u0097\u0088\u00b1 \u007f\u0090\u001d|\u0018\u0018\u00f4$\u00d6\u0012;\u00e2t\u00e3\u00f8\u0015a\r|6Hn\u00b3\u009b\u00d5\u00e1}`\u00f7\u00858z\t<\u0007\u0093\u008c\u00eaG\u009d,\u00de\u00eb\u008e\u0083\u00b5\u00e6\u00bf\u0091fU\u00d8\u00be\u00ff\u0018\u0017Z\u009b\u0010\u00c7I\u0014\u0004\u00e6%\u0005a\u00f1\u00d8Z\u00eab\u00bct\u00eb\u00fa\u00eb\u00ae\u00c54\u0010\u009c\u00b3\u00a1i\u00adZ\u0010\u00c5f\u00c7\u0012\u00afk\u0099\u008a\u00dbG\u00ea\u008c\u009e\u00fa\u0094&\u0010\u00cep\u00b5G\u0003\u00ba\u00bfs\u0095\u00bc\u00d1\u00c7R\u00c8aD\u0010\u0002\u001a4\u00b1\u00a0\u00ee\u00ef\u001f\u001a!\u009a,\u009f\u0016\u0003\u00cc \r\u00e3\u00a8\u00ce|\u00b7\u00bc`\u00d4,\u00bbn\u000b\u00a8\u00b6[\u008e~\u00e7S\u00d8\u007f\u0095\u00b6\u001dQ\u00a7\u000eA\u00f7\u00faN\u0010}m\u0016?\bA\u009d\\4\u00a6\u0083\u001f\u0011w\u00dc\u00d8\u0010\u008d\u001c\u0005\u00d4J+\u00f2E\u0096_@Z:\u00c9\u00ad\u0098\u0010\u00a0P\u00b5\u0000\u0001)#\u00b35\u00d4\u008d\u0002{\u0018J\u00b0 \u00c1}\u00ea@\u00bb\u001f\u008b,\u00f5\u00aa\u00aeb\u0086a\u00e7D\u00ae\u00be\u0092Z\u009a\u009fO\u0087_\u00e9C\u00cdb\u0007\u00c0\u00da\u0018\u00f0\u0088U!lG\u00f6u\u008b\u00ace \u00ee\u009eg\u00afU\u0090_\u00a2\u00be\u00d6\u00a7r\u0010\u001b\u000e\u0013\u00ea\u00a8\u00ad\u000e286 1\u0005\u00a6\u0086y\u0010#\u00e9\u009eB\u00c4\u001e\u001e\u0003d\u00ad\u00a6\u00178\u00d8\u00ea\u00cf\u00107\u00b1bO\u0014\u00f5\u00f4\u00ea%\u0016/+\u00a8W\u00e2\u001f8h[S/\u0015\u0006\u00cf\u00a2H\u00ca*\u00f2\u00ec\u0015fT\u00d6\u00f3l\u00cc\u00f2n]\u0097\u00c6\u00f2U4\u00cd\u00d9\u00b7W\u00d8\u0005n\u00d7\u0098@\u0093\u00d7\u00e0\u00ed\u00c7\u0085\u009c@\u0017\u00b4\u00fc\u00f9\u008fl\u00983\u0007l\u0010%8\u00a2W@'\u00dcc\u00f1'\u00e7\u00f8LT9\u001f".length();
                        var14_11 = 40;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = DamageParticles.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00128\u00d7v\u00abbX\u00d0\u00bb\u001b\u00ffQ\u00f3vh#\u00b7\u00f1}\u00b9\u00ec\u00f2\u00ed\u00c0\u001f\u001d\u00179_T!m \u00af\u0089\u0011\u009e&6\u00fe\u001a\u00c8ec`\u00ed\u0006\u00ebQ\u0003S,\u0016\u00e5\u00b4\u00ec,\u00d9\u00c6:rd\u00fd\u00f5\u009b";
                            var17_10 = "\u00128\u00d7v\u00abbX\u00d0\u00bb\u001b\u00ffQ\u00f3vh#\u00b7\u00f1}\u00b9\u00ec\u00f2\u00ed\u00c0\u001f\u001d\u00179_T!m \u00af\u0089\u0011\u009e&6\u00fe\u001a\u00c8ec`\u00ed\u0006\u00ebQ\u0003S,\u0016\u00e5\u00b4\u00ec,\u00d9\u00c6:rd\u00fd\u00f5\u009b".length();
                            var14_11 = 32;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = DamageParticles.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                DamageParticles.c = var18_7;
                DamageParticles.d = new String[19];
                DamageParticles.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[7];
                var3_17 = 0;
                var4_18 = "\u00d7\u00c7\n\u008d<\u00b3\u00b5\u00c7\u00b9\u00ed\u008c\u00e6\u00fe\u0015\u00fc\u00d7m\u0004\u00de&u\u00bb\b\u0004\u00d3\u00d0\u00eb\u0090#\u00d8\u0011\n)\u0080\u00a9\u0015i\u0085\u00fc\u00e1";
                var5_19 = "\u00d7\u00c7\n\u008d<\u00b3\u00b5\u00c7\u00b9\u00ed\u008c\u00e6\u00fe\u0015\u00fc\u00d7m\u0004\u00de&u\u00bb\b\u0004\u00d3\u00d0\u00eb\u0090#\u00d8\u0011\n)\u0080\u00a9\u0015i\u0085\u00fc\u00e1".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\fR\u0085\u0015+\u000b-d\u00d9\u00f5 \rV\u00af\u00e9@";
                    var5_19 = "\fR\u0085\u0015+\u000b-d\u00d9\u00f5 \rV\u00af\u00e9@".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        DamageParticles.f = var6_16;
        DamageParticles.g = new Integer[7];
        var30_24 = new KProperty[4];
        2521517206758619551L ^ var20;
        3717776254915315257L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(DamageParticles.class, "color1", "getColor1()Ljava/awt/Color;", 0));
        3451782633651127747L ^ var20;
        4815119146195820202L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(DamageParticles.class, "color2", "getColor2()Ljava/awt/Color;", 0));
        2015311154086512292L ^ var20;
        6457159991511579996L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(DamageParticles.class, "size", "getSize()F", 0));
        629316331087401377L ^ var20;
        4234945654942987387L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(DamageParticles.class, "ticks", "getTicks()I", 0));
        DamageParticles.w = var30_24;
        DamageParticles.Y = new DamageParticles(var24_2);
        v16 = DamageParticles.Y;
        6044867641780437012L ^ var20;
        v17 = Color.GREEN;
        2102832517285219444L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "GREEN");
        2291541954481931034L ^ var20;
        DamageParticles.X = SettingFactory.F(v16, "heal-color", v17, null, null, 12, var28_4, null);
        v18 = DamageParticles.Y;
        5199467998917437051L ^ var20;
        v19 = Color.RED;
        9027007412722639546L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v19, "RED");
        9044507808181466979L ^ var20;
        DamageParticles.T = SettingFactory.F(v18, "damage-color", v19, null, null, 12, var28_4, null);
        6037662591704422523L ^ var20;
        1690208009191377590L ^ var20;
        DamageParticles.r = SettingFactory.g(DamageParticles.Y, "size", 0.5f, RangesKt.rangeTo(0.1f, 3.0f), null, null, 24, var26_3, null);
        8231394735294584017L ^ var20;
        2941566625076769338L ^ var20;
        7836582927820727383L ^ var20;
        1690208009191377590L ^ var20;
        DamageParticles.M = SettingFactory.o(DamageParticles.Y, "ticks", 35, new IntRange(5, 60), var22Fixall, null, null, 24, null);
        DamageParticles.v = new HashMap<K, V>();
        DamageParticles.z = new ArrayList<E>();
        1584854256950339109L ^ var20;
        DamageParticles.n = new DecimalFormat("#.#");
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x53A6;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/DamageParticles", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            DamageParticles.d[n11] = DamageParticles.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DamageParticles.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageParticles" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C01;
        if (g[n11] == null) {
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
                throw new RuntimeException("su/catlean/DamageParticles", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            DamageParticles.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = DamageParticles.b(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageParticles" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DamageParticles.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DamageParticles.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

