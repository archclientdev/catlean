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
import com.mojang.brigadier.context.CommandContext;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil05;
import su.catlean.FileUtil;
import su.catlean.ClientCommands;
import su.catlean.FjNNFc;
import su.catlean.ServiceConfig;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.LambdaFn19;
import su.catlean.ReflectionInterop;

public final class Cfg
extends ReflectionUtil05 {
    @NotNull
    public static final Cfg g;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map i;

    private Cfg(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x67F0F5FBAB57L;
        long cfr_ignored_0 = 0x204E77F018A333A5L ^ l10;
        super("cfg", l11);
    }

    @Override
    public void T(long a10, @NotNull LiteralArgumentBuilder builder) {
        long l10 = a10;
        long l11 = l10 ^ 0x82178E1CF76L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x3FF73AC42688L;
        CallSite callSite = ReflectionInterop.a("A", (long)7094282424311137902L, (long)a10);
        Intrinsics.checkNotNullParameter(builder, (String)((Object)Cfg.b("m", (int)22759, (long)(0x3C06439CE357D291L ^ a10))));
        builder.then(this.t(l12, (String)((Object)Cfg.b("m", (int)26742, (long)(0x178BA46D32CEE208L ^ a10)))).executes(Cfg::L));
        CallSite callSite2 = callSite;
        builder.then(this.t(l12, (String)((Object)Cfg.b("m", (int)28734, (long)(0x44F1EA3003B67A4CL ^ a10)))).executes(Cfg::B));
        builder.then(this.t(l12, (String)((Object)Cfg.b("m", (int)26578, (long)(0x4270B7AAD0336DAFL ^ a10)))).executes(Cfg::v));
        LiteralArgumentBuilder literalArgumentBuilder = this.t(l12, (String)((Object)Cfg.b("m", (int)21139, (long)(0x7BBCC86ED88958EBL ^ a10))));
        CallSite callSite3 = Cfg.b("m", (int)18404, (long)(0x54F58CE4F2934D9EL ^ a10));
        StringArgumentType stringArgumentType = StringArgumentType.word();
        Intrinsics.checkNotNullExpressionValue(stringArgumentType, (String)((Object)Cfg.b("m", (int)23071, (long)(0x3DFD93ED80D8507AL ^ a10))));
        ArgumentType argumentType = (ArgumentType)stringArgumentType;
        try {
            builder.then(literalArgumentBuilder.then(this.k((String)((Object)callSite3), n10, (char)n11, argumentType, (short)n12).executes(Cfg::V)));
            builder.then(this.t(l12, (String)((Object)Cfg.b("m", (int)9467, (long)(0x1BAAEB94D19F2E9DL ^ a10)))).then(this.k((String)((Object)Cfg.b("m", (int)18404, (long)(0x54F58CE4F2934D9EL ^ a10))), n10, (char)n11, ClientCommands.h.g(), (short)n12).executes(Cfg::O)));
            builder.then(this.t(l12, (String)((Object)Cfg.b("m", (int)23560, (long)(0x6AA2011EDA9D67BL ^ a10)))).then(this.k((String)((Object)Cfg.b("m", (int)18404, (long)(0x54F58CE4F2934D9EL ^ a10))), n10, (char)n11, ClientCommands.h.g(), (short)n12).executes(Cfg::I)));
            builder.executes(Cfg::D);
            if (callSite2 == false) {
                ReflectionInterop.a("A", (Object)new int[4], (long)7085429829879112175L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
    }

    private static final int L(CommandContext commandContext) {
        block7: {
            long l10;
            long l11 = l10 = a ^ 0x3791E01DE51L;
            long l12 = l11 ^ 0x2000F94F6FE9L;
            long l13 = l11 ^ 0x767599AFDB5AL;
            long l14 = l11 ^ 0x1CCDEDB5230DL;
            long l15 = l11 ^ 0x412D61A0BA17L;
            long cfr_ignored_0 = 0x38342D08D5B30E11L ^ l10;
            StringBuilder stringBuilder = new StringBuilder(ReflectionUtil99.s.G("commands.config.configs", l13, new Object[0]));
            Iterator iterator2 = FileUtil.S.H().T(l12).iterator();
            boolean bl2 = true;
            while (iterator2.hasNext()) {
                Object object;
                StringBuilder stringBuilder2;
                ServiceConfig hs2;
                block8: {
                    block9: {
                        hs2 = (ServiceConfig)iterator2.next();
                        try {
                            try {
                                try {
                                    if (!bl2) break block7;
                                    stringBuilder2 = stringBuilder;
                                    object = Formatting.RESET;
                                    if (!bl2) break block8;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                stringBuilder2 = stringBuilder2.append(object);
                                if (!Intrinsics.areEqual(hs2, FileUtil.S.H().S(l14))) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            object = Formatting.GREEN;
                            break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    object = "";
                }
                stringBuilder2.append("\n" + object).append(hs2.b()).append(Formatting.RESET);
                if (bl2) continue;
            }
            String string = stringBuilder.toString();
            long cfr_ignoredFixall = 0x6B39F0D4D9AE47C2L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            g.O(string, l15);
        }
        return 1;
    }

    /*
     * Loose catch block
     */
    private static final int B(CommandContext commandContext) {
        block6: {
            long l10 = a ^ 0x36FA6CBEB674L;
            boolean bl2 = false;
            try {
                Util.OperatingSystem operatingSystem;
                File file;
                block7: {
                    File file2 = file = FileUtil.S.H().K();
                    operatingSystem = Util.getOperatingSystem();
                    boolean bl3 = false;
                    if (bl2) break block6;
                    try {
                        block8: {
                            if (file2.exists()) break block7;
                            break block8;
                            catch (Exception exception) {
                                throw new Exception();
                            }
                        }
                        file2.createNewFile();
                    }
                    catch (Exception exception) {
                        throw new Exception();
                    }
                }
                operatingSystem.open(file);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return 1;
    }

    /*
     * Exception decompiling
     */
    private static final int v(CommandContext var0) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [5[DOLOOP]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static final int V(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x3C60AA044802L;
        long l12 = l11 ^ 0x48A1CAFAABA3L;
        long l13 = l11 ^ 0x496C2DAA4D09L;
        long l14 = l11 ^ 0x7E34D5A52C44L;
        long cfr_ignored_0 = 0x54F5DBC742958E3EL ^ l10;
        String string = (String)commandContext.getArgument("name", String.class);
        Intrinsics.checkNotNull(string);
        LambdaFn19.A(string, FjNNFc.MODULES, l12);
        long cfr_ignoredFixall = 0x72EC30712C6EF952L ^ l10;
        Object[] objectArray = new Object[]{string};
        g.O(ReflectionUtil99.s.G("commands.config.saved", l13, objectArray), l14);
        return 1;
    }

    private static final int O(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x2590256F6AF3L;
        long l12 = l11 ^ 0x5DD49DD00D93L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x509CA2C16FF8L;
        long l14 = l11 ^ 0x67C45ACE0EB5L;
        long cfr_ignored_0 = 0x54F5C237CDFEACCFL ^ l10;
        String string = (String)commandContext.getArgument("name", String.class);
        Intrinsics.checkNotNull(string);
        LambdaFn19.j((char)n10, n11, n12, string, FjNNFc.MODULES);
        long cfr_ignoredFixall = 0x67851676C69DBD61L ^ l10;
        Object[] objectArray = new Object[]{string};
        g.O(ReflectionUtil99.s.G("commands.config.loaded", l13, objectArray), l14);
        return 1;
    }

    private static final int I(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x3722C5D0957L;
        long l12 = l11 ^ 0x4683F226786BL;
        long l13 = l11 ^ 0x767EABF30C5CL;
        long l14 = l11 ^ 0x412653FC6D11L;
        long cfr_ignored_0 = 0x7817CE571F0C4C5DL ^ l10;
        String string = (String)commandContext.getArgument("name", String.class);
        Intrinsics.checkNotNull(string);
        LambdaFn19.D(string, l12, FjNNFc.MODULES);
        long cfr_ignoredFixall = 0x627FAB0C3B2C4E2CL ^ l10;
        Object[] objectArray = new Object[]{string};
        g.O(ReflectionUtil99.s.G("commands.config.removed", l13, objectArray), l14);
        return 1;
    }

    private static final int D(CommandContext commandContext) {
        long l10 = a ^ 0x38FB61CDF475L;
        long l11 = l10 ^ 0x7AAF1E6C9033L;
        long cfr_ignored_0 = 0x517BA75CA47A5FDBL ^ l10;
        g.O(Formatting.RED + "cfg <load/remove/save> <id> / cfg list", l11);
        return 1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                Cfg.a = KeyCombiner.a(-3855160326596041731L, 7020110372132985482L, MethodHandles.lookup().lookupClass()).a(179885224566231L);
                var9 = Cfg.a ^ 103702605406878L;
                var11Fixall = var9 ^ 15446944864695L;
                Cfg.i = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_3] = (byte)(var9 << var1_3 * 8 >>> 56);
                }
                var0_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_4 = new String[19];
                var5_5 = 0;
                var4_6 = "\u00eb\u00a9\u00b8\u00ed\"\u00b1t\u00cb\u00c1y\u008f\u0018\u00be\u00b6W\u008c\u00d8\u00c0\u0015&\u0098Qoi\u00ac\u0001\u00dbZ\u0082\u0081k\u00a9\u000e\u00ef$o\u0006+\u0083F(\u008a%\u00f4X\u00f3\u00d8f\u00c4\u0099HW\u00d4Y\r\r\u00bc\u009e\u000f/\u0012<}A#\u00e1\u00a4^\u00c5\u001f\u00d5\u00fb/\u00dc~\u0082\u00fe\u00bb\u001d_?\u0010\u00cf\u00c3\u00ac.\u00dby\u00e7\u00bf\u0098\u00f2\u00e0j\u00bb\u00f7\u0002l0|f\u00df\u00f3\u000f\u00aa\u00a4\u0092\u00c1}\u00ae\u0080\u0081\u00cf\u008a@\u00d0\u00fd\u0092\u00d2\u00e9m_g\u0004\u00e69Dv\u00be\u00ad\u007f\u00e7\u009d\u00ab\u00d3U\u00b8\u009a\u009cJ\u00e4\u0087>\u00a3j\u0092\u00f6 \bfN\u00078\u00a4\u00e4\u00ed\u00b3\u00dd\u00ca\u0086\u0086\u00bc\u00a5\u001f\u009b\u0087\u00ad\t\u00f0\u00e53\u000e\u007f#D^\u00e36\u00c8~\u0010\u00e9K?\u00ef\u0083>\u00036G%\u0094Gz\u00bc\u009c\u00d3\u0010\u0082-\u0098\\\u00bcD\u0004\u00d8\u00a6\u00d0\u008d\u00db\u008ckg\u0088\u0010\u00c4f\u0019\u00d1=\u00b6\u00d0==r3\u00b2\u00f5F\u009a\u0015\u00105cOB\u009f\u00d8\u0010\u00c3\u00f9\u00cev\u0086c^\u000e\u00b0\u0010\u008b\n\u00b1\u000f\u00fd 4\u00e3\u00f0\u0084j\u00f0\u000e\u00ad\u00fa\u0019\u001018~?g\u00fa\u0086\u00ec\u0000\u00b7\u00a4\u00f0{\u00f3\u00ae\f\u0018d\u009e\u00ea0\u00d0b\u00a7\u00fe@\n\u0001\u00a1vF\u001dPTs\u00b5\u00d0\u0081\u00ebj\u00fb\u0010b\u0087S\u00f1\u0098+\u00b7\u00c6\u00e1\u0092\u0084a\u00e7zF\u00f3@\u00b2Y$\u00e5\u00a5\u001c\u00db\u009d)\u00efo\u00b5\u00b7\u0018\u0091\u00cdo?nqQ!\u00b0\u0088 \u0086:N\u0019N\u008a\u008ftm\u001eS\u00a7\u001d\u0082\u00bdB\u0015\u00cc\u00ce\u00dco\u00f0\u00f1.\u008f[\u0017d)\u0011F3\u00c3T\u000fk\u00e5\u00f4\u00a5\u0010\u00f0\n\tLh\u001a\u001f\u00cf\u00a3\u00e2\u00bdh\u00d9\u00b6>\u001a\u0018\u0001\u0092<\u00b7\u00a0\u00cf\u00cb\u00a8\u00ca]#\u00feNMS\u00cc\r\u00feR\u00f3\u00db\u0082\b\u00df(\u00d0h\u0094\u00c2\u009bR\u00c5\u00fer\u00fb\u00fc\t\u00d9\u009ce2#%FX\u00ef7\u0010\u00077\u00f2E\u00ac@\u00e4\u0084\u00fc\u00a8\u00d1;h\u00d5)[\u00ca";
                var6_7 = "\u00eb\u00a9\u00b8\u00ed\"\u00b1t\u00cb\u00c1y\u008f\u0018\u00be\u00b6W\u008c\u00d8\u00c0\u0015&\u0098Qoi\u00ac\u0001\u00dbZ\u0082\u0081k\u00a9\u000e\u00ef$o\u0006+\u0083F(\u008a%\u00f4X\u00f3\u00d8f\u00c4\u0099HW\u00d4Y\r\r\u00bc\u009e\u000f/\u0012<}A#\u00e1\u00a4^\u00c5\u001f\u00d5\u00fb/\u00dc~\u0082\u00fe\u00bb\u001d_?\u0010\u00cf\u00c3\u00ac.\u00dby\u00e7\u00bf\u0098\u00f2\u00e0j\u00bb\u00f7\u0002l0|f\u00df\u00f3\u000f\u00aa\u00a4\u0092\u00c1}\u00ae\u0080\u0081\u00cf\u008a@\u00d0\u00fd\u0092\u00d2\u00e9m_g\u0004\u00e69Dv\u00be\u00ad\u007f\u00e7\u009d\u00ab\u00d3U\u00b8\u009a\u009cJ\u00e4\u0087>\u00a3j\u0092\u00f6 \bfN\u00078\u00a4\u00e4\u00ed\u00b3\u00dd\u00ca\u0086\u0086\u00bc\u00a5\u001f\u009b\u0087\u00ad\t\u00f0\u00e53\u000e\u007f#D^\u00e36\u00c8~\u0010\u00e9K?\u00ef\u0083>\u00036G%\u0094Gz\u00bc\u009c\u00d3\u0010\u0082-\u0098\\\u00bcD\u0004\u00d8\u00a6\u00d0\u008d\u00db\u008ckg\u0088\u0010\u00c4f\u0019\u00d1=\u00b6\u00d0==r3\u00b2\u00f5F\u009a\u0015\u00105cOB\u009f\u00d8\u0010\u00c3\u00f9\u00cev\u0086c^\u000e\u00b0\u0010\u008b\n\u00b1\u000f\u00fd 4\u00e3\u00f0\u0084j\u00f0\u000e\u00ad\u00fa\u0019\u001018~?g\u00fa\u0086\u00ec\u0000\u00b7\u00a4\u00f0{\u00f3\u00ae\f\u0018d\u009e\u00ea0\u00d0b\u00a7\u00fe@\n\u0001\u00a1vF\u001dPTs\u00b5\u00d0\u0081\u00ebj\u00fb\u0010b\u0087S\u00f1\u0098+\u00b7\u00c6\u00e1\u0092\u0084a\u00e7zF\u00f3@\u00b2Y$\u00e5\u00a5\u001c\u00db\u009d)\u00efo\u00b5\u00b7\u0018\u0091\u00cdo?nqQ!\u00b0\u0088 \u0086:N\u0019N\u008a\u008ftm\u001eS\u00a7\u001d\u0082\u00bdB\u0015\u00cc\u00ce\u00dco\u00f0\u00f1.\u008f[\u0017d)\u0011F3\u00c3T\u000fk\u00e5\u00f4\u00a5\u0010\u00f0\n\tLh\u001a\u001f\u00cf\u00a3\u00e2\u00bdh\u00d9\u00b6>\u001a\u0018\u0001\u0092<\u00b7\u00a0\u00cf\u00cb\u00a8\u00ca]#\u00feNMS\u00cc\r\u00feR\u00f3\u00db\u0082\b\u00df(\u00d0h\u0094\u00c2\u009bR\u00c5\u00fer\u00fb\u00fc\t\u00d9\u009ce2#%FX\u00ef7\u0010\u00077\u00f2E\u00ac@\u00e4\u0084\u00fc\u00a8\u00d1;h\u00d5)[\u00ca".length();
                var3_8 = 40;
                var2_9 = -1;
lbl22:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_9;
                    ReflectionUtil156 = var4_6.substring(Internal36, Internal36 + var3_8);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = Cfg.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "+n\u0003\u00e0b\u0018\u0006v\u008dFi\u001d\u00c0T\u0007\u00ca\u00ff\u00fbE\u001fb\u00d8\u00df\b\u0010x!4\u0093n\u00e1@\u008b\u000f\u00c8\u001c=\u00b2\u00d3L\u0010";
                    var6_7 = "+n\u0003\u00e0b\u0018\u0006v\u008dFi\u001d\u00c0T\u0007\u00ca\u00ff\u00fbE\u001fb\u00d8\u00df\b\u0010x!4\u0093n\u00e1@\u008b\u000f\u00c8\u001c=\u00b2\u00d3L\u0010".length();
                    var3_8 = 24;
                    var2_9 = -1;
lbl36:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_9;
                        ReflectionUtil156 = var4_6.substring(EnumHolder137, EnumHolder137 + var3_8);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = Cfg.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_10 = var0_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        Cfg.c = var7_4;
        Cfg.e = new String[19];
        Cfg.g = new Cfg(var11Fixall);
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x690C;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Cfg", exception);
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
            Cfg.e[n11] = Cfg.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Cfg.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Cfg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Cfg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

