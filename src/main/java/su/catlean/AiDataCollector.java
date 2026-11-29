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
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.file.Paths;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.Mc;
import su.catlean.ServerPlayers;

public final class AiDataCollector
extends ModuleBase {
    @NotNull
    public static final AiDataCollector g;
    @NotNull
    private static final ConcurrentLinkedQueue P;
    private static float k;
    private static float N;
    private static int I;
    private static File M;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map l;

    private AiDataCollector(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x4E1C0C11EBFAL;
        long cfr_ignored_0 = 0x40AA76282120473EL ^ l10;
        super(l11, "ai-data-collector", CategoryRegistry.Q(), null, 4, null);
    }

    public final int W() {
        return I;
    }

    public final void o(int n10) {
        I = n10;
    }

    @Override
    public void n(long l10) {
        File file;
        CallSite callSite;
        int n10;
        int n11;
        int n12;
        block11: {
            block10: {
                long l11 = l10 ^ 0x512C1B072614L;
                n12 = (int)(l11 >>> 48);
                n11 = (int)(l11 << 16 >>> 48);
                n10 = (int)(l11 << 32 >>> 32);
                String[] stringArray = new String[]{AiDataCollector.b("a", (int)14985, (long)(0x41D7361AEC68E144L ^ l10)), AiDataCollector.b("a", (int)4633, (long)(0x6165B8BF7F5249D7L ^ l10)), AiDataCollector.b("a", (int)14002, (long)(0x4CADFBB0FA1C6D78L ^ l10))};
                String string = ((Object)Paths.get(System.getProperty((String)((Object)AiDataCollector.b("a", (int)21310, (long)(0x43B85214EB9388F1L ^ l10)))), stringArray)).toString();
                M = new File(string);
                callSite = ReflectionInterop.a("A", (long)-6747331880329862669L, (long)l10);
                try {
                    try {
                        if (callSite != null) break block10;
                        file = M;
                        if (l10 <= 0L) break block11;
                        file = file;
                        if (file != null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6717047731686423431L, (long)l10);
                    }
                    Intrinsics.throwUninitializedPropertyAccessException((String)((Object)AiDataCollector.b("a", (int)30713, (long)(0x59687693C530AC31L ^ l10))));
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6717047731686423431L, (long)l10);
                }
            }
            file = null;
        }
        try {
            if (!file.exists()) {
                this.V((short)n12, (short)n11, (String)((Object)AiDataCollector.b("a", (int)18066, (long)(0x28D8C0A3C2FA9D55L ^ l10))), n10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6717047731686423431L, (long)l10);
        }
        try {
            if (l10 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-6722001632793894643L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6717047731686423431L, (long)l10);
        }
    }

    @Flow
    private final void D(PlayerUpdateEvent playerUpdateEvent) {
        float f10;
        PlayerEntity playerEntity;
        long l10;
        int n10;
        long l11;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        int n16;
        long l12;
        long l13;
        block17: {
            block16: {
                boolean bl2;
                block15: {
                    PlayerEntity playerEntity2;
                    CallSite callSite;
                    int n17;
                    int n18;
                    int n19;
                    block14: {
                        block13: {
                            long l14 = l13 = b ^ 0x777459712AD8L;
                            l12 = l14 ^ 0x74590E7CA9AL;
                            long l15 = l14 ^ 0xBE208384D1EL;
                            n16 = (int)(l15 >>> 48);
                            n15 = (int)(l15 << 16 >>> 48);
                            n14 = (int)(l15 << 32 >>> 32);
                            long l16 = l14 ^ 0x25D71A1ABA49L;
                            n19 = (int)(l16 >>> 48);
                            n18 = (int)(l16 << 16 >>> 48);
                            n17 = (int)(l16 << 32 >>> 32);
                            long l17 = l14 ^ 0x66FC1DC21E7CL;
                            n13 = (int)(l17 >>> 32);
                            n12 = (int)(l17 << 32 >>> 48);
                            n11 = (int)(l17 << 48 >>> 48);
                            l11 = l14 ^ 0x3ECB61E84588L;
                            long l18 = l14 ^ 0x3CE5A77A77AAL;
                            long l19 = l14 ^ 0x7238A567DB9BL;
                            n10 = (int)(l19 >>> 56);
                            l10 = l19 << 8 >>> 8;
                            callSite = ReflectionInterop.a("A", (long)-3938692915697923335L, (long)l13);
                            try {
                                try {
                                    if (callSite != null) break block13;
                                    long cfr_ignored_0 = 0x70CF2BEE6FD17786L ^ l13;
                                    playerEntity2 = ServerPlayers.q(ServerPlayers.c, 6.0f, EnumHolder113.DISTANCE, false, false, 12, null, l18);
                                    if (playerEntity2 != null) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3908532513055461517L, (long)l13);
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3908532513055461517L, (long)l13);
                            }
                        }
                        return;
                    }
                    playerEntity = playerEntity2;
                    try {
                        try {
                            bl2 = Mc.H((short)((short)n19), (short)((short)n18), (int)n17).crosshairTarget instanceof EntityHitResult;
                            if (callSite != null) break block15;
                            if (!bl2) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3908532513055461517L, (long)l13);
                        }
                        HitResult hitResult = Mc.H((short)((short)n19), (short)((short)n18), (int)n17).crosshairTarget;
                        long cfr_ignoredFixall = 0x1DA5C847666B787L ^ l13;
                        Intrinsics.checkNotNull(hitResult, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.EntityHitResult");
                        bl2 = Intrinsics.areEqual(((EntityHitResult)hitResult).getEntity(), playerEntity);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3908532513055461517L, (long)l13);
                    }
                }
                try {
                    if (!bl2) break block16;
                    f10 = 1.0f;
                    break block17;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3908532513055461517L, (long)l13);
                }
            }
            f10 = 0.0f;
        }
        float f11 = f10;
        Vec3d vec3d = playerEntity.getEyePos();
        long cfr_ignored_2 = 0x7613A8C6421BC56EL ^ l13;
        Intrinsics.checkNotNullExpressionValue(vec3d, "getEyePosition(...)");
        Vec3d vec3d2 = vec3d;
        Rotation qq2 = Rotation.g.Q((byte)n10, l10, vec3d2);
        float f12 = (qq2.M() - Mc.f(l12).getYaw()) / 180.0f;
        float f13 = (qq2.C() - Mc.f(l12).getPitch()) / 90.0f;
        Vec3d vec3d3 = playerEntity.getBoundingBox().getCenter();
        long cfr_ignored_3 = 0x214A9BA4409275B8L ^ l13;
        Intrinsics.checkNotNullExpressionValue(vec3d3, "getCenter(...)");
        vec3d2 = vec3d3;
        Rotation qq3 = Rotation.g.Q((byte)n10, l10, vec3d2);
        float f14 = (qq3.M() - Mc.f(l12).getYaw()) / 180.0f;
        float f15 = (qq3.C() - Mc.f(l12).getPitch()) / 90.0f;
        Rotation qq4 = Rotation.g.Q((byte)n10, l10, this.W(l11, (Entity)playerEntity));
        float f16 = (qq4.M() - Mc.f(l12).getYaw()) / 180.0f;
        float f17 = (qq4.C() - Mc.f(l12).getPitch()) / 90.0f;
        double d10 = Mc.f(l12).getX() - playerEntity.getX();
        double d11 = Mc.f(l12).getY() - playerEntity.getY();
        double d12 = Mc.f(l12).getZ() - playerEntity.getZ();
        float f18 = (Mc.f(l12).getYaw() - k) / 180.0f;
        float f19 = (Mc.f(l12).getPitch() - N) / 90.0f;
        k = Mc.f(l12).getYaw();
        N = Mc.f(l12).getPitch();
        double d13 = Mc.f(l12).getEyePos().distanceTo(playerEntity.getEyePos()) / (double)6.0f;
        double d14 = Mc.f(l12).getEyePos().distanceTo(this.W(l11, (Entity)playerEntity)) / (double)6.0f;
        Vec3d vec3d4 = new Vec3d(playerEntity.getX() - playerEntity.lastX, playerEntity.getY() - playerEntity.lastY, playerEntity.getZ() - playerEntity.lastZ);
        Vec3d vec3d5 = Mc.f(l12).getVelocity();
        long cfr_ignored_4 = 0x5AE75B6306798CEBL ^ l13;
        Intrinsics.checkNotNullExpressionValue(vec3d5, "getDeltaMovement(...)");
        Vec3d vec3d6 = vec3d5;
        String string = f18 + "," + f19 + "," + f12 + "," + f13 + "," + f14 + "," + f15 + "," + f16 + "," + f17 + "," + d10 + "," + d11 + "," + d12 + "," + MovementEngine.v.s() + "," + f11 + "," + d14 + "," + d13 + "," + vec3d4.x + "," + vec3d4.y + "," + vec3d4.z + "," + vec3d6.x + "," + vec3d6.y + "," + vec3d6.z + "," + Mc.f(l12).getAttackCooldownProgress(0.5f);
        this.V((short)n16, (short)n15, string, n14);
        int n20 = I;
        try {
            I = n20 + 1;
            long cfr_ignored_5 = 0x682127C0BD87E8F3L ^ l13;
            if (Mc.f((long)l12).age % 100 == 0) {
                long cfr_ignored_6 = 0x7479A80259C50CF7L ^ l13;
                long cfr_ignored_7 = 0x25732E99515B3460L ^ l13;
                ItemUtil07.F(this, n13, n12, "saved " + I + " lines", false, WatermarkWidget, null, n11);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3908532513055461517L, (long)l13);
        }
    }

    private final void V(short s10, short s11, String string, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x18A6B583B502L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        try {
            P.add(string);
            if (P.size() >= AiDataCollector.c("f", (int)10811, (long)(0x4CC8ACA71372FAE4L ^ l10))) {
                this.j(n11, (char)n12, (char)n13);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7391550927375368229L, (long)l10);
        }
    }

    /*
     * Exception decompiling
     */
    private final void j(int var1Fixall, char var2_2, char var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [13[DOLOOP]], but top level block is 18[SIMPLE_IF_TAKEN]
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

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AiDataCollector.b = KeyCombiner.a(-7542235212793954342L, 7201798090919680560L, MethodHandles.lookup().lookupClass()).a(28714191075069L);
                        var20 = AiDataCollector.b ^ 82044752695576L;
                        EnumHolder135 = var20 ^ 90560128475550L;
                        var22Fixall = (int)(EnumHolder135 >>> 48);
                        var23_2 = (int)(EnumHolder135 << 16 >>> 48);
                        var24_3 = (int)(EnumHolder135 << 32 >>> 32);
                        AiDataCollector.e = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[15];
                        var16_7 = 0;
                        var15_8 = "'\u0088\u00a0\u00e3?\u00fbI\u00bd|\u00ca\u0092\u00f5\u00f3o\u001fp/y\u0081\u00f1(N\u00fa4\u00a4}\u00ad\u0003\u009c+\u00d6\u00d7\u0010\u00be\u0094\u0001-\u00c3\u00bb(\u00f163\u0091\u00c2\u0099\u00fd\bd\u0010C\u00fb\u00d5\u00b7P\u00dc\u0095\b\u0080Nk\u008c\nG)WatermarkWidget\u0010/?\u00ed\u00a5]\u00fa\u0093p\u00ce\u008fA2\u0017\u0013\u00e4\u00b0 \"\u00db\b\u0011(Yp\u0015R6\u00c9s\u00e3<\u00f4\u0018\u00e0M\u00ee~\u0091\u000e\u00dc\u00e3\u00aez?\u00ac\u00c5\u00b0\u0083/ 1\u009d~\u00bbe\u00f2\u00b8\u00a0\u008b\u00dd\u00ab\u00af5\u00a3\u00fb\u00e9%vs\u00f8\u00da\u00c1;U\u0092\u00c7\u00e1\u0012\u00e6\u00af\u0001\u0003\u0080\u00a7\u009e\u00c2dk\u00dbqvg\u00bd\u00b7>\u00b0\u00c8\u00e4R\u00df\u00d258\u00ab\u00d6sH\u00e2\u00e8\u001e\u00a8\u00c7+\u00d8\u00c4|V~#\u0081\u00b9\u00fb)\u00a6\u000f\u00c55\u009e\t}\u009e~T\u00ab\u00e5\u00a3\u00be\u00e1Bj\u0007{U\u0012X\u00bemf\u008f\u00deY\u00ebbsY\u0099\u00b2\u00f2\u00fdD\u0011Z\u00e7R\u0003\u00f6\u00ffF4u:G\u00b4\u00e5!\u00aaluu\u00b7\u0001\u001f\u00fc.\u0004\u00c28\f\u00c4\u00c2\u00b8\u001dx\u0083 #]M)\u00e4\u00d2\u009c4\u00edG\u0011Pc&\u0098\u009f %\u00ba-\u001b\u0015\u0094\u00be\u00996)\u0016W\u00e7\b\u00be\"\u00eb\u000f\u00c6\u00ee\u00f8\u000f\u00e5\u00d2\u00aa\u0013\u00e9\u00ce\u00d7\r\u0081\u0098\u0178O\u00ce\u00e8)Z\u00f4MD\u00fa\u0098\u00ff~A%\u008b\u0000\u00ca@\u0093\u0001m\u00ab\u009aw\u00aa:\u0005\u0017T\u001c\u009a.!\u00d1vu\u0017\u00b8\"R\u00db\u00821\u0094\u00a6\u0000\u00b7\u008b/\u00c7\u0004\u00fa\u0087\u00a5\u0092oR\u0016\u00db+t\u00c7`\u00df@(\u0095\u00ab\u00d6\u0006\u000bI\u00bb\u00ef\u0017\u0087\u000f\fv\u00ae`\u0092s#\u0007\u00b1q\u00bb\u00b5$N\u0085(Z\u00dbVp\u0099\u00f2=\u001f\u009c\u00c1\u001e\u00a7z\u00ea\u00de\u000e\u00aa\u00ee\u008eh|\u00ec&\u00fc\u00eb\u0088\u00d2\u00b1\u00143L1\u0012\u00b2\u0006\u00a2?F\u00f0lv\u009d\u008f)@\u00a2\u00b8\u00f5\u00f6\u0088\u007f\u00a8\u00b5%\u00f8\u007fEO\u0014\u001e\u008c\u000fct8\u000e\u0013\u00b3P\u008d\u0002\u008c\u00e3\u001f\u00c7\u0095K\u00b0\u00b2A\u00e5\u001d\t\u0003\u00e3o\u00fc\u00fd\u001f\u00d0\u000e\u00ee\u00e4\u00cd^\u0013lXm\u008a\u0084i\u0084k\u0010s\\8\u00b1\u009b\u009e\u0082\u0010,Y\u009c;\u00a6\u00c4G\u00ba+qI!u\u00cd\u00a5\u00ef\u00b2\u008fI\u00c9N\u00a1\u009b\u0010O\u00e2;\u0095\u008f\u00dc\u00e4\\\u00f2\u0091\b$\u00fe\u001a%D\u0010\u00b8\u00b0W\ElytraSwap\u00b5\u008a\u00e5W\u00eb\u00c3\u00d3V6\u0014E\u0096!\u00aa\u00a8\u0091\u00121\u00eah7\u0098p\u00b9\u00b6\u00c8\u0091\u00c0\u00c8}#\u008fhn\u008aw<\u00b3T7\u0089|z\u00c6[\u0014\u00c2\u0082\u00f4\u001ft\u00cf!\u009e\u001doL\u0007\u00da\r\u0012\u0013`\u008c\u00ffq\u008a;1]\u00eb\u0007m\u00b03\u008a\u000fl:\u00de2\u00a5]+)\b\u00cc\u0093\u009bNWp\u00c7{\u009c\u00c7\u0010E0\u0081\u0081\u0083\u001f\u0002\u00ba\u00e3\\u\u00cf\u00efH\u00c3\u00ab\u0010\u00a5\u0082\u0080\u0007[\u00b2\u00da9\u00be\u0082\u0010F\u00dfZ\u00ad'\u00a4\u0096T\u0010\u00ae gP\u001f\u0088\u00078\u00f8\u00a9\u00e7\u0003\u0092\u00c2\u00ff$\u009d\u0080:\u00eah\u00a31xr\u00e9\u00ed8\u00be\u0006\u00a1w\u001dL_{R\u00cal[\u0087\u00c0\u00b9\u00fd6\u001c\u00dcm\u00e1\b\u0097\u00b2c@\f\u0001A;(\u0012\u00fcb\u00a9\u00df \u00a6\u00dc\u00af\u0091\u00fa\u0083\u00f5\u00e1\u0014\u00ac\u00ed\r\u00d1\r~uL\u0017\u00f7\u00d3F$\u0002\u00bd\u00855D\u00e3\u00c0\u00a1O^(\u00d8\u00f4\u0092AW_\u00de\u00c9D-\u0098\u00deL\u00f4\u009b\u0007^\u00ad\u0015\u00fe\u0013\u009c\u00a1\u00c5{c:P(\u0007w\u00ef4\u00f4\u00bb\u00ec\u00cfl\u00ca~";
                        var17_9 = "'\u0088\u00a0\u00e3?\u00fbI\u00bd|\u00ca\u0092\u00f5\u00f3o\u001fp/y\u0081\u00f1(N\u00fa4\u00a4}\u00ad\u0003\u009c+\u00d6\u00d7\u0010\u00be\u0094\u0001-\u00c3\u00bb(\u00f163\u0091\u00c2\u0099\u00fd\bd\u0010C\u00fb\u00d5\u00b7P\u00dc\u0095\b\u0080Nk\u008c\nG)WatermarkWidget\u0010/?\u00ed\u00a5]\u00fa\u0093p\u00ce\u008fA2\u0017\u0013\u00e4\u00b0 \"\u00db\b\u0011(Yp\u0015R6\u00c9s\u00e3<\u00f4\u0018\u00e0M\u00ee~\u0091\u000e\u00dc\u00e3\u00aez?\u00ac\u00c5\u00b0\u0083/ 1\u009d~\u00bbe\u00f2\u00b8\u00a0\u008b\u00dd\u00ab\u00af5\u00a3\u00fb\u00e9%vs\u00f8\u00da\u00c1;U\u0092\u00c7\u00e1\u0012\u00e6\u00af\u0001\u0003\u0080\u00a7\u009e\u00c2dk\u00dbqvg\u00bd\u00b7>\u00b0\u00c8\u00e4R\u00df\u00d258\u00ab\u00d6sH\u00e2\u00e8\u001e\u00a8\u00c7+\u00d8\u00c4|V~#\u0081\u00b9\u00fb)\u00a6\u000f\u00c55\u009e\t}\u009e~T\u00ab\u00e5\u00a3\u00be\u00e1Bj\u0007{U\u0012X\u00bemf\u008f\u00deY\u00ebbsY\u0099\u00b2\u00f2\u00fdD\u0011Z\u00e7R\u0003\u00f6\u00ffF4u:G\u00b4\u00e5!\u00aaluu\u00b7\u0001\u001f\u00fc.\u0004\u00c28\f\u00c4\u00c2\u00b8\u001dx\u0083 #]M)\u00e4\u00d2\u009c4\u00edG\u0011Pc&\u0098\u009f %\u00ba-\u001b\u0015\u0094\u00be\u00996)\u0016W\u00e7\b\u00be\"\u00eb\u000f\u00c6\u00ee\u00f8\u000f\u00e5\u00d2\u00aa\u0013\u00e9\u00ce\u00d7\r\u0081\u0098\u0178O\u00ce\u00e8)Z\u00f4MD\u00fa\u0098\u00ff~A%\u008b\u0000\u00ca@\u0093\u0001m\u00ab\u009aw\u00aa:\u0005\u0017T\u001c\u009a.!\u00d1vu\u0017\u00b8\"R\u00db\u00821\u0094\u00a6\u0000\u00b7\u008b/\u00c7\u0004\u00fa\u0087\u00a5\u0092oR\u0016\u00db+t\u00c7`\u00df@(\u0095\u00ab\u00d6\u0006\u000bI\u00bb\u00ef\u0017\u0087\u000f\fv\u00ae`\u0092s#\u0007\u00b1q\u00bb\u00b5$N\u0085(Z\u00dbVp\u0099\u00f2=\u001f\u009c\u00c1\u001e\u00a7z\u00ea\u00de\u000e\u00aa\u00ee\u008eh|\u00ec&\u00fc\u00eb\u0088\u00d2\u00b1\u00143L1\u0012\u00b2\u0006\u00a2?F\u00f0lv\u009d\u008f)@\u00a2\u00b8\u00f5\u00f6\u0088\u007f\u00a8\u00b5%\u00f8\u007fEO\u0014\u001e\u008c\u000fct8\u000e\u0013\u00b3P\u008d\u0002\u008c\u00e3\u001f\u00c7\u0095K\u00b0\u00b2A\u00e5\u001d\t\u0003\u00e3o\u00fc\u00fd\u001f\u00d0\u000e\u00ee\u00e4\u00cd^\u0013lXm\u008a\u0084i\u0084k\u0010s\\8\u00b1\u009b\u009e\u0082\u0010,Y\u009c;\u00a6\u00c4G\u00ba+qI!u\u00cd\u00a5\u00ef\u00b2\u008fI\u00c9N\u00a1\u009b\u0010O\u00e2;\u0095\u008f\u00dc\u00e4\\\u00f2\u0091\b$\u00fe\u001a%D\u0010\u00b8\u00b0W\ElytraSwap\u00b5\u008a\u00e5W\u00eb\u00c3\u00d3V6\u0014E\u0096!\u00aa\u00a8\u0091\u00121\u00eah7\u0098p\u00b9\u00b6\u00c8\u0091\u00c0\u00c8}#\u008fhn\u008aw<\u00b3T7\u0089|z\u00c6[\u0014\u00c2\u0082\u00f4\u001ft\u00cf!\u009e\u001doL\u0007\u00da\r\u0012\u0013`\u008c\u00ffq\u008a;1]\u00eb\u0007m\u00b03\u008a\u000fl:\u00de2\u00a5]+)\b\u00cc\u0093\u009bNWp\u00c7{\u009c\u00c7\u0010E0\u0081\u0081\u0083\u001f\u0002\u00ba\u00e3\\u\u00cf\u00efH\u00c3\u00ab\u0010\u00a5\u0082\u0080\u0007[\u00b2\u00da9\u00be\u0082\u0010F\u00dfZ\u00ad'\u00a4\u0096T\u0010\u00ae gP\u001f\u0088\u00078\u00f8\u00a9\u00e7\u0003\u0092\u00c2\u00ff$\u009d\u0080:\u00eah\u00a31xr\u00e9\u00ed8\u00be\u0006\u00a1w\u001dL_{R\u00cal[\u0087\u00c0\u00b9\u00fd6\u001c\u00dcm\u00e1\b\u0097\u00b2c@\f\u0001A;(\u0012\u00fcb\u00a9\u00df \u00a6\u00dc\u00af\u0091\u00fa\u0083\u00f5\u00e1\u0014\u00ac\u00ed\r\u00d1\r~uL\u0017\u00f7\u00d3F$\u0002\u00bd\u00855D\u00e3\u00c0\u00a1O^(\u00d8\u00f4\u0092AW_\u00de\u00c9D-\u0098\u00deL\u00f4\u009b\u0007^\u00ad\u0015\u00fe\u0013\u009c\u00a1\u00c5{c:P(\u0007w\u00ef4\u00f4\u00bb\u00ec\u00cfl\u00ca~".length();
                        var14_10 = 32;
                        var13_11 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AiDataCollector.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00afK\u00ef\u00c6\u000b\u00b0s\u00b9\u00dc\u0085f\u00d5\u001bF\u0003\u00f7f\u00a0\u00f1\u001d\u00d3\u00ca\u00bdX\u00f9\u00d9\u00ba8:\u0012\u00d2\u00ca=\u00fc\u00f86\u00b5\u0019\u00f6\u00ea(\u00ba\u00be$hDUO\u00a2\u00c8'\u0019\u00fb\u001e6^\u00df\u0093d\u0019\u00ffL\u00d2H\u00fc\u00d0E>kEn\u00a3\u00b0\u0006]\u0097>\u00b5xW]";
                            var17_9 = "\u00afK\u00ef\u00c6\u000b\u00b0s\u00b9\u00dc\u0085f\u00d5\u001bF\u0003\u00f7f\u00a0\u00f1\u001d\u00d3\u00ca\u00bdX\u00f9\u00d9\u00ba8:\u0012\u00d2\u00ca=\u00fc\u00f86\u00b5\u0019\u00f6\u00ea(\u00ba\u00be$hDUO\u00a2\u00c8'\u0019\u00fb\u001e6^\u00df\u0093d\u0019\u00ffL\u00d2H\u00fc\u00d0E>kEn\u00a3\u00b0\u0006]\u0097>\u00b5xW]".length();
                            var14_10 = 40;
                            var13_11 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AiDataCollector.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                AiDataCollector.c = var18_6;
                AiDataCollector.d = new String[15];
                AiDataCollector.l = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[3];
                var3_16 = 0;
                var4_17 = "\u00ecgH\u0091\u0086!\u00b36\u00c0\u00b0\u00a4\u00a8HX:YZ\u00ec \u00ab\u00b1\u008a\u0011L";
                var5_18 = "\u00ecgH\u0091\u0086!\u00b36\u00c0\u00b0\u00a4\u00a8HX:YZ\u00ec \u00ab\u00b1\u008a\u0011L".length();
                var2_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    var6_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v11 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        AiDataCollector.f = var6_15;
        AiDataCollector.i = new Integer[3];
        AiDataCollector.g = new AiDataCollector((short)var22Fixall, (char)var23_2, var24_3);
        AiDataCollector.P = new ConcurrentLinkedQueue<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7855;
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
                throw new RuntimeException("su/catlean/AiDataCollector", exception);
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
            AiDataCollector.d[n11] = AiDataCollector.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AiDataCollector.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AiDataCollector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3718;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/AiDataCollector", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AiDataCollector.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AiDataCollector.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AiDataCollector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AiDataCollector.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AiDataCollector.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

