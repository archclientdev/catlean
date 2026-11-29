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

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringHelper;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.AfterReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ReflectionUtil55;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.StaffWidget;
import su.catlean.Comparator14;
import su.catlean.LambdaFn22;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.HDhNpc;

public final class StaffDetector {
    @NotNull
    public static final StaffDetector N;
    @NotNull
    private static final CopyOnWriteArrayList J;
    @NotNull
    private static List b;
    @NotNull
    private static final String[] K;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private StaffDetector() {
    }

    @NotNull
    public final List w() {
        return b;
    }

    public final void J(@NotNull List list, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)StaffDetector.a("h", (int)21827, (long)(0x7BCDE26C2F18867BL ^ a10))));
        b = list;
    }

    @Flow
    private final void X(PlayerUpdateEvent playerUpdateEvent) {
        block6: {
            boolean bl2;
            block7: {
                String string;
                block4: {
                    block5: {
                        long l10 = a ^ 0x2B144EFF46E7L;
                        long l11 = l10 ^ 0x4DA2503553DFL;
                        string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                        try {
                            bl2 = StaffWidget.i.O(l11);
                            if (string == null) break block4;
                            if (bl2) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    bl2 = J.isEmpty();
                }
                try {
                    if (string == null) break block6;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return;
            }
            bl2 = J.removeIf(arg_0 -> StaffDetector.t(StaffDetector::p, arg_0));
        }
        Iterable iterable = J;
        boolean bl3 = false;
        b = CollectionsKt.toMutableList(CollectionsKt.sortedWith(iterable, new Comparator14()));
    }

    @Flow
    private final void e(AfterReceivePacket afterReceivePacket) {
        block25: {
            TeamS2CPacket teamS2CPacket;
            TeamS2CPacket teamS2CPacket2;
            String string;
            long l10;
            long l11;
            int n10;
            long l12;
            long l13;
            block26: {
                Packet<?> packet;
                block24: {
                    boolean bl2;
                    block22: {
                        block23: {
                            long l14 = l13 = a ^ 0x6FDF7DF66691L;
                            l12 = l14 ^ 0x5F53172CC4F2L;
                            long l15 = l14 ^ 0x26C209BE2770L;
                            n10 = (int)(l15 >>> 48);
                            l11 = l15 << 16 >>> 16;
                            l10 = l14 ^ 0x1D78E1C23A55L;
                            long l16 = l14 ^ 0x969633C73A9L;
                            string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                            try {
                                bl2 = StaffWidget.i.O(l16);
                                if (string == null) break block22;
                                if (bl2) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return;
                        }
                        try {
                            packet = afterReceivePacket.getPacket();
                            if (string == null) break block24;
                            bl2 = packet instanceof TeamS2CPacket;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (!bl2) break block25;
                        Packet<?> packet2 = afterReceivePacket.getPacket();
                        packet = packet2;
                        long cfr_ignored_0 = 0x71EE5EC196BA189FL ^ l13;
                        Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket");
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                teamS2CPacket2 = (TeamS2CPacket)packet;
                try {
                    try {
                        teamS2CPacket = teamS2CPacket2;
                        if (string == null) break block26;
                        if (teamS2CPacket.getTeamOperation() != TeamS2CPacket.Operation.ADD) break block25;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    teamS2CPacket = teamS2CPacket2;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            for (String string2 : teamS2CPacket.getPlayerNames()) {
                List<Object> list;
                int object4;
                Object object;
                LambdaFn22 r72;
                block33: {
                    block32: {
                        Object object2;
                        block31: {
                            String object3;
                            int n11;
                            block29: {
                                block30: {
                                    block27: {
                                        block28: {
                                            long cfr_ignoredFixall = 0x3011453BC4C170DEL ^ l13;
                                            boolean bl3 = true;
                                            GameProfile gameProfile = new GameProfile(UUID.fromString("66123666-622-6666-6666-666612366600"), string2);
                                            r72 = new LambdaFn22((short)n10, gameProfile, bl3, l11);
                                            try {
                                                n11 = Intrinsics.areEqual(r72.T().name(), Mc.f(l10).getGameProfile().name());
                                                if (string == null) break block27;
                                                if (n11 == 0) break block28;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return;
                                        }
                                        String string3 = ((TeamS2CPacket.SerializableTeam)teamS2CPacket2.getTeam().get()).getPrefix().getString();
                                        long cfr_ignored_2 = 0x7D69AB3BE7D65ADBL ^ l13;
                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                        n11 = ((CharSequence)string3).length();
                                    }
                                    try {
                                        if (string == null) break block29;
                                        if (n11 <= 0) break block30;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n11 = 1;
                                    break block29;
                                }
                                n11 = 0;
                            }
                            if (n11 == 0) continue;
                            long cfr_ignored_3 = 0x6328B8BE0EFCB86EL ^ l13;
                            Intrinsics.checkNotNullExpressionValue(this.N(l12, r72.B()).getString(), "getString(...)");
                            Locale locale = Locale.getDefault();
                            long cfr_ignored_4 = 0x6E357C47EE9610F1L ^ l13;
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                            String string4 = object3.toLowerCase(locale);
                            long cfr_ignored_5 = 0x121EB14F4D0CCCD2L ^ l13;
                            Intrinsics.checkNotNullExpressionValue(string4, "toLowerCase(...)");
                            String string5 = StringHelper.stripTextFormat((String)string4);
                            long cfr_ignored_6 = 0x19E9D10658287502L ^ l13;
                            Intrinsics.checkNotNullExpressionValue(string5, "stripColor(...)");
                            object = string5;
                            Regex regex = new Regex(" ");
                            object4 = 0;
                            object = regex.split((CharSequence)object, object4);
                            boolean bl3 = false;
                            try {
                                try {
                                    object2 = object;
                                    if (string == null) break block31;
                                    if (object2.isEmpty()) break block32;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                object2 = object;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        ListIterator listIterator2 = object2.listIterator(object.size());
                        block19: while (listIterator2.hasPrevious()) {
                            list = listIterator2.previous();
                            do {
                                String string6 = (String)((Object)list);
                                boolean bl4 = false;
                                int n12 = ((CharSequence)string6).length();
                                if (string != null) {
                                    n12 = n12 == 0 ? 1 : 0;
                                }
                                if (n12 != 0) continue block19;
                                list = CollectionsKt.take((Iterable)object, listIterator2.nextIndex() + 1);
                            } while (string == null);
                            break block33;
                        }
                    }
                    list = CollectionsKt.emptyList();
                }
                object = list;
                boolean bl5 = false;
                Object object3 = object;
                String[] stringArray = object3.toArray(new String[0]);
                object = HDhNpc.Z;
                CallSite n11 = StaffDetector.b("g", (int)6106, (long)(0x3B3932109433941EL ^ l13));
                object4 = 0;
                ((HDhNpc)object).d().execute(new ReflectionUtil55((int)n11, r72, stringArray));
                if (string != null) continue;
            }
        }
    }

    @NotNull
    public final MutableText N(long a10, @NotNull PlayerListEntry entry) {
        MutableText mutableText;
        block3: {
            long l10;
            block2: {
                l10 = (a10 = a ^ a10) ^ 0x365692B6927DL;
                try {
                    Intrinsics.checkNotNullParameter(entry, (String)((Object)StaffDetector.a("h", (int)7715, (long)(0x6AED57F7E56415CBL ^ a10))));
                    if (entry.getDisplayName() == null) break block2;
                    Text text = entry.getDisplayName();
                    Intrinsics.checkNotNull(text);
                    MutableText mutableText2 = text.copy();
                    Intrinsics.checkNotNullExpressionValue(mutableText2, (String)((Object)StaffDetector.a("h", (int)5994, (long)(0x3FC1F39CCF3F9C89L ^ a10))));
                    mutableText = this.C(entry, mutableText2, l10);
                    break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            MutableText mutableText3 = Team.decorateName((AbstractTeam)((AbstractTeam)entry.getScoreboardTeam()), (Text)((Text)Text.literal((String)entry.getProfile().name())));
            Intrinsics.checkNotNullExpressionValue(mutableText3, (String)((Object)StaffDetector.a("h", (int)21515, (long)(0x5BBBCC7E77195FE5L ^ a10))));
            mutableText = this.C(entry, mutableText3, l10);
        }
        return mutableText;
    }

    private final MutableText C(PlayerListEntry playerListEntry, MutableText mutableText, long l10) {
        MutableText mutableText2;
        l10 = a ^ l10;
        try {
            mutableText2 = playerListEntry.getGameMode() == GameMode.SPECTATOR ? mutableText.formatted(Formatting.ITALIC) : mutableText;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        MutableText mutableText3 = mutableText2;
        Intrinsics.checkNotNull(mutableText3);
        return mutableText3;
    }

    private final void W(long l10, String[] stringArray) {
        l10 = a ^ l10;
        try {
            if (stringArray.length < WatermarkWidget) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final boolean n(String string, short s10, long l10) {
        CharSequence charSequence;
        CallSite callSite;
        String string2;
        long l11;
        long l12;
        block8: {
            block9: {
                l12 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ a;
                l11 = l12 ^ 0x6FABA15873C6L;
                string2 = string;
                callSite = ReflectionInterop.a("A", (long)8160007915496870123L, (long)l12);
                String string3 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string3, (String)((Object)StaffDetector.a("h", (int)23837, (long)(0x121EC39C0D968541L ^ l12))));
                String string4 = StringHelper.stripTextFormat((String)string3);
                Intrinsics.checkNotNullExpressionValue(string4, (String)((Object)StaffDetector.a("h", (int)25839, (long)(0x19E9A3D518B23C91L ^ l12))));
                string2 = string4;
                try {
                    try {
                        charSequence = string2;
                        if (callSite == null) break block8;
                        if (!StringsKt.contains$default(charSequence, "\u00a7", false, WatermarkWidget, null)) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            charSequence = string2;
        }
        String[] stringArray2 = new String[]{" "};
        for (String[] stringArray2 : StringsKt.split$default(charSequence, stringArray2, false, 0, (int)StaffDetector.b("g", (int)31866, (long)(0x7535B8FF6011362FL ^ l12)), null)) {
            boolean bl2 = Arrays.stream(K).anyMatch(arg_0 -> StaffDetector.w(arg_0 -> StaffDetector.y((String)stringArray2, arg_0), arg_0));
            while (bl2) {
                bl2 = true;
                if (s10 < 0 || callSite == null) continue;
                return bl2;
            }
        }
        for (Object e10 : Mc.f((long)l11).networkHandler.getPlayerList()) {
            Intrinsics.checkNotNullExpressionValue(e10, (String)((Object)StaffDetector.a("h", (int)20751, (long)(0x1ED4317A09950958L ^ l12))));
            stringArray2 = (String[])e10;
            boolean bl3 = Intrinsics.areEqual(stringArray2.getProfile().name(), string2);
            while (bl3) {
                bl3 = true;
                if (s10 < 0 || callSite == null) continue;
                return bl3;
            }
        }
        return false;
    }

    @Nullable
    public final PlayerEntity V(long a10, @NotNull String name) {
        long l10 = (a10 = a ^ a10) ^ 0x4B071E87B39CL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)-805740536533379836L, (long)a10);
        Intrinsics.checkNotNullParameter(name, (String)((Object)StaffDetector.a("h", (int)16694, (long)(0x42F40DD3EA241CA2L ^ a10))));
        Iterator iterator2 = Mc.i((char)n10, n11, (short)n12).getPlayers().iterator();
        CallSite callSite2 = callSite;
        while (iterator2.hasNext()) {
            AbstractClientPlayerEntity abstractClientPlayerEntity;
            Object object = iterator2.next();
            while (Intrinsics.areEqual(name, (abstractClientPlayerEntity = (AbstractClientPlayerEntity)object).getName().getString())) {
                object = (PlayerEntity)abstractClientPlayerEntity;
                if (a10 <= 0L || callSite2 == null) continue;
                return object;
            }
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    private final int d(LambdaFn22 var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 18[SWITCH]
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

    private static final boolean p(LambdaFn22 r72) {
        boolean bl2;
        block8: {
            block7: {
                LambdaFn22 r73;
                String string;
                block6: {
                    long l10 = a ^ 0x6E12887E2D01L;
                    string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                    try {
                        try {
                            r73 = r72;
                            if (string == null) break block6;
                            if (r73.B().getScoreboardTeam() != null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        r73 = r72;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = r73.L();
                    if (string == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean t(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean y(String string, String string2) {
        String string3 = string2;
        Intrinsics.checkNotNull(string3);
        return StringsKt.startsWith$default(string, string3, false, WatermarkWidget, null);
    }

    private static final boolean w(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    public static final int A(StaffDetector $this, long a10, LambdaFn22 employee) {
        long l10 = (a10 = a ^ a10) ^ 0x726497A5AE71L;
        return $this.d(employee, l10);
    }

    public static final boolean q(StaffDetector $this, String name1, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x38F674604156L;
        int n10 = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        return $this.n(name1, (short)n10, l11);
    }

    public static final CopyOnWriteArrayList p() {
        return J;
    }

    public static final void C(StaffDetector $this, String[] stringArray, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x76905510E7D7L;
        $this.W(l10, stringArray);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        StaffDetector.a = KeyCombiner.a(2079032734320562053L, 4352980915698364545L, MethodHandles.lookup().lookupClass()).a(159547561796072L);
                        var20 = StaffDetector.a ^ 136628421043676L;
                        StaffDetector.e = new HashMap<K, V>(13);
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
                        var18_3 = new String[43];
                        var16_4 = 0;
                        var15_5 = "\u00b5\u00d0\u00b9\u0006&\u0003\u00b3\u00d6\u0097|z\u0082q\u00a6\u00dd\u009f(7\u00fa\r\u0092\u00aa\u00a8\u001d\u0091\u0000\u00e9\u007f\u00fb\u00aeh\u00c5\u0007c\u0092Q\u00fcc\u00fb\u008c\u00c6>Z\u00db\u0094\u0092Z\u008d\n\u00a5]\u00d0\u00fb\u000fx!b\u0018V>6H{\u00a2\u0091v.\u0093\u0012zk\u00010\u0099\u00dbj\u00ff\u0084\u0014\"w\u0006([|\u008b\u0007\u0006Q\u00d1\u0082\u00ceH3\rx{wI\u008fLt\u009d!\u00e5\u0005\u00ca\u00f8\u00f4\u00b0weZ\u00c0\u00a0\n\\\u009c\u0096\u0093\u00f0\u00d2\u0096\u0010\u00a8\u00b8\u0017Y\n\u00e7\u00bb\u00e2\u009a\u001d6\u0092\u00a4@AutoMine(\u0017{\u00c7\u000b\u00d8\u00a7\u0013\u00ca\u00ba\u00c6\u00bf\u009b\u00fc\u00f8\u00a1\u00e6\u00f8\u00ac\u0081\npi_Z\u00bd\u00f5\u0083\u00e9\u00e3\u00de\u00be\u00c5\u00c7\u0091\u00d1y\u00de\u00d0G\u00b9\u0018\u00d2\u0086!\u00ca\u0084\u00e0\u00ae\u0099\u00a3\u000f&re\b\u00b9S\u00fb\u00d1O\u00ac\u0019*\b\u00d9 \u0082\u00de\u0083B\u000b\u00c0\u00a5\u0017\u008a\u00d1\u00c6\u008a\u00a5)\u0084\u0083z\u00bbt\u009aj7Ou\u00cd\u00c9%\u00e5<]^\u00fa\u0010\u0013\u0013\u0084\u00cc\u00bc\u00e1\u00a5c\u00b4{\u00aff\u00ed\u00fcZz \u00d6)\u00e1\u00e0\u00da\u008by\u00e9\u00f1\u00a6b\u00bcn\u00c1Q`\u00f8p\u000f=ui4\u0010\u0090\u00cd>\u009a\u00b8\u00a1Rl\u0010\u0090N\t\u0084\u008e\"\u00d4Pz\n\u00a8\u00eb]/\u0084\u00c9 0\u000e\u00ba\u00df_Xg\u00d6`\u00f2*)\u0084\u00a4\u0014(z\u00939J\u00f2Ty\u00d7(\u00af\u00c6\u00d29\u00a6y\u00de\u0010T.y\u00a0\u0096\u008a\u00c0\u00b0ZM2C\u00ee\" \u009b\u00a8\u00ce]\u00b9\u0089\u00f8\u00d4U\u00ef3\u00c6'\u009d\u008f\u00a3\u00b7\u00c2\u0096|\u00b5x\u00e3IdJ\u00fb\u000b\u00fel\u00ed\u0081y\u00be\u00a8\u00f6H\u00cc\u00e0\u00f6{\u0019\u00e7K\u0010\u00b8\u0002\u00f9R^\u0086\u00f2/\u00d6\u00e9\u008bL\u00a3G\u00ea\u0089\u009c\u00f0\u00a1\u00d8\u00f6\u0097\u00a5\u009c+\u00f1*\u00a9b\u00ac\u00e73\u00fe\u0000\u00ce\u0092\u00c0'\u009b\u00bc\u0099]\u00e8V\u00ef\u0003\u0085{\u0013\u00d9\u00a6\u0000\u00b1x\u008ek\u00c7\u00ea\u00eb%^\u0095\u001c\u00f5\u00bb6+\u0018\u00aek\u00b1\u00f9)\u00e1\u0099\u00ca\u00ef\u0010a\u00d16v\u0082\u0003\u0094QW\u00e0\u00b5[\u0003f)<\u0095]\u00d1xw\u0092\u0005\u001f\u00ab\u00f6\b\u00b4 \u0093k\u00af\u0080\u00e3QD\u00ba\u0086\u00adIf\u00c7\u00dey\u00efa\b\u0018\u00c1[\rS\u00f2\u0090<R\u008c7\u00b1\u00b0\u00e6\u00d5\u0098\u00c3\u00b3Qg\u00e9\u0000P\u0011\u00b1 \u0097~*\u0018:O7\u00e5$\u00da\u0084\u00a2{\u00c7\u00b4\u00fcz\u0086\u0086y\u008c\u0092\u00f5\u00b7So\u00fa\u00e4i\u0018Z\u00c6\u0010\u00b9\u00ad\u00f1\u0092_\u000e\u00e6\u0017\u008b\u00b7Od\u0002\u00efC\u00b6\u0010\u00ee\u00ef\u000be\u0087\u00b2\u008d\u00f5\u00f9\u0014\u00bb.\u00b1\u00ed\n\u00cb\u0010AU\u0016\u001c\u0011\n\u00cb\u00f1\u009d\u00fc$\r\u00a9\u00fb\u00c03\u0010\u009a1@\u007f\u00c28\u00c2\u0010*P.\u00d0\u00edQ\u00ee\u0099\u0018\u0018\u00a5\u00ac\u00c5\u00eb\u00a0\u00e8t\u00d8\u00d9H\u0011\\\u00b5\u00b0W\u0099\u00b4@\u0007i\u00ea~\u001d \u00b2\u00bd\u00c6-\u00b0\u00feY\u001en\u00a4\u00ee\u00da\u0086\u00afD\u00e8\u00c5\u00c5\u00d9\u009d\u001b\u0016\u00fd\u0095\u00cc\u00e1/#\u00e6\u00a7\u00d5\u0095\u0018\u000b\u001fK\u00ae\u0089\u00a8\u0013~\u00cc\u0080\u0092\u00958\u009d\u0018_\u001f7\u0098\u0017\u00b6\u00a6\u001d H\u00aa\u00b3\u008d`\u00b6ko3~h\u00f4\u00e5\u00c2X.\u0084\u00d3\u00fer\u00e0\u001f_\u00ab\u001fg\u0096\u0086\u00b9\u0091/3\u00c7!\u00e8=\u0082'\u00bf\u00f02\u008e\u000e\u00ce\u00ca\u00a8\u0091\u0081\u00e8\u001c\u000e\u00a5e\u00a3-_\u0087,\u0002\u00f7\u00be0\u0081>\u00faP\u00ce'4M\u00adM\u00d2(p\u00f5\u0004M\u00d7\"Ew\u00ec\u00f9.\u00d5\u00ca\u008c@V%~\u00e8\u00dd.{0E+\u00af\u009fu\u0019N\u001f35R\u00d0H\u001a\u00fc\u00c1\u00f4 \u00e47\u00d1\u0097\u00b9\u00eeyJqA\u0081\u00c3\u0001\u00af\u001d\u00f0\u009c!\u00bdB\u00be\u00eb\u00bf\u00d9\u00d5\u00fa\u00e4\u009e\u00e96\\\u0003 |\u009e\u00bes(&\u0016\t\u00ddU^z\u001aq\u00b3=\u0099\u00b0\u00b634u\u00e8\u0018\u00ecE\u00b7\u00afO\u0095\u00ca\u0019\u0010\u00bbla/\u0000\u00bf\"E\u0016\u00d6\u0017\u0001EHj\u00d2 \u00be9\bf\u00c8\u00d1\u00be\u0092+\u00c6m\u0096f@\u0089\u00da\u00ea\u00f2\u00b0)\u00b1:JA\u0081\n\u00bc #>\b\u00b0 \u00f9\u00a9\u00f9n-\u00ea\u001b\u00b7\u0018\u00f0Y\u00b4\u0017S\u00c7?\u00dcNu\u00ff$\u00d7}\u00c1v\u00a2\u008e\u0018\u00e3\u00e6HN\u0010Z\u0087X\u0016Qy\u00e1\u001f}\u0015\u00ad\u00c1\u0011dTX\u0010\u00101n\u00e34\u00da\u0099z\u00d8\u0081\u00ac\u000f\u0096\t\u0096\u00ba\u0018\u0006\u00e7\u008b\u000b\u00b7\u0091\u00022g\u0012\u0086L\u00b0\u0010!i\u00b18\u0097l\u00fd\u00efM\\ Gr\u00d0\u008d\u00aa\u0098;\u00f8\u0095X\u00e7W\u00e6\u00fb\u00bcKp \u00fc\u008f\u00e8Bz\u00c1\u00dd$]y\u00e3x\u0085\u00bb\u0010\u00e8\u00e3\u00e1\u00fc\u00e1\u0094\u00da\u00fa\u009f=\u008aEk\u0006\u00b3a\u0010aOga\u001b,6\u00c2\u00b2\u00cd3\u00c0\u0084vI\u00e8\u0010\u00c5\u00ad\u00b2J\u00da\u00de4A\u00f1\u0098\u009c\u00e1\u00a0^\u0002l\u0010O\u00e5C,\u00fe\u00c4\u0001\u00ad\u0092U\u0096\u00ec\u00b8\u00b1\u00c7F\u0010F:\u00ff\u00a93\u001d \u0099\u00ef\u000b\u00a1y\u0087\u00f1\u00e5\u00bb \u0014\u00e8\u0004\"VUu\u0093j\u00b6\u009e\u009a\u00a0K\u00c0\u0016\u0087;\u00ff\u0018l\u00fd\u0002\b!O\u00a9\u0017\u00f3\u00de\u00f4\u0010 &\u00cb\u00fd\u00d6\u00ec\u00b4h\u00ad1\u009cN\f\u008d\u00ddI6/\u00b2\b3\u00f7\u00c4W\u0095\u00a9\u00ad\u00af|*\u00f3\u00a9\u0007";
                        var17_6 = "\u00b5\u00d0\u00b9\u0006&\u0003\u00b3\u00d6\u0097|z\u0082q\u00a6\u00dd\u009f(7\u00fa\r\u0092\u00aa\u00a8\u001d\u0091\u0000\u00e9\u007f\u00fb\u00aeh\u00c5\u0007c\u0092Q\u00fcc\u00fb\u008c\u00c6>Z\u00db\u0094\u0092Z\u008d\n\u00a5]\u00d0\u00fb\u000fx!b\u0018V>6H{\u00a2\u0091v.\u0093\u0012zk\u00010\u0099\u00dbj\u00ff\u0084\u0014\"w\u0006([|\u008b\u0007\u0006Q\u00d1\u0082\u00ceH3\rx{wI\u008fLt\u009d!\u00e5\u0005\u00ca\u00f8\u00f4\u00b0weZ\u00c0\u00a0\n\\\u009c\u0096\u0093\u00f0\u00d2\u0096\u0010\u00a8\u00b8\u0017Y\n\u00e7\u00bb\u00e2\u009a\u001d6\u0092\u00a4@AutoMine(\u0017{\u00c7\u000b\u00d8\u00a7\u0013\u00ca\u00ba\u00c6\u00bf\u009b\u00fc\u00f8\u00a1\u00e6\u00f8\u00ac\u0081\npi_Z\u00bd\u00f5\u0083\u00e9\u00e3\u00de\u00be\u00c5\u00c7\u0091\u00d1y\u00de\u00d0G\u00b9\u0018\u00d2\u0086!\u00ca\u0084\u00e0\u00ae\u0099\u00a3\u000f&re\b\u00b9S\u00fb\u00d1O\u00ac\u0019*\b\u00d9 \u0082\u00de\u0083B\u000b\u00c0\u00a5\u0017\u008a\u00d1\u00c6\u008a\u00a5)\u0084\u0083z\u00bbt\u009aj7Ou\u00cd\u00c9%\u00e5<]^\u00fa\u0010\u0013\u0013\u0084\u00cc\u00bc\u00e1\u00a5c\u00b4{\u00aff\u00ed\u00fcZz \u00d6)\u00e1\u00e0\u00da\u008by\u00e9\u00f1\u00a6b\u00bcn\u00c1Q`\u00f8p\u000f=ui4\u0010\u0090\u00cd>\u009a\u00b8\u00a1Rl\u0010\u0090N\t\u0084\u008e\"\u00d4Pz\n\u00a8\u00eb]/\u0084\u00c9 0\u000e\u00ba\u00df_Xg\u00d6`\u00f2*)\u0084\u00a4\u0014(z\u00939J\u00f2Ty\u00d7(\u00af\u00c6\u00d29\u00a6y\u00de\u0010T.y\u00a0\u0096\u008a\u00c0\u00b0ZM2C\u00ee\" \u009b\u00a8\u00ce]\u00b9\u0089\u00f8\u00d4U\u00ef3\u00c6'\u009d\u008f\u00a3\u00b7\u00c2\u0096|\u00b5x\u00e3IdJ\u00fb\u000b\u00fel\u00ed\u0081y\u00be\u00a8\u00f6H\u00cc\u00e0\u00f6{\u0019\u00e7K\u0010\u00b8\u0002\u00f9R^\u0086\u00f2/\u00d6\u00e9\u008bL\u00a3G\u00ea\u0089\u009c\u00f0\u00a1\u00d8\u00f6\u0097\u00a5\u009c+\u00f1*\u00a9b\u00ac\u00e73\u00fe\u0000\u00ce\u0092\u00c0'\u009b\u00bc\u0099]\u00e8V\u00ef\u0003\u0085{\u0013\u00d9\u00a6\u0000\u00b1x\u008ek\u00c7\u00ea\u00eb%^\u0095\u001c\u00f5\u00bb6+\u0018\u00aek\u00b1\u00f9)\u00e1\u0099\u00ca\u00ef\u0010a\u00d16v\u0082\u0003\u0094QW\u00e0\u00b5[\u0003f)<\u0095]\u00d1xw\u0092\u0005\u001f\u00ab\u00f6\b\u00b4 \u0093k\u00af\u0080\u00e3QD\u00ba\u0086\u00adIf\u00c7\u00dey\u00efa\b\u0018\u00c1[\rS\u00f2\u0090<R\u008c7\u00b1\u00b0\u00e6\u00d5\u0098\u00c3\u00b3Qg\u00e9\u0000P\u0011\u00b1 \u0097~*\u0018:O7\u00e5$\u00da\u0084\u00a2{\u00c7\u00b4\u00fcz\u0086\u0086y\u008c\u0092\u00f5\u00b7So\u00fa\u00e4i\u0018Z\u00c6\u0010\u00b9\u00ad\u00f1\u0092_\u000e\u00e6\u0017\u008b\u00b7Od\u0002\u00efC\u00b6\u0010\u00ee\u00ef\u000be\u0087\u00b2\u008d\u00f5\u00f9\u0014\u00bb.\u00b1\u00ed\n\u00cb\u0010AU\u0016\u001c\u0011\n\u00cb\u00f1\u009d\u00fc$\r\u00a9\u00fb\u00c03\u0010\u009a1@\u007f\u00c28\u00c2\u0010*P.\u00d0\u00edQ\u00ee\u0099\u0018\u0018\u00a5\u00ac\u00c5\u00eb\u00a0\u00e8t\u00d8\u00d9H\u0011\\\u00b5\u00b0W\u0099\u00b4@\u0007i\u00ea~\u001d \u00b2\u00bd\u00c6-\u00b0\u00feY\u001en\u00a4\u00ee\u00da\u0086\u00afD\u00e8\u00c5\u00c5\u00d9\u009d\u001b\u0016\u00fd\u0095\u00cc\u00e1/#\u00e6\u00a7\u00d5\u0095\u0018\u000b\u001fK\u00ae\u0089\u00a8\u0013~\u00cc\u0080\u0092\u00958\u009d\u0018_\u001f7\u0098\u0017\u00b6\u00a6\u001d H\u00aa\u00b3\u008d`\u00b6ko3~h\u00f4\u00e5\u00c2X.\u0084\u00d3\u00fer\u00e0\u001f_\u00ab\u001fg\u0096\u0086\u00b9\u0091/3\u00c7!\u00e8=\u0082'\u00bf\u00f02\u008e\u000e\u00ce\u00ca\u00a8\u0091\u0081\u00e8\u001c\u000e\u00a5e\u00a3-_\u0087,\u0002\u00f7\u00be0\u0081>\u00faP\u00ce'4M\u00adM\u00d2(p\u00f5\u0004M\u00d7\"Ew\u00ec\u00f9.\u00d5\u00ca\u008c@V%~\u00e8\u00dd.{0E+\u00af\u009fu\u0019N\u001f35R\u00d0H\u001a\u00fc\u00c1\u00f4 \u00e47\u00d1\u0097\u00b9\u00eeyJqA\u0081\u00c3\u0001\u00af\u001d\u00f0\u009c!\u00bdB\u00be\u00eb\u00bf\u00d9\u00d5\u00fa\u00e4\u009e\u00e96\\\u0003 |\u009e\u00bes(&\u0016\t\u00ddU^z\u001aq\u00b3=\u0099\u00b0\u00b634u\u00e8\u0018\u00ecE\u00b7\u00afO\u0095\u00ca\u0019\u0010\u00bbla/\u0000\u00bf\"E\u0016\u00d6\u0017\u0001EHj\u00d2 \u00be9\bf\u00c8\u00d1\u00be\u0092+\u00c6m\u0096f@\u0089\u00da\u00ea\u00f2\u00b0)\u00b1:JA\u0081\n\u00bc #>\b\u00b0 \u00f9\u00a9\u00f9n-\u00ea\u001b\u00b7\u0018\u00f0Y\u00b4\u0017S\u00c7?\u00dcNu\u00ff$\u00d7}\u00c1v\u00a2\u008e\u0018\u00e3\u00e6HN\u0010Z\u0087X\u0016Qy\u00e1\u001f}\u0015\u00ad\u00c1\u0011dTX\u0010\u00101n\u00e34\u00da\u0099z\u00d8\u0081\u00ac\u000f\u0096\t\u0096\u00ba\u0018\u0006\u00e7\u008b\u000b\u00b7\u0091\u00022g\u0012\u0086L\u00b0\u0010!i\u00b18\u0097l\u00fd\u00efM\\ Gr\u00d0\u008d\u00aa\u0098;\u00f8\u0095X\u00e7W\u00e6\u00fb\u00bcKp \u00fc\u008f\u00e8Bz\u00c1\u00dd$]y\u00e3x\u0085\u00bb\u0010\u00e8\u00e3\u00e1\u00fc\u00e1\u0094\u00da\u00fa\u009f=\u008aEk\u0006\u00b3a\u0010aOga\u001b,6\u00c2\u00b2\u00cd3\u00c0\u0084vI\u00e8\u0010\u00c5\u00ad\u00b2J\u00da\u00de4A\u00f1\u0098\u009c\u00e1\u00a0^\u0002l\u0010O\u00e5C,\u00fe\u00c4\u0001\u00ad\u0092U\u0096\u00ec\u00b8\u00b1\u00c7F\u0010F:\u00ff\u00a93\u001d \u0099\u00ef\u000b\u00a1y\u0087\u00f1\u00e5\u00bb \u0014\u00e8\u0004\"VUu\u0093j\u00b6\u009e\u009a\u00a0K\u00c0\u0016\u0087;\u00ff\u0018l\u00fd\u0002\b!O\u00a9\u0017\u00f3\u00de\u00f4\u0010 &\u00cb\u00fd\u00d6\u00ec\u00b4h\u00ad1\u009cN\f\u008d\u00ddI6/\u00b2\b3\u00f7\u00c4W\u0095\u00a9\u00ad\u00af|*\u00f3\u00a9\u0007".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = StaffDetector.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0001\u0096\bx\u00db\u001d\u009d\u00b4\u00805P\u0014\u00be\u00bf\u0018\u0086?a\u0085Q_Yc\u00be \u00b8\b\u008b\u000fJ\u00ca\u0093\u001a\f\u00ee\u0088\u00b5\u00e9R\u00d0\\>\u00c3R2\u000f\u00c3\u001b\u001e\u001c\u00dc,\u00c0\u0083'\u0003\u00f7";
                            var17_6 = "\u0001\u0096\bx\u00db\u001d\u009d\u00b4\u00805P\u0014\u00be\u00bf\u0018\u0086?a\u0085Q_Yc\u00be \u00b8\b\u008b\u000fJ\u00ca\u0093\u001a\f\u00ee\u0088\u00b5\u00e9R\u00d0\\>\u00c3R2\u000f\u00c3\u001b\u001e\u001c\u00dc,\u00c0\u0083'\u0003\u00f7".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl34:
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
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = StaffDetector.a(var19_9).intern();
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
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                StaffDetector.c = var18_3;
                StaffDetector.d = new String[43];
                StaffDetector.h = new HashMap<K, V>(13);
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
                var6_12 = new long[18];
                var3_13 = 0;
                var4_14 = "\u0096\u007fs\u00f1SA\u008b\u0098\u00fd7\u00e5\u009e\u00b5,F\u00b2s\u0010\u00ba)\u00df\u00e2\u008f;a\u008aM\u000b3\u00d2\u0099C\u00c3\u00bb\u009eW6\u0018>\u00ba\u0087\u00d7O\u00e9V\u00d0\u00a5\u00fc\u00a3'\u00da\u00f6\u0012\u00e9\u001e\u00b57\u00ede\u00db\u00b6\u000b\u00be\u00c1g\u00a2\u00f54\u00db\u0085\u00e6\u009dy\u00a6d,\u008a\u00cfK\u00bd$\u00d8\u00c6\u001c\u00d1\u0019\u0084\u009d\u00fb\u007f\u0087'\u0089\u0098K\u00daE\u0091\u00d8\u0017\u00f2Q\u00f4\u00bc\u00fdCW7\u00eb\u00cd\u00d1\u00fb#t\u00a3\u00f6\u000e\u00e0\u0087\u001f`5?Y\u00fb\u009f\u0093\u008b";
                var5_15 = "\u0096\u007fs\u00f1SA\u008b\u0098\u00fd7\u00e5\u009e\u00b5,F\u00b2s\u0010\u00ba)\u00df\u00e2\u008f;a\u008aM\u000b3\u00d2\u0099C\u00c3\u00bb\u009eW6\u0018>\u00ba\u0087\u00d7O\u00e9V\u00d0\u00a5\u00fc\u00a3'\u00da\u00f6\u0012\u00e9\u001e\u00b57\u00ede\u00db\u00b6\u000b\u00be\u00c1g\u00a2\u00f54\u00db\u0085\u00e6\u009dy\u00a6d,\u008a\u00cfK\u00bd$\u00d8\u00c6\u001c\u00d1\u0019\u0084\u009d\u00fb\u007f\u0087'\u0089\u0098K\u00daE\u0091\u00d8\u0017\u00f2Q\u00f4\u00bc\u00fdCW7\u00eb\u00cd\u00d1\u00fb#t\u00a3\u00f6\u000e\u00e0\u0087\u001f`5?Y\u00fb\u009f\u0093\u008b".length();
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
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0001c\u0086\t\u00d8\u00d5\u00e3\u00d8\u00aa\"\u00d0s\nv#j";
                    var5_15 = "\u0001c\u0086\t\u00d8\u00d5\u00e3\u00d8\u00aa\"\u00d0s\nv#j".length();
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
lbl91:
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        StaffDetector.f = var6_12;
        StaffDetector.g = new Integer[18];
        StaffDetector.N = new StaffDetector();
        StaffDetector.J = new CopyOnWriteArrayList<E>();
        StaffDetector.b = new ArrayList<E>();
        var22_20 = new String[StaffDetector.b("g", (int)8660, (long)(7299178420844487002L ^ var20))];
        6625844558331414803L ^ var20;
        var22_20[0] = "\u0430\u0434\u043c\u0438\u043d";
        6423213670687200969L ^ var20;
        var22_20[1] = "admin";
        2208198238788909930L ^ var20;
        var22_20[WatermarkWidget] = "ml.admin";
        8048816365825928510L ^ var20;
        var22_20[3] = "moder";
        4151421751095156598L ^ var20;
        var22_20[4] = "st.moder";
        3156561692463565624L ^ var20;
        var22_20[5] = "s.moder";
        8445896026509655281L ^ var20;
        6890482751675114337L ^ var20;
        var22_20[6] = "gl.moder";
        7320603437033334268L ^ var20;
        4630865911480151640L ^ var20;
        var22_20[7] = "j.moder";
        9098761928573465403L ^ var20;
        90648817005825963L ^ var20;
        var22_20[8] = "\u043c\u043e\u0434\u0435\u0440\u0430\u0442\u043e\u0440";
        2047758472261048961L ^ var20;
        6939998671515072702L ^ var20;
        var22_20[9] = "\u043c\u043e\u0434\u0435\u0440";
        9222946973460711451L ^ var20;
        4316968600837271114L ^ var20;
        var22_20[10] = "st.helper";
        8552104227677801782L ^ var20;
        8259364432385379600L ^ var20;
        var22_20[11] = "\u0445\u0435\u043b\u043f\u0435\u0440";
        4863141231108785261L ^ var20;
        4729425972114395910L ^ var20;
        var22_20[12] = "helper";
        4972749029560834890L ^ var20;
        4729425972114395910L ^ var20;
        var22_20[13] = "helper";
        2574659329217665129L ^ var20;
        5322989713555506849L ^ var20;
        var22_20[14] = "NoServerRotate";
        StaffDetector.K = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2995;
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
                throw new RuntimeException("su/catlean/StaffDetector", exception);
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
            StaffDetector.d[n11] = StaffDetector.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = StaffDetector.a(n10, l10);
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
            throw new RuntimeException("su/catlean/StaffDetector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3B9C;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/StaffDetector", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            StaffDetector.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = StaffDetector.b(n10, l10);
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
            throw new RuntimeException("su/catlean/StaffDetector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StaffDetector.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StaffDetector.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

