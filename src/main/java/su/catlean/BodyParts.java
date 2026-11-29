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
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class BodyParts
extends Enum {
    @NotNull
    private final Function1 Q;
    @NotNull
    private final Function1 F;
    private final double f;
    private final double I;
    public static final BodyParts HEAD;
    public static final BodyParts BODY;
    public static final BodyParts LEFT_ARM;
    public static final BodyParts RIGHT_ARM;
    public static final BodyParts LEFT_LEG;
    public static final BodyParts RIGHT_LEG;
    private static final /* synthetic */ BodyParts[] m;
    private static final /* synthetic */ EnumEntries s;
    private static boolean l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BodyParts(double d10, double d11) {
        void var7_-1;
        void var4_3;
        void var2_-1;
        void var1_-1;
        this.Q = (Function1)d10;
        this.F = var4_3;
        this.f = d11;
        this.I = var7_-1;
    }

    @NotNull
    public final Function1 t() {
        return this.Q;
    }

    @NotNull
    public final Function1 p() {
        return this.F;
    }

    public final double Q() {
        return this.f;
    }

    public final double I() {
        return this.I;
    }

    public static BodyParts[] values() {
        return (BodyParts[])m.clone();
    }

    public static BodyParts valueOf(String value) {
        return Enum.valueOf(BodyParts.class, value);
    }

    @NotNull
    public static EnumEntries i() {
        return s;
    }

    private static final ModelPart a(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x662AD3E69E19L;
        long cfr_ignored_0 = 0x31BA4AE3919C076DL ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.head;
        long cfr_ignoredFixall = 0x72A6EF0B6EED3208L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "head");
        return modelPart;
    }

    private static final ModelPart c(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0xB3851D0BD51L;
        long cfr_ignored_0 = 0x31BA27F113AA2425L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.hat;
        long cfr_ignoredFixall = 0x7FE3F84277CDFC30L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "hat");
        return modelPart;
    }

    private static final ModelPart g(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x3AA4109FC9D9L;
        long cfr_ignored_0 = 0x5E602C229FCD2029L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.body;
        long cfr_ignoredFixall = 0x10F61DEBDE616774L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "body");
        return modelPart;
    }

    private static final ModelPart m(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x11A22794212EL;
        long cfr_ignored_0 = 0x31BA3D6B65EEB85AL ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.jacket;
        long cfr_ignoredFixall = 0x30A9B7C54CA3F3BAL ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "jacket");
        return modelPart;
    }

    private static final ModelPart G(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x25E778E51F9BL;
        long cfr_ignored_0 = 0x31BA092E3A9F86EFL ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.leftArm;
        long cfr_ignoredFixall = 0x5FEDF59AF4FDC4FEL ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "leftArm");
        return modelPart;
    }

    private static final ModelPart j(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0xE57F1A8946CL;
        long cfr_ignored_0 = 0x31BA229EB3D20D18L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.leftSleeve;
        long cfr_ignoredFixall = 0x7BDC6E2A791AE8CDL ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "leftSleeve");
        return modelPart;
    }

    private static final ModelPart k(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x5A1A384D4C64L;
        long cfr_ignored_0 = 0x31BA76D37A37D510L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.rightArm;
        long cfr_ignoredFixall = 0x7E5B45E8D03B2110L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "rightArm");
        return modelPart;
    }

    private static final ModelPart l(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x15DC2712C6B3L;
        long cfr_ignored_0 = 0x31BA391565685FC7L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.rightSleeve;
        long cfr_ignoredFixall = 0x14815368C94A375DL ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "rightSleeve");
        return modelPart;
    }

    private static final ModelPart A(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x15351C495944L;
        long cfr_ignored_0 = 0x31BA39FC5E33C030L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.leftLeg;
        long cfr_ignoredFixall = 0x65857FA43A38838EL ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "leftLeg");
        return modelPart;
    }

    private static final ModelPart h(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x6E09E270A9F5L;
        long cfr_ignored_0 = 0x31BA42C0A00A3081L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.leftPants;
        long cfr_ignoredFixall = 0x4B16EFE63F454E0L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "leftPants");
        return modelPart;
    }

    private static final ModelPart I(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x27ED3D1460D7L;
        long cfr_ignored_0 = 0x31BA0B247F6EF9A3L ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.rightLeg;
        long cfr_ignoredFixall = 0x62918F35954281D1L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "rightLeg");
        return modelPart;
    }

    private static final ModelPart H(PlayerEntityModel playerEntityModel) {
        long l10 = a ^ 0x793AC2C44BL;
        long cfr_ignored_0 = 0x31BA2CB078B85D3FL ^ l10;
        Intrinsics.checkNotNullParameter(playerEntityModel, "it");
        ModelPart modelPart = playerEntityModel.rightPants;
        long cfr_ignoredFixall = 0x7BFE36BB6C972F2L ^ l10;
        Intrinsics.checkNotNullExpressionValue(modelPart, "rightPants");
        return modelPart;
    }

    private static final /* synthetic */ BodyParts[] v(int n10, char c10, char c11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ a;
        BodyParts[] htArray = new BodyParts[(int)e];
        htArray[0] = HEAD;
        htArray[1] = BODY;
        htArray[WatermarkWidget] = LEFT_ARM;
        htArray[3] = RIGHT_ARM;
        htArray[4] = LEFT_LEG;
        htArray[5] = RIGHT_LEG;
        return htArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    BodyParts.a = KeyCombiner.a(173558495682307433L, 9036813948115405969L, MethodHandles.lookup().lookupClass()).a(171781706240791L);
                    var14 = BodyParts.a ^ 78227967955778L;
                    EnumHolder135 = var14 ^ 79601304215028L;
                    var16Fixall = (int)(EnumHolder135 >>> 32);
                    var17_2 = (int)(EnumHolder135 << 32 >>> 48);
                    var18_3 = (int)(EnumHolder135 << 48 >>> 48);
                    BodyParts.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (boolean)true, (long)-7415237682554384622L, (long)var14);
                    var5_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var14 >>> 56);
                    for (var6_5 = 1; var6_5 < 8; ++var6_5) {
                        Internal36 = Internal36;
                        Internal36[var6_5] = (byte)(var14 << var6_5 * 8 >>> 56);
                    }
                    var5_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var12_6 = new String[20];
                    var10_7 = 0;
                    var9_8 = "\u00fb/\u0082\u0082\u00d4\t$!\u0083\u0090\u00fdm\u0091J\u009e\nW\u008aJ&\n\u001436 \u0090\u00fdp\u0090\u00ad`#?\u00aaS\u00a5E\u00b0\u00a4\u00af\u00da\u008a\u00ba+\u00ec\u0091ph&R7\u0093\u0016Q\u00a2]\u00af \u00e8\u00a4\u0006\u00a5\u0083\u0085\u0093\u00fc\u001d\u0002\u0011\u0080/.\u0082\u009c\u00e2\u0013\t\u00194\u00cb>\u0017\u00c0p\u00ea\u00de\u009e\u0095,\u0094 j\t\u0095Fj\u00976\u00e1\u00b0\u008fl\u0093\u00ff1\u008a\u0004\t\u009a\u00b5\u0092!\u00cbA\u00daG\u00ed\u009d\u00a6,rN\u00fd\u0018>\u009c\u0090\u00cb\u00e7\u0082\u00b1\u009es\u0016\u00a2\u00c4\u0010\u0099\u0007`\u00a2R\u00c2o\u00eabm\t \u00ed\u00e6Ajb\u0080\u009e\u00f02\u00de\u0006^\u0010:#\u009f*r\u0093\u0007S^\u00df\u00bbm\u00bdIDI\u00db\u008d\u00ab\u0010_\u00c2\u000b;\u00fe0\u00e1\u00dfY\u00de\u00ba\u00b3fJ\u00cb\u00a3 Xrd\u00a4\u00af\u0018\u0091\u009b/\u00cfLatH]\u00f5\u00d3\u00a5\u009d\u0016\u00e3\u009cw\u00c6\u000e\u00db\u00ba\u0018\u00a9rW\u0097\u0010(W\u00c9\u00c6\u00c8\u00e0\u00898\u00b74\t\u0013T\u001c\u0092\u00b9\u0010\u00bc\u0006\u00fe\u001d\u009a\u001cT\u00ad\u0086\t\u0082\u00a3\u00a4L\u00df\u0006\u0010\u009f\u00a5\u00c4\u00d9\u00e4\u00d9G9\u00f9\u00bf\u00e8\u00f7\u00cf\u00ef\u0011\u00e4 ,\u0003\u00f2\u00ef:\u00fa~ \u00c8a*\u00ad\f\u001e\u00dc_+v:\u0095\u009e&\u00f8\u0016\u0019C\u007f( v\u00b0\u00e1\u0010\u000f\u00a0\u0086N\u0007\u009e\\\u0094J4/\u00c4\u00f6\u00b3\u0087c\u0018\u00ef)\u00de\u00b1mI_!\u008d\u00bb\u00e6\u0094\u00f9\u008f.\u00c7ZoD\u00fa\u001e\u00e9\u00d0\u00f8 S\u00f1a\u00b4\u009e#\u00b6\u009a\u001bn_m\u00acG\u0088\u0085\u00e1i\u0082D.K;\u00bd\u0085j\u0094\u0097\u00f95\u00a4\u009f\u0010\u0093\u008f}T\u00f6\u00abs\u001cR\u0094M\u008b\u0006\u0089\u00f1\u0087\u0010\u00ffI\u00ac\u00e5\u00c0+\u00c4\u00f1\u008b\u001a\u00c2MEM\u001c\u00cf\u0010V\f\u008b\u00f3\u0006\u00cd\u008cZ\u000f%Z\u00ab\r\\\u00d8^";
                    var11_9 = "\u00fb/\u0082\u0082\u00d4\t$!\u0083\u0090\u00fdm\u0091J\u009e\nW\u008aJ&\n\u001436 \u0090\u00fdp\u0090\u00ad`#?\u00aaS\u00a5E\u00b0\u00a4\u00af\u00da\u008a\u00ba+\u00ec\u0091ph&R7\u0093\u0016Q\u00a2]\u00af \u00e8\u00a4\u0006\u00a5\u0083\u0085\u0093\u00fc\u001d\u0002\u0011\u0080/.\u0082\u009c\u00e2\u0013\t\u00194\u00cb>\u0017\u00c0p\u00ea\u00de\u009e\u0095,\u0094 j\t\u0095Fj\u00976\u00e1\u00b0\u008fl\u0093\u00ff1\u008a\u0004\t\u009a\u00b5\u0092!\u00cbA\u00daG\u00ed\u009d\u00a6,rN\u00fd\u0018>\u009c\u0090\u00cb\u00e7\u0082\u00b1\u009es\u0016\u00a2\u00c4\u0010\u0099\u0007`\u00a2R\u00c2o\u00eabm\t \u00ed\u00e6Ajb\u0080\u009e\u00f02\u00de\u0006^\u0010:#\u009f*r\u0093\u0007S^\u00df\u00bbm\u00bdIDI\u00db\u008d\u00ab\u0010_\u00c2\u000b;\u00fe0\u00e1\u00dfY\u00de\u00ba\u00b3fJ\u00cb\u00a3 Xrd\u00a4\u00af\u0018\u0091\u009b/\u00cfLatH]\u00f5\u00d3\u00a5\u009d\u0016\u00e3\u009cw\u00c6\u000e\u00db\u00ba\u0018\u00a9rW\u0097\u0010(W\u00c9\u00c6\u00c8\u00e0\u00898\u00b74\t\u0013T\u001c\u0092\u00b9\u0010\u00bc\u0006\u00fe\u001d\u009a\u001cT\u00ad\u0086\t\u0082\u00a3\u00a4L\u00df\u0006\u0010\u009f\u00a5\u00c4\u00d9\u00e4\u00d9G9\u00f9\u00bf\u00e8\u00f7\u00cf\u00ef\u0011\u00e4 ,\u0003\u00f2\u00ef:\u00fa~ \u00c8a*\u00ad\f\u001e\u00dc_+v:\u0095\u009e&\u00f8\u0016\u0019C\u007f( v\u00b0\u00e1\u0010\u000f\u00a0\u0086N\u0007\u009e\\\u0094J4/\u00c4\u00f6\u00b3\u0087c\u0018\u00ef)\u00de\u00b1mI_!\u008d\u00bb\u00e6\u0094\u00f9\u008f.\u00c7ZoD\u00fa\u001e\u00e9\u00d0\u00f8 S\u00f1a\u00b4\u009e#\u00b6\u009a\u001bn_m\u00acG\u0088\u0085\u00e1i\u0082D.K;\u00bd\u0085j\u0094\u0097\u00f95\u00a4\u009f\u0010\u0093\u008f}T\u00f6\u00abs\u001cR\u0094M\u008b\u0006\u0089\u00f1\u0087\u0010\u00ffI\u00ac\u00e5\u00c0+\u00c4\u00f1\u008b\u001a\u00c2MEM\u001c\u00cf\u0010V\f\u008b\u00f3\u0006\u00cd\u008cZ\u000f%Z\u00ab\r\\\u00d8^".length();
                    var8_10 = 24;
                    var7_11 = -1;
lbl27:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var7_11;
                        EnumHolder136 = var9_8.substring(ReflectionUtil156, ReflectionUtil156 + var8_10);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl32:
                    // 1 sources

                    while (true) {
                        var12_6[var10_7++] = BodyParts.a(var13_12).intern();
                        if ((var7_11 += var8_10) < var11_9) {
                            var8_10 = var9_8.charAt(var7_11);
                            ** continue;
                        }
                        var9_8 = "\u00bf\u00cf@\u00dba\u00cbo\u00d8c\u00b33h;\u00c77|\u0010\u00c9\u00bc\u00c6c~\u0086\u00de\u00dc_\u0081z0$\u0080]!";
                        var11_9 = "\u00bf\u00cf@\u00dba\u00cbo\u00d8c\u00b33h;\u00c77|\u0010\u00c9\u00bc\u00c6c~\u0086\u00de\u00dc_\u0081z0$\u0080]!".length();
                        var8_10 = 16;
                        var7_11 = -1;
lbl41:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var7_11;
                            EnumHolder136 = var9_8.substring(ReflectionUtil157, ReflectionUtil157 + var8_10);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl46:
                    // 1 sources

                    while (true) {
                        var12_6[var10_7++] = BodyParts.a(var13_12).intern();
                        if ((var7_11 += var8_10) < var11_9) {
                            var8_10 = var9_8.charAt(var7_11);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_12 = var5_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                switch (EnumHolder137) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl58:
                    // 1 sources

                    ** continue;
                }
            }
            BodyParts.b = var12_6;
            BodyParts.c = new String[20];
            var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var14 >>> 56);
            for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                v10 = v10;
                v10[var1_14] = (byte)(var14 << var1_14 * 8 >>> 56);
            }
            break block14;
lbl72:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_15 = 5007427051214132834L;
        var4_16 = var0_13.doFinal(new byte[]{(byte)(var2_15 >>> 56), (byte)(var2_15 >>> 48), (byte)(var2_15 >>> 40), (byte)(var2_15 >>> 32), (byte)(var2_15 >>> 24), (byte)(var2_15 >>> 16), (byte)(var2_15 >>> 8), (byte)var2_15});
        ** while (true)
        BodyParts.e = ((long)var4_16[0] & 255L) << 56 | ((long)var4_16[1] & 255L) << 48 | ((long)var4_16[WatermarkWidget] & 255L) << 40 | ((long)var4_16[3] & 255L) << 32 | ((long)var4_16[4] & 255L) << 24 | ((long)var4_16[5] & 255L) << 16 | ((long)var4_16[6] & 255L) << 8 | (long)var4_16[7] & 255L;
        9176066224086546928L ^ var14;
        BodyParts.HEAD = new BodyParts("HEAD", 0, (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, c(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), 0.5, 0.25);
        864229358571226788L ^ var14;
        BodyParts.BODY = new BodyParts("BODY", 1, (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, g(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, m(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), 0.7, 0.WatermarkWidget);
        5969508716428413850L ^ var14;
        BodyParts.LEFT_ARM = new BodyParts("LEFT_ARM", WatermarkWidget, (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, G(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, j(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), 0.6, 0.WatermarkWidget);
        3756954537188062064L ^ var14;
        BodyParts.RIGHT_ARM = new BodyParts("RIGHT_ARM", 3, (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, k(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, l(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), 0.6, 0.WatermarkWidget);
        7137500625435236956L ^ var14;
        BodyParts.LEFT_LEG = new BodyParts("LEFT_LEG", 4, (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, A(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, h(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), 0.7, 0.WatermarkWidget);
        175283333079348002L ^ var14;
        BodyParts.RIGHT_LEG = new BodyParts("RIGHT_LEG", 5, (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, I(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), (Function1<PlayerEntityModel, ModelPart>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, H(net.minecraft.client.render.entity.model.PlayerEntityModel ), (Lnet/minecraft/client/render/entity/model/PlayerEntityModel;)Lnet/minecraft/client/model/ModelPart;)(), 0.7, 0.WatermarkWidget);
        BodyParts.m = BodyParts.v(var16Fixall, (char)var17_2, (char)var18_3);
        BodyParts.s = EnumEntriesKt.enumEntries((Enum[])BodyParts.m);
    }

    public static void l(boolean bl2) {
        l = bl2;
    }

    public static boolean C() {
        return l;
    }

    public static boolean q() {
        boolean bl2 = BodyParts.C();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw BodyParts.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E31;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BodyParts", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            BodyParts.c[n11] = BodyParts.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BodyParts.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BodyParts" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BodyParts.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

