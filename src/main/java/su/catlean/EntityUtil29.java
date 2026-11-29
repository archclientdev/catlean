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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import su.catlean.WayPoint;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.EntityUtil03;
import su.catlean.FileUtil;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;

public final class EntityUtil29 {
    @NotNull
    public static final EntityUtil29 o;
    @NotNull
    private static final Icon u;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil29() {
    }

    @NotNull
    public final List K(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x1AE31FFFCE30L;
        return FileUtil.S.G().A(l11).r();
    }

    @Flow
    private final void T(Render2DEvent render2DEvent) {
        long l10;
        long l11 = l10 = a ^ 0x1F7A5C2A6257L;
        long l12 = l11 ^ 0x7316A463BEF8L;
        long l13 = l11 ^ 0x26E90CC31822L;
        long l14 = l11 ^ 0x3D3B586C40DDL;
        long l15 = l11 ^ 0x5A9F5D7A6321L;
        long l16 = l11 ^ 0x780DD78713F2L;
        int n10 = (int)(l16 >>> 48);
        int n11 = (int)(l16 << 16 >>> 48);
        int n12 = (int)(l16 << 32 >>> 32);
        long l17 = l11 ^ 0x79C0553EB734L;
        long l18 = l11 ^ 0x3134FA9D0B66L;
        long l19 = l11 ^ 0x67520F557B3L;
        long l20 = l11 ^ 0x2A8CDB36DB2AL;
        long l21 = l11 ^ 0x17E92D96D968L;
        Iterable iterable = this.K(l17);
        boolean bl2 = false;
        Iterator iterator2 = iterable.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)6949919919354884157L, (long)l10);
        while (iterator2.hasNext()) {
            block7: {
                Object t10 = iterator2.next();
                WayPoint _k2 = (WayPoint)t10;
                boolean bl3 = false;
                try {
                    try {
                        if (callSite != null) break;
                        if (callSite != null) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    if (!o.E(l12, _k2)) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Vec3d vec3d = new Vec3d((double)_k2.Z(), (double)_k2.N(), (double)_k2.m());
                try {
                    if (callSite != null) break block7;
                    Object object = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getFov().getValue();
                    long cfr_ignored_0 = 0x7611F61B64CE79F1L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(object, "get(...)");
                    if (!MovementEngine.v.N(vec3d, ((Number)object).intValue(), l13)) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Vec3d vec3d2 = RenderUtil.E.P(vec3d, l21);
                long cfr_ignoredFixall = 0x3040F6631043DF3AL ^ l10;
                long cfr_ignored_2 = 0x4782F9EB30ADDF9EL ^ l10;
                ReflectionUtil61.R(l20).R(render2DEvent.getContext(), _k2.s() + " (" + (int)EntityUtil03.R(l18, (Entity)Mc.f(l15)).distanceTo(vec3d) + "m)", (float)vec3d2.x, (float)vec3d2.y, l19, ColorPalette.I.M());
                Matrix3x2fStack matrix3x2fStack = render2DEvent.getContext().getMatrices();
                long cfr_ignored_3 = 0x2EFB5900D706B827L ^ l10;
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                long cfr_ignored_4 = 0x73733F12C195EA61L ^ l10;
                Icon.J(u, (Matrix3x2f)matrix3x2fStack, vec3d2.x - 10.0, vec3d2.y - 25.0, 0.0f, 0.0f, null, null, 0.0f, l14, 248, null);
            }
            if (callSite == null) continue;
            break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean E(long var1Fixall, WayPoint var3_2) {
        block31: {
            block27: {
                block28: {
                    block30: {
                        block29: {
                            block26: {
                                EnumHolder135 = var1Fixall = EntityUtil29.a ^ var1Fixall;
                                var4_3 = EnumHolder135 ^ 36406703981166L;
                                Proxy = EnumHolder135 ^ 138194067299088L;
                                var6_4 = (int)(Proxy >>> 48);
                                var7_5 = (int)(Proxy << 16 >>> 32);
                                var8_6 = (int)(Proxy << 48 >>> 48);
                                ShaderManager = EnumHolder135 ^ 69434726329974L;
                                var9_7 = (int)(ShaderManager >>> 48);
                                var10_8 = (int)(ShaderManager << 16 >>> 48);
                                var11_9 = (int)(ShaderManager << 32 >>> 32);
                                var12_10 = ReflectionInterop.a("A", (long)-2452398617215201863L, (long)var1Fixall);
                                try {
                                    try {
                                        Internal36 = var3_2.C();
                                        if (var12_10 != null) break block26;
                                        if (Internal36 == 0) break block27;
                                    }
                                    catch (NumberFormatException ReflectionUtil156) {
                                        throw new NumberFormatException();
                                    }
                                    Internal36 = Intrinsics.areEqual(var3_2.w(), EntityUtil29.a("q", (int)18755, (long)(831152438793447878L ^ var1Fixall)));
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (var12_10 != null) break block28;
                                                    if (Internal36 == 0) {
                                                    }
                                                    ** GOTO lbl94
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil157 = var3_2.w();
                                                if (var12_10 != null) break block29;
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                            if (var1Fixall <= 0L) break block29;
                                            ItemUtil10 /* !! */  = Mc.H((short)var9_7, (short)var10_8, var11_9).getNetworkHandler();
                                            if (ItemUtil10 /* !! */  == null) break block29;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        if ((ItemUtil10 /* !! */  = ItemUtil10 /* !! */ .getServerInfo()) == null) break block29;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                    ItemUtil10 /* !! */  = ItemUtil10 /* !! */ .address;
                                    if (var1Fixall < 0L || var12_10 == null) break block30;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                        }
                        ItemUtil10 /* !! */  = null;
                    }
                    try {
                        try {
                            Internal36 = (int)Intrinsics.areEqual(ReflectionUtil157, ItemUtil10 /* !! */ );
                            v14 = var12_10;
                            if (var1Fixall >= 0L) {
                                if (v14 != null) break block28;
                                if (Internal36 == 0) break block27;
                            }
                            ** GOTO lbl104
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
lbl94:
                        // WatermarkWidget sources

                        Internal36 = var3_2.V();
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        v14 = var12_10;
lbl104:
                        // WatermarkWidget sources

                        if (v14 != null) break block31;
                        v17 = Mc.i((char)var6_4, var7_5, (short)var8_6).getRegistryKey().getValue().getPath();
                        Intrinsics.checkNotNullExpressionValue(v17, (String)EntityUtil29.a("q", (int)17993, (long)(5193895165480281802L ^ var1Fixall)));
                        if (Internal36 != this.W(var4_3, v17)) break block27;
                    }
                    catch (NumberFormatException v18) {
                        throw new NumberFormatException();
                    }
                    Internal36 = 1;
                    break block31;
                }
                catch (NumberFormatException v19) {
                    throw new NumberFormatException();
                }
            }
            Internal36 = 0;
        }
        return (boolean)Internal36;
    }

    public final boolean C(@NotNull WayPoint wayPoint, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x1CAF2A6A33F7L;
        Intrinsics.checkNotNullParameter(wayPoint, (String)((Object)EntityUtil29.a("q", (int)6805, (long)(0x2B1E6E0DCA09C356L ^ a10))));
        return this.K(l10).remove(wayPoint);
    }

    public final boolean y(@NotNull WayPoint wayPoint, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x51B83C4639EEL;
        Intrinsics.checkNotNullParameter(wayPoint, (String)((Object)EntityUtil29.a("q", (int)31226, (long)(0x17B37A970C68AA22L ^ a10))));
        return this.K(l10).add(wayPoint);
    }

    public final int W(long a10, @NotNull String i10) {
        int n10;
        block8: {
            block9: {
                CallSite callSite;
                block6: {
                    String string;
                    block7: {
                        a10 = a ^ a10;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)6693828241972792491L, (long)a10);
                        Intrinsics.checkNotNullParameter(i10, "i");
                        string = i10;
                        callSite = callSite2;
                        try {
                            try {
                                n10 = Intrinsics.areEqual(string, EntityUtil29.a("q", (int)14907, (long)(0x792A78735B85DBABL ^ a10)));
                                if (callSite != null) break block6;
                                if (n10 == 0) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = 0;
                            break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = Intrinsics.areEqual(string, EntityUtil29.a("q", (int)20646, (long)(0x6C9B91E5BADC313DL ^ a10))) ? 1 : 0;
                }
                try {
                    if (callSite != null) break block8;
                    if (n10 == 0) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block8;
            }
            n10 = WatermarkWidget;
        }
        return n10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EntityUtil29.a = KeyCombiner.a(5881884148878920438L, 6295537123834525124L, MethodHandles.lookup().lookupClass()).a(64128694721800L);
                        var20 = EntityUtil29.a ^ 71312580506850L;
                        var22Fixall = var20 ^ 91283602915930L;
                        EntityUtil29.d = new HashMap<K, V>(13);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[11];
                        var16_5 = 0;
                        var15_6 = "G\u00a1XT6\u0007\u00e0Y\u0016\u00e8\u00fd$\u00c3t\u00d6\u00a4\u0010\u008e\u00e3\n~\u00d2\u0013)\u000e\u00c1\u008b\u00df\u00c0\u0080\u0088o\u0015\u0018\u00a0\u0093\u00f8/\u001d\u00e5\u00c7\u00e0\u00ad\u00ff\u00b8\u0015\u0087\"3\u0084\u0003f\u0082k\u0005%\u00a3\u0090 y\u00f02.\u0084\u00cc\u009b\u00ab)\u0014\u00b8\u0087\u0003(\u00ea9\u00bd\u008f\u00f4+g[\u00b8\u00ef6\u0096\u0019Z\u00b5S\u0011\u00a1 \u00d5w\u00de\u00ce\u00b8\u0096$S>\u00ca\u00cdk0\u00e6\u00e61\u0082\u0087\u00bd\u00b4\u00a7\u00cd&\u00b4\u00d51\u009c\u00bd\t\u0013\u00de\u0002\u0018\u0001\u00ca`\u001e\u00e8\u00dc\u00dd\u00d6\u00ce\u0000\u00b6)~\u00eder\u00c5\u001a\u00a3T\u0097_\u0089\r \u00ea\u00a3\u00d4\u0017\u00fc\u00d0\u00b8\u0095\u0007r\u009eSS1\u0013\u008aPl\u00e1\u00aa-\u008e\u00e8\u009eLI\u00b1\u0081|\u00d6\u00b5\u00a8\u0010\Offhand%A\u00ae\u00da\u00b6\u00f3(\u0085\u00bb0\u00a1A\u00be\u00a9 \u000b.\u00d9V\u0088j`\u000e\u00c2>x\u00da@\u00e8\u00a8\u0095\u00aa\u00a2\u00b8\u0090\u00bf\u00b0\u00bexu\u00d0\u00e4W\u00d1\u0093/<";
                        var17_7 = "G\u00a1XT6\u0007\u00e0Y\u0016\u00e8\u00fd$\u00c3t\u00d6\u00a4\u0010\u008e\u00e3\n~\u00d2\u0013)\u000e\u00c1\u008b\u00df\u00c0\u0080\u0088o\u0015\u0018\u00a0\u0093\u00f8/\u001d\u00e5\u00c7\u00e0\u00ad\u00ff\u00b8\u0015\u0087\"3\u0084\u0003f\u0082k\u0005%\u00a3\u0090 y\u00f02.\u0084\u00cc\u009b\u00ab)\u0014\u00b8\u0087\u0003(\u00ea9\u00bd\u008f\u00f4+g[\u00b8\u00ef6\u0096\u0019Z\u00b5S\u0011\u00a1 \u00d5w\u00de\u00ce\u00b8\u0096$S>\u00ca\u00cdk0\u00e6\u00e61\u0082\u0087\u00bd\u00b4\u00a7\u00cd&\u00b4\u00d51\u009c\u00bd\t\u0013\u00de\u0002\u0018\u0001\u00ca`\u001e\u00e8\u00dc\u00dd\u00d6\u00ce\u0000\u00b6)~\u00eder\u00c5\u001a\u00a3T\u0097_\u0089\r \u00ea\u00a3\u00d4\u0017\u00fc\u00d0\u00b8\u0095\u0007r\u009eSS1\u0013\u008aPl\u00e1\u00aa-\u008e\u00e8\u009eLI\u00b1\u0081|\u00d6\u00b5\u00a8\u0010\Offhand%A\u00ae\u00da\u00b6\u00f3(\u0085\u00bb0\u00a1A\u00be\u00a9 \u000b.\u00d9V\u0088j`\u000e\u00c2>x\u00da@\u00e8\u00a8\u0095\u00aa\u00a2\u00b8\u0090\u00bf\u00b0\u00bexu\u00d0\u00e4W\u00d1\u0093/<".length();
                        var14_8 = 16;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil29.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\nM\u00b5\u00efD\u00a1\u00afL\u0096\u0007>~1\u00bdy\u008a\u0013\u00f2-\u00f0k\u0013MU\u00ac\u00fc\u0003\u00a9\u001e\u0096\u00e4\u00db\u0018\u00ad\u00f1\u0087\u0093\u0081\u00d1\u001f*\u008e\u00e5\u00a69\u00fd\u0013\u00ea\u00f9\u0098;\u00b4\u0098?\u00eeT\u00d2";
                            var17_7 = "\nM\u00b5\u00efD\u00a1\u00afL\u0096\u0007>~1\u00bdy\u008a\u0013\u00f2-\u00f0k\u0013MU\u00ac\u00fc\u0003\u00a9\u001e\u0096\u00e4\u00db\u0018\u00ad\u00f1\u0087\u0093\u0081\u00d1\u001f*\u008e\u00e5\u00a69\u00fd\u0013\u00ea\u00f9\u0098;\u00b4\u0098?\u00eeT\u00d2".length();
                            var14_8 = 32;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil29.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                EntityUtil29.b = var18_4;
                EntityUtil29.c = new String[11];
                EntityUtil29.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[3];
                var3_14 = 0;
                var4_15 = "\u009d\u0084\u00f3\u009c\u00f4i\u00fbW\u00d2\u009c\u009c\u00cfe\u00d3\u00cd,\u00e7\u00d0C4\u00ba\u00ed\u00dcg";
                var5_16 = "\u009d\u0084\u00f3\u009c\u00f4i\u00fbW\u00d2\u009c\u009c\u00cfe\u00d3\u00cd,\u00e7\u00d0C4\u00ba\u00ed\u00dcg".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        EntityUtil29.e = var6_13;
        EntityUtil29.f = new Integer[3];
        EntityUtil29.o = new EntityUtil29();
        3901511866620024456L ^ var20;
        9002631903957078737L ^ var20;
        5827948123289358559L ^ var20;
        EntityUtil29.u = new Icon("point", var22Fixall, 20, 20);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C2F;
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
                throw new RuntimeException("su/catlean/EntityUtil29", exception);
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
            EntityUtil29.c[n11] = EntityUtil29.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil29.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil29" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x73EF;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil29", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil29.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil29.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil29" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil29.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil29.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

