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

import java.io.UnsupportedEncodingException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.MalformedURLException;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.ReflectionUtil32;
import su.catlean.ReflectionUtil47;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder98;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.HDhNpc;
import su.catlean.LambdaFn41;

public final class Translator
extends ModuleBase {
    @NotNull
    public static final Translator c;
    static final KProperty[] n;
    @NotNull
    private static final LambdaFn41 V;
    @NotNull
    private static final LambdaFn41 t;
    @NotNull
    private static final List e;
    @Nullable
    private static String k;
    private static final long b;
    private static final String[] d;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map m;

    private Translator(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x26D291312859L;
        long cfr_ignored_0 = 0x56332844D7DB22F5L ^ l10;
        super(l11, "translator", CategoryRegistry.V(), null, 4, null);
    }

    private final EnumHolder98 x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3D13F6EA917AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder98)((Object)V.k((short)n10, this, n[0], (short)n11, n12));
    }

    private final EnumHolder98 G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6BE16B72A38CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder98)((Object)t.k((short)n10, this, n[1], (short)n11, n12));
    }

    @Flow
    private final void F(ReceivePacket receivePacket) {
        block6: {
            Packet<?> packet;
            long l10;
            block5: {
                l10 = b ^ 0xB7693E43066L;
                String string = "[Ljava.lang.String;@69a2b3b6";
                try {
                    try {
                        packet = receivePacket.getPacket();
                        if (string == null) break block5;
                        if (!(packet instanceof GameMessageS2CPacket)) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2167749640933118250L, (long)l10);
                    }
                    Packet<?> packet2 = receivePacket.getPacket();
                    packet = packet2;
                    long cfr_ignored_0 = 0x704ACC92EDD02E85L ^ l10;
                    Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundSystemChatPacket");
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2167749640933118250L, (long)l10);
                }
            }
            GameMessageS2CPacket gameMessageS2CPacket = (GameMessageS2CPacket)packet;
            String string = gameMessageS2CPacket.content().getString();
            long cfr_ignoredFixall = 0x1A62665CF8427286L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = string;
            for (String string3 : e) {
                if (!StringsKt.contains$default((CharSequence)string2, string3, false, WatermarkWidget, null)) continue;
                return;
            }
            HDhNpc u12 = HDhNpc.Z;
            int n10 = 0;
            boolean bl2 = false;
            u12.d().execute(new ReflectionUtil47(n10, string2));
        }
    }

    @Flow
    private final void p(SendPacket sendPacket) {
        block14: {
            boolean bl2;
            ChatMessageC2SPacket chatMessageC2SPacket;
            block19: {
                long l10;
                block20: {
                    block18: {
                        String string;
                        block17: {
                            long l11;
                            block15: {
                                block16: {
                                    Packet<?> packet;
                                    block13: {
                                        l10 = b ^ 0x1EF79B615471L;
                                        l11 = l10 ^ 0x1B52A81E8628L;
                                        string = "[Ljava.lang.String;@69a2b3b6";
                                        try {
                                            try {
                                                packet = sendPacket.getPacket();
                                                if (string == null) break block13;
                                                if (!(packet instanceof ChatMessageC2SPacket)) break block14;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8791714015912523071L, (long)l10);
                                            }
                                            Packet<?> packet2 = sendPacket.getPacket();
                                            packet = packet2;
                                            long cfr_ignored_0 = 0x1DF054A0A9BD91CFL ^ l10;
                                            Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ServerboundChatPacket");
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8791714015912523071L, (long)l10);
                                        }
                                    }
                                    chatMessageC2SPacket = (ChatMessageC2SPacket)packet;
                                    try {
                                        bl2 = Objects.equals(chatMessageC2SPacket.chatMessage(), k);
                                        if (string == null) break block15;
                                        if (!bl2) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8791714015912523071L, (long)l10);
                                    }
                                    return;
                                }
                                bl2 = Intrinsics.areEqual(Mc.f(l11).getMainHandStack().getItem(), Items.FILLED_MAP);
                            }
                            try {
                                try {
                                    if (string == null) break block17;
                                    if (bl2) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8791714015912523071L, (long)l10);
                                }
                                bl2 = Intrinsics.areEqual(Mc.f(l11).getOffHandStack().getItem(), Items.FILLED_MAP);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8791714015912523071L, (long)l10);
                            }
                        }
                        try {
                            if (string == null) break block19;
                            if (!bl2) break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8791714015912523071L, (long)l10);
                        }
                    }
                    return;
                }
                String string = chatMessageC2SPacket.chatMessage();
                long cfr_ignoredFixall = 0x72993503E113559FL ^ l10;
                Intrinsics.checkNotNullExpressionValue(string, "message(...)");
                bl2 = StringsKt.startsWith$default(string, "/", false, WatermarkWidget, null);
            }
            if (bl2) {
                return;
            }
            HDhNpc u12 = HDhNpc.Z;
            int n10 = 0;
            boolean bl3 = false;
            u12.d().execute(new ReflectionUtil32(n10, chatMessageC2SPacket));
            sendPacket.cancel();
        }
    }

    /*
     * Exception decompiling
     */
    private final String T(long var1Fixall, String var3_2, String var4_3) throws UnsupportedEncodingException, MalformedURLException {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [28[DOLOOP]], but top level block is 6[TRYBLOCK]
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

    public static final String T(Translator $this, long a10, String text, String to2) {
        long l10 = (a10 = b ^ a10) ^ 0x6F046263D433L;
        return $this.T(l10, text, to2);
    }

    public static final EnumHolder98 R(Translator $this, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x1A87D31085C9L;
        return $this.x(l10);
    }

    public static final EnumHolder98 n(Translator $this, char a10, int a11, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7039A632EB95L;
        return $this.G(l11);
    }

    public static final void k(String string) {
        k = string;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Translator.b = KeyCombiner.a(-1800829659229653142L, 1348343046220266534L, MethodHandles.lookup().lookupClass()).a(76178101155754L);
                        EnumHolder135 = var20 = Translator.b ^ 81610890755262L;
                        var22Fixall = EnumHolder135 ^ 63998185246619L;
                        var24_2 = EnumHolder135 ^ 74311704415166L;
                        Translator.g = new HashMap<K, V>(13);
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
                        var18_5 = new String[23];
                        var16_6 = 0;
                        var15_7 = "\u00c1\u00db\u00b3\u0091\u00dd*\u008c\u0083\nP\u00d29'n\u0087\u00c1\u00fe\u009fy<\u009b-\u00e3\u008b\u00d0R\u00f5\u0084V\u0015\u0012\u00ca\u0010\u00c2ct\u00f1t\u00a0\u00ed\u00c9^\u009a\u00a4\u0085\u00e6\u0099<_\u0080\u001bG\u00cd\u00cd\u0094A\u00f2\u00d1C\u0005\u00d6\u00dc6I\u00a0\u00991\u009d;\u0092\u00a4\u00a5\u00de\u00ed\u00c5\u0087\u008c\u00ec\u00d5\u0089II\u001bFyQ\u001c\u00aev\u0000^\u00c4V\u00f6\u008a\u00b4\u0093\u0086\u00e3\u008c-j+\u00c0yn\u00c5\u00ac)$\u00a6[\u00b5\u008c\u00daG\u0097\u00c3\u0097\u00af\u00caz\u0004\u0014\u00ad\u00f1\u009a\u00af\u009a}\u008f\u00c9/\u00f19\u00a5\u009d\u0005tK\u0010#E\u00f4\u00d8\u00feE\u00d6_e\u0000\u0010\u008e\u0000\u00b3\u008fo\u00e9`\u00f5\u001d\u00f2\u00af\u00d08\u00b3\u00cbZ\u00ce\u00a3\u00eaw3\u009f\u001d\u00ee}\u0016\u0010D\u00ca\u00e3\u00a5O\u001f\u0091.\u00d3\u00cd\u0098\u00be\u00c4\u00d0\u00ab!\u0098\u0088\u00a9VP-B\u000e\u00fb\u00b8\u00bf\"\u0093\u0085\u00d5m3oUrK\u00ec\u0086\u008e\u00bf\u0011\"\u0083\u00b8j\u00dfJ\u00c4\u00db\u00a5\u00ba\u001d\u00dd`\u00caQFUP8Z\u00cf\u000eL\u00fda\u0089v\u00d4X\u00ef{\u00f6\u009f\u00ba\u00bd\u00dc\u00d3\fo\"R`\u00e5\u00b9\u00b7\u00a9\u00f1\u00ba\u00d4\u00ae0Q\u00f8\u0010C.:\u0015\u00bf\u00c8\u00a0 \u00c9\u00db\u0002\u00fb\u008bC\t\u00ffs\tZ\u00ea/\u00d3*\u00d0qaK\u00fc\u009d\u00d8\u00b316\u00ff\u00eaa@\u0002Va\u00bc;\u00edj\u00bf<Z'\u009b\u00ac&\u00e3\u00ce{~\u00e2y\u00de8J\u0019\u0010\u00f1t\"\u00de\u00f9\u00bbc\u00a4\u0095L\u00cd(\u0081\u00abF0o\u0019\u00d1y\u00d8\u00c0\u0099\u00fa\u00cb)\u00ef\u0012V\u00f7X\u00ea\u0098\u0096\u00bf\u00d4\u00d8^\u00a0T\u00f9\u0001\u00f9\u0000\u0089wS\u00a9\u000e\u00cf\u00d0\u00ca \u0013\u00e5P;\u00d2!\u008b\u00e5\u00a6&\\\u00df\u008e\u00f2\u008bF\u00d4\u0090Eu\u00a2U\u00a0>\u00c5\u00f6\u0081|\u00b6\u00d7[\u0001\u0018\u00d5\u00e6\u00f2]\n\Offhand\u000fSP0\u0016C\u00dc8\u00c6\u00ccC>\u0017\u0019*\u00c2i(by\u008eP\u00ce\u00f1|\u0018\u00b3K\u00c1\u00b2Uz\u0019!\u00bf\u0012\u0095\u00e71X\u0003[w\u009e/\u0014\u00b2\u00c2L<\u00c5\u0089\u00d1w\u0005\u0015~Y(_`E\u0096\u00bd\u00b1\u00d3H\"\u0094\u00e7#\u001b\u00b6\u009f6\u001a\u00f6?\u00c1\\#\u00cb\u0004\u009a \u000f\u00f8\u0091\u00f8\u0000\u00f0U\u0018\u0007\u00e4~\u0085\u008b\u00a0(&>\u00fa1\u00df\u0083\u00db\u00f99la\u0014\u00a9u\u00d8\u00ca\u00c7\u0016\u0017\u0086(J\u00e4\u00ec2\u00bc\u00d0\u00c8\u00a2\u00a8\u00aa\u008fg\u0083\u00ff\u00a9\u00ed>\u00953 V\u0011t\u00cc\u00da\u00b7\u001e\u0012\u00ec\u00caT\u009d#\u00fb\u00a0\u00ccSGVT\u008e\u00aa\u00df\u00f8\u0002_\u00da%F>q$ yU\u00bc\u00db\u00ef\u00a4\u00e5\u0085Chw\u00e2b\u00f5#\u0006\u00a7K\u0002\u00de\u00abg\u00d8K\u00bc\u0092\u00e7=\u00fb\u00d9\u009f\u00b7(\u008d\r\u0081\u00c1\u00f5\"\u00cf\u008e\u00e9z\u00ed\t\u00e3'0h\u00b1\u0091\u00fcA\u0099\u0081\u001e\u00b3\u001b\u0019a;\u0005\u00a1\u00b4\u00fbt\u00b6\u00a5\u00bcX\u00ac\u0010\u009c@N\u00e5\u00f6\u00edx\u009er`\u0006\u00cc\u00adR\u00ae:\u009e\u00f1\u00e9\u00ebi\u00e9\u00cf\u00f0J\u00ac\u0082*h\t\u0000\u0082e\u00c0\u00d9YMU\u00b5\u00c8\u0088P\u0011\u00f0\u00ef5\u0012Y\u00e7\u008f\u00c5\u00aa\u00a8e\u00ceOz\u0096HmN\u00d8U\u00f9a\u00ea8\u00a4=j\u00e9\u00e1\u00bb\u00dd\u009cM\u00a4\u0086\u00eb(\u000b\u00d0\u0016pg\u00cc0;Te0 \u00bf4`:]\u00bf\u0019g+\u00dc\u00db\u00fe\u00c2\u00e8\u00b1\u0091ON\u0015\u00ea\u00ae\u00f4\u0099\u0088\u009c\u00daY\u0017\u00c9\u00ca\u008c\u0090[\u0094\u00e0:\u00bdX\u0094\u00c2\u00abc\u0014\u00d9U\u00b5\r1\u00ec0GBN\u007f\u00af|\r\u0091h\u009e\u00a0\u00b3\u008f\u00db\u00c1&K\t\u001fk\u00a1\u00c7x\u009eur\u0098\u00aa\u00fc@\u00f1\u0094\u009ct\u0016\u007f\u00dbG\u0083Y\u00009M\u00d8\u0018\u00ae\u0015b\u00be\u0084\u00b8M\u00e3\u00a6\u00da\u0099Q\u00bf\u00e7\u0010\u0011</\u0002\u00b6@\u0012\u00f4\u00de\u00c27)M\u0005\u0084\u00a0\u00a8\u00e7\u0018i&\u00d6\u00ce+\u0096\u00b1\u00b0\u00c4(T[\u00f7\u009d\u00a0H\u0089:\u0087\u00ef\u00a1\u00e9x\b\u00beM\u00bc:\u0013D\u00c3\u00a3\u00cc\u00be\u000f\u00b0\u0084`_{~\u0082P;\u00f9TI\u0018qY\u009e\u00f7\u00d0L#\u0086\u00f2}\u00da\u00eb\u0012\u00c1\u009d\u00a5Q3|\u00c1\u00d8\u008c\u00b2\u00ac\u0010\u00e6T\u00c3\u0098|\n\u00d3\u00c4\u00a3\u00a3O'\u00b2<\u00b94\u00a8\u00c2sb\u00c3\u008f\u009c\u00ff,qW\u00d6u\u00d5\u00beW\u00fd\u00c0\u00d0\u00aa\u008d\u0012c\u00bdI\u00d0\u00d8?\u00ed\u0097\u009c2\u00c0[N\b\u0095\u001e\u00a926\u00ef\u0093\u000f\u00ec\u0094?\u00f1'\u00f0\u00b6\u00118d\u00c7-\u000e\u0089\u0081\u00a4\u00a7{&\u00946\u00f2\u0000\u00dd\t\u0094\u00bcQ3\u0014z\u00b7z+E\u0086\u00cd\u00f5\u00dd3\u00b8\u00c4M\u0018\u00a0\u0090\u00f0\u00b5\u00c0\u00d2\u008b,A\u00e3\u00f1G\u001e\u009c\u0083C\u00b6\u00c7\u00ad|\u00b3\"\u008604\u001e\u008b\u001e\f\u0016\u00eb\u009d\u00b9\u0091\u0005\u0094\u00aa\u00d9\u00fe6\u0091\u00c8>\u00ad\u001f\u00dfgM\u00f6pc\u00df|\u00f0\u0085\u00cb\u00ac\u00a0'\u00f7\u00e1\u009f|\u0094e\u0004\u00d9a\u00e4\u0013\u00bd\u0098\u00b4,\u00a2\u000fp\u00ed\u00df\r\u008f \u00f7M3a\u0088\u00a5E`Wd\u0013:\u00f9R\u00e8qmB\u00d2$\u00e3\\..\u0092\u00db\u00d1\u00b5u\u00c8\u0014\u00e2";
                        var17_8 = "\u00c1\u00db\u00b3\u0091\u00dd*\u008c\u0083\nP\u00d29'n\u0087\u00c1\u00fe\u009fy<\u009b-\u00e3\u008b\u00d0R\u00f5\u0084V\u0015\u0012\u00ca\u0010\u00c2ct\u00f1t\u00a0\u00ed\u00c9^\u009a\u00a4\u0085\u00e6\u0099<_\u0080\u001bG\u00cd\u00cd\u0094A\u00f2\u00d1C\u0005\u00d6\u00dc6I\u00a0\u00991\u009d;\u0092\u00a4\u00a5\u00de\u00ed\u00c5\u0087\u008c\u00ec\u00d5\u0089II\u001bFyQ\u001c\u00aev\u0000^\u00c4V\u00f6\u008a\u00b4\u0093\u0086\u00e3\u008c-j+\u00c0yn\u00c5\u00ac)$\u00a6[\u00b5\u008c\u00daG\u0097\u00c3\u0097\u00af\u00caz\u0004\u0014\u00ad\u00f1\u009a\u00af\u009a}\u008f\u00c9/\u00f19\u00a5\u009d\u0005tK\u0010#E\u00f4\u00d8\u00feE\u00d6_e\u0000\u0010\u008e\u0000\u00b3\u008fo\u00e9`\u00f5\u001d\u00f2\u00af\u00d08\u00b3\u00cbZ\u00ce\u00a3\u00eaw3\u009f\u001d\u00ee}\u0016\u0010D\u00ca\u00e3\u00a5O\u001f\u0091.\u00d3\u00cd\u0098\u00be\u00c4\u00d0\u00ab!\u0098\u0088\u00a9VP-B\u000e\u00fb\u00b8\u00bf\"\u0093\u0085\u00d5m3oUrK\u00ec\u0086\u008e\u00bf\u0011\"\u0083\u00b8j\u00dfJ\u00c4\u00db\u00a5\u00ba\u001d\u00dd`\u00caQFUP8Z\u00cf\u000eL\u00fda\u0089v\u00d4X\u00ef{\u00f6\u009f\u00ba\u00bd\u00dc\u00d3\fo\"R`\u00e5\u00b9\u00b7\u00a9\u00f1\u00ba\u00d4\u00ae0Q\u00f8\u0010C.:\u0015\u00bf\u00c8\u00a0 \u00c9\u00db\u0002\u00fb\u008bC\t\u00ffs\tZ\u00ea/\u00d3*\u00d0qaK\u00fc\u009d\u00d8\u00b316\u00ff\u00eaa@\u0002Va\u00bc;\u00edj\u00bf<Z'\u009b\u00ac&\u00e3\u00ce{~\u00e2y\u00de8J\u0019\u0010\u00f1t\"\u00de\u00f9\u00bbc\u00a4\u0095L\u00cd(\u0081\u00abF0o\u0019\u00d1y\u00d8\u00c0\u0099\u00fa\u00cb)\u00ef\u0012V\u00f7X\u00ea\u0098\u0096\u00bf\u00d4\u00d8^\u00a0T\u00f9\u0001\u00f9\u0000\u0089wS\u00a9\u000e\u00cf\u00d0\u00ca \u0013\u00e5P;\u00d2!\u008b\u00e5\u00a6&\\\u00df\u008e\u00f2\u008bF\u00d4\u0090Eu\u00a2U\u00a0>\u00c5\u00f6\u0081|\u00b6\u00d7[\u0001\u0018\u00d5\u00e6\u00f2]\n\Offhand\u000fSP0\u0016C\u00dc8\u00c6\u00ccC>\u0017\u0019*\u00c2i(by\u008eP\u00ce\u00f1|\u0018\u00b3K\u00c1\u00b2Uz\u0019!\u00bf\u0012\u0095\u00e71X\u0003[w\u009e/\u0014\u00b2\u00c2L<\u00c5\u0089\u00d1w\u0005\u0015~Y(_`E\u0096\u00bd\u00b1\u00d3H\"\u0094\u00e7#\u001b\u00b6\u009f6\u001a\u00f6?\u00c1\\#\u00cb\u0004\u009a \u000f\u00f8\u0091\u00f8\u0000\u00f0U\u0018\u0007\u00e4~\u0085\u008b\u00a0(&>\u00fa1\u00df\u0083\u00db\u00f99la\u0014\u00a9u\u00d8\u00ca\u00c7\u0016\u0017\u0086(J\u00e4\u00ec2\u00bc\u00d0\u00c8\u00a2\u00a8\u00aa\u008fg\u0083\u00ff\u00a9\u00ed>\u00953 V\u0011t\u00cc\u00da\u00b7\u001e\u0012\u00ec\u00caT\u009d#\u00fb\u00a0\u00ccSGVT\u008e\u00aa\u00df\u00f8\u0002_\u00da%F>q$ yU\u00bc\u00db\u00ef\u00a4\u00e5\u0085Chw\u00e2b\u00f5#\u0006\u00a7K\u0002\u00de\u00abg\u00d8K\u00bc\u0092\u00e7=\u00fb\u00d9\u009f\u00b7(\u008d\r\u0081\u00c1\u00f5\"\u00cf\u008e\u00e9z\u00ed\t\u00e3'0h\u00b1\u0091\u00fcA\u0099\u0081\u001e\u00b3\u001b\u0019a;\u0005\u00a1\u00b4\u00fbt\u00b6\u00a5\u00bcX\u00ac\u0010\u009c@N\u00e5\u00f6\u00edx\u009er`\u0006\u00cc\u00adR\u00ae:\u009e\u00f1\u00e9\u00ebi\u00e9\u00cf\u00f0J\u00ac\u0082*h\t\u0000\u0082e\u00c0\u00d9YMU\u00b5\u00c8\u0088P\u0011\u00f0\u00ef5\u0012Y\u00e7\u008f\u00c5\u00aa\u00a8e\u00ceOz\u0096HmN\u00d8U\u00f9a\u00ea8\u00a4=j\u00e9\u00e1\u00bb\u00dd\u009cM\u00a4\u0086\u00eb(\u000b\u00d0\u0016pg\u00cc0;Te0 \u00bf4`:]\u00bf\u0019g+\u00dc\u00db\u00fe\u00c2\u00e8\u00b1\u0091ON\u0015\u00ea\u00ae\u00f4\u0099\u0088\u009c\u00daY\u0017\u00c9\u00ca\u008c\u0090[\u0094\u00e0:\u00bdX\u0094\u00c2\u00abc\u0014\u00d9U\u00b5\r1\u00ec0GBN\u007f\u00af|\r\u0091h\u009e\u00a0\u00b3\u008f\u00db\u00c1&K\t\u001fk\u00a1\u00c7x\u009eur\u0098\u00aa\u00fc@\u00f1\u0094\u009ct\u0016\u007f\u00dbG\u0083Y\u00009M\u00d8\u0018\u00ae\u0015b\u00be\u0084\u00b8M\u00e3\u00a6\u00da\u0099Q\u00bf\u00e7\u0010\u0011</\u0002\u00b6@\u0012\u00f4\u00de\u00c27)M\u0005\u0084\u00a0\u00a8\u00e7\u0018i&\u00d6\u00ce+\u0096\u00b1\u00b0\u00c4(T[\u00f7\u009d\u00a0H\u0089:\u0087\u00ef\u00a1\u00e9x\b\u00beM\u00bc:\u0013D\u00c3\u00a3\u00cc\u00be\u000f\u00b0\u0084`_{~\u0082P;\u00f9TI\u0018qY\u009e\u00f7\u00d0L#\u0086\u00f2}\u00da\u00eb\u0012\u00c1\u009d\u00a5Q3|\u00c1\u00d8\u008c\u00b2\u00ac\u0010\u00e6T\u00c3\u0098|\n\u00d3\u00c4\u00a3\u00a3O'\u00b2<\u00b94\u00a8\u00c2sb\u00c3\u008f\u009c\u00ff,qW\u00d6u\u00d5\u00beW\u00fd\u00c0\u00d0\u00aa\u008d\u0012c\u00bdI\u00d0\u00d8?\u00ed\u0097\u009c2\u00c0[N\b\u0095\u001e\u00a926\u00ef\u0093\u000f\u00ec\u0094?\u00f1'\u00f0\u00b6\u00118d\u00c7-\u000e\u0089\u0081\u00a4\u00a7{&\u00946\u00f2\u0000\u00dd\t\u0094\u00bcQ3\u0014z\u00b7z+E\u0086\u00cd\u00f5\u00dd3\u00b8\u00c4M\u0018\u00a0\u0090\u00f0\u00b5\u00c0\u00d2\u008b,A\u00e3\u00f1G\u001e\u009c\u0083C\u00b6\u00c7\u00ad|\u00b3\"\u008604\u001e\u008b\u001e\f\u0016\u00eb\u009d\u00b9\u0091\u0005\u0094\u00aa\u00d9\u00fe6\u0091\u00c8>\u00ad\u001f\u00dfgM\u00f6pc\u00df|\u00f0\u0085\u00cb\u00ac\u00a0'\u00f7\u00e1\u009f|\u0094e\u0004\u00d9a\u00e4\u0013\u00bd\u0098\u00b4,\u00a2\u000fp\u00ed\u00df\r\u008f \u00f7M3a\u0088\u00a5E`Wd\u0013:\u00f9R\u00e8qmB\u00d2$\u00e3\\..\u0092\u00db\u00d1\u00b5u\u00c8\u0014\u00e2".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = Translator.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u0092\u00a2\n\u0018\u001e\u00c7\u00b0r-\u009a\u00e8/\u00d3I3\u008f\u00b4\u00ad)Q\u00b5w)AW\u00db\u00d6\u00b3\u009b\u00abc\u00f2 ^\u00e0\u00b3\u00a6\u00c5a\u00ec\u00e4\u00ecr]\u008d\u00d5s\u00c5\u00fbIU\u000e.{\u00ed\u008c,\u000f\u0098\u0017\u00e1a\u00a4z\r";
                            var17_8 = "\u0092\u00a2\n\u0018\u001e\u00c7\u00b0r-\u009a\u00e8/\u00d3I3\u008f\u00b4\u00ad)Q\u00b5w)AW\u00db\u00d6\u00b3\u009b\u00abc\u00f2 ^\u00e0\u00b3\u00a6\u00c5a\u00ec\u00e4\u00ecr]\u008d\u00d5s\u00c5\u00fbIU\u000e.{\u00ed\u008c,\u000f\u0098\u0017\u00e1a\u00a4z\r".length();
                            var14_9 = 32;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = Translator.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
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
                Translator.d = var18_5;
                Translator.f = new String[23];
                Translator.m = new HashMap<K, V>(13);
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
                var6_14 = new long[4];
                var3_15 = 0;
                var4_16 = "\u00a0KD\u0003\u001d\u00b4\u0083\\\u00c7SE\u00c6j\u00c7\u008e\u00a8";
                var5_17 = "\u00a0KD\u0003\u001d\u00b4\u0083\\\u00c7SE\u00c6j\u00c7\u008e\u00a8".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u00feK\u00ec\u00e1\u00eb\u00b8\u00b2\u00cc}\u00d0\u0011\u00a5E\u00cf\u00c55";
                    var5_17 = "\u00feK\u00ec\u00e1\u00eb\u00b8\u00b2\u00cc}\u00d0\u0011\u00a5E\u00cf\u00c55".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        Translator.i = var6_14;
        Translator.l = new Integer[4];
        var26_22 = new KProperty[WatermarkWidget];
        603965836238741283L ^ var20;
        3483350285241594363L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(Translator.class, "urLang", "getUrLang()Lsu/catlean/client/features/modules/utility/misc/translator/Translator$Lang;", 0));
        6733644852533228585L ^ var20;
        6821335045095656114L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(Translator.class, "outMessages", "getOutMessages()Lsu/catlean/EnumHolder98;", 0));
        Translator.n = var26_22;
        Translator.c = new Translator(var22Fixall);
        435000752336279807L ^ var20;
        3203198699998027291L ^ var20;
        Translator.V = SettingFactory.M((ModuleApi)Translator.c, "your-language", EnumHolder98.RU, null, null, 12, null, var24_2);
        4018920034311320631L ^ var20;
        5250656267568712585L ^ var20;
        Translator.t = SettingFactory.M((ModuleApi)Translator.c, "out-messages", EnumHolder98.UK, null, null, 12, null, var24_2);
        var26_22 = new String[4];
        7034612270930154111L ^ var20;
        var26_22[0] = "was killed by";
        2560668036066397694L ^ var20;
        var26_22[1] = "was destroyed by";
        5372635042042744729L ^ var20;
        var26_22[WatermarkWidget] = "has joined a game";
        8224372384443175906L ^ var20;
        var26_22[3] = "has left the game";
        Translator.e = CollectionsKt.listOf(var26_22);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x189E;
        if (f[n11] == null) {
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
                throw new RuntimeException("su/catlean/Translator", exception);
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
            Translator.f[n11] = Translator.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Translator.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Translator" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2D0F;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Translator", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Translator.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Translator.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Translator" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Translator.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Translator.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

