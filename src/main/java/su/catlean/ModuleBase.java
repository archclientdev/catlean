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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.Notifications;
import su.catlean.Internal06;
import su.catlean.gofra.Gofra;
import su.catlean.ItemUtil07;
import su.catlean.ModuleApi;
import su.catlean.interfaces.IEntity;
import su.catlean.KeyCombiner;
import su.catlean.Bind;
import su.catlean.Category;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder137;
import su.catlean.LambdaFn30;
import su.catlean.BooleanSetting;

public abstract class ModuleBase
implements ModuleApi,
Internal06 {
    static final /* synthetic */ KProperty[] h;
    @NotNull
    private final String H;
    @NotNull
    private final Category D;
    @NotNull
    private final List F;
    @NotNull
    private final List Z;
    @NotNull
    private final List a;
    @NotNull
    private final String E;
    @NotNull
    private final BooleanSetting j;
    @NotNull
    private final LambdaFn30 p;
    private static int[] G;
    private static final long ReflectionUtil17;
    private static final String[] ItemMacroSerializer;
    private static final String[] LambdaFn04;
    private static final Map JsonUtil18;
    private static final long[] ElytraFreeze;
    private static final Integer[] WorldUtil04;
    private static final Map ReflectionUtil95;

    public ModuleBase(@NotNull String id2, long a10, @NotNull Category category, @NotNull List aliases) {
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        block6: {
            StringBuilder stringBuilder;
            long l10 = a10 = ReflectionUtil17 ^ a10;
            long l11 = l10 ^ 0x5AFBE464AF12L;
            n15 = (int)(l11 >>> 32);
            n14 = (int)(l11 << 32 >>> 48);
            n13 = (int)(l11 << 48 >>> 48);
            long l12 = l10 ^ 0x2CC8295D539BL;
            n12 = (int)(l12 >>> 32);
            n11 = (int)(l12 << 32 >>> 48);
            n10 = (int)(l12 << 48 >>> 48);
            long l13 = l10 ^ 0x223DAE7CA58FL;
            Intrinsics.checkNotNullParameter(id2, (String)((Object)ModuleBase.a("f", (int)28759, (long)(0x51FEE8F112EDB078L ^ a10))));
            Intrinsics.checkNotNullParameter(category, (String)((Object)ModuleBase.a("f", (int)20552, (long)(0x7598213C81E9066L ^ a10))));
            Intrinsics.checkNotNullParameter(aliases, (String)((Object)ModuleBase.a("f", (int)12906, (long)(0x3AEDBFFCCB7BF251L ^ a10))));
            this.H = id2;
            this.D = category;
            this.F = aliases;
            this.Z = new ArrayList();
            this.a = new ArrayList();
            StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
            ModuleBase k92 = this;
            boolean bl2 = false;
            Object object = new String[]{"-"};
            object = StringsKt.split$default((CharSequence)this.H, (String[])object, false, 0, (int)ModuleBase.d("y", (int)253, (long)(0x43EB36D55E2CAA03L ^ a10)), null);
            boolean bl3 = false;
            Iterator iterator2 = object.iterator();
            while (iterator2.hasNext()) {
                String string;
                int n16;
                Object t10 = iterator2.next();
                String string2 = (String)t10;
                boolean bl4 = false;
                if (a10 <= 0L) break block6;
                StringBuilder stringBuilder3 = stringBuilder2;
                String string3 = string2;
                try {
                    n16 = ((CharSequence)string3).length();
                    if (a10 >= 0L) {
                        n16 = n16 > 0 ? 1 : 0;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                if (n16 != 0) {
                    char c10 = string3.charAt(0);
                    StringBuilder stringBuilder4 = new StringBuilder();
                    StringBuilder stringBuilder5 = stringBuilder3;
                    int n17 = 0;
                    String string4 = String.valueOf(c10);
                    Intrinsics.checkNotNull(string4, (String)((Object)ModuleBase.a("f", (int)11521, (long)(0xB3EEDB18924ED37L ^ a10))));
                    String string5 = string4.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string5, (String)((Object)ModuleBase.a("f", (int)12590, (long)(0x5022E4FA7F85711EL ^ a10))));
                    CharSequence charSequence = string5;
                    stringBuilder3 = stringBuilder5;
                    StringBuilder stringBuilder6 = stringBuilder4.append((Object)charSequence);
                    String string6 = string3;
                    n17 = 1;
                    String string7 = string6.substring(n17);
                    Intrinsics.checkNotNullExpressionValue(string7, (String)((Object)ModuleBase.a("f", (int)14978, (long)(0x223D3E0409D37AB7L ^ a10))));
                    string = stringBuilder6.append(string7).toString();
                } else {
                    string = string3;
                }
                stringBuilder3.append(string);
                stringBuilder2.append((char)ModuleBase.d("y", (int)32219, (long)(0x48C0935AEA05D721L ^ a10)));
                StringsKt.trim(stringBuilder2);
                if (a10 > 0L) continue;
                break;
            }
            k92.E = stringBuilder.toString();
            this.j = SettingFactory.R(this, (String)((Object)ModuleBase.a("f", (int)6976, (long)(0x7639BD565CD9DB78L ^ a10))), false, null, null, (int)ModuleBase.d("y", (int)27657, (long)(0x35BCA82735646F0L ^ a10)), l13, null);
        }
        Object var14_29 = null;
        CallSite callSite = ModuleBase.d("y", (int)15828, (long)(0x2B3A08FFA6AE9728L ^ a10));
        Function0 function0 = null;
        SettingGroup pj2 = null;
        Bind n_2 = new Bind(0, n12, (char)n11, false, (char)n10, false, (int)ModuleBase.d("y", (int)20269, (long)(0x70792C415032E5D6L ^ a10)), null);
        CallSite callSite2 = ModuleBase.a("f", (int)12650, (long)(0x2DE047D8FB14F156L ^ a10));
        ModuleApi il2 = this;
        this.p = SettingFactory.b(n15, il2, (String)((Object)callSite2), (char)n14, n_2, pj2, function0, (int)callSite, var14_29, (short)n13);
    }

    public /* synthetic */ k9(long l10, String string, Category p52, List list, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x3B02B8E41E53L;
        if ((n10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, l11, p52, list);
    }

    @NotNull
    public final String D() {
        return this.H;
    }

    @NotNull
    public final Category X() {
        return this.D;
    }

    @NotNull
    public final List z() {
        return this.F;
    }

    @Override
    @NotNull
    public List B() {
        return this.Z;
    }

    @Override
    @NotNull
    public List F() {
        return this.a;
    }

    @NotNull
    public final String g() {
        return this.E;
    }

    public boolean Z(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x7771FECF2B4FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.j.k((short)n10, this, h[0], (short)n11, n12);
    }

    public void L(long a10, boolean bl2) {
        long l10 = (a10 = ReflectionUtil17 ^ a10) ^ 0x4EAC0EE68C38L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        this.j.P(this, n10, h[0], (short)n11, bl2, (short)n12);
    }

    @NotNull
    public Bind E(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x5CAFED1A6B2L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Bind)this.p.k((short)n12, this, h[1], (short)n13, n14);
    }

    public void r(int a10, char a11, char a12, @NotNull Bind n_2) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x1391CD9418E5L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(n_2, (String)((Object)ModuleBase.a("f", (int)13622, (long)(0x74EF8AE7A31CAA01L ^ l10))));
        this.p.P(this, n10, h[1], (short)n11, n_2, (short)n12);
    }

    public final boolean O(long l10) {
        boolean bl2;
        block5: {
            block4: {
                long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0xE6FA0205CB1L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 48);
                int n12 = (int)(l11 << 32 >>> 32);
                try {
                    try {
                        if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player == null || Mc.H((short)((short)n10), (short)((short)n11), (int)n12).world == null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = true;
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public void o(short s10, char c10, int n10) {
        block8: {
            ModuleBase k92;
            long l10;
            block6: {
                long l11;
                long l12 = l11 = (long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32;
                long l13 = l12 ^ 0x29F8E0C19DC5L;
                int n11 = (int)(l13 >>> 32);
                int n12 = (int)(l13 << 32 >>> 40);
                int n13 = (int)(l13 << 56 >>> 56);
                long l14 = l12 ^ 0x6B30D0BA365EL;
                l10 = l12 ^ 0x400962F48737L;
                CallSite callSite = ReflectionInterop.a("A", (long)5423072991974404690L, (long)l11);
                try {
                    block7: {
                        try {
                            try {
                                k92 = this;
                                if (callSite == null) break block6;
                                if (!k92.Z(l14)) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            this.l(n11, n12, (byte)n13);
                            if (callSite != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    k92 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            k92.N(l10);
        }
    }

    @Override
    public void N(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0x7087B7034CA7L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 40);
        int n12 = (int)(l12 << 56 >>> 56);
        long l13 = l11 ^ 0x188CD15EA604L;
        long l14 = l11 ^ 0x1E7E03F56E24L;
        long l15 = l11 ^ 0x3A29AB09A2BL;
        int n13 = (int)(l15 >>> 48);
        int n14 = (int)(l15 << 16 >>> 48);
        int n15 = (int)(l15 << 32 >>> 32);
        this.L(l13, true);
        Gofra.INSTANCE.unplug(this);
        Gofra.INSTANCE.plug(this);
        this.n(l14);
        Notifications.m(Notifications.e, n10, this.E, n11, ItemUtil07.P(this, (short)n13, (short)n14, n15, (String)((Object)ModuleBase.a("f", (int)27362, (long)(0x1E894879D3A66240L ^ l10))), new Object[0], true), 1, EnumHolder137.ENABLED, null, (int)ModuleBase.d("y", (int)2494, (long)(0x74AE86DA43BDEBD0L ^ l10)), null, (byte)n12);
    }

    public final void K(int a10, char a11, short a12, @NotNull String message) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ ReflectionUtil17;
        long l12 = l11 ^ 0x71EFBC157EDFL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 40);
        int n12 = (int)(l12 << 56 >>> 56);
        long l13 = l11 ^ 0x3A5233287F7FL;
        int n13 = (int)(l13 >>> 32);
        int n14 = (int)(l13 << 32 >>> 48);
        int n15 = (int)(l13 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(message, (String)((Object)ModuleBase.a("f", (int)2237, (long)(0x33C100D79F43643FL ^ l10))));
        this.l(n10, n11, (byte)n12);
        ItemUtil07.F(this, n13, n14, message, false, WatermarkWidget, null, n15);
    }

    @Override
    public void l(int n10, int n11, byte by2) {
        long l10;
        long l11 = l10 = (long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56;
        long l12 = l11 ^ 0x24F4A7C5EDFCL;
        long l13 = l11 ^ 0x197635365655L;
        int n12 = (int)(l13 >>> 32);
        int n13 = (int)(l13 << 32 >>> 40);
        int n14 = (int)(l13 << 56 >>> 56);
        long l14 = l11 ^ 0x717D536BBCF6L;
        long l15 = l11 ^ 0x6A53188580D9L;
        int n15 = (int)(l15 >>> 48);
        int n16 = (int)(l15 << 16 >>> 48);
        int n17 = (int)(l15 << 32 >>> 32);
        this.L(l14, false);
        Gofra.INSTANCE.unplug(this);
        this.a(l12);
        Notifications.m(Notifications.e, n12, this.E, n13, ItemUtil07.P(this, (short)n15, (short)n16, n17, (String)((Object)ModuleBase.a("f", (int)31721, (long)(0x49D741B0AA31E9BEL ^ l10))), new Object[0], true), 1, EnumHolder137.DISABLED, null, (int)ModuleBase.d("y", (int)20421, (long)(0x451B6FB95E9FB75EL ^ l10)), null, (byte)n14);
    }

    public void n(long l10) {
    }

    public void a(long l10) {
    }

    @NotNull
    public final Vec3d W(long a10, @NotNull Entity $this$pos) {
        a10 = ReflectionUtil17 ^ a10;
        Intrinsics.checkNotNullParameter($this$pos, (String)((Object)ModuleBase.a("f", (int)22380, (long)(0x615AF8D42652BA21L ^ a10))));
        Vec3d vec3d = ((IEntity)$this$pos).catLean$getPosition();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)ModuleBase.a("f", (int)21947, (long)(0x4402E293408038FBL ^ a10))));
        return vec3d;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ModuleBase.bb = KeyCombiner.a(5728339455775791772L, 5216166332722871906L, MethodHandles.lookup().lookupClass()).a(25018447325021L);
                        var20 = ModuleBase.bb ^ 29249560540116L;
                        ModuleBase.eb = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[4], (long)-2900936646552644602L, (long)var20);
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
                        var18_3 = new String[18];
                        var16_4 = 0;
                        var15_5 = "\u0086\u00adWJ\u00ec%\u0082\u00f4\u00fd\u0088\u00afX\u0092Z\u00a8\u00ee\u0018\u00f9\u0097\u00c5a\u00aa\u00abe8\u00aa$\u0084\u00f5\u00e4\u00b6e\u00b9\u00a7\u00a8R\u00c4\u00d98\u00aaA\u0010K(\u00ce1\u00c6\u0001.\u0000&i\u009c\u001a\u001c)aG\u0010v\u00c3\u0082\u00da\u00c6\u007f\u00d5%\u0083}k\u00cc7\u00e4\u0096:\u0010\u0013\u0012YGH\u00d3\u00a1\u008f\u00bb\u00d5!f\u00be\u0096\u00e8\u00df\u0010ZV}\u009ay\u00b8\u00e7\u00fe\u00811\u000b\u00f9\u00c9VC\u00168\u001de\u00d906#\u0088\u00b1m\u00efR\u0085`R\\q\u0017\u00d7s\u0091n\u00bb\u0000R#r\u00c1L\u00d1\u00b2#\u0010e\u00a8\u00ea`\u00ebL\u00a9\u00d8\u0019)\u00ca3\u0096\u00f8\u00c3\u00aa\u00e6\f\u00bf\u00f9\u00f2\t\u00e1]\u0010\u00fe\u00f6\u00119\u0001B\u00ad\u0084\u00b6\u0080\u0092\u0000\u008a'<\u00d0\u0018\u00c1\u008d\u0091\u00ba}o\u00d5\u00f3C\u0092\u00a9\u00cc\u00ec\u00b0G\u00bd\u00a9\u0092\u0003\u00fe^3\u00e5_X\u00a7\u0016H\u00e6\u00d7\u00f3\u00e5\\\u00c9\u009aeP*\u00a4\u009b\u0017c\u00ca0q\u00cc\u009f\u00fe\u00b6\u00c2#M*\u00cb\u00ab\u00a5\u0016;\r\u009cBP!'\u008e\u00c3\u001d\u00f2m2\u001d\u00b29gz_\u00eb\u00d0\u00cc\u00b68\u00ed\u00a9\u00a5\u00b0A\u00c3\u00e4\u00d3\u0018}\u0087\u00d2\n\u00d0\u000b\fq+\u00fb\u0085.\u009bl\u00a8\u0003R\"\u00ef^\u009d/p d\u0017\u001c_\u00fcw\u00b1\u00e3_&\u0085e\u00fd\u008e\u0098\u00df\u00f7\u0000\u00f3\u0084\u00fe\u0012\u0099\u0003\u00edVXUf\u0087\u001b\u0084\u0010\u008dO\u00f8\u00fc^\u0016\u00aa\u0080\u008c\u00a0I\n\u00d3\u00b0\u00b6a\u0010|\u00f0_Q\u0090\u001b\u00da'$\u0007\u00b3\u00ebV2.\u00980\u00013G\u00c0\u00da\u00b9\u00e0\u00daZq\u00f47$\u00a5\u009a\u00895\u00cd6\u00d2\u00c0d\u00c9|\u009dH`\u00b9V\u00b2m\u008e\u0000\u00d8\r;\u00ba\u00c2\u009b\u00953\u00baG\u0086\u0089z\u00f5\u0005\u0010\u008d!AJQw#\f\u00a4A\u00cbL\u00dc\u00b6\u00f8\u00dd(*\u0006\u0001\u00c9*\u0002\u00a1\u008e\u0091Rn\u0088\u00a9!A\u00c3\u00c9\u00e5\u00c4\u00d5y\r\u00e6(\u00f8*\u0095\u0013\u00ab\u00c0@\u00ad\u00aa\u001f\u007f\u00f9\u0002\u00ab\u00e2\u00c4";
                        var17_6 = "\u0086\u00adWJ\u00ec%\u0082\u00f4\u00fd\u0088\u00afX\u0092Z\u00a8\u00ee\u0018\u00f9\u0097\u00c5a\u00aa\u00abe8\u00aa$\u0084\u00f5\u00e4\u00b6e\u00b9\u00a7\u00a8R\u00c4\u00d98\u00aaA\u0010K(\u00ce1\u00c6\u0001.\u0000&i\u009c\u001a\u001c)aG\u0010v\u00c3\u0082\u00da\u00c6\u007f\u00d5%\u0083}k\u00cc7\u00e4\u0096:\u0010\u0013\u0012YGH\u00d3\u00a1\u008f\u00bb\u00d5!f\u00be\u0096\u00e8\u00df\u0010ZV}\u009ay\u00b8\u00e7\u00fe\u00811\u000b\u00f9\u00c9VC\u00168\u001de\u00d906#\u0088\u00b1m\u00efR\u0085`R\\q\u0017\u00d7s\u0091n\u00bb\u0000R#r\u00c1L\u00d1\u00b2#\u0010e\u00a8\u00ea`\u00ebL\u00a9\u00d8\u0019)\u00ca3\u0096\u00f8\u00c3\u00aa\u00e6\f\u00bf\u00f9\u00f2\t\u00e1]\u0010\u00fe\u00f6\u00119\u0001B\u00ad\u0084\u00b6\u0080\u0092\u0000\u008a'<\u00d0\u0018\u00c1\u008d\u0091\u00ba}o\u00d5\u00f3C\u0092\u00a9\u00cc\u00ec\u00b0G\u00bd\u00a9\u0092\u0003\u00fe^3\u00e5_X\u00a7\u0016H\u00e6\u00d7\u00f3\u00e5\\\u00c9\u009aeP*\u00a4\u009b\u0017c\u00ca0q\u00cc\u009f\u00fe\u00b6\u00c2#M*\u00cb\u00ab\u00a5\u0016;\r\u009cBP!'\u008e\u00c3\u001d\u00f2m2\u001d\u00b29gz_\u00eb\u00d0\u00cc\u00b68\u00ed\u00a9\u00a5\u00b0A\u00c3\u00e4\u00d3\u0018}\u0087\u00d2\n\u00d0\u000b\fq+\u00fb\u0085.\u009bl\u00a8\u0003R\"\u00ef^\u009d/p d\u0017\u001c_\u00fcw\u00b1\u00e3_&\u0085e\u00fd\u008e\u0098\u00df\u00f7\u0000\u00f3\u0084\u00fe\u0012\u0099\u0003\u00edVXUf\u0087\u001b\u0084\u0010\u008dO\u00f8\u00fc^\u0016\u00aa\u0080\u008c\u00a0I\n\u00d3\u00b0\u00b6a\u0010|\u00f0_Q\u0090\u001b\u00da'$\u0007\u00b3\u00ebV2.\u00980\u00013G\u00c0\u00da\u00b9\u00e0\u00daZq\u00f47$\u00a5\u009a\u00895\u00cd6\u00d2\u00c0d\u00c9|\u009dH`\u00b9V\u00b2m\u008e\u0000\u00d8\r;\u00ba\u00c2\u009b\u00953\u00baG\u0086\u0089z\u00f5\u0005\u0010\u008d!AJQw#\f\u00a4A\u00cbL\u00dc\u00b6\u00f8\u00dd(*\u0006\u0001\u00c9*\u0002\u00a1\u008e\u0091Rn\u0088\u00a9!A\u00c3\u00c9\u00e5\u00c4\u00d5y\r\u00e6(\u00f8*\u0095\u0013\u00ab\u00c0@\u00ad\u00aa\u001f\u007f\u00f9\u0002\u00ab\u00e2\u00c4".length();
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
                            var18_3[var16_4++] = ModuleBase.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00fa\u00f9\u0004>\u009d\u00ea\u00ce\u00ab\u00c4\u0084\u009b}\u00fbcC\u0083\u0018Q?\u008aGn\u0083p\u00ceIV\u0096\u0003Fa\\\u008e\u00ba\u008a\u000e}\u0016R\u00b6\u008c";
                            var17_6 = "\u00fa\u00f9\u0004>\u009d\u00ea\u00ce\u00ab\u00c4\u0084\u009b}\u00fbcC\u0083\u0018Q?\u008aGn\u0083p\u00ceIV\u0096\u0003Fa\\\u008e\u00ba\u008a\u000e}\u0016R\u00b6\u008c".length();
                            var14_7 = 16;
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
                            var18_3[var16_4++] = ModuleBase.a(var19_9).intern();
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
                ModuleBase.cb = var18_3;
                ModuleBase.db = new String[18];
                ModuleBase.mb = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "E~P\u007f\u00f3\u00b4\u009fJ\u008f\u00a7\u00d2\u009f|\u00b3\u0094\u0001\u00e4\u00d0\u00b0\u0002\u008f\u00ad\u00df\u00f4\n\u00f9\u00f9N\u00a7|;\rV\u00af\u0013\u008d~\u00bbu\u0096";
                var5_15 = "E~P\u007f\u00f3\u00b4\u009fJ\u008f\u00a7\u00d2\u009f|\u00b3\u0094\u0001\u00e4\u00d0\u00b0\u0002\u008f\u00ad\u00df\u00f4\n\u00f9\u00f9N\u00a7|;\rV\u00af\u0013\u008d~\u00bbu\u0096".length();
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
                    var4_14 = "f\u00a3\u00cc\u0014B\u00a0\u00fc\u00bbq\u007f\u00bfq\u0089\u0005\u008c\u0019";
                    var5_15 = "f\u00a3\u00cc\u0014B\u00a0\u00fc\u00bbq\u007f\u00bfq\u0089\u0005\u008c\u0019".length();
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
        ModuleBase.ElytraFreeze = var6_12;
        ModuleBase.lb = new Integer[7];
        var22_20 = new KProperty[WatermarkWidget];
        342439542536627693L ^ var20;
        5835742819297992851L ^ var20;
        var22_20[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ModuleBase.class, "enabled", "getEnabled()Z", 0));
        7958405696460146288L ^ var20;
        7365364218498282261L ^ var20;
        var22_20[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ModuleBase.class, "bind", "getBind()Lsu/catlean/Bind;", 0));
        ModuleBase.h = var22_20;
    }

    public static void I(int[] nArray) {
        G = nArray;
    }

    public static int[] q() {
        return G;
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

    private static String c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4510;
        if (LambdaFn04[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])JsonUtil18.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    JsonUtil18.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ModuleBase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = ItemMacroSerializer[n11].getBytes("ISO-8859-1");
            ModuleBase.db[n11] = ModuleBase.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return LambdaFn04[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ModuleBase.c(n10, l10);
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
            throw new RuntimeException("su/catlean/ModuleBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int f(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2FD5;
        if (WorldUtil04[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = ElytraFreeze[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ReflectionUtil95.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ReflectionUtil95.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ModuleBase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ModuleBase.lb[n11] = n12;
        }
        return WorldUtil04[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ModuleBase.f(n10, l10);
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
            throw new RuntimeException("su/catlean/ModuleBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleBase.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

