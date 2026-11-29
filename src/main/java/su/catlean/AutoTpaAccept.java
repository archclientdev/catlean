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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil02;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class AutoTpaAccept
extends ModuleBase {
    @NotNull
    public static final AutoTpaAccept g;
    static final /* synthetic */ KProperty[] K;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final ReflectionUtil84 t;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private AutoTpaAccept(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x11E608AFB43FL;
        long cfr_ignored_0 = 0x1B1ADEC479848C93L ^ l10;
        super(l11, "auto-tpa-accept", CategoryRegistry.e(), null, 4, null);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x770B77994CB2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, K[0], (short)n11, n12);
    }

    private final void G(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x612CD6262A10L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        A.P(this, n10, K[0], (short)n11, bl2, (short)n12);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x278EAE042D03L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, K[1], (short)n11, n12);
    }

    private final void h(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0xB72663C9A6EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e.P(this, n10, K[1], (short)n11, bl2, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void o(@NotNull ReceivePacket event) {
        block30: {
            block33: {
                block34: {
                    block31: {
                        block29: {
                            EnumHolder135 = var2_2 = AutoTpaAccept.b ^ 46620638874735L;
                            var4_3 = EnumHolder135 ^ 69373212251057L;
                            var6_4 = EnumHolder135 ^ 122724063195648L;
                            Proxy = EnumHolder135 ^ 6234117498923L;
                            var8_5 = (int)(Proxy >>> 32);
                            var9_6 = (int)(Proxy << 32 >>> 48);
                            var10_7 = (int)(Proxy << 48 >>> 48);
                            var11_8 = EnumHolder135 ^ 60250219795287L;
                            var13_9 = EnumHolder135 ^ 122260716521228L;
                            var15_10 = EnumHolder135 ^ 12474168716439L;
                            3928751408370652141L ^ var2_2;
                            Intrinsics.checkNotNullParameter(event, "event");
                            var17_11 = "[Ljava.lang.String;@5618fc1f";
                            try {
                                try {
                                    ShaderManager = event.getPacket() instanceof GameMessageS2CPacket;
                                    if (var17_11 == null) break block29;
                                    if (!ShaderManager) break block30;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                4941949773692902986L ^ var2_2;
                                ShaderManager = AutoTpaAccept.CatleanPacket.C(250, var13_9);
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                        }
                        if (!ShaderManager) break block30;
                        EnumHolder136 = ((GameMessageS2CPacket)event.getPacket()).content().getString();
                        6174179625743504811L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(EnumHolder136, "getString(...)");
                        var18_12 = EnumHolder136;
                        try {
                            block32: {
                                try {
                                    try {
                                        try {
                                            8446266278621107949L ^ var2_2;
                                            EnumHolder137 = StringsKt.contains$default((CharSequence)var18_12, "\u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f", false, WatermarkWidget, null);
                                            if (var17_11 == null) break block31;
                                            if (EnumHolder137) break block32;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                        2550692560297050029L ^ var2_2;
                                        EnumHolder137 = StringsKt.contains$default((CharSequence)var18_12, "tpaccept", false, WatermarkWidget, null);
                                        if (var17_11 == null) break block31;
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new NumberFormatException();
                                    }
                                    if (!EnumHolder137) break block33;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder137 = this.w(var4_3);
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            block35: {
                                try {
                                    try {
                                        try {
                                            if (var17_11 == null) break block34;
                                            if (EnumHolder137) {
                                            }
                                            break block35;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder137 = EntityUtil02.n.p(var11_8, this.P(var8_5, var18_12, var9_6, var10_7));
                                        if (var17_11 == null) break block34;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                    if (!EnumHolder137) break block33;
                                }
                                catch (NumberFormatException v13) {
                                    throw new NumberFormatException();
                                }
                            }
                            v14 = this;
                            if (var17_11 != null) {
                            }
                            ** GOTO lbl130
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                        EnumHolder137 = v14.t(var6_4);
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                }
                if (EnumHolder137) {
                    v14 = this;
lbl130:
                    // WatermarkWidget sources

                    v17 = v14.P(var8_5, var18_12, var9_6, var10_7);
                } else {
                    v17 = "";
                }
                1470783425452429733L ^ var2_2;
                VN0csc.I(var15_10, "tpaccept " + v17);
            }
            AutoTpaAccept.CatleanPacket.a();
        }
        try {
            if (var17_11 == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-5635978488148168077L, (long)var2_2);
            }
        }
        catch (NumberFormatException v18) {
            throw new NumberFormatException();
        }
    }

    private final String P(int n10, String string, int n11, int n12) {
        Object object;
        block11: {
            Object v222;
            block9: {
                long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
                long l11 = l10 ^ 0x3E10817CEBB9L;
                CallSite callSite = ReflectionInterop.a("A", (long)7329032940739303226L, (long)l10);
                Collection collection = Mc.Y(l11).getListedPlayerListEntries();
                Intrinsics.checkNotNullExpressionValue(collection, (String)((Object)AutoTpaAccept.b("b", (int)8039, (long)(0xB87676D5E7BD5F0L ^ l10))));
                Iterable iterable = collection;
                CallSite callSite2 = callSite;
                boolean bl2 = false;
                block6: for (Object v222 : iterable) {
                    block7: while (true) {
                        Object var13_11;
                        Object v32 = var13_11 = v222;
                        do {
                            PlayerListEntry playerListEntry = v32;
                            boolean bl3 = false;
                            CharSequence charSequence = string;
                            String string2 = playerListEntry.getProfile().name();
                            Intrinsics.checkNotNullExpressionValue(string2, (String)((Object)AutoTpaAccept.b("b", (int)162, (long)(0x4675C504D291CA3BL ^ l10))));
                            if (!StringsKt.contains$default(charSequence, string2, false, WatermarkWidget, null)) continue block6;
                            v222 = var13_11;
                            if (n10 <= 0) continue block7;
                        } while (callSite2 == null);
                        break;
                    }
                    break block9;
                }
                v222 = null;
            }
            try {
                block10: {
                    try {
                        try {
                            object = v222;
                            if (object == null || (object = object.getProfile()) == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if ((object = object.name()) != null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                object = "-";
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return object;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoTpaAccept.b = KeyCombiner.a(8128890982306787498L, 7956395909833091946L, MethodHandles.lookup().lookupClass()).a(128770362798371L);
                        EnumHolder135 = var20 = AutoTpaAccept.b ^ 53736642375298L;
                        var22Fixall = EnumHolder135 ^ 131830428352961L;
                        var24_2 = EnumHolder135 ^ 40987774382761L;
                        AutoTpaAccept.f = new HashMap<K, V>(13);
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
                        var18_5 = new String[14];
                        var16_6 = 0;
                        var15_7 = "6C1\u000bh\u00c9\u00ec}a\u009cA\u00d0\u00aa\u008fB\u00c0\u0090\u0087jr\u009dW\u0011\u00e0\u0089\u0006\u00ff\u00e5\u00b6*'\u00d30\u001b\u00fb\u00e5^g\u00d8r\u00b9\u0000\u00d4\u00df\u00ee\u000e\u00ce\u00e0~W\u00aa\u0012`\u00e8\u00b5\u00a4\u008e\u0013\u00e2\u008e\u00f4]-Q\fh\u0082 \u0090\u00b8)\"\u00cd \n?\u00fb\u00e7c)\u001b \u0001\u0016\r{\u0084\u0081\u00e3\u00d9\u00d2#\u00f3\u00eb|B\u00b4YBG\u00b2\u00e0\u0018:\u00cdm\u00ec\u00f8\u00ff\u00016\u00a1\u00cc\u00d8 ,K2CoP\u000e!\u00c3T\u00e9/(A\u00c78\u00b6\u008fA\u00119_g\u00f8\u00abp\u0091>\u00a1P\u00feQ \u000f\u009bC\u00a8O\u00e8\u00dcM\u0001-\u00eb\u00a8\u0001\u0010x\u00ea\u00fa\u00b9\u0081\u0090\u00dc\u0012\u00171\u00af(\u0006\u00ff\u0017\u00a6?\u0094\u0010P\u0095\u00fd\u0088\u00f3\u00ca\u00a2\u00de\u0093\u00c0j\u00e9\u00bf\u008a\u00ffFH9\u00df\u00ff\u00a5\u00e7\u00e3\u008f\u000ey\u00c8\u00ba\u00ddD\u0014G\u00d8\u0083\u00aeCz\"u\u009c\u00a28H\u0097\u00d02\u0005\u0094\u00a2\u00c7\u00fe\u00baB\u00d4\r\u009d\u0004C\u007f\u00f3\u00afJ\u00d8?#\u00b8m\u0003\u0089\u0014\u001f\u00e1}j\u008d\u00e8\u008ci\u009a\u0016\\\u00d0\u00bd\u007fR3\u00a8`V\u0018=\u00cd\\\u009e\\\u00b5\u0097D\u00cf\u0019\u0099p<)\u0004s\u0003\u00a4\u00d6h\u0011!\u00dd\u00fe \u00ecd\u00b1\u00a9\u00f4\u00b8\u00e7\u00ba\u0000\u00e7\u001c=\u0097\u0012\u0013Rl\u00c8E\u00a9\u0097\u0012\u00db\u008f\u00c4\u00f8\n\u0098\u009cl\u008cH\u0010[a \u00f0\u0099\u0017h\u00a9<\u0080\u00beK\u0004sy\u00f9\u0018\u00f9\u00c4S\u0098\u000e\u00ad\u0012\u00fa\u0017\u00f3\u009d\u009b\u0090f\u00ef\u009c9\u00d0L\u00b7OnI\u008e\u0018t\"P\u00d5\u00a8n\u00c7.\u009bC\u0088H\u0086\u0013^R\u00f1H\u00e8\u00bc\u0086\u00d7E\u00dc";
                        var17_8 = "6C1\u000bh\u00c9\u00ec}a\u009cA\u00d0\u00aa\u008fB\u00c0\u0090\u0087jr\u009dW\u0011\u00e0\u0089\u0006\u00ff\u00e5\u00b6*'\u00d30\u001b\u00fb\u00e5^g\u00d8r\u00b9\u0000\u00d4\u00df\u00ee\u000e\u00ce\u00e0~W\u00aa\u0012`\u00e8\u00b5\u00a4\u008e\u0013\u00e2\u008e\u00f4]-Q\fh\u0082 \u0090\u00b8)\"\u00cd \n?\u00fb\u00e7c)\u001b \u0001\u0016\r{\u0084\u0081\u00e3\u00d9\u00d2#\u00f3\u00eb|B\u00b4YBG\u00b2\u00e0\u0018:\u00cdm\u00ec\u00f8\u00ff\u00016\u00a1\u00cc\u00d8 ,K2CoP\u000e!\u00c3T\u00e9/(A\u00c78\u00b6\u008fA\u00119_g\u00f8\u00abp\u0091>\u00a1P\u00feQ \u000f\u009bC\u00a8O\u00e8\u00dcM\u0001-\u00eb\u00a8\u0001\u0010x\u00ea\u00fa\u00b9\u0081\u0090\u00dc\u0012\u00171\u00af(\u0006\u00ff\u0017\u00a6?\u0094\u0010P\u0095\u00fd\u0088\u00f3\u00ca\u00a2\u00de\u0093\u00c0j\u00e9\u00bf\u008a\u00ffFH9\u00df\u00ff\u00a5\u00e7\u00e3\u008f\u000ey\u00c8\u00ba\u00ddD\u0014G\u00d8\u0083\u00aeCz\"u\u009c\u00a28H\u0097\u00d02\u0005\u0094\u00a2\u00c7\u00fe\u00baB\u00d4\r\u009d\u0004C\u007f\u00f3\u00afJ\u00d8?#\u00b8m\u0003\u0089\u0014\u001f\u00e1}j\u008d\u00e8\u008ci\u009a\u0016\\\u00d0\u00bd\u007fR3\u00a8`V\u0018=\u00cd\\\u009e\\\u00b5\u0097D\u00cf\u0019\u0099p<)\u0004s\u0003\u00a4\u00d6h\u0011!\u00dd\u00fe \u00ecd\u00b1\u00a9\u00f4\u00b8\u00e7\u00ba\u0000\u00e7\u001c=\u0097\u0012\u0013Rl\u00c8E\u00a9\u0097\u0012\u00db\u008f\u00c4\u00f8\n\u0098\u009cl\u008cH\u0010[a \u00f0\u0099\u0017h\u00a9<\u0080\u00beK\u0004sy\u00f9\u0018\u00f9\u00c4S\u0098\u000e\u00ad\u0012\u00fa\u0017\u00f3\u009d\u009b\u0090f\u00ef\u009c9\u00d0L\u00b7OnI\u008e\u0018t\"P\u00d5\u00a8n\u00c7.\u009bC\u0088H\u0086\u0013^R\u00f1H\u00e8\u00bc\u0086\u00d7E\u00dc".length();
                        var14_9 = 32;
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
                            var18_5[var16_6++] = AutoTpaAccept.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00a0|\u00d7\u00d7\u00bb\u008e\u009b\u0004\u00c2\u00f6d\b\u00b4\u00f2\u00d4\u00af8h\u00f3\u00fc\u00e6\u00ee\u00c3\u00dfJ<^\u008fs\u00fcby\u00be;X\u0087\u00acD\u000e\u00bfS\u00e9\u00ae&\u0083\u00cb\u00ee\u0004:\u008a\u00c9\u00c2\u00919,O<\u00f9\u00bc^\r\u001d\u00e3\u008e2-\u0096V\u00c8\u00b8W\u00de\u00de";
                            var17_8 = "\u00a0|\u00d7\u00d7\u00bb\u008e\u009b\u0004\u00c2\u00f6d\b\u00b4\u00f2\u00d4\u00af8h\u00f3\u00fc\u00e6\u00ee\u00c3\u00dfJ<^\u008fs\u00fcby\u00be;X\u0087\u00acD\u000e\u00bfS\u00e9\u00ae&\u0083\u00cb\u00ee\u0004:\u008a\u00c9\u00c2\u00919,O<\u00f9\u00bc^\r\u001d\u00e3\u008e2-\u0096V\u00c8\u00b8W\u00de\u00de".length();
                            var14_9 = 16;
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
                            var18_5[var16_6++] = AutoTpaAccept.b(var19_11).intern();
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
                AutoTpaAccept.c = var18_5;
                AutoTpaAccept.d = new String[14];
                AutoTpaAccept.l = new HashMap<K, V>(13);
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
                var4_16 = "m\u00ff\u0016\u009d\u001b\u00fdT\u00cdK\u0012e\u00a1\u00f4V\u0017\u00bd\b.\u009fd\u00bd9\u00af\u008b";
                var5_17 = "m\u00ff\u0016\u009d\u001b\u00fdT\u00cdK\u0012e\u00a1\u00f4V\u0017\u00bd\b.\u009fd\u00bd9\u00af\u008b".length();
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
        AutoTpaAccept.i = var6_14;
        AutoTpaAccept.k = new Integer[3];
        var26_22 = new KProperty[WatermarkWidget];
        3721634269849280444L ^ var20;
        5468311792878042928L ^ var20;
        var26_22[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoTpaAccept.class, "grief", "getGrief()Z", 0));
        1750692823746206005L ^ var20;
        8527756806688066528L ^ var20;
        var26_22[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoTpaAccept.class, "onlyFriends", "getOnlyFriends()Z", 0));
        AutoTpaAccept.K = var26_22;
        AutoTpaAccept.g = new AutoTpaAccept(var22Fixall);
        7125530946663594351L ^ var20;
        8351199681764373132L ^ var20;
        AutoTpaAccept.A = SettingFactory.R(AutoTpaAccept.g, "grief", false, null, null, 12, var24_2, null);
        3948862132960660723L ^ var20;
        7461663759480315539L ^ var20;
        AutoTpaAccept.e = SettingFactory.R(AutoTpaAccept.g, "only-friends", true, null, null, 12, var24_2, null);
        AutoTpaAccept.t = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2EDE;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/AutoTpaAccept", exception);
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
            AutoTpaAccept.d[n11] = AutoTpaAccept.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoTpaAccept.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoTpaAccept" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2962;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoTpaAccept", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTpaAccept.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoTpaAccept.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoTpaAccept" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTpaAccept.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTpaAccept.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

