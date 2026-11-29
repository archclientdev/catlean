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
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profilers;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.player.AttackEvent;
import su.catlean.api.event.events.player.UpdateCrosshairTarget;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class TraceThrough
extends ModuleBase {
    @NotNull
    public static final TraceThrough I;
    static final KProperty[] s;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting S;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private TraceThrough(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x147884F6F44AL;
        long cfr_ignored_0 = 0x1C0C207737B9DB18L ^ l10;
        super(l11, "trace-through", CategoryRegistry.e(), null, 4, null);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7AAE5469425EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, s[0], (short)n11, n12);
    }

    private final boolean v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2E6E5E8ED271L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)J.k((short)n10, this, s[1], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x694E92345065L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, s[WatermarkWidget], (short)n11, n12);
    }

    @Flow
    private final void Q(UpdateCrosshairTarget updateCrosshairTarget) {
        block7: {
            Entity entity;
            block10: {
                block9: {
                    HitResult hitResult;
                    block8: {
                        String string;
                        int n10;
                        int n11;
                        int n12;
                        long l10;
                        block6: {
                            long l11 = l10 = b ^ 0x5DAF9C4B0B6L;
                            long l12 = l11 ^ 0x4413A3056CA9L;
                            long l13 = l11 ^ 0x19448A7C901AL;
                            long l14 = l11 ^ 0x4FD133117B76L;
                            long l15 = l11 ^ 0x6D43B9EC0BA5L;
                            n12 = (int)(l15 >>> 48);
                            n11 = (int)(l15 << 16 >>> 48);
                            n10 = (int)(l15 << 32 >>> 32);
                            long l16 = l11 ^ 0x60C3009E5F63L;
                            int n13 = (int)(l16 >>> 48);
                            int n14 = (int)(l16 << 16 >>> 48);
                            int n15 = (int)(l16 << 32 >>> 32);
                            string = "J05z9";
                            try {
                                if (string == null) break block6;
                                if (!this.v(l13)) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Profilers.get().pop();
                            updateCrosshairTarget.cancel();
                            MinecraftClient minecraftClient = Mc.H((short)n12, (short)n11, n10);
                            Entity entity2 = Mc.H((short)n12, (short)n11, n10).getCameraEntity();
                            Intrinsics.checkNotNull(entity2);
                            float f10 = ProjectionUtil.A.s(l12);
                            double d10 = Mc.f(l14).getBlockInteractionRange();
                            Entity entity3 = entity2;
                            minecraftClient.crosshairTarget = this.b((char)n13, entity3, d10, f10, (short)n14, n15);
                        }
                        try {
                            try {
                                MinecraftClient minecraftClient = Mc.H((short)n12, (short)n11, n10);
                                hitResult = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).crosshairTarget;
                                if (string == null) break block8;
                                if (!(hitResult instanceof EntityHitResult)) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            HitResult hitResult2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).crosshairTarget;
                            hitResult = hitResult2;
                            long cfr_ignored_0 = 0x41A32BEEE107FDCBL ^ l10;
                            Intrinsics.checkNotNull(hitResult2, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.EntityHitResult");
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    entity = ((EntityHitResult)hitResult).getEntity();
                    break block10;
                }
                entity = null;
            }
            minecraftClient.targetedEntity = entity;
        }
    }

    private final HitResult b(char c10, Entity entity, double d10, float f10, short s10, int n10) {
        HitResult hitResult;
        block5: {
            Vec3d vec3d;
            Vec3d vec3d2;
            Vec3d vec3d3;
            long l10;
            block4: {
                l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
                CallSite callSite = ReflectionInterop.a("A", (long)-1263162842324164241L, (long)l10);
                HitResult hitResult2 = entity.raycast(d10, f10, false);
                Intrinsics.checkNotNullExpressionValue(hitResult2, (String)((Object)TraceThrough.b("z", (int)17380, (long)(0x6190D6835409C9C8L ^ l10))));
                hitResult = hitResult2;
                CallSite callSite2 = callSite;
                Vec3d vec3d4 = entity.getCameraPosVec(f10);
                Intrinsics.checkNotNullExpressionValue(vec3d4, (String)((Object)TraceThrough.b("z", (int)22595, (long)(0x5617F1294E9E526AL ^ l10))));
                vec3d3 = vec3d4;
                Vec3d vec3d5 = hitResult.getPos();
                Intrinsics.checkNotNullExpressionValue(vec3d5, (String)((Object)TraceThrough.b("z", (int)26134, (long)(0x15BF5975831BEC28L ^ l10))));
                Vec3d vec3d6 = vec3d5;
                try {
                    try {
                        vec3d2 = vec3d6;
                        vec3d = vec3d3;
                        if (callSite2 == null) break block4;
                        if (vec3d2.isInRange((Position)vec3d, d10)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Vec3d vec3d7 = hitResult.getPos();
                    vec3d = vec3d7;
                    vec3d2 = vec3d7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)TraceThrough.b("z", (int)19663, (long)(0x31425C9548C0C6EFL ^ l10))));
            Vec3d vec3d8 = vec3d2;
            Direction direction = Direction.getFacing((double)(vec3d8.x - vec3d3.x), (double)(vec3d8.y - vec3d3.y), (double)(vec3d8.z - vec3d3.z));
            Intrinsics.checkNotNullExpressionValue(direction, (String)((Object)TraceThrough.b("z", (int)21795, (long)(0x4DA566DA9406DF04L ^ l10))));
            Direction directioPhaseWidget = direction;
            BlockHitResult blockHitResult = BlockHitResult.createMissed((Vec3d)vec3d8, (Direction)directioPhaseWidget, (BlockPos)BlockPos.ofFloored((Position)((Position)vec3d8)));
            Intrinsics.checkNotNullExpressionValue(blockHitResult, (String)((Object)TraceThrough.b("z", (int)5458, (long)(0x50A80B1654549F6DL ^ l10))));
            return (HitResult)blockHitResult;
        }
        return hitResult;
    }

    @Flow
    public final void s(@NotNull AttackEvent e10) {
        long l10;
        block13: {
            boolean bl2;
            String string;
            long l11;
            long l12;
            long l13;
            block12: {
                long l14 = l10 = b ^ 0x665C697A7533L;
                l13 = l14 ^ 0x2C57A3AFBEF3L;
                l12 = l14 ^ 0x42E34707D353L;
                long l15 = l14 ^ 0xEC52952CE20L;
                int n10 = (int)(l15 >>> 48);
                int n11 = (int)(l15 << 16 >>> 48);
                int n12 = (int)(l15 << 32 >>> 32);
                l11 = l14 ^ 0x3E98EF8F9005L;
                long l16 = l14 ^ 0x2E021025C5B0L;
                Intrinsics.checkNotNullParameter(e10, "e");
                string = "J05z9";
                try {
                    try {
                        bl2 = this.K(l16);
                        if (string == null) break block12;
                        if (!bl2) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).crosshairTarget instanceof BlockHitResult;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (bl2) {
                block14: {
                    Entity entity = MovementEngine.v.f(Mc.f(l13).getYaw(), Mc.f(l13).getPitch(), (float)Mc.f(l13).getEntityInteractionRange(), l11, true, false);
                    try {
                        try {
                            if (string == null) break block14;
                            if (entity == null) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Mc.r(l12).attackEntity((PlayerEntity)Mc.f(l13), entity);
                        Mc.f(l13).swingHand(Hand.MAIN_HAND);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                e10.cancel();
            }
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "iYzN2b", (long)-4786885603023993241L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    public final void p(@NotNull InputEvent e) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [32[DOLOOP]], but top level block is 15[TRYBLOCK]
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
                        TraceThrough.b = KeyCombiner.a(-6110724851014251224L, 5953641787813410893L, MethodHandles.lookup().lookupClass()).a(28285681953323L);
                        EnumHolder135 = var20 = TraceThrough.b ^ 93649384842208L;
                        var22Fixall = EnumHolder135 ^ 25887356013782L;
                        var24_2 = EnumHolder135 ^ 36421265345162L;
                        TraceThrough.e = new HashMap<K, V>(13);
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
                        var18_5 = new String[20];
                        var16_6 = 0;
                        var15_7 = "\u00ea\u00c2\u00ec\u0003\u00eb\u0012\u009b\u00a9\u001f\u008f\u00b9\u00e5\u009f\u0015?\bdH\u001e)9\u00dc\u00ce\u00d8\u000e+r?\u00b5Y\u0082\\ \u00cb\u00a0\u00cdJ\u00ab\"Qn\u0088E\u00f0z\\\u0018x\u00b3(H\u00ff\u0016\u00fa\u00ab\u0001reX\u0013\u00cc\u00ef\u00cdD\u00cc\u0018\u0004I*\u00fc\u00a1O\u0003\u00cc\u0082\u00b7\b\n\u00e4m\u00c4\u0085\u00b3`_\u009a\u0010=5\b \u00d4(\u00f8\u00d7=|\u00e7\u00a58g\u00af\u00ff\u00bae\u00d4D]\u00d0\u00ff\u00f0\\\u00c9,\u0019h,\u00e9X\u0000\u0090\u00154(\u001b\u00f0\u00b8\u00b6!$y\u0092\u00f8\u0018\u00d9\u00a8\u00f9\u00c3\u00ed\u00feR\"\u0082\u00d3c\u00eb{\u00f9\u008d\u009f\u00cc\u00d0\u00bfo\u00e8$\u0014\u0013f\u00a1=\u00c8Qa 3\u0090Fo6\u00abR:\u009a\u00cf\u0012\u001a\u00e4\u00e8\u00c1P\u00bd\u00ae\u0003\u00e7Z\u00d3#\u00ed\u00f2\"7\u00e7*\u00c3\u00b0\u00a1 \u0012J\u001b~\u00df\u00d0\u0089M\u001e\u0017\u00b54%D%\u0081\u00e2\u0001\u0005\u00a4|2p\u00e1\u00a3\u00b0\u00ba\u00dc\u00e0b\u0097 (\u00dd\u0088\u009f\u00e4\u00f8\u00d7\u0011\u00ff\u00cb2\u00a0\u00a0h2]\u00bb~\u00e3\\\u0097\u00a4\u00d3\u0014\u0010\u00c3l\u00a7\u00a1\u00c9^\u00cc\u0016.P\u00d8\u00d4\u00b9T\u00a8* /\u00ffq_\u001c>\u0085\u0087\u00f1h\u00c3J\u00d1\u00c8z\u0014\u00c1\u00eazj]QT\u0092BO#\u00d0\u0019\u0090\u008c\u00900I\u001b\u00aa\r\u00c3\u0081\u00a3\u00eb\u0011\u00fb\u0004\u00dd\u00d2\u00feU\u00a7AD\u00d1\u00f8\u00b8\u00c7n\u00e9}\u0097\u00a0\u00fe\u00a5a*\u0006+\"\u008fD\u00cc\u0091\"Z\u00d6\u00d9\u00bb\u00deL\u0091\u00aemx\u00bd\b~\u00adz\u00f8S\u00f5<\u0083R;\u0007TPw\\\u0091\u0089\u00a7@v\u0006\u00ee\u00c8\u00a3\u00e4\u00166R$\u0010\u00e0h\u0000t\u00a9W\u00d3\u00e6\u00da\u00ea\u00815\u00f0\u00ab\u0085\u00f6\u0005\u00e8J\u00b4h\u000f\u0083\u008b\u00af\u00d0\u00f7i\u00f0{\u00d5J\u009d\u001bg\u00b1\u00b4\u00b3>\u00db\u009f\u0092\u00f5k=9\u001a,\u00a7\u0006\u00807\u009d[\r\u00d8\u00c4=t\u00b5\u00c4\f\u00a7\u00fa\u00ca#\u00f7\u0086L\u0082\u0014G\u0085\u009d\u00df\u0086r(\u009b\u00c2\"GW\u00ad\u0093\u00c2k\u00a0 \u00e4\u009c7T%\u00c5\u00107\u00b4\u00bd\u0086\u009a)u\u00cd\u00c8&\u001e\u0081\u00a2i\u00f1\u00844\u00d2x\u0017\u00a3\u00ccmz\u00db(C\u008a3N\u0089\u0013GW\u0096\u00a5fJ8\u00fe\u00ab\u00e2\u0006\u0015\u0007\u00e6\u00f6\u0012\u00e9/]\u00b7F\u00b7\u0012\u0080\u00f8+\u00ee\u00b4i\u00c3\u008f\u0086\u00de\u00ec\u0018\u00aa\u00d9Cs\t\u0004\u00a2\u0014\u0015+&\u00b594\u000f\u0091\u00a5\u0018]\u00d70\u00c4\u00fa\u0002(\u00ec\u0093S\fw}\u00cd\u0005\u00c5\u00b4\u00cbA\u0082Fw\u00c1j\u0017\u0017^\u001a\u00e3\u00d2kP\u00ed\u00a5R:\u00f7r\u00a6|\u00b9i*\u0010o\u00ff\u00cc\u0080p\u00fa8\u00ca;\u00d4\u00b7A\u0093\u00c8\u00cf\u009f\u00ad$\u00b1\u001fb\u000f\f\u00da\u009f\u00bbs\u00beX\u00b3\f&%%vK{\u00ab\u0081\u00df\u00a6\u009f\u0081z'V\u00ab\u0007hN!\u00af\u00b4\u00a5\u0003|&\u00c1\u00f6\u00f1\u00e7!\u00c7\u00c9\u009c\u00a6b\u00b7\u009a\b\u0016\u00f1\u00f8\u00bau/;K\u00e5>\u00d9\u0013\u00a8\u00ae\u00a4\r\u00a5\u00c2;V\u00e6\u00feb\u009e\u00cf(KG\u00e0(\u0083\u00a8\u00e3\u0098\u00ed\u00b3\u0011\u00ac\u00f1\u0085\u0000\u0011\u00f7\u0014,j\u008c\u00e1\u00c1\u008d\u00be\u0096\u00a2n\u00b6\u0099Y^\u00ea\u008dK\u00b9(\u00fcm\u00e3pb\u00c7\u0092S\u0006\u0011\u00f2\u008e|4I\u00d8\u00d8_\u00d16\u00b5\u0093\u0018\u00eb'\u00d3\u008eE\u00af\u00ac0:\u0082\u00c6\u0086h\u001dr\u00a3> \u00a3\u00d7\u00fb\u00b2V\u00b1\u001e\u001e\u00baT2\u00c1\u00a6\u00da}\u0007\u00a0\u000e\u0096\u007f\u0004\u00c7\u00ed\u001e\u00f4\u00b6\u00cdb\u0010R\u00ed\u00a4";
                        var17_8 = "\u00ea\u00c2\u00ec\u0003\u00eb\u0012\u009b\u00a9\u001f\u008f\u00b9\u00e5\u009f\u0015?\bdH\u001e)9\u00dc\u00ce\u00d8\u000e+r?\u00b5Y\u0082\\ \u00cb\u00a0\u00cdJ\u00ab\"Qn\u0088E\u00f0z\\\u0018x\u00b3(H\u00ff\u0016\u00fa\u00ab\u0001reX\u0013\u00cc\u00ef\u00cdD\u00cc\u0018\u0004I*\u00fc\u00a1O\u0003\u00cc\u0082\u00b7\b\n\u00e4m\u00c4\u0085\u00b3`_\u009a\u0010=5\b \u00d4(\u00f8\u00d7=|\u00e7\u00a58g\u00af\u00ff\u00bae\u00d4D]\u00d0\u00ff\u00f0\\\u00c9,\u0019h,\u00e9X\u0000\u0090\u00154(\u001b\u00f0\u00b8\u00b6!$y\u0092\u00f8\u0018\u00d9\u00a8\u00f9\u00c3\u00ed\u00feR\"\u0082\u00d3c\u00eb{\u00f9\u008d\u009f\u00cc\u00d0\u00bfo\u00e8$\u0014\u0013f\u00a1=\u00c8Qa 3\u0090Fo6\u00abR:\u009a\u00cf\u0012\u001a\u00e4\u00e8\u00c1P\u00bd\u00ae\u0003\u00e7Z\u00d3#\u00ed\u00f2\"7\u00e7*\u00c3\u00b0\u00a1 \u0012J\u001b~\u00df\u00d0\u0089M\u001e\u0017\u00b54%D%\u0081\u00e2\u0001\u0005\u00a4|2p\u00e1\u00a3\u00b0\u00ba\u00dc\u00e0b\u0097 (\u00dd\u0088\u009f\u00e4\u00f8\u00d7\u0011\u00ff\u00cb2\u00a0\u00a0h2]\u00bb~\u00e3\\\u0097\u00a4\u00d3\u0014\u0010\u00c3l\u00a7\u00a1\u00c9^\u00cc\u0016.P\u00d8\u00d4\u00b9T\u00a8* /\u00ffq_\u001c>\u0085\u0087\u00f1h\u00c3J\u00d1\u00c8z\u0014\u00c1\u00eazj]QT\u0092BO#\u00d0\u0019\u0090\u008c\u00900I\u001b\u00aa\r\u00c3\u0081\u00a3\u00eb\u0011\u00fb\u0004\u00dd\u00d2\u00feU\u00a7AD\u00d1\u00f8\u00b8\u00c7n\u00e9}\u0097\u00a0\u00fe\u00a5a*\u0006+\"\u008fD\u00cc\u0091\"Z\u00d6\u00d9\u00bb\u00deL\u0091\u00aemx\u00bd\b~\u00adz\u00f8S\u00f5<\u0083R;\u0007TPw\\\u0091\u0089\u00a7@v\u0006\u00ee\u00c8\u00a3\u00e4\u00166R$\u0010\u00e0h\u0000t\u00a9W\u00d3\u00e6\u00da\u00ea\u00815\u00f0\u00ab\u0085\u00f6\u0005\u00e8J\u00b4h\u000f\u0083\u008b\u00af\u00d0\u00f7i\u00f0{\u00d5J\u009d\u001bg\u00b1\u00b4\u00b3>\u00db\u009f\u0092\u00f5k=9\u001a,\u00a7\u0006\u00807\u009d[\r\u00d8\u00c4=t\u00b5\u00c4\f\u00a7\u00fa\u00ca#\u00f7\u0086L\u0082\u0014G\u0085\u009d\u00df\u0086r(\u009b\u00c2\"GW\u00ad\u0093\u00c2k\u00a0 \u00e4\u009c7T%\u00c5\u00107\u00b4\u00bd\u0086\u009a)u\u00cd\u00c8&\u001e\u0081\u00a2i\u00f1\u00844\u00d2x\u0017\u00a3\u00ccmz\u00db(C\u008a3N\u0089\u0013GW\u0096\u00a5fJ8\u00fe\u00ab\u00e2\u0006\u0015\u0007\u00e6\u00f6\u0012\u00e9/]\u00b7F\u00b7\u0012\u0080\u00f8+\u00ee\u00b4i\u00c3\u008f\u0086\u00de\u00ec\u0018\u00aa\u00d9Cs\t\u0004\u00a2\u0014\u0015+&\u00b594\u000f\u0091\u00a5\u0018]\u00d70\u00c4\u00fa\u0002(\u00ec\u0093S\fw}\u00cd\u0005\u00c5\u00b4\u00cbA\u0082Fw\u00c1j\u0017\u0017^\u001a\u00e3\u00d2kP\u00ed\u00a5R:\u00f7r\u00a6|\u00b9i*\u0010o\u00ff\u00cc\u0080p\u00fa8\u00ca;\u00d4\u00b7A\u0093\u00c8\u00cf\u009f\u00ad$\u00b1\u001fb\u000f\f\u00da\u009f\u00bbs\u00beX\u00b3\f&%%vK{\u00ab\u0081\u00df\u00a6\u009f\u0081z'V\u00ab\u0007hN!\u00af\u00b4\u00a5\u0003|&\u00c1\u00f6\u00f1\u00e7!\u00c7\u00c9\u009c\u00a6b\u00b7\u009a\b\u0016\u00f1\u00f8\u00bau/;K\u00e5>\u00d9\u0013\u00a8\u00ae\u00a4\r\u00a5\u00c2;V\u00e6\u00feb\u009e\u00cf(KG\u00e0(\u0083\u00a8\u00e3\u0098\u00ed\u00b3\u0011\u00ac\u00f1\u0085\u0000\u0011\u00f7\u0014,j\u008c\u00e1\u00c1\u008d\u00be\u0096\u00a2n\u00b6\u0099Y^\u00ea\u008dK\u00b9(\u00fcm\u00e3pb\u00c7\u0092S\u0006\u0011\u00f2\u008e|4I\u00d8\u00d8_\u00d16\u00b5\u0093\u0018\u00eb'\u00d3\u008eE\u00af\u00ac0:\u0082\u00c6\u0086h\u001dr\u00a3> \u00a3\u00d7\u00fb\u00b2V\u00b1\u001e\u001e\u00baT2\u00c1\u00a6\u00da}\u0007\u00a0\u000e\u0096\u007f\u0004\u00c7\u00ed\u001e\u00f4\u00b6\u00cdb\u0010R\u00ed\u00a4".length();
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
                            var18_5[var16_6++] = TraceThrough.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "i\u00bdL?\u0004\u008d\u00f4+sk6\u00a8D\u0017n\u008aP)\u00d4\u00e0\u009b\u00f8\u00e1\u0084\u00edV\u00a7\u00ba\u000b\u00e3'z\u00a2}V|\u0014?n\u00d9(\u00d3\u0092B\u0011\u0006\u00f1\u0092\u00f0A\u00c5z?\u0084\u00a7\u00aa\u00b6\u001c\u0084\u00d6\u00d1\u00dd|z`\u00d4\u001c\u00c4\u00f2\u0006\u00db\u00df\u00c2,\u00f7\u00feOn\u0096\u00d7'";
                            var17_8 = "i\u00bdL?\u0004\u008d\u00f4+sk6\u00a8D\u0017n\u008aP)\u00d4\u00e0\u009b\u00f8\u00e1\u0084\u00edV\u00a7\u00ba\u000b\u00e3'z\u00a2}V|\u0014?n\u00d9(\u00d3\u0092B\u0011\u0006\u00f1\u0092\u00f0A\u00c5z?\u0084\u00a7\u00aa\u00b6\u001c\u0084\u00d6\u00d1\u00dd|z`\u00d4\u001c\u00c4\u00f2\u0006\u00db\u00df\u00c2,\u00f7\u00feOn\u0096\u00d7'".length();
                            var14_9 = 40;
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
                            var18_5[var16_6++] = TraceThrough.b(var19_11).intern();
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
                TraceThrough.c = var18_5;
                TraceThrough.d = new String[20];
                var1_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_13 = 1; var2_13 < 8; ++var2_13) {
                    v10 = v10;
                    v10[var2_13] = (byte)(var20 << var2_13 * 8 >>> 56);
                }
                var1_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_14 = new long[WatermarkWidget];
                var4_15 = 0;
                var5_16 = "\u008eQW\\\u0082\u0003W\u00ceR\u00bb\u00df\u00a7\u0005C\u009f\u00dd";
                var6_17 = "\u008eQW\\\u0082\u0003W\u00ceR\u00bb\u00df\u00a7\u0005C\u009f\u00dd".length();
                var3_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var0_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var3_18 < var6_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var5_16.substring(var3_18, var3_18 += 8).getBytes("ISO-8859-1");
            v11 = var4_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var1_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        var26_22 = new KProperty[3];
        5076870441552829173L ^ var20;
        6453658511239593822L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(TraceThrough.class, "attackEntities", "getAttackEntities()Z", 0));
        5102182517567107613L ^ var20;
        584494567333253643L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(TraceThrough.class, "ignoreEntities", "getIgnoreEntities()Z", 0));
        6207898581874740058L ^ var20;
        7548561835102147652L ^ var20;
        var26_22[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(TraceThrough.class, "openContainers", "getOpenContainers()Z", 0));
        TraceThrough.s = var26_22;
        TraceThrough.I = new TraceThrough(var22Fixall);
        1241612977124984909L ^ var20;
        TraceThrough.A = SettingFactory.R(TraceThrough.I, "attack-entities", false, null, null, (int)var0_14[0], var24_2, null);
        1545841682727554004L ^ var20;
        TraceThrough.J = SettingFactory.R(TraceThrough.I, "ignore-entities", true, null, null, (int)var0_14[1], var24_2, null);
        1874586770320407372L ^ var20;
        TraceThrough.S = SettingFactory.R(TraceThrough.I, "open-containers", false, null, null, (int)var0_14[1], var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x65FB;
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
                throw new RuntimeException("su/catlean/TraceThrough", exception);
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
            TraceThrough.d[n11] = TraceThrough.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TraceThrough.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TraceThrough" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TraceThrough.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

