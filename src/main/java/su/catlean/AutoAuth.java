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
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.Notifications;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder137;
import su.catlean.LambdaFn37;

public final class AutoAuth
extends ModuleBase {
    @NotNull
    public static final AutoAuth N;
    static final /* synthetic */ KProperty[] S;
    @NotNull
    private static final LambdaFn37 m;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AutoAuth(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xE4703ECB069L;
        long cfr_ignored_0 = 0x717D07DCAB027017L ^ l10;
        super(l11, "auto-auth", CategoryRegistry.e(), null, 4, null);
    }

    private final String I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x20C339B0EB9FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)m.k((short)n10, this, S[0], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void z(ReceivePacket var1Fixall) {
        block37: {
            block43: {
                block42: {
                    block40: {
                        block38: {
                            block39: {
                                block36: {
                                    EnumHolder135 = var2_2 = AutoAuth.b ^ 82189613089881L;
                                    var4_3 = EnumHolder135 ^ 97802146766107L;
                                    var6_4 = EnumHolder135 ^ 51257619794335L;
                                    Proxy = EnumHolder135 ^ 47286414606226L;
                                    var8_5 = (int)(Proxy >>> 32);
                                    var9_6 = (int)(Proxy << 32 >>> 40);
                                    var10_7 = (int)(Proxy << 56 >>> 56);
                                    ShaderManager = EnumHolder135 ^ 133908557113447L;
                                    var11_8 = (int)(ShaderManager >>> 32);
                                    var12_9 = (int)(ShaderManager << 32 >>> 48);
                                    var13_10 = (int)(ShaderManager << 48 >>> 48);
                                    var14_11 = EnumHolder135 ^ 20811783398136L;
                                    var16_12 = "[Ljava.lang.String;@25c1f5ee";
                                    try {
                                        try {
                                            Internal36 = var1Fixall.getPacket();
                                            if (var16_12 == null) break block36;
                                            if (!(Internal36 instanceof GameMessageS2CPacket)) break block37;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder136 = var1Fixall.getPacket();
                                        Internal36 = EnumHolder136;
                                        5135277602608129799L ^ var2_2;
                                        Intrinsics.checkNotNull(EnumHolder136, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundSystemChatPacket");
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                }
                                var17_13 = (GameMessageS2CPacket)Internal36;
                                ReflectionUtil157 = var17_13.content().getString();
                                5826818953044552578L ^ var2_2;
                                Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "getString(...)");
                                RenderUtil08 = ReflectionUtil157.toLowerCase(Locale.ROOT);
                                1717287059065567556L ^ var2_2;
                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, "toLowerCase(...)");
                                var18_14 = RenderUtil08;
                                try {
                                    ItemUtil10 = ((CharSequence)this.I(var4_3)).length();
                                    if (var16_12 == null) break block38;
                                    if (ItemUtil10 != 0) break block39;
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                                ItemUtil10 = 1;
                                break block38;
                            }
                            ItemUtil10 = 0;
                        }
                        try {
                            if (ItemUtil10 != 0) {
                                2479855139192881139L ^ var2_2;
                                ItemUtil07.F(this, var11_8, var12_9, Formatting.RED + ItemUtil07.r(this, "pass-is-empty", new Object[0], false, 4, var6_4, null), false, WatermarkWidget, null, var13_10);
                                5040516673732545353L ^ var2_2;
                                469284764045940354L ^ var2_2;
                                7651233554267325843L ^ var2_2;
                                Notifications.m(Notifications.e, var8_5, "Auto Auth", var9_6, ItemUtil07.r(this, "pass-is-empty", new Object[0], false, 4, var6_4, null), 4, EnumHolder137.ERROR, null, 16, null, (byte)var10_7);
                                return;
                            }
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                        try {
                            block41: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v12 = var18_14;
                                                    if (var16_12 == null) break block40;
                                                    1682109471108497669L ^ var2_2;
                                                    if (StringsKt.contains$default((CharSequence)v12, "/reg", false, WatermarkWidget, null)) break block41;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                v12 = var18_14;
                                                if (var16_12 == null) break block40;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw new NumberFormatException();
                                            }
                                            7880335838089983303L ^ var2_2;
                                            if (StringsKt.contains$default((CharSequence)v12, "/register", false, WatermarkWidget, null)) break block41;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                        7978104709289594173L ^ var2_2;
                                        v16 = StringsKt.contains$default((CharSequence)var18_14, "\u0437\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u0443\u0439\u0442\u0435\u0441\u044c", false, WatermarkWidget, null);
                                        if (var16_12 == null) break block42;
                                    }
                                    catch (NumberFormatException v17) {
                                        throw new NumberFormatException();
                                    }
                                    if (v16) {
                                    }
                                    ** GOTO lbl166
                                }
                                catch (NumberFormatException v18) {
                                    throw new NumberFormatException();
                                }
                            }
                            6884628294208104795L ^ var2_2;
                            v12 = "reg " + this.I(var4_3) + " " + this.I(var4_3);
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            VN0csc.I(var14_11, (String)v12);
                            6965626544816793154L ^ var2_2;
                            6770354400272406745L ^ var2_2;
                            7457014050899166144L ^ var2_2;
                            Notifications.m(Notifications.e, var8_5, "Auto Auth", var9_6, ItemUtil07.r(this, "reg-success", new Object[0], false, 4, var6_4, null), 4, EnumHolder137.SUCCESS, null, 16, null, (byte)var10_7);
                            if (var16_12 != null) break block37;
lbl166:
                            // WatermarkWidget sources

                            v20 = var18_14;
                            if (var16_12 == null) break block43;
                        }
                        catch (NumberFormatException v21) {
                            throw new NumberFormatException();
                        }
                        1932460288383649013L ^ var2_2;
                        v16 = StringsKt.contains$default((CharSequence)v20, "\u0430\u0432\u0442\u043e\u0440\u0438\u0437\u0443\u0439\u0442\u0435\u0441\u044c", false, WatermarkWidget, null);
                    }
                    catch (NumberFormatException v22) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block44: {
                        try {
                            try {
                                try {
                                    try {
                                        if (v16) break block44;
                                        v20 = var18_14;
                                        if (var16_12 == null) ** GOTO lbl231
                                    }
                                    catch (NumberFormatException v23) {
                                        throw new NumberFormatException();
                                    }
                                    1999106695577706122L ^ var2_2;
                                    if (StringsKt.contains$default((CharSequence)v20, "/l ", false, WatermarkWidget, null)) break block44;
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                                v20 = var18_14;
                                if (var16_12 == null) ** GOTO lbl231
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            2214842544353100726L ^ var2_2;
                            if (!StringsKt.contains$default((CharSequence)v20, "/login", false, WatermarkWidget, null)) break block37;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                    }
                    6025903309277739619L ^ var2_2;
                    v20 = "login " + this.I(var4_3);
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
            }
            VN0csc.I(var14_11, (String)v20);
            6965626544816793154L ^ var2_2;
            3510806865426992397L ^ var2_2;
            7457014050899166144L ^ var2_2;
            Notifications.m(Notifications.e, var8_5, "Auto Auth", var9_6, ItemUtil07.r(this, "log-success", new Object[0], false, 4, var6_4, null), 4, EnumHolder137.SUCCESS, null, 16, null, (byte)var10_7);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoAuth.b = KeyCombiner.a(-7359704727757558021L, 2750477944310312146L, MethodHandles.lookup().lookupClass()).a(265292614994209L);
                        EnumHolder135 = var20 = AutoAuth.b ^ 2365206767311L;
                        var22Fixall = EnumHolder135 ^ 99772537802202L;
                        var24_2 = EnumHolder135 ^ 138570812622807L;
                        AutoAuth.e = new HashMap<K, V>(13);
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
                        var18_5 = new String[22];
                        var16_6 = 0;
                        var15_7 = "\u00a1\u009e\u0085=AutoSweetBerries\u0093\u00b6@\u00adO\u00f8\u00dfO\u0000>*T4A\u0086\u0090\u0080\u0006g\u007f\u00b6eg\u00d9\u008d\u00f6\u00ee\u0000K\u00c1(\u001e>R\u009c\u00fd\u00c5\u00ccN\u00ce4\u00f8\u00aeB\u0083j(\u001eh\u00123\u00a4;\u00aa\u0016\u000b\u00be\u00b3z\u00e3R\u00fb.\u00d5 $\u001f\u00b5\bw\u00ado\u009f\u00ff\u00a9\u00f9\u00bbF\u0088\u00c7\u00db\u009f\u00b5\u0090!o\u00e8\u00ee{\u00e8\u009a\u001e(\u00f7\u00fb\u00d4\u0088\u00a6>T\u001c\u00ee\u001a\u00e8\u0084Wh/TPm6\u00bd\u001d\u00b2[\u00b6\u00c9k\u0096\u0011\u00a1\u00ec\u0086cp\u00e8U\u00afS\u00aa\u00cbf{\u00f6\u00e1$\u00c4~\u009ey\u008f\u00e8\XCarry\u00d8wC\b\"\u0002 \u00efC\u0010fd\u00e4V[p\u00ce\u00d2\u0007a\u00b8\u00fb\u00da\u00d6h\u0094 |\u00a7\u00c7B\u00907\u00c9V\u0095\u0014\u00fe6f0\u00bd:\u00c2\u00df\u00dd\u00d1)\u00b3V\u0087.0\u00ee\u0087\u00b6\u00fc\u00ed\u00a7 \u00a2\u00f8C0\u00dd?R\u00d3V\u00f8\u00a7-K0d4\u0088F\u00d9\u00ddQ\u00f2\u00e5T>\u00d4<\u0006\u00c0G\u00df\u009e\u00104\u00ac\u00db-,\u00a4\b\u0097\u0093b\u0080\u00ecz\u009c\u00ca2 |M\u00959W\u00ed]M\u00bd&%\u000b\u008f\u00a4Ai\u000e\u00b5\u001e\u00e3R1\u00faAx\u0013(\u00f6W\u0089\u0094\u0018\u0018\u008byX\u00b4\u00ff:W6\u00c0\u00aa\OBFSTR\u00c8\u0095\u00e4]\u009cl\u0087\u000e\u00b4\u00e4\u00a9\u00f5 yA4\u00afR\u001aSI\u00absh\u00d7#P\u00f3\u00fdh\u00c4\u00d3ck[(\u0080\u00f7\u00e2\u00bf\u00cfnf\u00f5\u001e(\u00b63Ag\u0082\u000b\u00d5\u00afq\u00faf\u001cg\u00ad\u00de\u00b1\u0096\u0086'j\u00b6\u008e\u00c2\u0006\u008do\u00bfW\r\u009f\u00d3\u008d\u00fe\u00a0\u00ed\u0098\u0092\u008f\u00dd\u00dd\u0010\u008eqbq\u00e6\u000f\u00a4\u000f\u00b7s\u00a2\u0017\u00a7\u000b\u00fcA\u0018\u00cc \u00d42sNnv\u00e5bi\u00de0\u00e1Wu\u00f7\u00bc\u0082\u0094\u00aePk\u00f4@\u0085\u001e2\u00bc\u00d4\u00df92\u00d6\u00c2\u009f\u00f3\u00af{\u000b\u00c8m\u008fC\t\u0012\u00cb\u00e3\u0004\u00867+\u0003b\u000fC\u0005dk\u0018R\u00db\u00a0p\u00ec\u00be\u00d2\u0014\u00c6\u00b7\u0003\u00b4!\u00a1\u00cf\u0096\u0093\u00ae\u00d3\u00ecM\u00f7%\u00e0\u008b\u0004\u0092\u00cev\u0010\u00bd\u00e0N\u0083K\u00d2i\u00dd\u00f7\u001b\u00e7\u0015\u00e6\u00c5M\u00dc C>WatermarkWidget\u00ef\u001cB\u00fb\u0088\u0080\u000e\u00a9\u0001\u00cb\u00a7\u008eG\u00adB\u00a2\u00f0\u00e5;\u009c\u0092z\u00b4\u0080\u00ecZ\u00aaq\u00c2\u0010\u001e\u000b\u0089\u00a2K*\u00f8\u009f\u001c\u00d3\u00f9K\u00ad\u00cbRH8\u00a1\u00feGV\u00a2\u0085\u00e3\u00a1\u0082y;.|\u00b2\u00c19/\u009fB*\u0002\u00b6\u00fe\u00af\u0089\u0091\u000b\u00f9\u00cd\u00ceo\u00b6\u0083.p>\u0090R\t\u00e7\u00ae:\u00de\u00eb\u00d0\u00f4\u009c/M\u001b=\u001a\u00c3'\u00f8\u00e2\u0010\u00c00~\u00fd\u00e3rY&!Z\u008f\u00c4\u00e5d\u001d. \u0085\u00b4\u00f4\u00bd\u0088\u00a5\u00c1\u00fc\u00a2\u00c98\n\f\u009f\u00f2,\u0083\u0094yN\u0013{\u0013\u001c\u00bfR\u00a8\u000f\u00ad7\u0002\u00db\u0018@R\u00d5\u0091\u0017[\u00a6,Vn\u00a0\u00cd\u0006\u00a5\u0099,V\u001a\u00f6!v\u001d\u00e3\u00a7 \u00df\bv\u009f\u00bb\u00d2t\u00169V6U\u00afF\u00f4\u00e1\u00f18\u00b0\u008c.\u0018\u00ea\u0098f\u0015e\u0016z\u00eb\u00e2\u0003";
                        var17_8 = "\u00a1\u009e\u0085=AutoSweetBerries\u0093\u00b6@\u00adO\u00f8\u00dfO\u0000>*T4A\u0086\u0090\u0080\u0006g\u007f\u00b6eg\u00d9\u008d\u00f6\u00ee\u0000K\u00c1(\u001e>R\u009c\u00fd\u00c5\u00ccN\u00ce4\u00f8\u00aeB\u0083j(\u001eh\u00123\u00a4;\u00aa\u0016\u000b\u00be\u00b3z\u00e3R\u00fb.\u00d5 $\u001f\u00b5\bw\u00ado\u009f\u00ff\u00a9\u00f9\u00bbF\u0088\u00c7\u00db\u009f\u00b5\u0090!o\u00e8\u00ee{\u00e8\u009a\u001e(\u00f7\u00fb\u00d4\u0088\u00a6>T\u001c\u00ee\u001a\u00e8\u0084Wh/TPm6\u00bd\u001d\u00b2[\u00b6\u00c9k\u0096\u0011\u00a1\u00ec\u0086cp\u00e8U\u00afS\u00aa\u00cbf{\u00f6\u00e1$\u00c4~\u009ey\u008f\u00e8\XCarry\u00d8wC\b\"\u0002 \u00efC\u0010fd\u00e4V[p\u00ce\u00d2\u0007a\u00b8\u00fb\u00da\u00d6h\u0094 |\u00a7\u00c7B\u00907\u00c9V\u0095\u0014\u00fe6f0\u00bd:\u00c2\u00df\u00dd\u00d1)\u00b3V\u0087.0\u00ee\u0087\u00b6\u00fc\u00ed\u00a7 \u00a2\u00f8C0\u00dd?R\u00d3V\u00f8\u00a7-K0d4\u0088F\u00d9\u00ddQ\u00f2\u00e5T>\u00d4<\u0006\u00c0G\u00df\u009e\u00104\u00ac\u00db-,\u00a4\b\u0097\u0093b\u0080\u00ecz\u009c\u00ca2 |M\u00959W\u00ed]M\u00bd&%\u000b\u008f\u00a4Ai\u000e\u00b5\u001e\u00e3R1\u00faAx\u0013(\u00f6W\u0089\u0094\u0018\u0018\u008byX\u00b4\u00ff:W6\u00c0\u00aa\OBFSTR\u00c8\u0095\u00e4]\u009cl\u0087\u000e\u00b4\u00e4\u00a9\u00f5 yA4\u00afR\u001aSI\u00absh\u00d7#P\u00f3\u00fdh\u00c4\u00d3ck[(\u0080\u00f7\u00e2\u00bf\u00cfnf\u00f5\u001e(\u00b63Ag\u0082\u000b\u00d5\u00afq\u00faf\u001cg\u00ad\u00de\u00b1\u0096\u0086'j\u00b6\u008e\u00c2\u0006\u008do\u00bfW\r\u009f\u00d3\u008d\u00fe\u00a0\u00ed\u0098\u0092\u008f\u00dd\u00dd\u0010\u008eqbq\u00e6\u000f\u00a4\u000f\u00b7s\u00a2\u0017\u00a7\u000b\u00fcA\u0018\u00cc \u00d42sNnv\u00e5bi\u00de0\u00e1Wu\u00f7\u00bc\u0082\u0094\u00aePk\u00f4@\u0085\u001e2\u00bc\u00d4\u00df92\u00d6\u00c2\u009f\u00f3\u00af{\u000b\u00c8m\u008fC\t\u0012\u00cb\u00e3\u0004\u00867+\u0003b\u000fC\u0005dk\u0018R\u00db\u00a0p\u00ec\u00be\u00d2\u0014\u00c6\u00b7\u0003\u00b4!\u00a1\u00cf\u0096\u0093\u00ae\u00d3\u00ecM\u00f7%\u00e0\u008b\u0004\u0092\u00cev\u0010\u00bd\u00e0N\u0083K\u00d2i\u00dd\u00f7\u001b\u00e7\u0015\u00e6\u00c5M\u00dc C>WatermarkWidget\u00ef\u001cB\u00fb\u0088\u0080\u000e\u00a9\u0001\u00cb\u00a7\u008eG\u00adB\u00a2\u00f0\u00e5;\u009c\u0092z\u00b4\u0080\u00ecZ\u00aaq\u00c2\u0010\u001e\u000b\u0089\u00a2K*\u00f8\u009f\u001c\u00d3\u00f9K\u00ad\u00cbRH8\u00a1\u00feGV\u00a2\u0085\u00e3\u00a1\u0082y;.|\u00b2\u00c19/\u009fB*\u0002\u00b6\u00fe\u00af\u0089\u0091\u000b\u00f9\u00cd\u00ceo\u00b6\u0083.p>\u0090R\t\u00e7\u00ae:\u00de\u00eb\u00d0\u00f4\u009c/M\u001b=\u001a\u00c3'\u00f8\u00e2\u0010\u00c00~\u00fd\u00e3rY&!Z\u008f\u00c4\u00e5d\u001d. \u0085\u00b4\u00f4\u00bd\u0088\u00a5\u00c1\u00fc\u00a2\u00c98\n\f\u009f\u00f2,\u0083\u0094yN\u0013{\u0013\u001c\u00bfR\u00a8\u000f\u00ad7\u0002\u00db\u0018@R\u00d5\u0091\u0017[\u00a6,Vn\u00a0\u00cd\u0006\u00a5\u0099,V\u001a\u00f6!v\u001d\u00e3\u00a7 \u00df\bv\u009f\u00bb\u00d2t\u00169V6U\u00afF\u00f4\u00e1\u00f18\u00b0\u008c.\u0018\u00ea\u0098f\u0015e\u0016z\u00eb\u00e2\u0003".length();
                        var14_9 = 160;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoAuth.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "&gPIo\u00be\u0013\u00a3\u00d6\u000e\u00f4I\u008e\u00b1\u000ed\u00f6\fr\u00d7_Z\u00e2>\u0091\u00ce6\OBFSTR\u00a3wYw\u0082\u009c0\u0085C\u00c4\u00c2\u0090\u00bb\u00d1\u009d\u00ac\u001c&7\u00cf\u00bc\u00b0\u0016\u0001\u0092\u00a6\u00b7 k\u009c9*.\u0015\u0006\u0015p\u000f\u00ed\u0000\u00e2\u0002\u00d8\u00c8~Aj\u00d0 \u00c4\u00df\u0004\u00a7\u008cK\u00d6\u00e6\u009fMg";
                            var17_8 = "&gPIo\u00be\u0013\u00a3\u00d6\u000e\u00f4I\u008e\u00b1\u000ed\u00f6\fr\u00d7_Z\u00e2>\u0091\u00ce6\OBFSTR\u00a3wYw\u0082\u009c0\u0085C\u00c4\u00c2\u0090\u00bb\u00d1\u009d\u00ac\u001c&7\u00cf\u00bc\u00b0\u0016\u0001\u0092\u00a6\u00b7 k\u009c9*.\u0015\u0006\u0015p\u000f\u00ed\u0000\u00e2\u0002\u00d8\u00c8~Aj\u00d0 \u00c4\u00df\u0004\u00a7\u008cK\u00d6\u00e6\u009fMg".length();
                            var14_9 = 56;
                            var13_10 = -1;
lbl37:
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
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoAuth.b(var19_11).intern();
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
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoAuth.c = var18_5;
                AutoAuth.d = new String[22];
                AutoAuth.i = new HashMap<K, V>(13);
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
                var6_14 = new long[3];
                var3_15 = 0;
                var4_16 = "a\u0082;\u001a\u0001\u0011\u0087\u0095\u007f\u00e1\u008dp\u0001%\u00eb\u00faI\fz\u0010{\u00d9(o";
                var5_17 = "a\u0082;\u001a\u0001\u0011\u0087\u0095\u007f\u00e1\u008dp\u0001%\u00eb\u00faI\fz\u0010{\u00d9(o".length();
                var2_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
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
        AutoAuth.f = var6_14;
        AutoAuth.g = new Integer[3];
        var26_22 = new KProperty[1];
        8902436663852653425L ^ var20;
        331349608312755386L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(AutoAuth.class, "pass", "getPass()Ljava/lang/String;", 0));
        AutoAuth.S = var26_22;
        AutoAuth.N = new AutoAuth(var22Fixall);
        5359481346376649751L ^ var20;
        7862183778258234048L ^ var20;
        7374962015693135081L ^ var20;
        AutoAuth.m = SettingFactory.P(AutoAuth.N, "password", var24_2, "c1a2t3l4e5a6n", null, null, 12, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4DF2;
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
                throw new RuntimeException("su/catlean/AutoAuth", exception);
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
            AutoAuth.d[n11] = AutoAuth.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoAuth.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoAuth" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x25B6;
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
                throw new RuntimeException("su/catlean/AutoAuth", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoAuth.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoAuth.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoAuth" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoAuth.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoAuth.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

