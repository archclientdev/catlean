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
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.ReflectionUtil41;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.LambdaFn39;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn42;

public final class ActionRecorder
extends ModuleBase {
    @NotNull
    public static final ActionRecorder l;
    static final KProperty[] X;
    @NotNull
    private static final LambdaFn39 c;
    @NotNull
    private static final LambdaFn39 O;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final Map K;
    private static boolean u;
    private static boolean V;
    private static int x;
    private static boolean Q;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;

    private ActionRecorder(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x47C5AE54B803L;
        long cfr_ignored_0 = 0x54FD6947A3803AFFL ^ l11;
        super(l12, "action-recorder", CategoryRegistry.e(), null, 4, null);
    }

    private final LambdaFn42 s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x59936AC589ABL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)c.k((short)n10, this, X[0], (short)n11, n12);
    }

    private final LambdaFn42 c(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x52A87FC66FA9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)O.k((short)n10, this, X[1], (short)n11, n12);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x15E844CF660L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, X[WatermarkWidget], (short)n11, n12);
    }

    @Flow
    private final void F(TickEvent tickEvent) {
        block23: {
            long l10;
            block28: {
                ReflectionUtil41 e52;
                int n10;
                int n11;
                int n12;
                long l11;
                block29: {
                    boolean bl2;
                    block27: {
                        int n13;
                        block26: {
                            block24: {
                                block25: {
                                    block22: {
                                        block20: {
                                            block21: {
                                                block18: {
                                                    block19: {
                                                        long l12;
                                                        long l13 = l12 = b ^ 0xCF212116CECL;
                                                        l11 = l13 ^ 0x65BD126419CEL;
                                                        l10 = l13 ^ 0x41024E86F09FL;
                                                        long l14 = l13 ^ 0x472F9899691DL;
                                                        n12 = (int)(l14 >>> 48);
                                                        n11 = (int)(l14 << 16 >>> 48);
                                                        n10 = (int)(l14 << 32 >>> 32);
                                                        long l15 = l13 ^ 0x15D523A590E9L;
                                                        bl2 = false;
                                                        try {
                                                            n13 = this.O(l15);
                                                            if (bl2) break block18;
                                                            if (n13 != 0) break block19;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        return;
                                                    }
                                                    n13 = u;
                                                }
                                                try {
                                                    if (bl2) break block20;
                                                    if (n13 == 0) break block21;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                K.put(x, new ReflectionUtil41(Mc.f(l11).getYaw(), Mc.f(l11).getPitch(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.forwardKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.backKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.leftKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.rightKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.sneakKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.useKey.isPressed(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.attackKey.isPressed()));
                                                int n14 = x;
                                                x = n14 + 1;
                                            }
                                            n13 = V;
                                        }
                                        try {
                                            if (bl2) break block22;
                                            if (n13 == 0) break block23;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n13 = x;
                                    }
                                    try {
                                        try {
                                            if (bl2) break block24;
                                            if (n13 < K.size()) break block25;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        Q = true;
                                        x = K.size();
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                n13 = x;
                            }
                            try {
                                try {
                                    if (bl2) break block26;
                                    if (n13 >= 0) break block27;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                Q = false;
                                n13 = 0;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        x = n13;
                    }
                    e52 = (ReflectionUtil41)K.get(x);
                    try {
                        try {
                            if (bl2) break block28;
                            if (e52 != null) break block29;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        this.V(l10);
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Mc.f(l11).rotate(e52.T(), false, e52.n(), false);
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.forwardKey.setPressed(e52.e());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.backKey.setPressed(e52.l());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.leftKey.setPressed(e52.z());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.rightKey.setPressed(e52.E());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.sneakKey.setPressed(e52.M());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey.setPressed(e52.H());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.useKey.setPressed(e52.S());
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.attackKey.setPressed(e52.K());
            }
            this.V(l10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void V(long var1Fixall) {
        block16: {
            block17: {
                block13: {
                    block18: {
                        block14: {
                            block15: {
                                var3_2 = (var1Fixall = ActionRecorder.b ^ var1Fixall) ^ 113013728145382L;
                                var5_3 = 0;
                                try {
                                    try {
                                        try {
                                            EnumHolder135 = this.S(var3_2);
                                            if (var5_3 != 0) break block13;
                                            if (EnumHolder135 != 0) {
                                            }
                                            ** GOTO lbl46
                                        }
                                        catch (NumberFormatException Proxy) {
                                            throw new NumberFormatException();
                                        }
                                        ShaderManager = ActionRecorder.Q;
                                        if (var5_3 != 0) break block14;
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw new NumberFormatException();
                                    }
                                    if (ShaderManager == 0) break block15;
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var6_4 = ActionRecorder.x;
                                ActionRecorder.x = var6_4 + -1;
                                EnumHolder136 = var6_4;
                                break block18;
                            }
                            ShaderManager = ActionRecorder.x;
                        }
                        var6_4 = ShaderManager;
                        ActionRecorder.x = var6_4 + 1;
                        EnumHolder136 = var6_4;
                    }
                    try {
                        EnumHolder135 = var5_3;
                        if (var1Fixall < 0L) break block13;
                        if (EnumHolder135 == 0) break block16;
lbl46:
                        // WatermarkWidget sources

                        EnumHolder135 = ActionRecorder.x;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                }
                var6_4 = EnumHolder135;
                try {
                    try {
                        ActionRecorder.x = var6_4 + 1;
                        ReflectionUtil157 = ActionRecorder.Q;
                        if (var5_3 != 0) break block17;
                        if (!ReflectionUtil157) break block16;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                    ActionRecorder.x = 0;
                    ReflectionUtil157 = false;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            ActionRecorder.Q = ReflectionUtil157;
        }
    }

    private static final Unit A() {
        block10: {
            boolean bl2;
            block9: {
                boolean bl3;
                boolean bl4;
                block7: {
                    block8: {
                        long l10 = b ^ 0x536EDC0415A2L;
                        bl4 = true;
                        try {
                            bl3 = u;
                            if (!bl4) break block7;
                            if (bl3) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl3 = true;
                        break block7;
                    }
                    bl3 = false;
                }
                try {
                    try {
                        bl2 = u = bl3;
                        if (!bl4) break block9;
                        if (bl2) {
                        }
                        break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            x = bl2 ? 1 : 0;
        }
        return Unit.INSTANCE;
    }

    private static final boolean m() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0xD6BFA978BE3L;
                boolean bl3 = true;
                try {
                    bl2 = V;
                    if (!bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final Unit h() {
        block10: {
            boolean bl2;
            block9: {
                boolean bl3;
                boolean bl4;
                block7: {
                    block8: {
                        long l10 = b ^ 0x330BB22BA0C3L;
                        bl4 = true;
                        try {
                            bl3 = V;
                            if (!bl4) break block7;
                            if (bl3) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl3 = true;
                        break block7;
                    }
                    bl3 = false;
                }
                try {
                    try {
                        bl2 = V = bl3;
                        if (!bl4) break block9;
                        if (bl2) {
                        }
                        break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            x = bl2 ? 1 : 0;
        }
        return Unit.INSTANCE;
    }

    private static final boolean w() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x3B7B043FEE7EL;
                boolean bl3 = false;
                try {
                    bl2 = u;
                    if (bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ActionRecorder.b = KeyCombiner.a(-2451513601553088346L, 8663871776803859794L, MethodHandles.lookup().lookupClass()).a(168828126161995L);
                    EnumHolder135 = var16 = ActionRecorder.b ^ 3363897043644L;
                    var18Fixall = EnumHolder135 ^ 92876311084340L;
                    Proxy = EnumHolder135 ^ 19882237807043L;
                    var20_2 = Proxy >>> 8;
                    var22_3 = (int)(Proxy << 56 >>> 56);
                    ShaderManager = EnumHolder135 ^ 64121999904042L;
                    var23_4 = (int)(ShaderManager >>> 56);
                    var24_5 = (int)(ShaderManager << 8 >>> 32);
                    var25_6 = (int)(ShaderManager << 40 >>> 40);
                    ActionRecorder.f = new HashMap<K, V>(13);
                    var7_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Internal36 = SecretKeyFactory.getInstance("DES");
                    ReflectionUtil156 = new byte[8];
                    EnumHolder136 = ReflectionUtil156;
                    ReflectionUtil156[0] = (byte)(var16 >>> 56);
                    for (var8_8 = 1; var8_8 < 8; ++var8_8) {
                        EnumHolder136 = EnumHolder136;
                        EnumHolder136[var8_8] = (byte)(var16 << var8_8 * 8 >>> 56);
                    }
                    var7_7.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                    var14_9 = new String[10];
                    var12_10 = 0;
                    var11_11 = "|\u00f7\u0092\u00c3\u00d6\u0094\u00ac;\u001a\u00efFR\u0013\u00dd\u00f0\u00a7V\u000e\u00d7\u009d\u001d\u00fc=\u00a29\u0007\u00b0a\u001c\u0098\u00af] \u00f7w\u0084\u00c6\u00a0m\u0004-\u00bc]\u009e\u001b\u00d0\u00ed\u0085\u00f0\u00f1\u00ce\u0019\u008f\u0011\u00c5\u00ab\u0085\u0086j?\u0010w\u0080J\u00b3\u0010\u00d5y\u00bdx\u0083\u007f\u00a2\u0011\u0012gI6\u00bcZf\u00f0(\u0098w]F\u0006\u00d8\u00f4VA\u008f\u00f5(]\u00f7\u008f<WI[cP(\u0001\u00ccj\u001dA\u00b6;\u00e2\u00aa\u00be\u0001\u001b2\u00d6Bi\u00ae\u008dH\u0096`\u00b6\u000fl]4\u001d@<x\u0004\u0089P\u00dc\n#\b\u0086Fxy\u0017\u00bd\u0082\u0095\u00f5\u009f@\u0088\u00e4\u00d7\u00bf\u00b9\u00fe?\u00c2\u0013l\u00c4\u008dI\u00d6\u00f6\u00c8\u00d3\u00e4\u0092\u0087\u0006\u00f7*\u008f\u008aQ\u00eb\u0084\\?x~\u00dd_7\u00e4Zz\u0016\u009c\u00e0\u008d%0\u008b\u009aD{\u00ee\u0080\u0015\u0080.\u00ba\u0097S\u00eeT\u00d2<=\u0081\u00bbJ;\u0015h\u008b\u00e3iTbP@\u00bd%\u00b4\u0092\u0002\u008a\u0081\u0088{\u001bs|x#5-\u00a4\u008f \u00a3\u001d\u009b\u00d1h\u00d2\u00bf\u00ef\u00ff\u0017\u009a.\u0013\u00c0\u0010\u00c4\u001f\u00fc\u00ac@\u00a03\u0010.\u00c6\u00e2\u00c14\u00d5\u007f\u00ef' \u0089 \u008fh\u00e0\u00d1\u0013\u00a4\u00a1\u00c8_\u00b9\u0089\u00d3H\u00b2\u0085Hh\u00ac4\u00c3M8\u00d6\u00fb\u00f1\u0086\u00ccD\u0087o";
                    var13_12 = "|\u00f7\u0092\u00c3\u00d6\u0094\u00ac;\u001a\u00efFR\u0013\u00dd\u00f0\u00a7V\u000e\u00d7\u009d\u001d\u00fc=\u00a29\u0007\u00b0a\u001c\u0098\u00af] \u00f7w\u0084\u00c6\u00a0m\u0004-\u00bc]\u009e\u001b\u00d0\u00ed\u0085\u00f0\u00f1\u00ce\u0019\u008f\u0011\u00c5\u00ab\u0085\u0086j?\u0010w\u0080J\u00b3\u0010\u00d5y\u00bdx\u0083\u007f\u00a2\u0011\u0012gI6\u00bcZf\u00f0(\u0098w]F\u0006\u00d8\u00f4VA\u008f\u00f5(]\u00f7\u008f<WI[cP(\u0001\u00ccj\u001dA\u00b6;\u00e2\u00aa\u00be\u0001\u001b2\u00d6Bi\u00ae\u008dH\u0096`\u00b6\u000fl]4\u001d@<x\u0004\u0089P\u00dc\n#\b\u0086Fxy\u0017\u00bd\u0082\u0095\u00f5\u009f@\u0088\u00e4\u00d7\u00bf\u00b9\u00fe?\u00c2\u0013l\u00c4\u008dI\u00d6\u00f6\u00c8\u00d3\u00e4\u0092\u0087\u0006\u00f7*\u008f\u008aQ\u00eb\u0084\\?x~\u00dd_7\u00e4Zz\u0016\u009c\u00e0\u008d%0\u008b\u009aD{\u00ee\u0080\u0015\u0080.\u00ba\u0097S\u00eeT\u00d2<=\u0081\u00bbJ;\u0015h\u008b\u00e3iTbP@\u00bd%\u00b4\u0092\u0002\u008a\u0081\u0088{\u001bs|x#5-\u00a4\u008f \u00a3\u001d\u009b\u00d1h\u00d2\u00bf\u00ef\u00ff\u0017\u009a.\u0013\u00c0\u0010\u00c4\u001f\u00fc\u00ac@\u00a03\u0010.\u00c6\u00e2\u00c14\u00d5\u007f\u00ef' \u0089 \u008fh\u00e0\u00d1\u0013\u00a4\u00a1\u00c8_\u00b9\u0089\u00d3H\u00b2\u0085Hh\u00ac4\u00c3M8\u00d6\u00fb\u00f1\u0086\u00ccD\u0087o".length();
                    var10_13 = 32;
                    var9_14 = -1;
lbl31:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var9_14;
                        ReflectionUtil157 = var11_11.substring(EnumHolder137, EnumHolder137 + var10_13);
                        RenderUtil08 = -1;
                        break block12;
                        break;
                    }
lbl36:
                    // 1 sources

                    while (true) {
                        var14_9[var12_10++] = ActionRecorder.b(var15_15).intern();
                        if ((var9_14 += var10_13) < var13_12) {
                            var10_13 = var11_11.charAt(var9_14);
                            ** continue;
                        }
                        var11_11 = "\u00d6\u00b5\u00f6\u00b0\u000f\u00e6a\u0094{eE`7\u00f01\u00b3\u00d1\u008fUy/\u00b0H\u008c\u00b6+\u0097}\u0003%\u00bar ,<Z8\u00b8Jlv\bJ\u00c7\u00db9>J\u0001Zp\u00e1D\u00ea\u00ba\u008f\u00f1\u000e\u000e\u00d2\u00f5\u00a5k\u009e\u001e";
                        var13_12 = "\u00d6\u00b5\u00f6\u00b0\u000f\u00e6a\u0094{eE`7\u00f01\u00b3\u00d1\u008fUy/\u00b0H\u008c\u00b6+\u0097}\u0003%\u00bar ,<Z8\u00b8Jlv\bJ\u00c7\u00db9>J\u0001Zp\u00e1D\u00ea\u00ba\u008f\u00f1\u000e\u000e\u00d2\u00f5\u00a5k\u009e\u001e".length();
                        var10_13 = 32;
                        var9_14 = -1;
lbl45:
                        // WatermarkWidget sources

                        while (true) {
                            ItemUtil10 = ++var9_14;
                            ReflectionUtil157 = var11_11.substring(ItemUtil10, ItemUtil10 + var10_13);
                            RenderUtil08 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl50:
                    // 1 sources

                    while (true) {
                        var14_9[var12_10++] = ActionRecorder.b(var15_15).intern();
                        if ((var9_14 += var10_13) < var13_12) {
                            var10_13 = var11_11.charAt(var9_14);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_15 = var7_7.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                switch (RenderUtil08) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl62:
                    // 1 sources

                    ** continue;
                }
            }
            ActionRecorder.d = var14_9;
            ActionRecorder.e = new String[10];
            var2_16 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var16 >>> 56);
            for (var3_17 = 1; var3_17 < 8; ++var3_17) {
                v12 = v12;
                v12[var3_17] = (byte)(var16 << var3_17 * 8 >>> 56);
            }
            break block14;
lbl76:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_16.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var4_19 = -2383208760292140919L;
        var6_20 = var2_16.doFinal(new byte[]{(byte)(var4_19 >>> 56), (byte)(var4_19 >>> 48), (byte)(var4_19 >>> 40), (byte)(var4_19 >>> 32), (byte)(var4_19 >>> 24), (byte)(var4_19 >>> 16), (byte)(var4_19 >>> 8), (byte)var4_19});
        ** while (true)
        var0_18 = ((long)var6_20[0] & 255L) << 56 | ((long)var6_20[1] & 255L) << 48 | ((long)var6_20[WatermarkWidget] & 255L) << 40 | ((long)var6_20[3] & 255L) << 32 | ((long)var6_20[4] & 255L) << 24 | ((long)var6_20[5] & 255L) << 16 | ((long)var6_20[6] & 255L) << 8 | (long)var6_20[7] & 255L;
        var26_21 = new KProperty[3];
        134405598309246295L ^ var16;
        766500932891280516L ^ var16;
        var26_21[0] = Reflection.property1(new PropertyReference1Impl(ActionRecorder.class, "recordButton", "getRecordButton()Lsu/catlean/LambdaFn42;", 0));
        1706930247626307907L ^ var16;
        4291538130032803949L ^ var16;
        var26_21[1] = Reflection.property1(new PropertyReference1Impl(ActionRecorder.class, "button", "getButton()Lsu/catlean/LambdaFn42;", 0));
        7186790860958457400L ^ var16;
        7407668475318034367L ^ var16;
        var26_21[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ActionRecorder.class, "rewindOnDone", "getRewindOnDone()Z", 0));
        ActionRecorder.X = var26_21;
        ActionRecorder.l = new ActionRecorder(var20_2, (byte)var22_3);
        5341672909371190500L ^ var16;
        ActionRecorder.c = SettingFactory.w(ActionRecorder.l, "record-/-stop", (byte)var23_4, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A(), ()Lkotlin/Unit;)(), null, var24_5, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), 4, var25_6, null);
        767223967483211208L ^ var16;
        ActionRecorder.O = SettingFactory.w(ActionRecorder.l, "play-/-stop", (byte)var23_4, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Lkotlin/Unit;)(), null, var24_5, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), 4, var25_6, null);
        288894844409433012L ^ var16;
        ActionRecorder.W = SettingFactory.R(ActionRecorder.l, "rewind-HighJump-done", false, null, null, (int)var0_18, var18Fixall, null);
        ActionRecorder.K = new LinkedHashMap<K, V>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5DA0;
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
                throw new RuntimeException("su/catlean/ActionRecorder", exception);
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
            ActionRecorder.e[n11] = ActionRecorder.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ActionRecorder.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ActionRecorder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ActionRecorder.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

