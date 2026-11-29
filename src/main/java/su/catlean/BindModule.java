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

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.lang.invoke.CallSite;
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
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil05;
import su.catlean.LambdaFn13;
import su.catlean.ReflectionUtil75;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Bind;
import su.catlean.ReflectionUtil99;
import su.catlean.KeyNames;
import su.catlean.ReflectionInterop;
import su.catlean.ConfigParser;
import su.catlean.UI;

public final class BindModule
extends ReflectionUtil05 {
    @NotNull
    public static final BindModule B;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;

    private BindModule(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ a;
        long l12 = l11 ^ 0x8164AB8DF5DL;
        long cfr_ignored_0 = 0x41EE4BAE5A78BF98L ^ l11;
        super("bind", l12);
    }

    @Override
    public void T(long a10, @NotNull LiteralArgumentBuilder builder) {
        block4: {
            boolean bl2;
            block6: {
                block5: {
                    long l10 = a10;
                    long l11 = l10 ^ 0x82178E1CF76L;
                    int n10 = (int)(l11 >>> 32);
                    int n11 = (int)(l11 << 32 >>> 48);
                    int n12 = (int)(l11 << 48 >>> 48);
                    long l12 = l10 ^ 0x3FF73AC42688L;
                    Intrinsics.checkNotNullParameter(builder, (String)((Object)BindModule.b("r", (int)2992, (long)(0x1986BBD185410BA7L ^ a10))));
                    CallSite callSite = ReflectionInterop.a("A", (long)7068705035015248562L, (long)a10);
                    RequiredArgumentBuilder requiredArgumentBuilder = this.k((String)((Object)BindModule.b("r", (int)19127, (long)(0x6DD5C2367C674AB9L ^ a10))), n10, (char)n11, LambdaFn13.I.a(), (short)n12);
                    CallSite callSite2 = BindModule.b("r", (int)7557, (long)(0x272D85722D6E9D87L ^ a10));
                    StringArgumentType stringArgumentType = StringArgumentType.word();
                    Intrinsics.checkNotNullExpressionValue(stringArgumentType, (String)((Object)BindModule.b("r", (int)19018, (long)(0x77E1DFF28568CA41L ^ a10))));
                    ArgumentType argumentType = (ArgumentType)stringArgumentType;
                    builder.then(requiredArgumentBuilder.then(this.k((String)((Object)callSite2), n10, (char)n11, argumentType, (short)n12).executes(BindModule::z)));
                    builder.then(this.t(l12, (String)((Object)BindModule.b("r", (int)10270, (long)(0xEC8775D0A43A812L ^ a10)))).executes(BindModule::Y));
                    CallSite callSite3 = callSite;
                    try {
                        try {
                            builder.then(this.t(l12, (String)((Object)BindModule.b("r", (int)27106, (long)(0x444601BB5071E9EDL ^ a10)))).executes(BindModule::Q));
                            builder.then(this.t(l12, (String)((Object)BindModule.b("r", (int)27900, (long)(0x5D1A90C8B3A3ECF4L ^ a10)))).executes(BindModule::R));
                            builder.executes(BindModule::S);
                            if (ReflectionInterop.a("A", (long)7111170191843813317L, (long)a10) != null) break block4;
                            if (callSite3 == false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)7085603960115922699L, (long)a10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private static final int z(CommandContext var0) {
        block29: {
            block24: {
                block23: {
                    block22: {
                        block20: {
                            block21: {
                                block26: {
                                    block27: {
                                        block18: {
                                            block19: {
                                                EnumHolder135 = var1Fixall = BindModule.a ^ 81546960422282L;
                                                var3_2 = EnumHolder135 ^ 51072073211471L;
                                                var5_3 = EnumHolder135 ^ 49562704253810L;
                                                Proxy = EnumHolder135 ^ 17624247280551L;
                                                var7_4 = (int)(Proxy >>> 32);
                                                var8_5 = (int)(Proxy << 32 >>> 48);
                                                var9_6 = (int)(Proxy << 48 >>> 48);
                                                ShaderManager = EnumHolder135 ^ 65211626716641L;
                                                var10_7 = (int)(ShaderManager >>> 32);
                                                var11_8 = (int)(ShaderManager << 32 >>> 48);
                                                var12_9 = (int)(ShaderManager << 48 >>> 48);
                                                var13_10 = EnumHolder135 ^ 97912989314903L;
                                                Internal36 = EnumHolder135 ^ 26166296736284L;
                                                var15_11 = (int)(Internal36 >>> 32);
                                                var16_12 = (int)(Internal36 << 32 >>> 48);
                                                var17_13 = (int)(Internal36 << 48 >>> 48);
                                                var18_14 = EnumHolder135 ^ 121315058847258L;
                                                var20_15 = EnumHolder135 ^ 1224775044221L;
                                                742907342857618936L ^ var1Fixall;
                                                var24_16 = (ModuleBase)var0.getArgument("module", ModuleBase.class);
                                                var23_17 = true;
                                                5802966147831498748L ^ var1Fixall;
                                                var25_18 = (String)var0.getArgument("key", String.class);
                                                ReflectionUtil156 = var25_18;
                                                if (!var23_17) break block18;
                                                try {
                                                    block25: {
                                                        if (ReflectionUtil156 != null) break block19;
                                                        break block25;
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    683581671750326124L ^ var1Fixall;
                                                    BindModule.B.O(ReflectionUtil99.s.G("commands.bind.no-such-button", var13_10, new Object[0]), var18_14);
                                                    return 1;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ReflectionUtil156 = var25_18;
                                        }
                                        1704996150563501964L ^ var1Fixall;
                                        ReflectionUtil157 = StringsKt.equals(ReflectionUtil156, "none", true);
                                        if (!var23_17) break block20;
                                        if (ReflectionUtil157 != 0) break block26;
                                        break block27;
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        block28: {
                                            2658623916330377587L ^ var1Fixall;
                                            ItemUtil10 = StringsKt.equals(var25_18, "null", true);
                                            if (!var23_17) ** GOTO lbl105
                                            break block28;
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        if (ItemUtil10 == 0) break block21;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ReflectionUtil157 = -1;
                                break block20;
                            }
                            try {
                                v12 = var25_18.toLowerCase(Locale.ROOT);
                                1188037422722339126L ^ var1Fixall;
                                Intrinsics.checkNotNullExpressionValue(v12, "toLowerCase(...)");
                                1885967447574273204L ^ var1Fixall;
                                ItemUtil10 = InputUtil.fromTranslationKey((String)("key.keyboard." + v12)).getCode();
lbl105:
                                // WatermarkWidget sources

                                var27_19 = ItemUtil10;
                            }
                            catch (NumberFormatException var28_20) {
                                8170189173643801734L ^ var1Fixall;
                                BindModule.B.O(ReflectionUtil99.s.G("commands.bind.no-such-button", var13_10, new Object[0]), var18_14);
                                return 1;
                            }
                            ReflectionUtil157 = var27_19;
                        }
                        var26_21 = ReflectionUtil157;
                        try {
                            try {
                                v13 = var26_21;
                                if (!var23_17) break block22;
                                if (v13 != 0) break block23;
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                            8170189173643801734L ^ var1Fixall;
                            BindModule.B.O(ReflectionUtil99.s.G("commands.bind.no-such-button", var13_10, new Object[0]), var18_14);
                            v13 = 1;
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                    }
                    return v13;
                }
                try {
                    v16 = var24_16;
                    v17 = v18;
                    v19 = v18;
                    v20 = var26_21;
                    v21 = false;
                    if (Intrinsics.areEqual(var25_18, "M") || !StringsKt.contains$default((CharSequence)var25_18, "M", false, WatermarkWidget, null)) break block24;
                }
                catch (NumberFormatException v22) {
                    throw new NumberFormatException();
                }
                v23 = true;
                break block29;
            }
            v23 = false;
        }
        v17(v20, v21, v23);
        var22_22 = v19;
        v16.r(var10_7, (char)var11_8, (char)var12_9, var22_22);
        3309422087097755565L ^ var1Fixall;
        v24 = var25_18.toUpperCase(Locale.ROOT);
        353656967608963677L ^ var1Fixall;
        Intrinsics.checkNotNullExpressionValue(v24, "toUpperCase(...)");
        BindModule.B.n(var7_4, (Text)ReflectionUtil75.Q(var20_15, ReflectionUtil75.r(ReflectionUtil75.e(var15_11, ReflectionUtil75.f(var3_2), (short)var16_12, var24_16.g(), (char)var17_13), var5_3, ReflectionUtil99.s.G("commands.bind.bound-AutoArmor", var13_10, new Object[0])), v24), var8_5, (char)var9_6);
        return 1;
    }

    private static final int Y(CommandContext commandContext) {
        int n10;
        block8: {
            long l10;
            long l11 = l10 = a ^ 0x381937401AE8L;
            long l12 = l11 ^ 0x90C860D8C95L;
            long l13 = l11 ^ 0x554F757FACCEL;
            int n11 = (int)(l13 >>> 56);
            int n12 = (int)(l13 << 8 >>> 32);
            int n13 = (int)(l13 << 40 >>> 40);
            long l14 = l11 ^ 0x2B3EB229B035L;
            long l15 = l11 ^ 0x1C664A26D178L;
            long cfr_ignored_0 = 0x44A8FC4FF65A0533L ^ l10;
            StringBuilder stringBuilder = new StringBuilder(ReflectionUtil99.s.G("commands.bind.binds", l14, new Object[0]));
            Iterator iterator2 = ConfigParser.w.r().iterator();
            long cfr_ignoredFixall = 0x2309AB0A3F7B33C9L ^ l10;
            Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
            Iterator iterator3 = iterator2;
            boolean bl2 = false;
            block6: while (true) {
                boolean bl3 = iterator3.hasNext();
                while (bl3) {
                    String string;
                    StringBuilder stringBuilder2;
                    block9: {
                        block10: {
                            Object e10 = iterator3.next();
                            long cfr_ignored_2 = 0x14F095F04DF45FB8L ^ l10;
                            Intrinsics.checkNotNullExpressionValue(e10, "next(...)");
                            ModuleBase k92 = (ModuleBase)e10;
                            try {
                                long cfr_ignored_3 = 0xAA6B8D3771B848EL ^ l10;
                                n10 = Intrinsics.areEqual(KeyNames.K.m(k92.E((byte)n11, n12, n13).y(), l12), "None") ? 1 : 0;
                                if (bl2) break block8;
                                if (bl2) continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (n10 != 0) continue block6;
                            try {
                                try {
                                    long cfr_ignored_4 = 0x613D41D843A3916AL ^ l10;
                                    stringBuilder2 = stringBuilder.append("\n" + k92.g()).append("-> ");
                                    string = KeyNames.K.m(k92.E((byte)n11, n12, n13).y(), l12);
                                    if (bl2) break block9;
                                    stringBuilder2 = stringBuilder2.append(string);
                                    if (!k92.E((byte)n11, n12, n13).J()) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                long cfr_ignored_5 = 0x7D1111DAD46D9B3FL ^ l10;
                                string = "[hold]";
                                break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        string = "";
                    }
                    stringBuilder2.append(string);
                    if (bl2) break block6;
                    continue block6;
                }
                break;
            }
            String string = stringBuilder.toString();
            long cfr_ignored_6 = 0x4C555B51F8E45A58L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            B.O(string, l15);
            n10 = 1;
        }
        return n10;
    }

    private static final int Q(CommandContext commandContext) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Iterable iterable;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        long l10;
        block8: {
            long l11 = l10 = a ^ 0x5A1157146B13L;
            long l12 = l11 ^ 0x1DFDE4667AABL;
            n15 = (int)(l12 >>> 32);
            n14 = (int)(l12 << 32 >>> 48);
            n13 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x2B74B557D378L;
            n12 = (int)(l13 >>> 32);
            n11 = (int)(l13 << 32 >>> 48);
            n10 = (int)(l13 << 48 >>> 48);
            iterable = ConfigParser.w.r();
            bl4 = false;
            Iterable iterable2 = iterable;
            Collection collection = new ArrayList();
            bl3 = true;
            boolean bl5 = false;
            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                boolean bl6;
                Object t10;
                block9: {
                    block10: {
                        t10 = iterator2.next();
                        ModuleBase k92 = (ModuleBase)t10;
                        boolean bl7 = false;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(k92, UI.e);
                                if (!bl3) break block8;
                                if (!bl3) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (bl2) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl6 = true;
                        break block9;
                    }
                    bl6 = false;
                }
                if (!bl6) continue;
                collection.add(t10);
                if (bl3) continue;
                break;
            }
            iterable = (List)collection;
            bl2 = false;
        }
        bl4 = bl2;
        for (Collection collection : iterable) {
            ModuleBase k93 = (ModuleBase)((Object)collection);
            boolean bl8 = false;
            long cfr_ignored_0 = 0x5BDCAB9BD4254D77L ^ l10;
            Bind n_2 = new Bind(0, n15, (char)n14, false, (char)n13, false, 7, null);
            try {
                k93.r(n12, (char)n11, (char)n10, n_2);
                if (bl3 && bl3) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return 1;
    }

    private static final int R(CommandContext commandContext) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Iterable iterable;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        long l10;
        block8: {
            long l11 = l10 = a ^ 0x1E74CBF84F5FL;
            long l12 = l11 ^ 0x5998788A5EE7L;
            n15 = (int)(l12 >>> 32);
            n14 = (int)(l12 << 32 >>> 48);
            n13 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x6F1129BBF734L;
            n12 = (int)(l13 >>> 32);
            n11 = (int)(l13 << 32 >>> 48);
            n10 = (int)(l13 << 48 >>> 48);
            iterable = ConfigParser.w.r();
            bl4 = false;
            bl3 = false;
            Iterable iterable2 = iterable;
            Collection collection = new ArrayList();
            boolean bl5 = false;
            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                boolean bl6;
                Object t10;
                block9: {
                    block10: {
                        t10 = iterator2.next();
                        ModuleBase k92 = (ModuleBase)t10;
                        boolean bl7 = false;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(k92, UI.e);
                                if (bl4) break block8;
                                if (bl4) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (bl2) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl6 = true;
                        break block9;
                    }
                    bl6 = false;
                }
                if (!bl6) continue;
                collection.add(t10);
                if (!bl4) continue;
                break;
            }
            iterable = (List)collection;
            bl2 = false;
        }
        bl3 = bl2;
        for (Collection collection : iterable) {
            ModuleBase k93 = (ModuleBase)((Object)collection);
            boolean bl8 = false;
            long cfr_ignored_0 = 0x78B1E8E56D73E5A1L ^ l10;
            Bind n_2 = new Bind(0, n15, (char)n14, false, (char)n13, false, 7, null);
            try {
                k93.r(n12, (char)n11, (char)n10, n_2);
                if (!bl4 && !bl4) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return 1;
    }

    private static final int S(CommandContext commandContext) {
        long l10 = a ^ 0x6F5CE6797C1BL;
        long l11 = l10 ^ 0x4B239B1FB78BL;
        long cfr_ignored_0 = 0x3BC66D35630F57B7L ^ l10;
        B.O(Formatting.RED + "bind <id> <key> / bind list / bind clear", l11);
        return 1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        BindModule.a = KeyCombiner.a(-7481986105458020513L, 8730401415250025727L, MethodHandles.lookup().lookupClass()).a(129630904249585L);
                        var20 = BindModule.a ^ 35351242604728L;
                        EnumHolder135 = var20 ^ 34762464759707L;
                        var22Fixall = (int)(EnumHolder135 >>> 48);
                        var23_2 = EnumHolder135 << 16 >>> 16;
                        BindModule.g = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[26];
                        var16_6 = 0;
                        var15_7 = "\u009c\u00a5u\u00ddIN\u00be\u00b2hKU\u008a]\u00e8~\u00f1\u00d0\u00d8\u00bbQQ\u00e6\u00a9@\u0018\u00d0qD\u00f2y\u0019\u001f\u00aco:(\u0000{v\u00f1(9\u0087\u00c9\u00a4\u00dcBn\b\u00fd\u00bf\u00fa\u00c2Y\u00f6\u0089\u00da\u0002\u0087.\u00c8\boALAxH0`,\u0012:\u00bb\u00b9n\u00f4\u0081R\u00faK\u0010\u00d2(\u00e6\b\u00a0Bz\u00e80\u0085\u00b6\u001b\u00b3\u0089/\u00f4\u0010\u00f5Q7h\u00d1w\u00b8@\u00fa\u0007%\f\u0018Jk\u009c\u0010>rY\u00ee\u00bd\u00deA\u00c9`Q\u008c\u00cb\u00cb\u0003\u00f6\u0092\u0010\u00c2\u00b0\u00b3x\u00e0\u00ca\u00a3\u00ca)a\u00eeE(\u00eam88G\u00fe$h7\u0085A\u00e7izq\u00b7w\u00ee\u00df5zN!@%yB\u0018\u00d9\u00a6.\u00c4-\u00cd\u00c0v\r\u00de>\u00f8*\u0019\u00de\u00c7\u00a1\u00d8\u00fdN\u00d2\u0094\u00f2\u00a1\u00f9b\u00be\u00130\r\u00e9,\u0010\u00f7>\u0015\u008c\u0099\u00c0\u0003\u009d<\u0005\u00ba\u00d7\u0080\u00c0\u00a8e 4\u00be\u00f9@\u00b8\u00fd\u00f8\BindModule/\u00a2f\u00ad\u00cd\u0018\u00f9\u00c4F@\u0091\"^6\u00909a\u0000\u00ff\u00e8\u0012\u0019|\u0010\u00db2f\u00c2\u0013\u0014\u00f4\f\u001aVc\u00ae\u00a6V\u0084\u00c3 \"~\u00c4\u009c\u00d3\u0088c+\u0087\u00152\u0012\u0088I\u00a3]\u00bf\u009f8:\u00bd\u00b1&qXNT\u00db\u008f%\u00fd\u00e6\u0010\u00cb9\u0084b\u0081\u00d6V1\u0016\u00eeS\u0083\u00e9\u00d8\u00d4\u00f2 \u00c0\u0005G\u0002 WatermarkWidget\u0081z0\u00c1\u00f9\u00ac\u00a9\u00df\u00a8\u00ed\u00c0Y#1\u00e5]2rZ]\u009d\u0006z.\u00db\u007f\u0010\u00ab\f\u009d\u00c7\u000fU\u00cc \u00e6\u00a9\b}\u0007j\u00ee,\u0010J\u0018~\u0007\u00d3\u00df$\u00fe\u00c5%M\u00da\u007f\u001etH\u0010\r3\u0010\u00b8{\u00db\u008b.vl\"j\u00eda:\r\u0018\u00ac\u00de\u0081+\u0088Z\u00f2u\u00f8L\u00e0\u001d\u00c9\u0012(\u009c\u0095\u00fbQ`\u00a0\u00a9\u00a1\u00f9\u0018\u0089\u0082QmB\u00a2\u00c1i\u0018\u0001\u00ca\u00d3\u00cb\u00a2{Q\u00e3\u00aeF2\u00e5\u00b0\u00fa\u00ba\u0010b\u001c\u00bcs>\u00cdWr\u00fd\u0003\u000f\u0005\u00df \u00d6\u00ac\u0018\u007f\u00f4R\u00f3&\u00ee\u00c8\u00c7\u009c\u0094\u00ad\u00f7\u001f\u00fd\u00da\u00d2\u0002S\u00ea\u00ed\u00d4\u00fe\u00b3U0\u001d\u00d48^\u00a44\u0087\u00f7LjA\u00fd\u00ce\u00ea\u0086H\u00cb\u00ca\u00a0w\u00f1\u009b-\u0093\u0018\u00ba\u00c9UUq\u0095F\u00ba\\W>|\u00c4\u001e\u00ba\u0091\u00d2\u0005\u00a5\u00cd\u00989\u00a5\u0010\u00c2\u00f3\u009e\u0091\u00aa>\u0013\u00c9\u00f3\u001b\f\u00e1G\bt\u00d9\u0010jQ\u0012\u00f9\u0000\u00cb\u00e8\u00ba$\u00a1\u0080aO\u00e6u\u0080\u0010\u0087\u0003D\u00fd0\u00a7a\u0098y\u00ed\u00a2-\u0097\u00e7\u00e9u";
                        var17_8 = "\u009c\u00a5u\u00ddIN\u00be\u00b2hKU\u008a]\u00e8~\u00f1\u00d0\u00d8\u00bbQQ\u00e6\u00a9@\u0018\u00d0qD\u00f2y\u0019\u001f\u00aco:(\u0000{v\u00f1(9\u0087\u00c9\u00a4\u00dcBn\b\u00fd\u00bf\u00fa\u00c2Y\u00f6\u0089\u00da\u0002\u0087.\u00c8\boALAxH0`,\u0012:\u00bb\u00b9n\u00f4\u0081R\u00faK\u0010\u00d2(\u00e6\b\u00a0Bz\u00e80\u0085\u00b6\u001b\u00b3\u0089/\u00f4\u0010\u00f5Q7h\u00d1w\u00b8@\u00fa\u0007%\f\u0018Jk\u009c\u0010>rY\u00ee\u00bd\u00deA\u00c9`Q\u008c\u00cb\u00cb\u0003\u00f6\u0092\u0010\u00c2\u00b0\u00b3x\u00e0\u00ca\u00a3\u00ca)a\u00eeE(\u00eam88G\u00fe$h7\u0085A\u00e7izq\u00b7w\u00ee\u00df5zN!@%yB\u0018\u00d9\u00a6.\u00c4-\u00cd\u00c0v\r\u00de>\u00f8*\u0019\u00de\u00c7\u00a1\u00d8\u00fdN\u00d2\u0094\u00f2\u00a1\u00f9b\u00be\u00130\r\u00e9,\u0010\u00f7>\u0015\u008c\u0099\u00c0\u0003\u009d<\u0005\u00ba\u00d7\u0080\u00c0\u00a8e 4\u00be\u00f9@\u00b8\u00fd\u00f8\BindModule/\u00a2f\u00ad\u00cd\u0018\u00f9\u00c4F@\u0091\"^6\u00909a\u0000\u00ff\u00e8\u0012\u0019|\u0010\u00db2f\u00c2\u0013\u0014\u00f4\f\u001aVc\u00ae\u00a6V\u0084\u00c3 \"~\u00c4\u009c\u00d3\u0088c+\u0087\u00152\u0012\u0088I\u00a3]\u00bf\u009f8:\u00bd\u00b1&qXNT\u00db\u008f%\u00fd\u00e6\u0010\u00cb9\u0084b\u0081\u00d6V1\u0016\u00eeS\u0083\u00e9\u00d8\u00d4\u00f2 \u00c0\u0005G\u0002 WatermarkWidget\u0081z0\u00c1\u00f9\u00ac\u00a9\u00df\u00a8\u00ed\u00c0Y#1\u00e5]2rZ]\u009d\u0006z.\u00db\u007f\u0010\u00ab\f\u009d\u00c7\u000fU\u00cc \u00e6\u00a9\b}\u0007j\u00ee,\u0010J\u0018~\u0007\u00d3\u00df$\u00fe\u00c5%M\u00da\u007f\u001etH\u0010\r3\u0010\u00b8{\u00db\u008b.vl\"j\u00eda:\r\u0018\u00ac\u00de\u0081+\u0088Z\u00f2u\u00f8L\u00e0\u001d\u00c9\u0012(\u009c\u0095\u00fbQ`\u00a0\u00a9\u00a1\u00f9\u0018\u0089\u0082QmB\u00a2\u00c1i\u0018\u0001\u00ca\u00d3\u00cb\u00a2{Q\u00e3\u00aeF2\u00e5\u00b0\u00fa\u00ba\u0010b\u001c\u00bcs>\u00cdWr\u00fd\u0003\u000f\u0005\u00df \u00d6\u00ac\u0018\u007f\u00f4R\u00f3&\u00ee\u00c8\u00c7\u009c\u0094\u00ad\u00f7\u001f\u00fd\u00da\u00d2\u0002S\u00ea\u00ed\u00d4\u00fe\u00b3U0\u001d\u00d48^\u00a44\u0087\u00f7LjA\u00fd\u00ce\u00ea\u0086H\u00cb\u00ca\u00a0w\u00f1\u009b-\u0093\u0018\u00ba\u00c9UUq\u0095F\u00ba\\W>|\u00c4\u001e\u00ba\u0091\u00d2\u0005\u00a5\u00cd\u00989\u00a5\u0010\u00c2\u00f3\u009e\u0091\u00aa>\u0013\u00c9\u00f3\u001b\f\u00e1G\bt\u00d9\u0010jQ\u0012\u00f9\u0000\u00cb\u00e8\u00ba$\u00a1\u0080aO\u00e6u\u0080\u0010\u0087\u0003D\u00fd0\u00a7a\u0098y\u00ed\u00a2-\u0097\u00e7\u00e9u".length();
                        var14_9 = 40;
                        var13_10 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = BindModule.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00fb\u0085\u0000\u008c\u00ac>Q\u0084\u00d7\u009b\u00e5*\u0018\u00d01j\u00c9\r\u00c3W\u009c\u007f\u0088\u00f7\u0007\u00a9\u00f6qj\u00f1-\u00b1\u00d5\u00d4\u00a6'\u0013\u00ae\u00b2\u001c\u00c1\u0092\u00c2\u00ac\u00e2\u00b7\u00aeRg\u00bfx\u0015\u008f\u00a3q\u00c4\u00e6\u00caX\u009ci\u0003\u00e4\u0005*\u0093bBdh\u00dcC\u00d5c\u0005\u001c\u00a4\u00c4\u00a6\u001f(\u0095\u00cd\u00e2O\u001d\u0086K\u00fb\u008f\u0004\u009b\u00fa\u0084\u00b3\u00d0\u00f3\"^\u00f1\u00a2\u0005\u00a2\u00ea\u00c5\u0017!\u0017\u00f2ue]\u0013K\u009ft2\u00ae\u00a3\u009b9";
                            var17_8 = "\u00fb\u0085\u0000\u008c\u00ac>Q\u0084\u00d7\u009b\u00e5*\u0018\u00d01j\u00c9\r\u00c3W\u009c\u007f\u0088\u00f7\u0007\u00a9\u00f6qj\u00f1-\u00b1\u00d5\u00d4\u00a6'\u0013\u00ae\u00b2\u001c\u00c1\u0092\u00c2\u00ac\u00e2\u00b7\u00aeRg\u00bfx\u0015\u008f\u00a3q\u00c4\u00e6\u00caX\u009ci\u0003\u00e4\u0005*\u0093bBdh\u00dcC\u00d5c\u0005\u001c\u00a4\u00c4\u00a6\u001f(\u0095\u00cd\u00e2O\u001d\u0086K\u00fb\u008f\u0004\u009b\u00fa\u0084\u00b3\u00d0\u00f3\"^\u00f1\u00a2\u0005\u00a2\u00ea\u00c5\u0017!\u0017\u00f2ue]\u0013K\u009ft2\u00ae\u00a3\u009b9".length();
                            var14_9 = 80;
                            var13_10 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = BindModule.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                BindModule.c = var18_5;
                BindModule.e = new String[26];
                BindModule.k = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[WatermarkWidget];
                var3_15 = 0;
                var4_16 = " \u0001\u007f\u00cf\u00868\u00fc\u00826\u00b6\u00d9\u0016\u008d\u00aeTu";
                var5_17 = " \u0001\u007f\u00cf\u00868\u00fc\u00826\u00b6\u00d9\u0016\u008d\u00aeTu".length();
                var2_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    var6_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var2_18 < var5_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
            v11 = var3_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        BindModule.i = var6_14;
        BindModule.j = new Integer[WatermarkWidget];
        BindModule.B = new BindModule((char)var22Fixall, var23_2);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6379;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BindModule", exception);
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
            BindModule.e[n11] = BindModule.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BindModule.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BindModule" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x11F;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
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
                throw new RuntimeException("su/catlean/BindModule", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BindModule.j[n11] = n12;
        }
        return j[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BindModule.c(n10, l10);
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
            throw new RuntimeException("su/catlean/BindModule" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BindModule.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BindModule.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

