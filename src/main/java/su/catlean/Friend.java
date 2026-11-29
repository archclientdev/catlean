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

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil05;
import su.catlean.EntityUtil02;
import su.catlean.ThreadUtil01;
import su.catlean.FileUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.LambdaFn27;

public final class Friend
extends ReflectionUtil05 {
    @NotNull
    public static final Friend S;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map g;

    private Friend(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x5CC4746493BL;
        long cfr_ignored_0 = 0x2FEC165C778421DBL ^ l10;
        super("friend", l11);
    }

    @Override
    public void T(long a10, @NotNull LiteralArgumentBuilder builder) {
        long l10 = a10;
        long l11 = l10 ^ 0x82178E1CF76L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x3FF73AC42688L;
        Intrinsics.checkNotNullParameter(builder, (String)((Object)Friend.b("e", (int)20605, (long)(0x579D77CA0E12CCBEL ^ a10))));
        builder.then(this.t(l12, (String)((Object)Friend.b("e", (int)32074, (long)(0x322A43E38166E18DL ^ a10)))).executes(Friend::A));
        builder.then(this.t(l12, (String)((Object)Friend.b("e", (int)26246, (long)(0x349905A1BF217A46L ^ a10)))).then(this.k((String)((Object)Friend.b("e", (int)8778, (long)(0x1F284E538C1ABE8CL ^ a10))), n10, (char)n11, x.X.k(), (short)n12).executes(Friend::d)));
        builder.then(this.t(l12, (String)((Object)Friend.b("e", (int)25634, (long)(0x6A10199E42E878EEL ^ a10)))).then(this.k((String)((Object)Friend.b("e", (int)4646, (long)(0x1AEE523534940EEFL ^ a10))), n10, (char)n11, ThreadUtil01.R.T(), (short)n12).executes(Friend::a)));
        builder.then(this.t(l12, (String)((Object)Friend.b("e", (int)30498, (long)(0x2C633646A15C6BEFL ^ a10)))).executes(Friend::h));
        builder.executes(Friend::P);
    }

    private static final int A(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x3B466466B44L;
        long l12 = l11 ^ 0x24744527FE6L;
        long l13 = l11 ^ 0x565DB2E5F721L;
        long l14 = l11 ^ 0x61054AEA966CL;
        EntityUtil02.n.o(l12);
        long cfr_ignored_0 = 0x171B8CF2C127E2E0L ^ l10;
        S.O(ReflectionUtil99.s.G("commands.friend.reset", l13, new Object[0]), l14);
        return 1;
    }

    private static final int d(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x756B1F7EA909L;
        long l12 = l11 ^ 0x610E611E808L;
        long l13 = l11 ^ 0x2082CBDD356CL;
        long l14 = l11 ^ 0x17DA33D25421L;
        long cfr_ignored_0 = 0x1AEE6CF862E5B52AL ^ l10;
        String string = (String)commandContext.getArgument("player", String.class);
        Intrinsics.checkNotNull(string);
        EntityUtil02.n.P(l12, string);
        long cfr_ignoredFixall = 0x2A552839C706EB49L ^ l10;
        Object[] objectArray = new Object[]{string};
        S.O(ReflectionUtil99.s.G("commands.friend.add", l13, objectArray), l14);
        return 1;
    }

    private static final int a(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x562ACD6083DBL;
        long l12 = l11 ^ 0x5CE1C80FFFE7L;
        long l13 = l11 ^ 0x3C319C31FBEL;
        long l14 = l11 ^ 0x349BE1CC7EF3L;
        long cfr_ignored_0 = 0x1AEE4FB9B0FB9FF8L ^ l10;
        String string = (String)commandContext.getArgument("player", String.class);
        Intrinsics.checkNotNull(string);
        EntityUtil02.ReflectionUtil98.s(l12, string);
        long cfr_ignoredFixall = 0x1FB1C3D9FFF9026BL ^ l10;
        Object[] objectArray = new Object[]{string};
        S.O(ReflectionUtil99.s.G("commands.friend.remove", l13, objectArray), l14);
        return 1;
    }

    private static final int h(CommandContext commandContext) {
        block13: {
            boolean bl2;
            long l10;
            long l11;
            long l12;
            long l13;
            block12: {
                block11: {
                    long l14 = l13 = a ^ 0x1A39F88950L;
                    l12 = l14 ^ 0x55F3ED5B1535L;
                    l11 = l14 ^ 0x9DC903BCA3L;
                    l10 = l14 ^ 0x62AB15547478L;
                    bl2 = false;
                    try {
                        try {
                            if (bl2) break block11;
                            if (!FileUtil.S.L().j(l11).isEmpty()) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignored_0 = 0x8DADCA20B8D1CFL ^ l13;
                        S.O(ReflectionUtil99.s.G("commands.friend.empty", l12, new Object[0]), l10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (!bl2) break block13;
            }
            long cfr_ignoredFixall = 0x651A8EEA4566CC3EL ^ l13;
            StringBuilder stringBuilder = new StringBuilder(ReflectionUtil99.s.G("commands.friend.friends", l12, new Object[0]));
            for (String string : FileUtil.S.L().j(l11)) {
                try {
                    long cfr_ignored_2 = 0x7A378E62039E7AFCL ^ l13;
                    stringBuilder.append(string).append(", ");
                    if (!bl2) {
                        if (!bl2) continue;
                        break;
                    }
                    break block13;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            String string = stringBuilder.toString();
            long cfr_ignored_3 = 0x7B4FFE048204248L ^ l13;
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            S.O(StringsKt.dropLast(string, WatermarkWidget), l10);
        }
        return 1;
    }

    private static final int P(CommandContext commandContext) {
        long l10 = a ^ 0x7CA854F32E7FL;
        long l11 = l10 ^ 0x1E19785FD357L;
        long cfr_ignored_0 = 0x70FF159A5CF0677AL ^ l10;
        S.O(Formatting.RED + "friend add <name> / friend remove <name> / friend list / friend clear", l11);
        return 1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                Friend.a = KeyCombiner.a(8010604267219160353L, 2837939225213391466L, MethodHandles.lookup().lookupClass()).a(115461599867032L);
                var9 = Friend.a ^ 46582942220969L;
                var11Fixall = var9 ^ 26650210786284L;
                Friend.g = new HashMap<K, V>(13);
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
                var7_4 = new String[16];
                var5_5 = 0;
                var4_6 = "\u00bewQf\u0000\u0018\u00ca\u00dc\u00f6s\u0083\u00f5\u00b7\f0W(\u00fb,w~\u00d8\u00eb\u00cd\u00b6\u0095<\u00e5\u0095I7\u00a3y`\u00ff\u00f0jo\u0094\u00fa\u00d2\u00bf\u00d8\u001fJ\r\u0015\u008bG\u00d8\u0007m\u00d5Y\u0003T\u009f\u0018P\u00d44\u0089\u00c1Y\u00b8\u008d\u0016\u0018\u00b0g\u00eeH@'|\u00ab\u0095\u00f1\u00c9qX\f\u0010\u00fb\u00a6d-\u0097:3\u0012\u0097\u00bds$\b\u00c1pi\u0010{\u00de%2evd\u00f2\u00d3>uG\u00d1\u00ef\u00bdN\u0010\u00a3g\u0084\u009a\u00fe\u0019!\u00b6\u0012\u0005\u001d\u000f\u00a8\u00d9\u0097\u009e(\u00d3O\u00cab\u00bd\u00ff\u00d7H.\u009aq\u0010\u0080PE_\u0007,\u00e2l\u00b7>\u00afR\u00fa\u00bd%\u00eaJ\u0018]\u00a3\u0091\u00dc\u00d4\u0098\u00a4\u0017\u0085\u00a5\u0010Q-\u00bcx\u00d0+\u00dd\u008f\u0016\u00962_<\u0001\u00dc\u00f8(]\u00c3\u00e0d\u00f4\u000f\u00ee\u00d9U\u008c\u00b5_\u0099.\u001a\u00c0\u00a0\u0084\u00f9\u00e3\u0084\u00e5\u0019O1\u001c\n\u008a\u0014\u0006\u0012\u00f5\u0016\u0092\u00ae\u00c9\u00f0w\u0015\u00a5(dE\u00d5K\u001e\u00e6\u00b0\u001e\f\u00bfP\u00f5>P\u00da\u00a4\u00d4\u0086\b\u00c2,w\u0011\u0004f\f\u0098l\u0088\u0007\u0089\u00a5\u00c3'\u0016\u00a3\u000b$\u0097^\u0010\rm<L\u0080D\u0085\u00da\u0016\u00a2\u00a1\u00b9b\u00d5\u00fbjp!sfv\t\u00f39\u0018\u00c2W\u00ec\u0010*L\u00ba\u00f40R[\u0019\u001e\u00a2\u00cf\u00fa\u00ff\u0011\u00f5a\u00ad\u001c\u00e1q\u00ean\u00ea-\u00cb\b\u008c\u000b\u0011\u0003j^\u00aa\u00f3\u00d4\u00a1\u0097/\u008b\u0084\u00185F\u00f3\u0099\u0013\u00914\u0083\u00eb\u001ehk\u008e\u00d2\u009e\u00b0\u00c8\u0091?\u00b8\u0090_\u00a1\u0002\u008e\u0002\u0092#\u00bf=f\f}\u00dd\u009b\u00e7U\u00ab\u00e9\b\u00190\u00c3\u00ac3\u009bU\u00d6^\u007f\u00e6j\u001aWH\u00f6%b5(\u00f94Q;\u00ealY\u0017\u00e6kF\u00ee\u00da\u00ef\u00a2\u00e7a\u0005t\u00f2\u0011\u00d5\u0086\u00d3;\u001c\u0007\u00e9O8\u00f5\u007f,\u0011W\u0006\u00b1sN\f\u0010\u00d6W)\u00d9x!\u00daz\u00182\u00a4\u00c1\u009d\u0004\u001aI";
                var6_7 = "\u00bewQf\u0000\u0018\u00ca\u00dc\u00f6s\u0083\u00f5\u00b7\f0W(\u00fb,w~\u00d8\u00eb\u00cd\u00b6\u0095<\u00e5\u0095I7\u00a3y`\u00ff\u00f0jo\u0094\u00fa\u00d2\u00bf\u00d8\u001fJ\r\u0015\u008bG\u00d8\u0007m\u00d5Y\u0003T\u009f\u0018P\u00d44\u0089\u00c1Y\u00b8\u008d\u0016\u0018\u00b0g\u00eeH@'|\u00ab\u0095\u00f1\u00c9qX\f\u0010\u00fb\u00a6d-\u0097:3\u0012\u0097\u00bds$\b\u00c1pi\u0010{\u00de%2evd\u00f2\u00d3>uG\u00d1\u00ef\u00bdN\u0010\u00a3g\u0084\u009a\u00fe\u0019!\u00b6\u0012\u0005\u001d\u000f\u00a8\u00d9\u0097\u009e(\u00d3O\u00cab\u00bd\u00ff\u00d7H.\u009aq\u0010\u0080PE_\u0007,\u00e2l\u00b7>\u00afR\u00fa\u00bd%\u00eaJ\u0018]\u00a3\u0091\u00dc\u00d4\u0098\u00a4\u0017\u0085\u00a5\u0010Q-\u00bcx\u00d0+\u00dd\u008f\u0016\u00962_<\u0001\u00dc\u00f8(]\u00c3\u00e0d\u00f4\u000f\u00ee\u00d9U\u008c\u00b5_\u0099.\u001a\u00c0\u00a0\u0084\u00f9\u00e3\u0084\u00e5\u0019O1\u001c\n\u008a\u0014\u0006\u0012\u00f5\u0016\u0092\u00ae\u00c9\u00f0w\u0015\u00a5(dE\u00d5K\u001e\u00e6\u00b0\u001e\f\u00bfP\u00f5>P\u00da\u00a4\u00d4\u0086\b\u00c2,w\u0011\u0004f\f\u0098l\u0088\u0007\u0089\u00a5\u00c3'\u0016\u00a3\u000b$\u0097^\u0010\rm<L\u0080D\u0085\u00da\u0016\u00a2\u00a1\u00b9b\u00d5\u00fbjp!sfv\t\u00f39\u0018\u00c2W\u00ec\u0010*L\u00ba\u00f40R[\u0019\u001e\u00a2\u00cf\u00fa\u00ff\u0011\u00f5a\u00ad\u001c\u00e1q\u00ean\u00ea-\u00cb\b\u008c\u000b\u0011\u0003j^\u00aa\u00f3\u00d4\u00a1\u0097/\u008b\u0084\u00185F\u00f3\u0099\u0013\u00914\u0083\u00eb\u001ehk\u008e\u00d2\u009e\u00b0\u00c8\u0091?\u00b8\u0090_\u00a1\u0002\u008e\u0002\u0092#\u00bf=f\f}\u00dd\u009b\u00e7U\u00ab\u00e9\b\u00190\u00c3\u00ac3\u009bU\u00d6^\u007f\u00e6j\u001aWH\u00f6%b5(\u00f94Q;\u00ealY\u0017\u00e6kF\u00ee\u00da\u00ef\u00a2\u00e7a\u0005t\u00f2\u0011\u00d5\u0086\u00d3;\u001c\u0007\u00e9O8\u00f5\u007f,\u0011W\u0006\u00b1sN\f\u0010\u00d6W)\u00d9x!\u00daz\u00182\u00a4\u00c1\u009d\u0004\u001aI".length();
                var3_8 = 16;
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
                    var7_4[var5_5++] = Friend.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "\u0018\"\u00aa\u00f6i\u00a4\u00de\u00ae\u00ac\u0083 \u008b\u00f8\u00ec\u00dd\u00e1\u0010\u00eedec\u008ak\u0001\u00a5H\u00ca\u00c0\u00a6z\u00108\u00ac";
                    var6_7 = "\u0018\"\u00aa\u00f6i\u00a4\u00de\u00ae\u00ac\u0083 \u008b\u00f8\u00ec\u00dd\u00e1\u0010\u00eedec\u008ak\u0001\u00a5H\u00ca\u00c0\u00a6z\u00108\u00ac".length();
                    var3_8 = 16;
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
                    var7_4[var5_5++] = Friend.b(var8_10).intern();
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
        Friend.c = var7_4;
        Friend.e = new String[16];
        Friend.S = new Friend(var11Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7FBB;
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
                throw new RuntimeException("su/catlean/Friend", exception);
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
            Friend.e[n11] = Friend.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Friend.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Friend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Friend.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

