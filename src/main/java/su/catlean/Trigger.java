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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EntityUtil23;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class Trigger
extends ModuleBase {
    @NotNull
    public static final Trigger S;
    static final /* synthetic */ KProperty[] l;
    @NotNull
    private static final LambdaFn33 d;
    @NotNull
    private static final LambdaFn29 i;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final BooleanSetting K;
    private static int M;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] k;
    private static final Map n;

    private Trigger(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x5BE16C36C4D9L;
        long cfr_ignored_0 = 0x641F7DBDB5911E70L ^ l11;
        super(l12, "trigger", CategoryRegistry.w(), null, 4, null);
    }

    private final float v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x77587C92F0FDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, l[0], (short)n11, n12)).floatValue();
    }

    private final int A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5A419B4E6635L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n10, this, l[1], (short)n11, n12)).intValue();
    }

    private final boolean e(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x38434524B6D1L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n11, this, l[WatermarkWidget], (short)n12, n13);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5FC715E69FE5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, l[3], (short)n11, n12);
    }

    private final boolean W(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x3DBD45247C24L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, l[4], (short)n11, n12);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3228F84E67D3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n10, this, l[5], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void Q(PlayerUpdateEvent var1Fixall) {
        block55: {
            block52: {
                block53: {
                    block54: {
                        block50: {
                            block51: {
                                block49: {
                                    block48: {
                                        block47: {
                                            block46: {
                                                block44: {
                                                    block45: {
                                                        block42: {
                                                            block43: {
                                                                EnumHolder135 = var2_2 = Trigger.b ^ 11559051278639L;
                                                                var4_3 = EnumHolder135 ^ 114024770786327L;
                                                                Proxy = EnumHolder135 ^ 206782823715L;
                                                                var6_4 = (int)(Proxy >>> 48);
                                                                var7_5 = (int)(Proxy << 16 >>> 48);
                                                                var8_6 = (int)(Proxy << 32 >>> 32);
                                                                var9_7 = EnumHolder135 ^ 113346453738427L;
                                                                var11_8 = EnumHolder135 ^ 10593062157851L;
                                                                ShaderManager = EnumHolder135 ^ 76433470907240L;
                                                                var13_9 = (int)(ShaderManager >>> 48);
                                                                var14_10 = (int)(ShaderManager << 16 >>> 48);
                                                                var15_11 = (int)(ShaderManager << 32 >>> 32);
                                                                var16_12 = EnumHolder135 ^ 87046580419343L;
                                                                Internal36 = EnumHolder135 ^ 95255983162518L;
                                                                var18_13 = (int)(Internal36 >>> 32);
                                                                var19_14 = (int)(Internal36 << 32 >>> 48);
                                                                var20_15 = (int)(Internal36 << 48 >>> 48);
                                                                var21_16 = EnumHolder135 ^ 107971105107399L;
                                                                ReflectionUtil156 = EnumHolder135 ^ 6382945810390L;
                                                                var23_17 = ReflectionUtil156 >>> 16;
                                                                var25_18 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                var26_19 = EnumHolder135 ^ 2494115102142L;
                                                                EnumHolder136 = EnumHolder135 ^ 21432671771590L;
                                                                var28_20 = (int)(EnumHolder136 >>> 48);
                                                                var29_21 = EnumHolder136 << 16 >>> 16;
                                                                var31_22 = EnumHolder135 ^ 11388514577441L;
                                                                var33_23 = "cIuiab";
                                                                try {
                                                                    try {
                                                                        try {
                                                                            EnumHolder137 = this.e((char)var6_4, (char)var7_5, var8_6);
                                                                            if (var33_23 == null) break block42;
                                                                            if (!EnumHolder137) break block43;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        EnumHolder137 = Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.attackKey.isPressed();
                                                                        if (var33_23 == null) break block42;
                                                                    }
                                                                    catch (NumberFormatException RenderUtil08) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (EnumHolder137) break block43;
                                                                }
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                return;
                                                            }
                                                            EnumHolder137 = Mc.f(var9_7).isUsingItem();
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var33_23 == null) break block44;
                                                                    if (!EnumHolder137) break block45;
                                                                }
                                                                catch (NumberFormatException v10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder137 = this.Y(var31_22);
                                                                if (var33_23 == null) break block44;
                                                            }
                                                            catch (NumberFormatException v11) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!EnumHolder137) break block45;
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                        return;
                                                    }
                                                    EnumHolder137 = Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.jumpKey.isPressed();
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            if (var33_23 == null) break block46;
                                                            if (EnumHolder137) break block47;
                                                        }
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v14 = Mc.f(var9_7);
                                                        if (var33_23 == null) break block48;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder137 = v14.isOnGround();
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (!EnumHolder137 || !this.j(var4_3)) ** GOTO lbl129
                                                }
                                                catch (NumberFormatException v17) {
                                                    throw new NumberFormatException();
                                                }
                                                Mc.f(var9_7).jump();
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        5574502910659638002L ^ var2_2;
                                        v14 = MovementEngine.Y(MovementEngine.v, Mc.f(var9_7).getYaw(), Mc.f(var9_7).getPitch(), var26_19, this.v(var16_12), this.W(var23_17, (char)var25_18), false, 16, null);
                                    }
                                    var34_24 = v14;
                                    try {
                                        v19 = var34_24;
                                        if (var33_23 == null) break block49;
                                        if (v19 != null) {
                                        }
                                        ** GOTO lbl215
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new NumberFormatException();
                                    }
                                    v19 = var34_24;
                                }
                                try {
                                    try {
                                        try {
                                            v21 = v19 instanceof PlayerEntity;
                                            if (var33_23 == null) break block50;
                                            if (v21 == 0) break block51;
                                        }
                                        catch (NumberFormatException v22) {
                                            throw new NumberFormatException();
                                        }
                                        v23 = (int)EntityUtil27.F(var18_13, (short)var19_14, (PlayerEntity)var34_24, var20_15);
                                        if (var33_23 == null) break block52;
                                    }
                                    catch (NumberFormatException v24) {
                                        throw new NumberFormatException();
                                    }
                                    if (v23 == 0) {
                                    }
                                    ** GOTO lbl215
                                }
                                catch (NumberFormatException v25) {
                                    throw new NumberFormatException();
                                }
                            }
                            v21 = Trigger.M;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (var33_23 == null) break block53;
                                        if (v21 < this.A(var21_16)) break block54;
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                    v21 = (int)EntityUtil23.V.x((char)var28_20, var29_21);
                                    if (var33_23 == null) break block53;
                                }
                                catch (NumberFormatException v27) {
                                    throw new NumberFormatException();
                                }
                                if (v21 == 0) break block54;
                            }
                            catch (NumberFormatException v28) {
                                throw new NumberFormatException();
                            }
                            Mc.r(var11_8).attackEntity((PlayerEntity)Mc.f(var9_7), (Entity)var34_24);
                            Mc.f(var9_7).swingHand(Hand.MAIN_HAND);
                        }
                        catch (NumberFormatException v29) {
                            throw new NumberFormatException();
                        }
                    }
                    v21 = Trigger.M;
                }
                var35_25 = v21;
                try {
                    Trigger.M = var35_25 + 1;
                    if (var33_23 != null) break block55;
lbl215:
                    // 3 sources

                    v23 = 0;
                }
                catch (NumberFormatException v30) {
                    throw new NumberFormatException();
                }
            }
            Trigger.M = v23;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Trigger.b = KeyCombiner.a(-6309051452474913694L, 6060142204606696300L, MethodHandles.lookup().lookupClass()).a(144961670839468L);
                        EnumHolder135 = var20 = Trigger.b ^ 34288933882734L;
                        var22Fixall = EnumHolder135 ^ 118725388979606L;
                        Proxy = EnumHolder135 ^ 19865423353035L;
                        var24_2 = Proxy >>> 8;
                        var26_3 = (int)(Proxy << 56 >>> 56);
                        var27_4 = EnumHolder135 ^ 26946169306951L;
                        var29_5 = EnumHolder135 ^ 84121457083216L;
                        Trigger.f = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[19];
                        var16_9 = 0;
                        var15_10 = "\u00c5D\u0094\u00c0\u00d1\u00ad\u00b7\u0095\u00c1\u009b$\r\u00cbo\u00a4\u00a5#\u0017\u00f8\u00fe##a\u0084\u007f\u00cb\u00c1\u0081g\u00e9\u00f3\u000507\u001f\u001a`\u0082&\u00dby^\u00e4\u00db\u0014W\u00a7M\u00a5\u00a9}w)!\u0014\u00b4\u00dd\u00f0\u00af\u00b7n\u0087\u00a1XR\u001b?WG\u00d3\u008c\u0016\u0094\u000b\u00a8\u0083\u00a8\u00cc\u00a9\u00b3\u009b(A]\u001f\u00ed*\u00f1Cr\u0083.D7\u00e9\u00c3\u00c4\"\u0099\u00a0bv\u00f0pq\u009fJf\u00c1\u00aa\u0019\u00ff=\u00d0\u00b3\u00fc\u00b9\u0015\u00c8\u00d4\u00ac\u00f8 w\u00ffX\u00f9\u00d0S\u00c2\u0003#\u0088\u0090\u00f1\u0010\u009c\u0092\u00a9\u00bb~\u001e\u0092\u00c7\u00d6(K\u00ea\u00a8\u00c6#im3\u001f \u00b5 5\u00e9k\u008cK\u00b0\u00d8P\u0000\u001c\u0099\u009b\t\u00c5\u0099\u00f7\u0002\u0097ni*\u0007\u00f2\u0016\u00f3A\u0093n\u00c4\u0083\u0010\u0096\u00ab\u00dfdrw\u0083?-\u00d5\u00aa7\u00c8Lkx(\u0013\u0093\u008e\u0090\u0001Z\u00ec;\u00e3V\u0096\bqYe\f\u0017\u00c8\u00e8|\u00fa\u00f9\u00a7\u0019\u00c7\u0084\u00ff8\u00c2~c<\u0097\u00d8\u00ac\u00da}*\u0002\u00ab\u0018\u001e\u00d2\u001e\u00ac\u0085\u00ac\u00eb|\u00f8\n\u000e\u00a8\u00b4\u0005\u0081\u0093\r1e\u00ef\u001f60\u00ab \u00e9\u0086\u0081\u00be}9\u00b7J\u00e8\u0086$H\u00c6\u00c0F\u00f4\u009b\u00f1y\u009d ;\u00fd\u0005 \u001ck\u00bdoW\u0002 (\u00ff\u001ba\u008f\"i\u0010\u0094\u0017\u00e6!qYw\u0095\u00c8\u001a^b\u00a4\u00f1D\u0083\u008b\u00ea\u001b\u0006\u00f2\u00a9\u001a\u00a5\u001eN4\u00e3\u00d56\u001e\u0096? \u0011\u000f5\u00cb@\u0018\u00ee\u00f0J\u00ad<S7\"\u0094\u00e4t\u00ebt\u00e6\u00b8\u00e7g\u00e5\u00e0\u0096q\u0085x\b?D \u00c7\u0018\u00f9\u00b4\u00e4T\u0092D\u00c5\u00df\u0007\u0092\u00b7\u0090\u0003\u0082\u00df\u00d4\u0014-\u0006W^\u008a\u0015S\u00b8\b\u00eeL\u0004\u00cc(\u000fkpe\u00ea&\u00cf\u00a6S\u0019\u00b8\u0007\u00d3\u00fcS@\u0080L\u0013\u00e6\u00d3\u00dar\u00c2\u00fd\u00a0\t\u00d7\u00ad#\u009d\u001cl2\u00ec\u00dbV\u0013;K \u0003\u0083\u00f4\u00c6$\u0081W.\u00f9\u00eaZ\u00b8^\u009c\u009d\u0006r\u0094\u00bd9%\u00d4kS\u00f6\u00ce{\u0094\u00ad\u001a\u0086\u008f8\u00baHm\u00b7VhKW\u0090\u008f:8j\u0094\u00fe\u00ce\u0005\u0093\u008b(\u00e1\u0019Y\u0013\u00a5\u00bdO[\u00ba9\fX\u0096\u00dc6 \u00e2\u0085w\u00b0\u0082\u00e8\u00f2\u0096\u009cv0\u0004\u0089\u0016\\\u00841\u00e9f\u00eb(pG\u001a\u00cf\u00fa6N\u00ce\u00a5\u00a6\u00edD\u008c2\u00e6F^Mh\u00cb2\u00b5zB\u00d83\u008a\u00c7kI\u00f9\u008e#\u00bf\u008b\u00e6\u008c\u008b\u00a8c \u00e2\u0097\u00e5\u001a\u00f1k\u008dY\u0080\f\u007f\u0010\u0014\u0080\u008d\u0088TA\u00d0\u008c\u001ct\u0014\u00acj'WatermarkWidget\u00c1w\u00c7\u00b8o";
                        var17_11 = "\u00c5D\u0094\u00c0\u00d1\u00ad\u00b7\u0095\u00c1\u009b$\r\u00cbo\u00a4\u00a5#\u0017\u00f8\u00fe##a\u0084\u007f\u00cb\u00c1\u0081g\u00e9\u00f3\u000507\u001f\u001a`\u0082&\u00dby^\u00e4\u00db\u0014W\u00a7M\u00a5\u00a9}w)!\u0014\u00b4\u00dd\u00f0\u00af\u00b7n\u0087\u00a1XR\u001b?WG\u00d3\u008c\u0016\u0094\u000b\u00a8\u0083\u00a8\u00cc\u00a9\u00b3\u009b(A]\u001f\u00ed*\u00f1Cr\u0083.D7\u00e9\u00c3\u00c4\"\u0099\u00a0bv\u00f0pq\u009fJf\u00c1\u00aa\u0019\u00ff=\u00d0\u00b3\u00fc\u00b9\u0015\u00c8\u00d4\u00ac\u00f8 w\u00ffX\u00f9\u00d0S\u00c2\u0003#\u0088\u0090\u00f1\u0010\u009c\u0092\u00a9\u00bb~\u001e\u0092\u00c7\u00d6(K\u00ea\u00a8\u00c6#im3\u001f \u00b5 5\u00e9k\u008cK\u00b0\u00d8P\u0000\u001c\u0099\u009b\t\u00c5\u0099\u00f7\u0002\u0097ni*\u0007\u00f2\u0016\u00f3A\u0093n\u00c4\u0083\u0010\u0096\u00ab\u00dfdrw\u0083?-\u00d5\u00aa7\u00c8Lkx(\u0013\u0093\u008e\u0090\u0001Z\u00ec;\u00e3V\u0096\bqYe\f\u0017\u00c8\u00e8|\u00fa\u00f9\u00a7\u0019\u00c7\u0084\u00ff8\u00c2~c<\u0097\u00d8\u00ac\u00da}*\u0002\u00ab\u0018\u001e\u00d2\u001e\u00ac\u0085\u00ac\u00eb|\u00f8\n\u000e\u00a8\u00b4\u0005\u0081\u0093\r1e\u00ef\u001f60\u00ab \u00e9\u0086\u0081\u00be}9\u00b7J\u00e8\u0086$H\u00c6\u00c0F\u00f4\u009b\u00f1y\u009d ;\u00fd\u0005 \u001ck\u00bdoW\u0002 (\u00ff\u001ba\u008f\"i\u0010\u0094\u0017\u00e6!qYw\u0095\u00c8\u001a^b\u00a4\u00f1D\u0083\u008b\u00ea\u001b\u0006\u00f2\u00a9\u001a\u00a5\u001eN4\u00e3\u00d56\u001e\u0096? \u0011\u000f5\u00cb@\u0018\u00ee\u00f0J\u00ad<S7\"\u0094\u00e4t\u00ebt\u00e6\u00b8\u00e7g\u00e5\u00e0\u0096q\u0085x\b?D \u00c7\u0018\u00f9\u00b4\u00e4T\u0092D\u00c5\u00df\u0007\u0092\u00b7\u0090\u0003\u0082\u00df\u00d4\u0014-\u0006W^\u008a\u0015S\u00b8\b\u00eeL\u0004\u00cc(\u000fkpe\u00ea&\u00cf\u00a6S\u0019\u00b8\u0007\u00d3\u00fcS@\u0080L\u0013\u00e6\u00d3\u00dar\u00c2\u00fd\u00a0\t\u00d7\u00ad#\u009d\u001cl2\u00ec\u00dbV\u0013;K \u0003\u0083\u00f4\u00c6$\u0081W.\u00f9\u00eaZ\u00b8^\u009c\u009d\u0006r\u0094\u00bd9%\u00d4kS\u00f6\u00ce{\u0094\u00ad\u001a\u0086\u008f8\u00baHm\u00b7VhKW\u0090\u008f:8j\u0094\u00fe\u00ce\u0005\u0093\u008b(\u00e1\u0019Y\u0013\u00a5\u00bdO[\u00ba9\fX\u0096\u00dc6 \u00e2\u0085w\u00b0\u0082\u00e8\u00f2\u0096\u009cv0\u0004\u0089\u0016\\\u00841\u00e9f\u00eb(pG\u001a\u00cf\u00fa6N\u00ce\u00a5\u00a6\u00edD\u008c2\u00e6F^Mh\u00cb2\u00b5zB\u00d83\u008a\u00c7kI\u00f9\u008e#\u00bf\u008b\u00e6\u008c\u008b\u00a8c \u00e2\u0097\u00e5\u001a\u00f1k\u008dY\u0080\f\u007f\u0010\u0014\u0080\u008d\u0088TA\u00d0\u008c\u001ct\u0014\u00acj'WatermarkWidget\u00c1w\u00c7\u00b8o".length();
                        var14_12 = 32;
                        var13_13 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_13;
                            EnumHolder137 = var15_10.substring(EnumHolder136, EnumHolder136 + var14_12);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = Trigger.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "\u009d>pSf}P\b\u00b3Oo\u0001\u00c6\u00a8\u0012_ `\u0086\u0089\u00ec\u00fd\\\u00c4n\u00a3\f&\u0082\u00b3\u008aMGB\u0015\u001a}\u00c7K=r\u00fe\u0088\u009dKhTV\u00ad";
                            var17_11 = "\u009d>pSf}P\b\u00b3Oo\u0001\u00c6\u00a8\u0012_ `\u0086\u0089\u00ec\u00fd\\\u00c4n\u00a3\f&\u0082\u00b3\u008aMGB\u0015\u001a}\u00c7K=r\u00fe\u0088\u009dKhTV\u00ad".length();
                            var14_12 = 16;
                            var13_13 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_13;
                                EnumHolder137 = var15_10.substring(RenderUtil08, RenderUtil08 + var14_12);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = Trigger.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                Trigger.c = var18_8;
                Trigger.e = new String[19];
                Trigger.n = new HashMap<K, V>(13);
                var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                    v11 = v11;
                    v11[var1_16] = (byte)(var20 << var1_16 * 8 >>> 56);
                }
                var0_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_17 = new long[7];
                var3_18 = 0;
                var4_19 = "*NdU\u00a4&y<\u0098\u001a\u0001\u0090P\u00f2^\u0012\u00c0\u0019\u00e9E\u0018\u00a6\u0098\u00f3\u0080\u00e3\u0011\u00cb\u00b1h%g\u00cc\u0095sT\u0098l::";
                var5_20 = "*NdU\u00a4&y<\u0098\u001a\u0001\u0090P\u00f2^\u0012\u00c0\u0019\u00e9E\u0018\u00a6\u0098\u00f3\u0080\u00e3\u0011\u00cb\u00b1h%g\u00cc\u0095sT\u0098l::".length();
                var2_21 = 0;
                while (true) {
                    var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                    v12 = var6_17;
                    v13 = var3_18++;
                    v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "\u00a0\u00a3Mv\u000b\u00c3#}%?n9\u00e6\u00bf\u00e8\u00be";
                    var5_20 = "\u00a0\u00a3Mv\u000b\u00c3#}%?n9\u00e6\u00bf\u00e8\u00be".length();
                    var2_21 = 0;
                    while (true) {
                        var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                        v12 = var6_17;
                        v13 = var3_18++;
                        v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v14;
            var10_24 = var0_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v16 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        Trigger.g = var6_17;
        Trigger.k = new Integer[7];
        1321011134582508345L ^ var20;
        var31_25 = new KProperty[6];
        2638040870452698168L ^ var20;
        3420614676204118855L ^ var20;
        var31_25[0] = Reflection.property1(new PropertyReference1Impl(Trigger.class, "attackRange", "getAttackRange()F", 0));
        1688723711147613649L ^ var20;
        8877541048911623950L ^ var20;
        var31_25[1] = Reflection.property1(new PropertyReference1Impl(Trigger.class, "reactVal", "getReactVal()I", 0));
        1308280319873795168L ^ var20;
        6700953231255583361L ^ var20;
        var31_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Trigger.class, "whileAttackPressed", "getWhileAttackPressed()Z", 0));
        7466009682636177857L ^ var20;
        3400398907441319285L ^ var20;
        var31_25[3] = Reflection.property1(new PropertyReference1Impl(Trigger.class, "autoJump", "getAutoJump()Z", 0));
        8606510747393228684L ^ var20;
        5401133616917883388L ^ var20;
        var31_25[4] = Reflection.property1(new PropertyReference1Impl(Trigger.class, "ignoreWalls", "getIgnoreWalls()Z", 0));
        2179983345769435806L ^ var20;
        8740871268209121910L ^ var20;
        var31_25[5] = Reflection.property1(new PropertyReference1Impl(Trigger.class, "pauseEating", "getPauseEating()Z", 0));
        Trigger.l = var31_25;
        Trigger.S = new Trigger(var24_2, (byte)var26_3);
        9108251409904582371L ^ var20;
        5343628186645353843L ^ var20;
        Trigger.d = SettingFactory.g(Trigger.S, "range", 3.0f, RangesKt.rangeTo(1.0f, 7.0f), null, null, 24, var27_4, null);
        591689994320377639L ^ var20;
        3947072260067584929L ^ var20;
        9145692662784145724L ^ var20;
        Trigger.i = SettingFactory.o(Trigger.S, "react-val", 1, new IntRange(0, 10), var22Fixall, null, null, 24, null);
        324912196253097075L ^ var20;
        6923678235685170409L ^ var20;
        Trigger.u = SettingFactory.R(Trigger.S, "while-attack-pressed", false, null, null, 12, var29_5, null);
        4022135147924560985L ^ var20;
        8129013313824913050L ^ var20;
        Trigger.O = SettingFactory.R(Trigger.S, "auto-jump", false, null, null, 12, var29_5, null);
        6375310821581929964L ^ var20;
        8129013313824913050L ^ var20;
        Trigger.m = SettingFactory.R(Trigger.S, "ignore-walls", false, null, null, 12, var29_5, null);
        3469428522451209120L ^ var20;
        8129013313824913050L ^ var20;
        Trigger.K = SettingFactory.R(Trigger.S, "pause-while-eating", false, null, null, 12, var29_5, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6AEA;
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
                throw new RuntimeException("su/catlean/Trigger", exception);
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
            Trigger.e[n11] = Trigger.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Trigger.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Trigger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6F6A;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Trigger", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Trigger.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Trigger.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Trigger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Trigger.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Trigger.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

