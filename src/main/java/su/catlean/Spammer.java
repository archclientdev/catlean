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

import java.io.File;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.EnumHolder81;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil87;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn37;
import su.catlean.LambdaFn39;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn42;

public final class Spammer
extends ModuleBase {
    @NotNull
    public static final Spammer r;
    static final KProperty[] w;
    @NotNull
    private static final LambdaFn39 z;
    @NotNull
    private static final LambdaFn41 J;
    @NotNull
    private static final LambdaFn37 P;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final LambdaFn33 X;
    @NotNull
    private static final ReflectionUtil84 M;
    @NotNull
    private static List V;
    private static long f;
    @NotNull
    private static final File S;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private Spammer(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x638DDC13BA78L;
        long cfr_ignored_0 = 0x4E01B655A64BA06AL ^ l10;
        super(l11, "spammer", CategoryRegistry.V(), null, 4, null);
    }

    private final LambdaFn42 I(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2DAED6BFA8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)z.k((short)n10, this, w[0], (short)n11, n12);
    }

    private final void y(long l10, LambdaFn42 zu2) {
        long l11 = (l10 = c ^ l10) ^ 0x786E26C18A1EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        z.P(this, n10, w[0], (short)n11, zu2, (short)n12);
    }

    private final EnumHolder81 t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x27222ACCDACCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder81)((Object)J.k((short)n10, this, w[1], (short)n11, n12));
    }

    private final void Z(EnumHolder81 ix2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x37B1110920EDL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        J.P(this, n10, w[1], (short)n11, (Object)ix2, (short)n12);
    }

    private final String P(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x73CD42692E64L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)P.k((short)n10, this, w[WatermarkWidget], (short)n11, n12);
    }

    private final void u(String string, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x64D15E7DD7F1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        P.P(this, n10, w[WatermarkWidget], (short)n11, string, (short)n12);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3176CD297D5FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, w[3], (short)n11, n12);
    }

    private final void N(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x50209806E3CBL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        b.P(this, n10, w[3], (short)n11, bl2, (short)n12);
    }

    private final float c(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7B642EE75618L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n10, this, w[4], (short)n11, n12)).floatValue();
    }

    private final void p(float f10, char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x43A5F313CE7FL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        X.P(this, n11, w[4], (short)n12, Float.valueOf(f10), (short)n13);
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x4486C31586B1L;
        V = this.d(l11);
    }

    /*
     * Exception decompiling
     */
    @Flow
    public final void I(@NotNull PlayerUpdateEvent event) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [17[TRYBLOCK]], but top level block is 20[SWITCH]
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

    private final String b(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x5ECFECB0AD80L;
        Collection collection = Mc.Y(l11).getPlayerList();
        long cfr_ignored_0 = 0x701566880B2E9C18L ^ l10;
        Intrinsics.checkNotNullExpressionValue(collection, "getOnlinePlayers(...)");
        return (String)CollectionsKt.randomOrNull((Collection)SequencesKt.toList(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(collection), Spammer::J), Spammer::j)), Random.Default);
    }

    private final String y(long l10) {
        l10 = c ^ l10;
        long cfr_ignored_0 = 0x117AC4671249D319L ^ l10;
        long cfr_ignoredFixall = 0x6B1B24116AFAF3AAL ^ l10;
        long cfr_ignored_2 = 0x4707764255C2C0C1L ^ l10;
        long cfr_ignored_3 = 0x3F10B4AD19C78E00L ^ l10;
        long cfr_ignored_4 = 0x5B9CF229936B0575L ^ l10;
        return "[" + (char)(Random.Default.nextInt(26) + 97) + Random.Default.nextInt(10) + (char)(Random.Default.nextInt(26) + 97) + "]";
    }

    private final List d(long l10) {
        Object object;
        boolean bl2;
        String string;
        Object object2;
        Object t10;
        Iterator iterator2;
        Collection collection;
        CallSite callSite;
        block22: {
            Object object3;
            block23: {
                File file;
                Object object4;
                block20: {
                    block21: {
                        File file2;
                        block18: {
                            block19: {
                                l10 = c ^ l10;
                                callSite = ReflectionInterop.a("A", (long)3101075651007135186L, (long)l10);
                                try {
                                    try {
                                        file2 = S;
                                        if (callSite == null) break block18;
                                        if (!file2.createNewFile()) break block19;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return CollectionsKt.emptyList();
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            f = S.lastModified();
                            file2 = S;
                        }
                        object4 = file2;
                        File file3 = object4;
                        boolean bl3 = false;
                        try {
                            try {
                                file = file3;
                                if (callSite == null) break block20;
                                if (file.exists()) break block21;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            file3.createNewFile();
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    file = object4;
                }
                object4 = FilesKt.readLines$default(file, null, 1, null);
                boolean bl4 = false;
                object3 = object4;
                collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(object4, (int)Spammer.c("k", (int)32159, (long)(0x2C4BF447C6B1677DL ^ l10))));
                boolean bl5 = false;
                iterator2 = object3.iterator();
                block14: while (iterator2.hasNext()) {
                    t10 = iterator2.next();
                    object2 = collection;
                    string = (String)t10;
                    if (l10 <= 0L) break block22;
                    Collection collectioPhaseWidget = object2;
                    bl2 = false;
                    try {
                        collectioPhaseWidget.add(((Object)StringsKt.trim((CharSequence)string)).toString());
                        while (callSite != null) {
                            if (callSite != null) continue block14;
                            if (l10 < 0L) continue;
                            break block14;
                        }
                        break block23;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                object4 = (List)collection;
                bl4 = false;
                object3 = object4;
                collection = new ArrayList();
                bl5 = false;
            }
            object2 = object3;
        }
        iterator2 = object2.iterator();
        block16: while (iterator2.hasNext()) {
            object = iterator2.next();
            do {
                block26: {
                    boolean bl6;
                    block24: {
                        block25: {
                            t10 = object;
                            string = (String)t10;
                            bl2 = false;
                            try {
                                bl6 = StringsKt.isBlank(string);
                                if (callSite == null) break block24;
                                if (bl6) break block25;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bl6 = true;
                            break block24;
                        }
                        bl6 = false;
                    }
                    try {
                        if (callSite == null) break block26;
                        if (!bl6) continue block16;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl6 = collection.add(t10);
                }
                if (callSite != null) continue block16;
                object = (List)collection;
            } while (l10 <= 0L);
        }
        return object;
    }

    private static final Unit C() {
        block4: {
            Util.OperatingSystem operatingSystem;
            File file;
            block5: {
                long l10 = c ^ 0x353FA9CBE7B8L;
                File file2 = file = S;
                operatingSystem = Util.getOperatingSystem();
                String string = "[I@16736040";
                boolean bl2 = false;
                try {
                    try {
                        if (string == null) break block4;
                        if (file2.exists()) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    file2.createNewFile();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            operatingSystem.open(file);
        }
        return Unit.INSTANCE;
    }

    private static final boolean x() {
        boolean bl2;
        long l10 = c ^ 0x7A1D3BE6E1FFL;
        long l11 = l10 ^ 0x6FCF3C1CC9EEL;
        try {
            bl2 = r.t(l11) == EnumHolder81.WHISPERS;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final String J(PlayerListEntry playerListEntry) {
        long l10 = c ^ 0x3F679A1D1BDCL;
        long cfr_ignored_0 = 0x16DCDA29EB3EA7D3L ^ l10;
        Intrinsics.checkNotNullParameter(playerListEntry, "it");
        return playerListEntry.getProfile().name();
    }

    private static final boolean j(String string) {
        long l10 = c ^ 0x282E6E0DF1F5L;
        long cfr_ignored_0 = 0x629452E762353CD6L ^ l10;
        return Pattern.matches("^\\w{3,16}$", string);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Spammer.c = KeyCombiner.a(-3985157786566012175L, 8129719130595006205L, MethodHandles.lookup().lookupClass()).a(18078556701080L);
                        EnumHolder135 = var20 = Spammer.c ^ 76659627714561L;
                        var22Fixall = EnumHolder135 ^ 36795829944348L;
                        var24_2 = EnumHolder135 ^ 4327087864965L;
                        var26_3 = EnumHolder135 ^ 78366558419960L;
                        var28_4 = EnumHolder135 ^ 124153579194629L;
                        var30_5 = EnumHolder135 ^ 21190490474479L;
                        Proxy = EnumHolder135 ^ 137903500507121L;
                        var32_6 = (int)(Proxy >>> 56);
                        var33_7 = (int)(Proxy << 8 >>> 32);
                        var34_8 = (int)(Proxy << 40 >>> 40);
                        Spammer.g = new HashMap<K, V>(13);
                        var11_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_10 = 1; var12_10 < 8; ++var12_10) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_10] = (byte)(var20 << var12_10 * 8 >>> 56);
                        }
                        var11_9.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_11 = new String[23];
                        var16_12 = 0;
                        var15_13 = "\u00ef\u008ekj\u00a2\u00e1\u00b9\u00a6\u009fr\u00fc\u00f7Hq?8\u00f80\u00be\t\u00f7e\u00fe\u00bb@\u00b5\u00b1\u00c5\u00c3\u00ec\u00a5@\u0004\u000f\u0010\u0098\u008dC\u00ae\u001e?\u00cd\u0015\u00be\u00ea\u008aM\u00c8-\u00ee-\n=sQ\u00e5\"\u0096 \u0097\u00b6q\u0089\u00ab\u0017\u00e3\u00fd\u000b\u00c3\u00b1\u0083RJ5\u0091\u00daP\u0000\u0094\u00a8\u00a6R\u007fN\u00ed;\u00de\u000eP\u0010[\u008f\u007fR\u001f1&\u009aoO\u0082\u00ed1\u00ff9- \n\u00f5=\u00df\u00e1Y\u00908\u0096.\u0086\u0007!\u00835_,i\u00d3\u00bdN\u008f\u0096x9xD\u00b9\u00e1\u00a0\f\u00eb\u0010\"\u00cf\u00bb\u00004^9\u008b\u00be\u0001*\fVn\u0086F\u0018\u008f\u0081\u00f6?\u0081\f/\u0088&\u00f9\u0099\u00c2\u00d3Aw]\u00e0\t\u00d36\u0015\f\u009e\u00c9\u0018\u00ac\u00ab\u00d7\u00ac\u00a9@\u00be\u00c0J\u00896\u00b2\u00ceOR\u00ac \u00a7\u00f9\u00d8\u0010\u0080^7\u0010\t\u00dd4\u00bfd\u0089c\u00a9\u00f8@\u000b\u00c3\u00a0\u009a\u0082}\u0010B\u0019c\u0011}\\\u00b5\u001b\u00d8\u0092\u001eS%h>f\u0018&\u0080\u007f\u00013\u0012=\u009a\u00a7['\u00d0js\u00f6\u00f8k\u00a6\u00ac\u00f9\u00d5\u009a\u00a3\u00e6 AL\b\u00cc\u00a9&\u008b\u0092\u0088|\u00f1y\u00d4\u008fn7\u00f8J\u00eb\u0093\u00c0\u00e9f9\u00a5Q\u00e3\u00c9\u00ed\u009cn+0\u0094\u00fd\t\u00c2\u0013#\u00d6\u0084\u00ca\u0082\u00e4\u00ea=\u00c9\u00df\u00d7\u008d\u00a0@\u00f78\u00c9\u00fa\u00ae\u00c4|b* \u00b3\u00e1\u007fr\u0018\u0093\u00f1\u001c\u0084\u009e\u007f\u00d9\u00fc\u0099\u009f~S\u0007\u0089\u0010\u008a^B\u00c6F\u0094\u00a9\u00bf_\u0006\u000fr\u009b\u00b2o\u0097\u0010\u0080\u00af\u00a7\u009f\u00c4\u00c8+1\u008d\u0093\u009b\u001e\nHI\u009a\u0010\u00bb\u00de\u00fca\u00dbr\u009e\u00eb\u008e\u00f9>Mc\u0011\u00fb\u00bd\u0010q\u008d\u00feKA)\u00800\u00d6\u00db\u00fd\u00d0\u00d1\u00c5P\u00068\u0013\u008f\u00a7\u00d4\u0099|\u00af6\u009cX\u00af~\u00bf\u00d4Fh\u00b2\u00a3Z\u00cf\u000e\u00bb\u00c3\u008b\u00be\u0001\u00cf\u001f\u00d3\u00f8ST\u00811\u00b3{\u00e7\u0010o\u00a5\u00e8\u00c9\u00c24zo\u0081\u008d\u00ad\u00f7\u00d7\u0086\u00f1\u00e0\u00af\u00ea\u0010\n\u00a0n\u0017\u0014\u0003\u00dd\u009b\u00ab\u001aklL\u00b8\u0011\u00c9\u0010\u00d2\u00de\u009d\u00b4\u00bb}\u001d\u00d5\u0005t\u00d0\t\u00d7\u0000\nI(\u00ceJ\u0081\u008b\u00bd)\u0081\u00ebo9\u0096S\u00f1!\u00fcL\u00c2*!I\u00de\u00edki0\u001e\u0002\u00e2\u00a6\u00b9Y\u0092\u00dd4;\u0006u\u00f5\u0086\u00e6 \u00cc\u00c3\u00cfSd\u0083:\u00f0\u00ed\u00be\u00dd\u00cb\u0086T\u00f0\u0093\u00b3b%:GcZ\u00f3\u0004T&\u0000\u0011Dc\u00a4";
                        var17_14 = "\u00ef\u008ekj\u00a2\u00e1\u00b9\u00a6\u009fr\u00fc\u00f7Hq?8\u00f80\u00be\t\u00f7e\u00fe\u00bb@\u00b5\u00b1\u00c5\u00c3\u00ec\u00a5@\u0004\u000f\u0010\u0098\u008dC\u00ae\u001e?\u00cd\u0015\u00be\u00ea\u008aM\u00c8-\u00ee-\n=sQ\u00e5\"\u0096 \u0097\u00b6q\u0089\u00ab\u0017\u00e3\u00fd\u000b\u00c3\u00b1\u0083RJ5\u0091\u00daP\u0000\u0094\u00a8\u00a6R\u007fN\u00ed;\u00de\u000eP\u0010[\u008f\u007fR\u001f1&\u009aoO\u0082\u00ed1\u00ff9- \n\u00f5=\u00df\u00e1Y\u00908\u0096.\u0086\u0007!\u00835_,i\u00d3\u00bdN\u008f\u0096x9xD\u00b9\u00e1\u00a0\f\u00eb\u0010\"\u00cf\u00bb\u00004^9\u008b\u00be\u0001*\fVn\u0086F\u0018\u008f\u0081\u00f6?\u0081\f/\u0088&\u00f9\u0099\u00c2\u00d3Aw]\u00e0\t\u00d36\u0015\f\u009e\u00c9\u0018\u00ac\u00ab\u00d7\u00ac\u00a9@\u00be\u00c0J\u00896\u00b2\u00ceOR\u00ac \u00a7\u00f9\u00d8\u0010\u0080^7\u0010\t\u00dd4\u00bfd\u0089c\u00a9\u00f8@\u000b\u00c3\u00a0\u009a\u0082}\u0010B\u0019c\u0011}\\\u00b5\u001b\u00d8\u0092\u001eS%h>f\u0018&\u0080\u007f\u00013\u0012=\u009a\u00a7['\u00d0js\u00f6\u00f8k\u00a6\u00ac\u00f9\u00d5\u009a\u00a3\u00e6 AL\b\u00cc\u00a9&\u008b\u0092\u0088|\u00f1y\u00d4\u008fn7\u00f8J\u00eb\u0093\u00c0\u00e9f9\u00a5Q\u00e3\u00c9\u00ed\u009cn+0\u0094\u00fd\t\u00c2\u0013#\u00d6\u0084\u00ca\u0082\u00e4\u00ea=\u00c9\u00df\u00d7\u008d\u00a0@\u00f78\u00c9\u00fa\u00ae\u00c4|b* \u00b3\u00e1\u007fr\u0018\u0093\u00f1\u001c\u0084\u009e\u007f\u00d9\u00fc\u0099\u009f~S\u0007\u0089\u0010\u008a^B\u00c6F\u0094\u00a9\u00bf_\u0006\u000fr\u009b\u00b2o\u0097\u0010\u0080\u00af\u00a7\u009f\u00c4\u00c8+1\u008d\u0093\u009b\u001e\nHI\u009a\u0010\u00bb\u00de\u00fca\u00dbr\u009e\u00eb\u008e\u00f9>Mc\u0011\u00fb\u00bd\u0010q\u008d\u00feKA)\u00800\u00d6\u00db\u00fd\u00d0\u00d1\u00c5P\u00068\u0013\u008f\u00a7\u00d4\u0099|\u00af6\u009cX\u00af~\u00bf\u00d4Fh\u00b2\u00a3Z\u00cf\u000e\u00bb\u00c3\u008b\u00be\u0001\u00cf\u001f\u00d3\u00f8ST\u00811\u00b3{\u00e7\u0010o\u00a5\u00e8\u00c9\u00c24zo\u0081\u008d\u00ad\u00f7\u00d7\u0086\u00f1\u00e0\u00af\u00ea\u0010\n\u00a0n\u0017\u0014\u0003\u00dd\u009b\u00ab\u001aklL\u00b8\u0011\u00c9\u0010\u00d2\u00de\u009d\u00b4\u00bb}\u001d\u00d5\u0005t\u00d0\t\u00d7\u0000\nI(\u00ceJ\u0081\u008b\u00bd)\u0081\u00ebo9\u0096S\u00f1!\u00fcL\u00c2*!I\u00de\u00edki0\u001e\u0002\u00e2\u00a6\u00b9Y\u0092\u00dd4;\u0006u\u00f5\u0086\u00e6 \u00cc\u00c3\u00cfSd\u0083:\u00f0\u00ed\u00be\u00dd\u00cb\u0086T\u00f0\u0093\u00b3b%:GcZ\u00f3\u0004T&\u0000\u0011Dc\u00a4".length();
                        var14_15 = 24;
                        var13_16 = -1;
lbl31:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_16;
                            EnumHolder137 = var15_13.substring(EnumHolder136, EnumHolder136 + var14_15);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl36:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = Spammer.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            var15_13 = "\u0094\u0099}\u009ci\u00e5\u001d\u00f2.AQ\tVtT\u00b6:\u00b9\u00e7\u00cc\u001fiU\u00e4]~EP\u001fA\u008fw .\u00c3\u00ad\u0004\u00f7\u00aa\u0090\u00dc\u00a8\n\u00ee\u00e584Z\u00cd\u00e9\u00a9\u0096WkD\u00d4S\u00c8\u00d5\u00db\u0019\u00db_Z$";
                            var17_14 = "\u0094\u0099}\u009ci\u00e5\u001d\u00f2.AQ\tVtT\u00b6:\u00b9\u00e7\u00cc\u001fiU\u00e4]~EP\u001fA\u008fw .\u00c3\u00ad\u0004\u00f7\u00aa\u0090\u00dc\u00a8\n\u00ee\u00e584Z\u00cd\u00e9\u00a9\u0096WkD\u00d4S\u00c8\u00d5\u00db\u0019\u00db_Z$".length();
                            var14_15 = 32;
                            var13_16 = -1;
lbl45:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_16;
                                EnumHolder137 = var15_13.substring(RenderUtil08, RenderUtil08 + var14_15);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl50:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = Spammer.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_17 = var11_9.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl62:
                        // 1 sources

                        ** continue;
                    }
                }
                Spammer.d = var18_11;
                Spammer.e = new String[23];
                Spammer.l = new HashMap<K, V>(13);
                var0_18 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_19 = 1; var1_19 < 8; ++var1_19) {
                    v11 = v11;
                    v11[var1_19] = (byte)(var20 << var1_19 * 8 >>> 56);
                }
                var0_18.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_20 = new long[11];
                var3_21 = 0;
                var4_22 = "1@`\u00ce\u008d\u00feV\u00ef\u001c:\u00fc\u009br\u00b6\u0095\u00d6\u00a5wk+\u00baK\u00e1\u00a5\u00e5\u00b0<3s\u00c2\u00a1f\u00f0\u0018qTp\u008d\u009d\u00ab\u00db\u0091\u0006\u0015V\u00ac\u0001\"LE\u00d6l,\u00bbH~!\u001e\u00ec\u00b0\u00ca?M\u0005\u00fcrb\u00ceh\u0085\u00das";
                var5_23 = "1@`\u00ce\u008d\u00feV\u00ef\u001c:\u00fc\u009br\u00b6\u0095\u00d6\u00a5wk+\u00baK\u00e1\u00a5\u00e5\u00b0<3s\u00c2\u00a1f\u00f0\u0018qTp\u008d\u009d\u00ab\u00db\u0091\u0006\u0015V\u00ac\u0001\"LE\u00d6l,\u00bbH~!\u001e\u00ec\u00b0\u00ca?M\u0005\u00fcrb\u00ceh\u0085\u00das".length();
                var2_24 = 0;
                while (true) {
                    var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                    v12 = var6_20;
                    v13 = var3_21++;
                    v14 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl89:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_24 < var5_23) ** continue;
                    var4_22 = "\u00e9\u00f0\u00a0\u0006\u00ff\u008aT\u00bfh\u00c3d\u0088z\u001e\u0012/";
                    var5_23 = "\u00e9\u00f0\u00a0\u0006\u00ff\u008aT\u00bfh\u00c3d\u0088z\u001e\u0012/".length();
                    var2_24 = 0;
                    while (true) {
                        var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                        v12 = var6_20;
                        v13 = var3_21++;
                        v14 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl102:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_24 < var5_23) ** continue;
                    break block21;
                    break;
                }
            }
            var8_26 = v14;
            var10_27 = var0_18.doFinal(new byte[]{(byte)(var8_26 >>> 56), (byte)(var8_26 >>> 48), (byte)(var8_26 >>> 40), (byte)(var8_26 >>> 32), (byte)(var8_26 >>> 24), (byte)(var8_26 >>> 16), (byte)(var8_26 >>> 8), (byte)var8_26});
            v16 = ((long)var10_27[0] & 255L) << 56 | ((long)var10_27[1] & 255L) << 48 | ((long)var10_27[WatermarkWidget] & 255L) << 40 | ((long)var10_27[3] & 255L) << 32 | ((long)var10_27[4] & 255L) << 24 | ((long)var10_27[5] & 255L) << 16 | ((long)var10_27[6] & 255L) << 8 | (long)var10_27[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl115:
                // 1 sources

                ** continue;
            }
        }
        Spammer.i = var6_20;
        Spammer.k = new Integer[11];
        var35_28 = new KProperty[5];
        8673307196800814055L ^ var20;
        8779561245793272168L ^ var20;
        var35_28[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Spammer.class, "openFile", "getOpenFile()Lsu/catlean/LambdaFn42;", 0));
        1862659863521377626L ^ var20;
        7329147304155993062L ^ var20;
        var35_28[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Spammer.class, "mode", "getMode()Lsu/catlean/EnumHolder81;", 0));
        1401881250788799451L ^ var20;
        5626250403149869250L ^ var20;
        var35_28[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Spammer.class, "whisperPrefix", "getWhisperPrefix()Ljava/lang/String;", 0));
        5992481036642385681L ^ var20;
        2165073390517224718L ^ var20;
        var35_28[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Spammer.class, "antiSpam", "getAntiSpam()Z", 0));
        7156762171771402645L ^ var20;
        6502140344292904854L ^ var20;
        var35_28[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Spammer.class, "delay", "getDelay()F", 0));
        Spammer.w = var35_28;
        Spammer.r = new Spammer(var28_4);
        2259089515602141461L ^ var20;
        3419682205302496719L ^ var20;
        Spammer.z = SettingFactory.w(Spammer.r, "open-file", (byte)var32_6, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Lkotlin/Unit;)(), null, var33_7, null, 12, var34_8, null);
        452522156486048423L ^ var20;
        7345505671026306747L ^ var20;
        Spammer.J = SettingFactory.M((ModuleApi)Spammer.r, "mode", EnumHolder81.GLOBAL, null, null, 12, null, var22Fixall);
        2134801591723969353L ^ var20;
        3157531947599658195L ^ var20;
        Spammer.P = SettingFactory.P(Spammer.r, "prefix", var24_2, "msg", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, x(), ()Ljava/lang/Boolean;)(), 4, null);
        5058791714888662957L ^ var20;
        7345505671026306747L ^ var20;
        Spammer.b = SettingFactory.R(Spammer.r, "anti-spam", false, null, null, 12, var30_5, null);
        1167585064954536722L ^ var20;
        4028652992987437826L ^ var20;
        Spammer.X = SettingFactory.g(Spammer.r, "delay", 5.0f, RangesKt.rangeTo(0.0f, 30.0f), null, null, 24, var26_3, null);
        Spammer.M = new ReflectionUtil84();
        Spammer.V = CollectionsKt.emptyList();
        7516426120044405159L ^ var20;
        Spammer.S = new File(ReflectionUtil87.e(), "spammer.txt");
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1F01;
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
                throw new RuntimeException("su/catlean/Spammer", exception);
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
            Spammer.e[n11] = Spammer.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Spammer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Spammer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3085;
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
                throw new RuntimeException("su/catlean/Spammer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Spammer.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Spammer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Spammer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Spammer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Spammer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

