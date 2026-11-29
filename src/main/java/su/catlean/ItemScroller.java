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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.player.ClickSlotEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.MouseHandlerAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;

public final class ItemScroller
extends ModuleBase {
    @NotNull
    public static final ItemScroller e;
    static final KProperty[] w;
    @NotNull
    private static final LambdaFn29 l;
    private static boolean g;
    private static boolean J;
    @NotNull
    private static final ReflectionUtil84 m;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map n;

    private ItemScroller(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x19A0B73F62A8L;
        long cfr_ignored_0 = 0x550D9F05A52B25E8L ^ l10;
        super(l11, "item-scroller", CategoryRegistry.b(), null, 4, null);
    }

    public final int s(byte by2, long l10) {
        int n10;
        block4: {
            boolean bl2;
            long l11;
            block6: {
                block5: {
                    l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
                    long l12 = l11 ^ 0x1D17BA79063BL;
                    int n11 = (int)(l12 >>> 48);
                    int n12 = (int)(l12 << 16 >>> 48);
                    int n13 = (int)(l12 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)-723876118422891783L, (long)l11);
                    try {
                        try {
                            n10 = ((Number)l.k((short)n11, this, w[0], (short)n12, n13)).intValue();
                            if (ReflectionInterop.a("A", (long)-778603856719450021L, (long)l11) != null) break block4;
                            if (callSite == false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-773166648828140097L, (long)l11);
        }
        return n10;
    }

    public final void R(int a10, byte a11, int n10, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x4F5E4AE6ED96L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)-5896223541753393345L, (long)l10);
        try {
            l.P(this, n11, w[0], (short)n12, n10, (short)n13);
            if (callSite != false) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-5873260485841883706L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void P(ClickSlotEvent var1Fixall) {
        block60: {
            block62: {
                block61: {
                    block58: {
                        block53: {
                            block54: {
                                block56: {
                                    block55: {
                                        block51: {
                                            EnumHolder135 = var2_2 = ItemScroller.b ^ 125811116508831L;
                                            var4_3 = EnumHolder135 ^ 88619916917102L;
                                            var6_4 = EnumHolder135 ^ 12350499478476L;
                                            Proxy = EnumHolder135 ^ 133050503115342L;
                                            var8_5 = (int)(Proxy >>> 32);
                                            var9_6 = Proxy << 32 >>> 32;
                                            var11_7 = true;
                                            try {
                                                block52: {
                                                    try {
                                                        try {
                                                            try {
                                                                4751291597244414033L ^ var2_2;
                                                                ShaderManager = RenderUtil01.O(340, var4_3);
                                                                if (!var11_7) break block51;
                                                                if (ShaderManager) break block52;
                                                            }
                                                            catch (NumberFormatException Internal36) {
                                                                throw new NumberFormatException();
                                                            }
                                                            7794000205718509532L ^ var2_2;
                                                            ShaderManager = RenderUtil01.O(344, var4_3);
                                                            if (!var11_7) break block53;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!ShaderManager) break block54;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                792084704575610789L ^ var2_2;
                                                ShaderManager = RenderUtil01.O(341, var4_3);
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (!var11_7) break block55;
                                                if (!ShaderManager) {
                                                }
                                                ** GOTO lbl85
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            1856779752667115692L ^ var2_2;
                                            ShaderManager = RenderUtil01.O(345, var4_3);
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (!var11_7) break block53;
                                                    if (!ShaderManager) break block54;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
lbl85:
                                                // WatermarkWidget sources

                                                if (var1Fixall.getAction() != SlotActionType.THROW) break block54;
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                            ShaderManager = ItemScroller.J;
                                            if (!var11_7) break block53;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        if (ShaderManager) break block54;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                    v13 = ((Slot)Mc.f((long)var6_4).currentScreenHandler.slots.get(var1Fixall.getId())).getStack().getItem();
                                    2290363018283163860L ^ var2_2;
                                    Intrinsics.checkNotNullExpressionValue(v13, "getItem(...)");
                                    var12_8 = v13;
                                    ItemScroller.J = true;
                                    var14_11 = Mc.f((long)var6_4).currentScreenHandler.slots.size();
                                    for (var13_10 = 0; var13_10 < var14_11; ++var13_10) {
                                        block57: {
                                            try {
                                                try {
                                                    v14 = Intrinsics.areEqual(((Slot)Mc.f((long)var6_4).currentScreenHandler.slots.get(var13_10)).getStack().getItem(), var12_8);
                                                    if (!var11_7) break block56;
                                                    if (!var11_7) break block57;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!v14) continue;
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                            v17 = var13_10;
                                        }
                                        EntityUtil17.K(v17, 1, SlotActionType.THROW, false, var8_5, var9_6);
                                        if (var11_7) continue;
                                    }
                                    v14 = false;
                                }
                                ItemScroller.J = v14;
                            }
                            6985288992485062325L ^ var2_2;
                            ShaderManager = RenderUtil01.O(342, var4_3);
                        }
                        try {
                            block59: {
                                try {
                                    try {
                                        try {
                                            if (!var11_7) break block58;
                                            if (ShaderManager) break block59;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                        3758453392776941165L ^ var2_2;
                                        ShaderManager = RenderUtil01.O(346, var4_3);
                                        if (!var11_7) break block58;
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    if (!ShaderManager) break block60;
                                }
                                catch (NumberFormatException v20) {
                                    throw new NumberFormatException();
                                }
                            }
                            6970469563356896475L ^ var2_2;
                            ShaderManager = RenderUtil01.O(341, var4_3);
                        }
                        catch (NumberFormatException v21) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (!var11_7) break block61;
                            if (!ShaderManager) {
                            }
                            ** GOTO lbl205
                        }
                        catch (NumberFormatException v22) {
                            throw new NumberFormatException();
                        }
                        7576514048856167883L ^ var2_2;
                        ShaderManager = RenderUtil01.O(345, var4_3);
                    }
                    catch (NumberFormatException v23) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        try {
                            try {
                                if (!ShaderManager) break block60;
lbl205:
                                // WatermarkWidget sources

                                if (var1Fixall.getAction() != SlotActionType.THROW) break block60;
                            }
                            catch (NumberFormatException v24) {
                                throw new NumberFormatException();
                            }
                            v25 = ItemScroller.J;
                            if (!var11_7) break block62;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                        if (v25 != 0) break block60;
                    }
                    catch (NumberFormatException v27) {
                        throw new NumberFormatException();
                    }
                    ItemScroller.J = true;
                    v25 = 0;
                }
                catch (NumberFormatException v28) {
                    throw new NumberFormatException();
                }
            }
            var13_10 = Mc.f((long)var6_4).currentScreenHandler.slots.size();
            for (var12_9 = v1820196; var12_9 < var13_10; ++var12_9) {
                try {
                    EntityUtil17.K(var12_9, 1, SlotActionType.THROW, false, var8_5, var9_6);
                    if (var11_7) {
                        if (var11_7) continue;
                        break;
                    }
                    break block60;
                }
                catch (NumberFormatException v29) {
                    throw new NumberFormatException();
                }
            }
            ItemScroller.J = false;
        }
    }

    @Flow
    private final void i(InputEvent inputEvent) {
        block11: {
            boolean bl2;
            InputEvent inputEvent2;
            block12: {
                boolean bl3;
                block10: {
                    long l10 = b ^ 0x2CC601A70BAL;
                    bl3 = true;
                    try {
                        try {
                            inputEvent2 = inputEvent;
                            if (!bl3) break block10;
                            if (inputEvent2.getDevice() != InputEvent.Device.Mouse) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        inputEvent2 = inputEvent;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (!bl3) break block12;
                        if (inputEvent2.getKey() != 0) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    inputEvent2 = inputEvent;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                bl2 = inputEvent2.getAction() == InputEvent.Action.Press;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            g = bl2;
        }
    }

    @Flow
    private final void t(Render3DEvent render3DEvent) {
        block14: {
            ReflectionUtil84 iv2;
            block17: {
                boolean bl2;
                int n10;
                int n11;
                int n12;
                long l10;
                block16: {
                    boolean bl3;
                    long l11;
                    int n13;
                    long l12;
                    block15: {
                        long l13 = l10 = b ^ 0x14B545CF835CL;
                        long l14 = l13 ^ 0x3640858DFCADL;
                        long l15 = l13 ^ 0x4F70F2F82EDCL;
                        n12 = (int)(l15 >>> 48);
                        n11 = (int)(l15 << 16 >>> 48);
                        n10 = (int)(l15 << 32 >>> 32);
                        l12 = l13 ^ 0x3163CDFEBEDL;
                        long l16 = l13 ^ 0x3B52D28077BAL;
                        n13 = (int)(l16 >>> 56);
                        l11 = l16 << 8 >>> 8;
                        bl3 = false;
                        try {
                            try {
                                try {
                                    if (Mc.H((short)((short)n12), (short)((short)n11), (int)n10).currentScreen == null) break block14;
                                    bl2 = g;
                                    if (bl3) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl2) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            long cfr_ignored_0 = 0xC0A8B9B1F098C0FL ^ l10;
                            bl2 = RenderUtil01.O(340, l14);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (bl3) break block16;
                                if (!bl2) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            iv2 = m;
                            if (bl3) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignoredFixall = 0x5BF9B6A090E155F0L ^ l10;
                        bl2 = iv2.C(this.s((byte)n13, l11) + (int)(Random.Default.nextDouble() * (double)10), l12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!bl2) break block14;
                    Mouse mouse = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).mouse;
                    long cfr_ignored_2 = 0x2C9EDC71547BF51FL ^ l10;
                    Intrinsics.checkNotNull(mouse, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MouseHandlerAccessor");
                    ((MouseHandlerAccessor)mouse).iMouseClick(Mc.H((short)n12, (short)n11, n10).getWindow().getHandle(), new MouseInput(0, 0), 0);
                    Mouse mouse2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).mouse;
                    long cfr_ignored_3 = 0x8E6FFBB40941AFCL ^ l10;
                    Intrinsics.checkNotNull(mouse2, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MouseHandlerAccessor");
                    ((MouseHandlerAccessor)mouse2).iMouseClick(Mc.H((short)n12, (short)n11, n10).getWindow().getHandle(), new MouseInput(0, 1), 1);
                    iv2 = m;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            iv2.a();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemScroller.b = KeyCombiner.a(-1524403288518761587L, 7402650069056159367L, MethodHandles.lookup().lookupClass()).a(189876543577317L);
                        EnumHolder135 = var20 = ItemScroller.b ^ 133456317445172L;
                        var22Fixall = EnumHolder135 ^ 27999504958731L;
                        var24_2 = EnumHolder135 ^ 59509579222496L;
                        ItemScroller.f = new HashMap<K, V>(13);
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
                        var18_5 = new String[7];
                        var16_6 = 0;
                        var15_7 = "p\u00d9\u00ba\u00f7\u00f7\u00a45T|%-\u0098\u00f2\t\u0096\u008b\u009bJV&AutoSign#p\u00b0\u00ff\u00cajXb\u00e3\u00a1g+U{\u00bc\u009e\u00aa\u00b7\u00c5\u001e\u00b2\t\u00c6\u0098\u008d694m\u008d\u009ed\u00e7G\u0007[1Nb;n\u0085-p:lp\u001a\u00df\u00c0TT!R\u0096\u001a\u001e\u00d9\u00c2C\u000b\u001a\u0013\u00c5\u0086lz\u0099X\u007f7\u00ab\u00c2o\u00c7k\u0005:R\u001f\u00d7\u00f6\u0080\u00a5\u0088U-\u00a7\u00e7\u008fE{\u00d1\u000e\u00fb\u00f9}E:+\u009e\u00d6\u001d\u00eb\u00d6\u00e2\u00a8D\u00ef\"H\u00fc%Z\u0080\u001eK\u0083\u001e\u00bc\u008aL*\u00ec\u00ef\u0080*\u008cDu\u001b}8\u008b\u0014\u000e\u00f2}\u00b7G\u00cf|\u00f7-\u00a2|HG1p\u00d2\u008f\u00da 5\u00f3\u00ac\u00ec\u00c1\u0087<\u00861\u00e2h\u0019\u000f\u00bc\u0097O\f\u00e9\u008c\u00ecZ\u00a6\u0016v\u00e4x\u00e8\u00f3\u001f\u008a]dj\u0007\u00ddMh\u00cf\u0083\u00c2E\u0013s!\u00bbM\u00f0\u00f57FBC\t\u00df=4\u00a8\u0004\u00d4\u0088\u0001\u00be\u00ad8\u00bf\u00a4\u00e3U\u00cfa\u0083\u00a1\u00ef\u00ac\u008c\u009fD$\u00af\u00a8\u0019\u00ad\u008c\u00a5\b\u00d4+z\u00b1\u0010\u00cd'\u00b6r\u0095\u0087Y\u00d6X;2Ra_e\u000f \u0094\u00bcTE\u00e6O\u00d9\u00f7(5gium\u00af:\u00bd\u00d4\u00be\u00b8<\u0089N\u00b5<v\u00f4xZK\u0006| \u00e7\u00c6\u00fe\u000e\n\u00d1,.9(k{\u00de\u00a4\u00b5\u000e\u00fe\u00f7y\u0010P5\u00eeJb\u0095\u001c \u00b4\f\u00bcl";
                        var17_8 = "p\u00d9\u00ba\u00f7\u00f7\u00a45T|%-\u0098\u00f2\t\u0096\u008b\u009bJV&AutoSign#p\u00b0\u00ff\u00cajXb\u00e3\u00a1g+U{\u00bc\u009e\u00aa\u00b7\u00c5\u001e\u00b2\t\u00c6\u0098\u008d694m\u008d\u009ed\u00e7G\u0007[1Nb;n\u0085-p:lp\u001a\u00df\u00c0TT!R\u0096\u001a\u001e\u00d9\u00c2C\u000b\u001a\u0013\u00c5\u0086lz\u0099X\u007f7\u00ab\u00c2o\u00c7k\u0005:R\u001f\u00d7\u00f6\u0080\u00a5\u0088U-\u00a7\u00e7\u008fE{\u00d1\u000e\u00fb\u00f9}E:+\u009e\u00d6\u001d\u00eb\u00d6\u00e2\u00a8D\u00ef\"H\u00fc%Z\u0080\u001eK\u0083\u001e\u00bc\u008aL*\u00ec\u00ef\u0080*\u008cDu\u001b}8\u008b\u0014\u000e\u00f2}\u00b7G\u00cf|\u00f7-\u00a2|HG1p\u00d2\u008f\u00da 5\u00f3\u00ac\u00ec\u00c1\u0087<\u00861\u00e2h\u0019\u000f\u00bc\u0097O\f\u00e9\u008c\u00ecZ\u00a6\u0016v\u00e4x\u00e8\u00f3\u001f\u008a]dj\u0007\u00ddMh\u00cf\u0083\u00c2E\u0013s!\u00bbM\u00f0\u00f57FBC\t\u00df=4\u00a8\u0004\u00d4\u0088\u0001\u00be\u00ad8\u00bf\u00a4\u00e3U\u00cfa\u0083\u00a1\u00ef\u00ac\u008c\u009fD$\u00af\u00a8\u0019\u00ad\u008c\u00a5\b\u00d4+z\u00b1\u0010\u00cd'\u00b6r\u0095\u0087Y\u00d6X;2Ra_e\u000f \u0094\u00bcTE\u00e6O\u00d9\u00f7(5gium\u00af:\u00bd\u00d4\u00be\u00b8<\u0089N\u00b5<v\u00f4xZK\u0006| \u00e7\u00c6\u00fe\u000e\n\u00d1,.9(k{\u00de\u00a4\u00b5\u000e\u00fe\u00f7y\u0010P5\u00eeJb\u0095\u001c \u00b4\f\u00bcl".length();
                        var14_9 = 136;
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
                            var18_5[var16_6++] = ItemScroller.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u0016\u0012\u00dbS\u00e1\u009d\u00a1\u00bb\u00b3\u00a8\u00f8\u00ad{M\u00e7(\u0000\b\u00d7S\u0017\u008bG\u0082}U\u00e4m4h\u008b\u00eb\u0010\u0018\u00fb>\u00c5\f\u009ao\u00a6\u00c7\u0013\u00e3\u0094G\u0091Q%";
                            var17_8 = "\u0016\u0012\u00dbS\u00e1\u009d\u00a1\u00bb\u00b3\u00a8\u00f8\u00ad{M\u00e7(\u0000\b\u00d7S\u0017\u008bG\u0082}U\u00e4m4h\u008b\u00eb\u0010\u0018\u00fb>\u00c5\f\u009ao\u00a6\u00c7\u0013\u00e3\u0094G\u0091Q%".length();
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
                            var18_5[var16_6++] = ItemScroller.b(var19_11).intern();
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
                ItemScroller.c = var18_5;
                ItemScroller.d = new String[7];
                ItemScroller.n = new HashMap<K, V>(13);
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
                var6_14 = new long[13];
                var3_15 = 0;
                var4_16 = "\u00bd7s$;\u0017\u009d\u0087\t\u00ddx\u000b\r\u00a4\u0017\u0098\u00b8/\u00af\u00ec\u00d4\u00ee\u00bb\u0095\u00aeC\u00de[m\u0096\u00e3\u0006\u00cf\u00a0\rj\u0084MDv\u00af\t\u00c8\u00b2%\u00c0E`E\u0090!\u00ab\u00c7\u0000\u00d0\u008e'w\u00f0f\u00dd4b{P\u001b\u00dd\u00a7<\u0007\u00b0\u00f6W\u0010\u00cc\u00b3\\]\u009cQ\u0014R/:\u0002\u00994\u00f7";
                var5_17 = "\u00bd7s$;\u0017\u009d\u0087\t\u00ddx\u000b\r\u00a4\u0017\u0098\u00b8/\u00af\u00ec\u00d4\u00ee\u00bb\u0095\u00aeC\u00de[m\u0096\u00e3\u0006\u00cf\u00a0\rj\u0084MDv\u00af\t\u00c8\u00b2%\u00c0E`E\u0090!\u00ab\u00c7\u0000\u00d0\u008e'w\u00f0f\u00dd4b{P\u001b\u00dd\u00a7<\u0007\u00b0\u00f6W\u0010\u00cc\u00b3\\]\u009cQ\u0014R/:\u0002\u00994\u00f7".length();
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
                    var4_16 = "V{N\u00d8\u00a0+\u00d6\r\u00b0(u{\u00f7\u0001o\u0092";
                    var5_17 = "V{N\u00d8\u00a0+\u00d6\r\u00b0(u{\u00f7\u0001o\u0092".length();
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
        ItemScroller.i = var6_14;
        ItemScroller.k = new Integer[13];
        var26_22 = new KProperty[1];
        8396651352512566165L ^ var20;
        4055903704200119300L ^ var20;
        var26_22[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ItemScroller.class, "delay", "getDelay()I", 0));
        ItemScroller.w = var26_22;
        ItemScroller.e = new ItemScroller(var24_2);
        1908946507450402564L ^ var20;
        3109978074992839099L ^ var20;
        2794227105221818237L ^ var20;
        5196711110236662977L ^ var20;
        ItemScroller.l = SettingFactory.o(ItemScroller.e, "delay", 75, new IntRange(0, 200), var22Fixall, null, null, 24, null);
        ItemScroller.m = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x79D5;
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
                throw new RuntimeException("su/catlean/ItemScroller", exception);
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
            ItemScroller.d[n11] = ItemScroller.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemScroller.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemScroller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6656;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemScroller", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemScroller.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemScroller.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemScroller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemScroller.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemScroller.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

