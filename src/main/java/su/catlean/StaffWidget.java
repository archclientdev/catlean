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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.jetbrains.annotations.NotNull;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.StaffDetector;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionUtil102;
import su.catlean.LambdaFn22;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class StaffWidget
extends WidgetBase {
    @NotNull
    public static final StaffWidget i;
    @NotNull
    private static final List m;
    @NotNull
    private static final ClickGuiState j;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map n;
    private static final long[] p;
    private static final Integer[] t;
    private static final Map u;

    private StaffWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x768E2122E0D8L;
        long cfr_ignored_0 = 0x43525E6FC7687805L ^ l10;
        super("staff-widget", l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block78: {
            block75: {
                block73: {
                    block74: {
                        block72: {
                            block70: {
                                block71: {
                                    block66: {
                                        block67: {
                                            block60: {
                                                EnumHolder135 = a;
                                                Proxy = EnumHolder135 ^ 84653731035517L;
                                                var4_3 = (int)(Proxy >>> 32);
                                                var5_4 = (int)(Proxy << 32 >>> 40);
                                                var6_5 = (int)(Proxy << 56 >>> 56);
                                                var7_6 = EnumHolder135 ^ 40368169918069L;
                                                var9_7 = EnumHolder135 ^ 47036540829465L;
                                                var11_8 = EnumHolder135 ^ 133993466546717L;
                                                var13_9 = EnumHolder135 ^ 130026841799185L;
                                                ShaderManager = EnumHolder135 ^ 107625437959535L;
                                                var15_10 = (int)(ShaderManager >>> 48);
                                                var16_11 = (int)(ShaderManager << 16 >>> 48);
                                                var17_12 = (int)(ShaderManager << 32 >>> 32);
                                                var18_13 = EnumHolder135 ^ 9805302227552L;
                                                Internal36 = EnumHolder135 ^ 27461709823315L;
                                                var20_14 = (int)(Internal36 >>> 32);
                                                var21_15 = (int)(Internal36 << 32 >>> 32);
                                                ReflectionUtil156 = EnumHolder135 ^ 66654444820799L;
                                                var22_16 = (int)(ReflectionUtil156 >>> 56);
                                                var23_17 = ReflectionUtil156 << 8 >>> 8;
                                                var25_18 = EnumHolder135 ^ 102603779891267L;
                                                var27_19 = EnumHolder135 ^ 70128385094691L;
                                                var29_20 = EnumHolder135 ^ 9647929297545L;
                                                var31_21 = EnumHolder135 ^ 9824769933594L;
                                                EnumHolder136 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                                Intrinsics.checkNotNullParameter(context, (String)StaffWidget.b("r", (int)4540, (long)(8028935065116560854L ^ a)));
                                                var33_22 = EnumHolder136;
                                                block44: for (List EnumHolder137 : StaffDetector.N.w()) {
                                                    do {
                                                        block64: {
                                                            block63: {
                                                                block61: {
                                                                    block62: {
                                                                        var35_24 = (LambdaFn22)EnumHolder137 /* !! */ ;
                                                                        var37_29 = StaffWidget.m;
                                                                        var38_31 = false;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ReflectionUtil157 = var37_29;
                                                                                            RenderUtil08 = var33_22;
                                                                                            if (a > 0L) {
                                                                                                if (RenderUtil08 != null) break block60;
                                                                                                RenderUtil08 = var33_22;
                                                                                            }
                                                                                            if (RenderUtil08 != null) break block61;
                                                                                        }
                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (!(ReflectionUtil157 instanceof Collection)) break block62;
                                                                                    }
                                                                                    catch (NumberFormatException v10) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v11 = (Collection)var37_29;
                                                                                    if (var33_22 != null) break block61;
                                                                                }
                                                                                catch (NumberFormatException v12) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (!v11.isEmpty()) break block62;
                                                                            }
                                                                            catch (NumberFormatException v13) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v14 = true;
                                                                            break block63;
                                                                        }
                                                                        catch (NumberFormatException v15) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v11 = var37_29;
                                                                }
                                                                for (Iterable<T> var40_38 : v11) {
                                                                    var41_41 = (ReflectionUtil102)var40_38;
                                                                    var42_44 = false;
                                                                    v16 = Intrinsics.areEqual(var41_41.O(), var35_24.m(var13_9));
                                                                    while (v16) {
                                                                        v16 = false;
                                                                        if (a < 0L || var33_22 != null) continue;
                                                                        break block63;
                                                                    }
                                                                }
                                                                v14 = true;
                                                            }
                                                            var36_26 = v14;
                                                            try {
                                                                if (a <= 0L) break block64;
                                                                v17 = var36_26;
                                                                if (var33_22 != null) break block64;
                                                                if (!v17) continue block44;
                                                            }
                                                            catch (NumberFormatException v18) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v17 = StaffWidget.m.add(new ReflectionUtil102(var35_24.m(var13_9), null, false, (int)StaffWidget.d("l", (int)14715, (long)(1185958743639874179L ^ a)), var11_8, null));
                                                        }
                                                        if (var33_22 == null) continue block44;
                                                        EnumHolder137 /* !! */  = StaffWidget.m;
                                                    } while (a < 0L);
                                                }
                                                ReflectionUtil157 = EnumHolder137 /* !! */ ;
                                            }
                                            var34_23 = ReflectionUtil157;
                                            var35_25 = false;
                                            var36_27 = var34_23.iterator();
                                            block48: while (var36_27.hasNext()) {
                                                v19 = var36_27.next();
lbl116:
                                                // WatermarkWidget sources

                                                while (true) {
                                                    block69: {
                                                        block65: {
                                                            block68: {
                                                                var37_29 = v19;
                                                                var38_32 = (ReflectionUtil102)var37_29;
                                                                var39_35 = false;
                                                                var40_38 = StaffDetector.N.w();
                                                                var41_42 = false;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v20 = var40_38;
                                                                                    if (var33_22 != null) break block65;
                                                                                    v21 = v20 instanceof Collection;
                                                                                    if (a <= 0L) break block66;
                                                                                    if (var33_22 != null) break block67;
                                                                                }
                                                                                catch (NumberFormatException v22) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (v21 == 0) break block68;
                                                                            }
                                                                            catch (NumberFormatException v23) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v20 = (Collection)var40_38;
                                                                            if (var33_22 != null) break block65;
                                                                        }
                                                                        catch (NumberFormatException v24) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (!v20.isEmpty()) break block68;
                                                                    }
                                                                    catch (NumberFormatException v25) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v26 = true;
                                                                    break block69;
                                                                }
                                                                catch (NumberFormatException v27) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v20 = var40_38;
                                                        }
                                                        for (T var43_47 : v20) {
                                                            var44_48 = (LambdaFn22)var43_47;
                                                            var45_49 = false;
                                                            v28 = Intrinsics.areEqual(var44_48.m(var13_9), var38_32.O());
                                                            while (v28) {
                                                                v28 = false;
                                                                if (a <= 0L || var33_22 != null) continue;
                                                                break block69;
                                                            }
                                                        }
                                                        v26 = true;
                                                    }
                                                    try {
                                                        if (v26) {
                                                            var38_32.F(true);
                                                        }
                                                    }
                                                    catch (NumberFormatException v29) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (var33_22 == null) continue block48;
                                                    break;
                                                }
                                                break;
                                            }
                                            v19 = StaffWidget.m;
                                            ** while (a <= 0L)
lbl189:
                                            // 1 sources

                                            v19.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, a(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<ReflectionUtil102, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, I(su.catlean.ReflectionUtil102 ), (Lsu/catlean/ReflectionUtil102;)Ljava/lang/Boolean;)()));
                                        }
                                        v21 = 20046;
                                    }
                                    var34_23 = StaffWidget.b("r", (int)v21, (long)(4963970304566825509L ^ a));
                                    try {
                                        cfr_temp_0 = this.Q(var9_7) - (float)this.d((byte)var22_16, var23_17) / WatermarkWidget.0f;
                                        v30 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                        if (var33_22 != null) break block70;
                                        if (v30 <= 0) break block71;
                                    }
                                    catch (NumberFormatException v31) {
                                        throw new NumberFormatException();
                                    }
                                    v30 = (float)true;
                                    break block70;
                                }
                                v30 = (float)false;
                            }
                            var35_25 = v30;
                            try {
                                try {
                                    v32 = StaffWidget.j;
                                    v33 = StaffWidget.m.isEmpty();
                                    v34 = var33_22;
                                    if (a >= 0L) {
                                        if (v34 != null) break block72;
                                        if (!v33) break block73;
                                    }
                                    ** GOTO lbl236
                                }
                                catch (NumberFormatException v35) {
                                    throw new NumberFormatException();
                                }
                                v33 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).currentScreen instanceof ChatScreen;
                            }
                            catch (NumberFormatException v36) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (a <= 0L) break block74;
                                v34 = var33_22;
lbl236:
                                // WatermarkWidget sources

                                if (v34 != null) break block74;
                                if (v33) break block73;
                            }
                            catch (NumberFormatException v37) {
                                throw new NumberFormatException();
                            }
                            v33 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).currentScreen instanceof WidgetEditorScreen;
                        }
                        catch (NumberFormatException v38) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (v33) break block73;
                        v39 = 0.0f;
                        break block75;
                    }
                    catch (NumberFormatException v40) {
                        throw new NumberFormatException();
                    }
                }
                v39 = 1.0f;
            }
            v32.j(v39, var25_18);
            this.G(context, (String)var34_23, var20_14, var21_15, StaffWidget.EnumHolder82.a(), var35_25);
            var36_28 = 17.0f;
            var37_30 = ReflectionUtil61.D(var18_13).e(var29_20, (String)var34_23) + 24.0f;
            var38_33 = StaffWidget.m.iterator();
            block52: while (var38_33.hasNext()) {
                v41 /* !! */  = var38_33.next();
                do {
                    block76: {
                        block77: {
                            var39_36 = (ReflectionUtil102)v41 /* !! */ ;
                            var40_39 = ReflectionUtil61.D(var18_13).e(var29_20, StringsKt.trim((CharSequence)var39_36.O()).toString());
                            try {
                                try {
                                    v42 = var40_39 + 7.0f;
                                    if (a <= 0L) break block76;
                                    v43 = var37_30;
                                    if (var33_22 != null) break block77;
                                    cfr_tempFixall = v42 - v43;
                                    v44 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                    if (var33_22 == null) {
                                    }
                                    ** GOTO lbl304
                                }
                                catch (NumberFormatException v45) {
                                    throw new NumberFormatException();
                                }
                                if (v44 <= 0) continue block52;
                            }
                            catch (NumberFormatException v46) {
                                throw new NumberFormatException();
                            }
                            v47 = var40_39;
                            v43 = 7.0f;
                        }
                        v42 = var37_30 = v47 + v43;
                    }
                    if (var33_22 == null) continue block52;
                    v41 /* !! */  = StaffWidget.m.iterator();
                } while (a < 0L);
            }
            var38_33 = v41 /* !! */ ;
            do {
                block80: {
                    block79: {
                        v44 = var38_33.hasNext();
lbl304:
                        // WatermarkWidget sources

                        if (v44 == 0) break;
                        var39_37 = (ReflectionUtil102)var38_33.next();
                        var40_40 = ReflectionUtil61.D(var18_13).e(var29_20, StringsKt.trim((CharSequence)var39_37.O()).toString());
                        try {
                            try {
                                if (var33_22 != null) break block78;
                                if (!var35_25) break block79;
                            }
                            catch (NumberFormatException v48) {
                                throw new NumberFormatException();
                            }
                            v49 = this.Q(var9_7) - (1.0f - var39_37.t().a()) * (float)StaffWidget.d("l", (int)18299, (long)(292071297362109570L ^ a)) - (var40_40 + 8.0f - var37_30);
                            break block80;
                        }
                        catch (NumberFormatException v50) {
                            throw new NumberFormatException();
                        }
                    }
                    v49 = this.Q(var9_7) - (1.0f - var39_37.t().a()) * (float)StaffWidget.d("l", (int)5825, (long)(7259411921762809146L ^ a));
                }
                var41_43 = v49;
                v51 = this;
                v52 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v52, (String)StaffWidget.b("r", (int)7274, (long)(2198192548160356354L ^ a)));
                WidgetBase.x(v51, v52, var41_43, var31_21, this.b(var7_6) + var36_28, var40_40 + 7.0f, 13.0f, var39_37.t().a(), false, (int)StaffWidget.d("l", (int)17363, (long)(4898851397740535849L ^ a)), null);
                var42_46 = var36_28;
                this.Y(context, StringsKt.trim((CharSequence)var39_37.O()).toString(), var4_3, var5_4, var41_43 + 3.0f, this.b(var7_6) + var42_46 + 1.0f, RenderUtil.E.e(var27_19, ColorPalette.I.M(), var39_37.t().a()), (byte)var6_5);
                var36_28 += 14.0f * var39_37.t().a();
            } while (var33_22 == null);
            this.Z(var37_30, 13.0f + var36_28);
            if (a >= 0L) {
                // empty if block
            }
        }
    }

    private static final boolean I(ReflectionUtil102 pf2) {
        int n10;
        block10: {
            block9: {
                CallSite callSite;
                block8: {
                    float f10;
                    ClickGuiState aa2;
                    long l10 = c ^ 0x30C606418EA8L;
                    long l11 = l10 ^ 0x729F39DE1433L;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-7843017905194917232L, (long)l10);
                    long cfr_ignoredFixall = 0x5121D5A026CFEF84L ^ l10;
                    Intrinsics.checkNotNullParameter(pf2, "it");
                    callSite = callSite2;
                    try {
                        aa2 = pf2.t();
                        f10 = pf2.Y() ? 0.0f : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            aa2.j(f10, l11);
                            n10 = pf2.Y();
                            if (callSite != null) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        float f11 = pf2.t().a() - 0.0f;
                        n10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite != null) break block10;
                    if (n10 > 0) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block10;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean a(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            StaffWidget.c = KeyCombiner.a(3269129447833504784L, 6194439869398730451L, MethodHandles.lookup().lookupClass()).a(161082429683195L);
                            EnumHolder135 = var27 = StaffWidget.c ^ 3958236502627L;
                            var29Fixall = EnumHolder135 ^ 130739555649175L;
                            Proxy = EnumHolder135 ^ 139760394103723L;
                            var31_2 = (int)(Proxy >>> 48);
                            var32_3 = (int)(Proxy << 16 >>> 48);
                            var33_4 = (int)(Proxy << 32 >>> 32);
                            StaffWidget.n = new HashMap<K, V>(13);
                            var18_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ShaderManager = SecretKeyFactory.getInstance("DES");
                            Internal36 = new byte[8];
                            ReflectionUtil156 = Internal36;
                            Internal36[0] = (byte)(var27 >>> 56);
                            for (var19_6 = 1; var19_6 < 8; ++var19_6) {
                                ReflectionUtil156 = ReflectionUtil156;
                                ReflectionUtil156[var19_6] = (byte)(var27 << var19_6 * 8 >>> 56);
                            }
                            var18_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                            var25_7 = new String[5];
                            var23_8 = 0;
                            var22_9 = "c\u00a4'\u0092l\u0098\u00b6\u00af\u008e\u00d8\u00fcH\u00a3v%\u00c6'O\u00f6\u00d2s\u0086B\u00f0\u00be\u0090\u00e5\u008b\u0001`\u00ac\u00c3 \u00a8qc\u008d\u00a5e\u00e5#\u00f2m*\u0084'\u00cf``\u00c1O\u00f8\u0094y\u0005\u000e3((\u00842\u0094\u00f8\u00d3c\u0010\u00833,\b \u00f5\u00c3<\u0095\u001f%\u0090i\u00ee>\u00c3";
                            var24_10 = "c\u00a4'\u0092l\u0098\u00b6\u00af\u008e\u00d8\u00fcH\u00a3v%\u00c6'O\u00f6\u00d2s\u0086B\u00f0\u00be\u0090\u00e5\u008b\u0001`\u00ac\u00c3 \u00a8qc\u008d\u00a5e\u00e5#\u00f2m*\u0084'\u00cf``\u00c1O\u00f8\u0094y\u0005\u000e3((\u00842\u0094\u00f8\u00d3c\u0010\u00833,\b \u00f5\u00c3<\u0095\u001f%\u0090i\u00ee>\u00c3".length();
                            var21_11 = 32;
                            var20_12 = -1;
lbl27:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder136 = ++var20_12;
                                EnumHolder137 = var22_9.substring(EnumHolder136, EnumHolder136 + var21_11);
                                ReflectionUtil157 = -1;
                                break block20;
                                break;
                            }
lbl32:
                            // 1 sources

                            while (true) {
                                var25_7[var23_8++] = StaffWidget.b(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                var22_9 = "\r\u00de:\u0084lQ\u0089y8N\u0004}\u00d5\u0096\u00e6\u00a3\u0010\u00f7\u00f9\f\u00e5H\u001a\u0092\u00e5\u00f5\u00b6\u00a3\u00a8\"\u008d\u0006.";
                                var24_10 = "\r\u00de:\u0084lQ\u0089y8N\u0004}\u00d5\u0096\u00e6\u00a3\u0010\u00f7\u00f9\f\u00e5H\u001a\u0092\u00e5\u00f5\u00b6\u00a3\u00a8\"\u008d\u0006.".length();
                                var21_11 = 16;
                                var20_12 = -1;
lbl41:
                                // WatermarkWidget sources

                                while (true) {
                                    RenderUtil08 = ++var20_12;
                                    EnumHolder137 = var22_9.substring(RenderUtil08, RenderUtil08 + var21_11);
                                    ReflectionUtil157 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl46:
                            // 1 sources

                            while (true) {
                                var25_7[var23_8++] = StaffWidget.b(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_13 = var18_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                        switch (ReflectionUtil157) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl58:
                            // 1 sources

                            ** continue;
                        }
                    }
                    StaffWidget.d = var25_7;
                    StaffWidget.e = new String[5];
                    StaffWidget.u = new HashMap<K, V>(13);
                    var7_14 = Cipher.getInstance("DES/CBC/NoPadding");
                    ItemUtil10 = SecretKeyFactory.getInstance("DES");
                    v10 = new byte[8];
                    v11 = v10;
                    v10[0] = (byte)(var27 >>> 56);
                    for (var8_15 = 1; var8_15 < 8; ++var8_15) {
                        v11 = v11;
                        v11[var8_15] = (byte)(var27 << var8_15 * 8 >>> 56);
                    }
                    var7_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                    var13_16 = new long[4];
                    var10_17 = 0;
                    var11_18 = "\u00bb\u00a6}X{\u0096\u009f\u0085\u00e9%\u00e5\u001c\u0007\u00cd!\u00bd";
                    var12_19 = "\u00bb\u00a6}X{\u0096\u009f\u0085\u00e9%\u00e5\u001c\u0007\u00cd!\u00bd".length();
                    var9_20 = 0;
                    while (true) {
                        var14_21 = var11_18.substring(var9_20, var9_20 += 8).getBytes("ISO-8859-1");
                        v12 = var13_16;
                        v13 = var10_17++;
                        v14 = ((long)var14_21[0] & 255L) << 56 | ((long)var14_21[1] & 255L) << 48 | ((long)var14_21[WatermarkWidget] & 255L) << 40 | ((long)var14_21[3] & 255L) << 32 | ((long)var14_21[4] & 255L) << 24 | ((long)var14_21[5] & 255L) << 16 | ((long)var14_21[6] & 255L) << 8 | (long)var14_21[7] & 255L;
                        v15 = -1;
                        break block22;
                        break;
                    }
lbl85:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_20 < var12_19) ** continue;
                        var11_18 = "\b\u0012\u00ab\u00b3\u00e7\u00afk(\u00d1\u00e6^PX\u00d1\b\u0012";
                        var12_19 = "\b\u0012\u00ab\u00b3\u00e7\u00afk(\u00d1\u00e6^PX\u00d1\b\u0012".length();
                        var9_20 = 0;
                        while (true) {
                            var14_21 = var11_18.substring(var9_20, var9_20 += 8).getBytes("ISO-8859-1");
                            v12 = var13_16;
                            v13 = var10_17++;
                            v14 = ((long)var14_21[0] & 255L) << 56 | ((long)var14_21[1] & 255L) << 48 | ((long)var14_21[WatermarkWidget] & 255L) << 40 | ((long)var14_21[3] & 255L) << 32 | ((long)var14_21[4] & 255L) << 24 | ((long)var14_21[5] & 255L) << 16 | ((long)var14_21[6] & 255L) << 8 | (long)var14_21[7] & 255L;
                            v15 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl98:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_20 < var12_19) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_22 = v14;
                var17_23 = var7_14.doFinal(new byte[]{(byte)(var15_22 >>> 56), (byte)(var15_22 >>> 48), (byte)(var15_22 >>> 40), (byte)(var15_22 >>> 32), (byte)(var15_22 >>> 24), (byte)(var15_22 >>> 16), (byte)(var15_22 >>> 8), (byte)var15_22});
                v16 = ((long)var17_23[0] & 255L) << 56 | ((long)var17_23[1] & 255L) << 48 | ((long)var17_23[WatermarkWidget] & 255L) << 40 | ((long)var17_23[3] & 255L) << 32 | ((long)var17_23[4] & 255L) << 24 | ((long)var17_23[5] & 255L) << 16 | ((long)var17_23[6] & 255L) << 8 | (long)var17_23[7] & 255L;
                switch (v15) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl111:
                    // 1 sources

                    ** continue;
                }
            }
            StaffWidget.p = var13_16;
            StaffWidget.t = new Integer[4];
            var2_24 = Cipher.getInstance("DES/CBC/NoPadding");
            v17 = SecretKeyFactory.getInstance("DES");
            v18 = new byte[8];
            v19 = v18;
            v18[0] = (byte)(var27 >>> 56);
            for (var3_25 = 1; var3_25 < 8; ++var3_25) {
                v19 = v19;
                v19[var3_25] = (byte)(var27 << var3_25 * 8 >>> 56);
            }
            break block24;
lbl125:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_24.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
        var4_27 = 5031979809978656640L;
        var6_28 = var2_24.doFinal(new byte[]{(byte)(var4_27 >>> 56), (byte)(var4_27 >>> 48), (byte)(var4_27 >>> 40), (byte)(var4_27 >>> 32), (byte)(var4_27 >>> 24), (byte)(var4_27 >>> 16), (byte)(var4_27 >>> 8), (byte)var4_27});
        ** while (true)
        var0_26 = ((long)var6_28[0] & 255L) << 56 | ((long)var6_28[1] & 255L) << 48 | ((long)var6_28[WatermarkWidget] & 255L) << 40 | ((long)var6_28[3] & 255L) << 32 | ((long)var6_28[4] & 255L) << 24 | ((long)var6_28[5] & 255L) << 16 | ((long)var6_28[6] & 255L) << 8 | (long)var6_28[7] & 255L;
        StaffWidget.i = new StaffWidget(var29Fixall);
        StaffWidget.m = new ArrayList<E>();
        StaffWidget.j = new ClickGuiState(Easing.OUT_BACK, var0_26, (short)var31_2, (short)var32_3, var33_4);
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3BDE;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])n.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/StaffWidget", exception);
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
            StaffWidget.e[n11] = StaffWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = StaffWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/StaffWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x44E;
        if (t[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = p[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])u.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    u.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/StaffWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            StaffWidget.t[n11] = n12;
        }
        return t[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = StaffWidget.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/StaffWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StaffWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StaffWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

