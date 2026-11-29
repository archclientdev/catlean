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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil98;
import su.catlean.CategoryRegistry;
import su.catlean.Comparator15;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;

public final class AutoShear
extends ModuleBase {
    @NotNull
    public static final AutoShear s;
    static final KProperty[] v;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final LambdaFn29 X;
    @NotNull
    private static final n w;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private AutoShear(int n10, int n11, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ b;
        long l11 = l10 ^ 0x10F5D60CC7D7L;
        super(l11, (String)((Object)AutoShear.b("w", (int)9077, (long)(0x67B6DA959EF3E54AL ^ l10))), CategoryRegistry.m(), null, 4, null);
    }

    private final EnumHolder134 M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x8F854A0C9E1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)I.k((short)n10, this, v[0], (short)n11, n12));
    }

    private final void m(EnumHolder134 uw2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3C7FB4EA37BDL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        I.P(this, n10, v[0], (short)n11, (Object)uw2, (short)n12);
    }

    private final int G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x683F9A0FD838L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n10, this, v[1], (short)n11, n12)).intValue();
    }

    private final void h(int n10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4ED0F16DD78AL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        X.P(this, n11, v[1], (short)n12, n10, (short)n13);
    }

    @Flow
    private final void S(PlayerUpdateEvent playerUpdateEvent) {
        block34: {
            Object object;
            Object object2;
            long l10;
            long l11;
            int n10;
            long l12;
            long l13;
            block33: {
                List list;
                block35: {
                    block32: {
                        boolean bl2;
                        block31: {
                            boolean bl3;
                            boolean bl4;
                            CallSite callSite;
                            long l14;
                            long l15;
                            block25: {
                                long l16 = l13 = b ^ 0x2EE30988B8C8L;
                                long l17 = l16 ^ 0x742CBEB1922DL;
                                l15 = l16 ^ 0x4C50A557DD7DL;
                                l12 = l16 ^ 0x59C92680EBD9L;
                                long l18 = l16 ^ 0x1595DF472A88L;
                                int n11 = (int)(l18 >>> 48);
                                int n12 = (int)(l18 << 16 >>> 32);
                                int n13 = (int)(l18 << 48 >>> 48);
                                long l19 = l16 ^ 0x758E0DC26F3DL;
                                l14 = l16 ^ 0x14EB701E83F4L;
                                long l20 = l16 ^ 0x6B2A8D9B72E0L;
                                long l21 = l16 ^ 0xF338427E3CL;
                                n10 = (int)(l21 >>> 56);
                                l11 = l21 << 8 >>> 8;
                                l10 = l16 ^ 0x3829DE2C3941L;
                                callSite = ReflectionInterop.a("A", (long)7843118356533529779L, (long)l13);
                                if (!w.z(this.G(l17), l20)) break block34;
                                Iterable iterable = Mc.i((char)n11, n12, (short)n13).getEntities();
                                Intrinsics.checkNotNullExpressionValue(iterable, (String)((Object)AutoShear.b("w", (int)17353, (long)(0x462D9064A4D6346FL ^ l13))));
                                object2 = iterable;
                                bl4 = false;
                                Iterable iterable2 = object2;
                                Collection collection = new ArrayList();
                                boolean bl5 = false;
                                for (Object t10 : iterable2) {
                                    int n14;
                                    block30: {
                                        block27: {
                                            block29: {
                                                Entity entity;
                                                block28: {
                                                    block26: {
                                                        entity = (Entity)t10;
                                                        boolean bl6 = false;
                                                        try {
                                                            try {
                                                                try {
                                                                    bl3 = entity instanceof SheepEntity;
                                                                    if (callSite != false) break block25;
                                                                    if (callSite != false) break block26;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                                }
                                                                if (!bl3) break block27;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                            }
                                                            n14 = ((SheepEntity)entity).isSheared();
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (callSite != false) break block28;
                                                            if (n14 != 0) break block27;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                        }
                                                        n14 = ((SheepEntity)entity).isBaby();
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (callSite != false) break block29;
                                                        if (n14 != 0) break block27;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                    }
                                                    double d10 = Mc.f(l19).getEyePos().distanceTo(((SheepEntity)entity).getEyePos()) - Mc.f(l19).getEntityInteractionRange();
                                                    n14 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                                }
                                            }
                                            try {
                                                if (callSite != false) break block30;
                                                if (n14 >= 0) break block27;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                            }
                                            n14 = 1;
                                            break block30;
                                        }
                                        n14 = 0;
                                    }
                                    if (n14 == 0) continue;
                                    collection.add(t10);
                                    if (callSite == false) continue;
                                    break;
                                }
                                object2 = (List)collection;
                                bl3 = false;
                            }
                            bl4 = bl3;
                            list = CollectionsKt.sortedWith(object2, new Comparator15());
                            object2 = ItemUtil.I.M(AutoShear::f, l15, this.M(l14));
                            try {
                                try {
                                    try {
                                        bl2 = list.isEmpty();
                                        if (callSite != false) break block31;
                                        if (bl2) break block32;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                    }
                                    object = object2;
                                    if (callSite != false) break block33;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                                }
                                bl2 = ((SearchInvResult)object).y();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837119521628035596L, (long)l13);
                            }
                        }
                        if (bl2) break block35;
                    }
                    return;
                }
                Object t10 = CollectionsKt.first(list);
                object = t10;
                Intrinsics.checkNotNullExpressionValue(t10, (String)((Object)AutoShear.b("w", (int)30338, (long)(0x45B749776D758127L ^ l13))));
            }
            Entity entity = (Entity)object;
            Vec3d vec3d = entity.getEyePos();
            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)AutoShear.b("w", (int)2659, (long)(0x7FD48255F88AFDC1L ^ l13))));
            Vec3d vec3d2 = vec3d;
            InputManager.Z.l(l12, new LambdaFn23(Rotation.g.Q((byte)n10, l11, vec3d2), l10, 0, () -> AutoShear.v((SearchInvResult)object2, entity), WatermarkWidget, null));
        }
    }

    private static final boolean f(ItemStack itemStack) {
        long l10 = b ^ 0x172A07E4BC64L;
        Intrinsics.checkNotNullParameter(itemStack, (String)((Object)AutoShear.b("w", (int)17960, (long)(0x5A00DDA8C91AB52AL ^ l10))));
        return itemStack.getItem() instanceof ShearsItem;
    }

    private static final Unit S(Entity entity) {
        long l10;
        long l11 = l10 = b ^ 0x237DD27CC22L;
        long l12 = l11 ^ 0x37EE3DC57677L;
        long l13 = l11 ^ 0x595AD96D1BD7L;
        Mc.r(l12).interactEntity((PlayerEntity)Mc.f(l13), entity, Hand.MAIN_HAND);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        return Unit.INSTANCE;
    }

    private static final Unit v(SearchInvResult s12, Entity entity) {
        long l10;
        long l11 = l10 = b ^ 0x33A0EC8F662EL;
        long l12 = l11 ^ 0x9A895195D12L;
        long l13 = l11 ^ 0x25D6B3DA5B89L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 56);
        int n12 = (int)(l13 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n10, (byte)n11, n12, s.M(l12), () -> AutoShear.S(entity));
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoShear.b = KeyCombiner.a(692240143983412113L, 8519202548738344432L, MethodHandles.lookup().lookupClass()).a(181890461613163L);
                        EnumHolder135 = var20 = AutoShear.b ^ 2056407395457L;
                        var22Fixall = EnumHolder135 ^ 74712802023192L;
                        Proxy = EnumHolder135 ^ 79116341440554L;
                        var24_2 = (int)(Proxy >>> 32);
                        var25_3 = (int)(Proxy << 32 >>> 40);
                        var26_4 = (int)(Proxy << 56 >>> 56);
                        var27_5 = EnumHolder135 ^ 95354494262829L;
                        ShaderManager = EnumHolder135 ^ 134076975974426L;
                        var29_6 = (int)(ShaderManager >>> 48);
                        var30_7 = (int)(ShaderManager << 16 >>> 32);
                        var31_8 = (int)(ShaderManager << 48 >>> 48);
                        AutoShear.e = new HashMap<K, V>(13);
                        var11_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_10 = 1; var12_10 < 8; ++var12_10) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_10] = (byte)(var20 << var12_10 * 8 >>> 56);
                        }
                        var11_9.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_11 = new String[11];
                        var16_12 = 0;
                        var15_13 = "\u00ecW\r\u00f0\u00b0\u001b&7\u00a1\u00fb\u0093\u00f9M\u00c1\u00bc\"\u00e6*\u00cbQB\u00c3\u00e0\u00b4\u00c9~v\u0080]\u00fc{\u00eb\u000e\u00f4\\\u0084y\u001bB\u00c6?#\u0086\u00ec&\u00ac\u00dd\u00ef\u00911\u0006\u00c87:R\u00f68\u00fe\u00a8\u00ca\u0098\u00a5\u00b0X\u00f9\u00e0\u00c7\u00b5\u0090\u00cfL8\\\u00e5\u0088'\u00b9T\u00cb\u000eG\u00b0\u00ca\u00f0\u001f\u0001\u000eT\u000e\t\u00c8\u00dd\u00c1/ElytraSwap\u00e5\u00cd=a\u00b3\u00d4\u00cdU\u00cc\u0096<\u00de\u0087\u0081<\u0012m\u0018y4\u00b5t>p\u00adAL\u00ff\u0006@\u00bc\u001cE+r\u00cf\u00d7\fH.\u00c4\u0084\u00108,i\t\"\u00d0\u00fa>\u0005\u00e3]\u008d~\u0092\u00d8\u00aa j\u00feC\u0094\u009aZ&\u00dcy\u0088\u008e\u00af\u00a4\u00ebd\u009d\u00b8\u00075\u00af\u00a4\u00ce5\u00b8-WatermarkWidget\u00a2\u00d2\u0016\u0090\u00fd\u00ea(\u0000\f\u00a0kX\u00b5\u00b6\u00d8-t\u00fa\u00f4\u00d6\u0080\nn\u00af.\u008f\u00dc\u00cc\u0015\u0013\"\u00ae\u00dc\u0097y\u00f1l\u00a9\u00d3x\u00fd\u00a4\u00bf\u0087J\u00d5> `>g\u00fd\f\u0094\u00bfR\u00d2\u00ab\u0015\u0018\u00aa\u00b2K\u0003\u00c6dI:\u00e8\u00a9<p|e\u00d7\u0014\u008b73.\u0018B\u000f\u00b2/\u00c0\u00d1\u00dd\u0017?\u009bm\u00d9\u00d9\u00da\u0000\u0085D\u00e2\u009b\u00e7\u00a2\u00f1\t\u00bc\u0010u\f\u0002F\u000e\u00b3\u0019\u000e\u0094\u008f~\u00f7\u00c9\u001d,\u0092";
                        var17_14 = "\u00ecW\r\u00f0\u00b0\u001b&7\u00a1\u00fb\u0093\u00f9M\u00c1\u00bc\"\u00e6*\u00cbQB\u00c3\u00e0\u00b4\u00c9~v\u0080]\u00fc{\u00eb\u000e\u00f4\\\u0084y\u001bB\u00c6?#\u0086\u00ec&\u00ac\u00dd\u00ef\u00911\u0006\u00c87:R\u00f68\u00fe\u00a8\u00ca\u0098\u00a5\u00b0X\u00f9\u00e0\u00c7\u00b5\u0090\u00cfL8\\\u00e5\u0088'\u00b9T\u00cb\u000eG\u00b0\u00ca\u00f0\u001f\u0001\u000eT\u000e\t\u00c8\u00dd\u00c1/ElytraSwap\u00e5\u00cd=a\u00b3\u00d4\u00cdU\u00cc\u0096<\u00de\u0087\u0081<\u0012m\u0018y4\u00b5t>p\u00adAL\u00ff\u0006@\u00bc\u001cE+r\u00cf\u00d7\fH.\u00c4\u0084\u00108,i\t\"\u00d0\u00fa>\u0005\u00e3]\u008d~\u0092\u00d8\u00aa j\u00feC\u0094\u009aZ&\u00dcy\u0088\u008e\u00af\u00a4\u00ebd\u009d\u00b8\u00075\u00af\u00a4\u00ce5\u00b8-WatermarkWidget\u00a2\u00d2\u0016\u0090\u00fd\u00ea(\u0000\f\u00a0kX\u00b5\u00b6\u00d8-t\u00fa\u00f4\u00d6\u0080\nn\u00af.\u008f\u00dc\u00cc\u0015\u0013\"\u00ae\u00dc\u0097y\u00f1l\u00a9\u00d3x\u00fd\u00a4\u00bf\u0087J\u00d5> `>g\u00fd\f\u0094\u00bfR\u00d2\u00ab\u0015\u0018\u00aa\u00b2K\u0003\u00c6dI:\u00e8\u00a9<p|e\u00d7\u0014\u008b73.\u0018B\u000f\u00b2/\u00c0\u00d1\u00dd\u0017?\u009bm\u00d9\u00d9\u00da\u0000\u0085D\u00e2\u009b\u00e7\u00a2\u00f1\t\u00bc\u0010u\f\u0002F\u000e\u00b3\u0019\u000e\u0094\u008f~\u00f7\u00c9\u001d,\u0092".length();
                        var14_15 = 56;
                        var13_16 = -1;
lbl33:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_16;
                            ReflectionUtil157 = var15_13.substring(EnumHolder137, EnumHolder137 + var14_15);
                            RenderUtil08 = -1;
                            break block13;
                            break;
                        }
lbl38:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = AutoShear.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            var15_13 = "\u00f0\u0083Q\t\u00ec)\u0095\u0098n\u00b9\u00c2\u0010\u00a8\u0081'\b\u0010G\u00b1\u00ae\u00b3\u0083\u001d\u00b5Pw\u00dd\u0013\nbD\u00bco";
                            var17_14 = "\u00f0\u0083Q\t\u00ec)\u0095\u0098n\u00b9\u00c2\u0010\u00a8\u0081'\b\u0010G\u00b1\u00ae\u00b3\u0083\u001d\u00b5Pw\u00dd\u0013\nbD\u00bco".length();
                            var14_15 = 16;
                            var13_16 = -1;
lbl47:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_16;
                                ReflectionUtil157 = var15_13.substring(ItemUtil10, ItemUtil10 + var14_15);
                                RenderUtil08 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl52:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = AutoShear.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_17 = var11_9.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl64:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoShear.c = var18_11;
                AutoShear.d = new String[11];
                var1_18 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var2_19 = 1; var2_19 < 8; ++var2_19) {
                    v12 = v12;
                    v12[var2_19] = (byte)(var20 << var2_19 * 8 >>> 56);
                }
                var1_18.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var0_20 = new long[3];
                var4_21 = 0;
                var5_22 = "\u00c8\u00a1>\u00adhY\u00e3z\u00ee\u00f6\"a\u00c7\u00b3~AA\"\u00d4\u0013\u00d77\u0093\u00c6";
                var6_23 = "\u00c8\u00a1>\u00adhY\u00e3z\u00ee\u00f6\"a\u00c7\u00b3~AA\"\u00d4\u0013\u00d77\u0093\u00c6".length();
                var3_24 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    var0_20[v13] = ((long)var10_27[0] & 255L) << 56 | ((long)var10_27[1] & 255L) << 48 | ((long)var10_27[WatermarkWidget] & 255L) << 40 | ((long)var10_27[3] & 255L) << 32 | ((long)var10_27[4] & 255L) << 24 | ((long)var10_27[5] & 255L) << 16 | ((long)var10_27[6] & 255L) << 8 | (long)var10_27[7] & 255L;
                    if (var3_24 < var6_23) ** continue;
                    break block16;
                    break;
                }
            }
            var7_25 = var5_22.substring(var3_24, var3_24 += 8).getBytes("ISO-8859-1");
            v13 = var4_21++;
            var8_26 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
            var10_27 = var1_18.doFinal(new byte[]{(byte)(var8_26 >>> 56), (byte)(var8_26 >>> 48), (byte)(var8_26 >>> 40), (byte)(var8_26 >>> 32), (byte)(var8_26 >>> 24), (byte)(var8_26 >>> 16), (byte)(var8_26 >>> 8), (byte)var8_26});
            ** while (true)
        }
        var32_28 = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoShear.class, (String)AutoShear.b("w", (int)4758, (long)(6909741920826290558L ^ var20)), (String)AutoShear.b("w", (int)18746, (long)(1665747132287920852L ^ var20)), 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoShear.class, (String)AutoShear.b("w", (int)29722, (long)(8771147559774590967L ^ var20)), (String)AutoShear.b("w", (int)21605, (long)(1122218630881032076L ^ var20)), 0))};
        AutoShear.v = var32_28;
        AutoShear.s = new AutoShear(var24_2, var25_3, (byte)var26_4);
        AutoShear.I = SettingFactory.M((ModuleApi)AutoShear.s, (String)AutoShear.b("w", (int)20861, (long)(5207064234380210843L ^ var20)), EnumHolder134.SILENT_FULL, null, null, (int)var0_20[0], null, var27_5);
        AutoShear.X = SettingFactory.o(AutoShear.s, (String)AutoShear.b("w", (int)9795, (long)(1530844349831136679L ^ var20)), 0, new IntRange(0, (int)var0_20[WatermarkWidget]), var22Fixall, null, null, (int)var0_20[1], null);
        AutoShear.w = new ReflectionUtil98((char)var29_6, var30_7, (char)var31_8);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1A90;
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
                throw new RuntimeException("su/catlean/AutoShear", exception);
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
            AutoShear.d[n11] = AutoShear.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoShear.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoShear" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoShear.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

