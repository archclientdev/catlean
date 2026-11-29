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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.LivingEntityAccessor;
import su.catlean.mixins.accessors.MinecraftAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;

public final class NoDelay
extends ModuleBase {
    @NotNull
    public static final NoDelay R;
    static final /* synthetic */ KProperty[] S;
    @NotNull
    private static final LambdaFn29 X;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final BooleanSetting b;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;

    private NoDelay(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7A3123494126L;
        long cfr_ignored_0 = 0x744E05C107F8314EL ^ l10;
        super(l11, "no-delay", CategoryRegistry.e(), null, 4, null);
    }

    private final int e(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x28847605AA73L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n11, this, S[0], (short)n12, n13)).intValue();
    }

    private final boolean j(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7471E20B751AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, S[1], (short)n11, n12);
    }

    private final void b(boolean bl2, int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x277587ED2FF1L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        L.P(this, n12, S[1], (short)n13, bl2, (short)n14);
    }

    public final boolean U(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x615BFF42BE9CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, S[WatermarkWidget], (short)n11, n12);
    }

    public final void D(long a10, boolean bl2) {
        long l10 = (a10 = c ^ a10) ^ 0x52F274CAED81L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        o.P(this, n10, S[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6C120A99AA0FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, S[3], (short)n11, n12);
    }

    private final void Z(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0xA68EAA7ADA7L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        x.P(this, n10, S[3], (short)n11, bl2, (short)n12);
    }

    private final boolean R(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x2C1539730E40L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, S[4], (short)n11, n12);
    }

    private final void E(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7F2A055695L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        t.P(this, n10, S[4], (short)n11, bl2, (short)n12);
    }

    public final boolean k(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3466FD3901FCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, S[5], (short)n11, n12);
    }

    /*
     * WARNING - void declaration
     */
    public final void O(long a10, boolean bl2) {
        long l10 = (a10 = c ^ a10) ^ 0x2C7539050DF7L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)5644975620994559524L, (long)a10);
        try {
            b.P(this, n10, S[5], (short)n11, bl2, (short)n12);
            if (ReflectionInterop.a("A", (long)5685773505475988365L, (long)a10) == null) {
                void var7_7;
                ReflectionInterop.a("A", (int)(++var7_7), (long)5675247208915387230L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void D(@NotNull PlayerUpdateEvent e10) {
        int n10;
        long l10;
        block22: {
            MinecraftAccessor minecraftAccessor;
            int n11;
            int n12;
            int n13;
            block23: {
                int n14;
                int n15;
                int n16;
                int n17;
                block21: {
                    block19: {
                        long l11;
                        long l12;
                        block20: {
                            long l13 = l10 = c ^ 0x6480744A55DBL;
                            long l14 = l13 ^ 0x2201BB77D21CL;
                            l12 = l13 ^ 0xAC38967B4A2L;
                            l11 = l13 ^ 0x7E234DE2113AL;
                            long l15 = l13 ^ 0x7EF42F790D75L;
                            n13 = (int)(l15 >>> 32);
                            n12 = (int)(l15 << 32 >>> 48);
                            n11 = (int)(l15 << 48 >>> 48);
                            long l16 = l13 ^ 0x5CB1C71F61E9L;
                            n17 = (int)(l16 >>> 48);
                            n16 = (int)(l16 << 16 >>> 48);
                            n15 = (int)(l16 << 32 >>> 32);
                            Intrinsics.checkNotNullParameter(e10, "e");
                            n10 = 41;
                            try {
                                try {
                                    try {
                                        try {
                                            ClientPlayerEntity clientPlayerEntity = Mc.f(l11);
                                            long cfr_ignored_0 = 0x48DA168A1DFAF6E1L ^ l10;
                                            Intrinsics.checkNotNull(clientPlayerEntity, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.LivingEntityAccessor");
                                            n14 = ((LivingEntityAccessor)clientPlayerEntity).getLastJumpCooldown();
                                            if (n10 == 0) break block19;
                                            if (n14 <= 0) break block20;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n14 = this.j(l14) ? 1 : 0;
                                        if (n10 == 0) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n14 == 0) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                ClientPlayerEntity clientPlayerEntity = Mc.f(l11);
                                long cfr_ignoredFixall = 0x62E61D74DE20B2CBL ^ l10;
                                Intrinsics.checkNotNull(clientPlayerEntity, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.LivingEntityAccessor");
                                ((LivingEntityAccessor)clientPlayerEntity).setLastJumpCooldown(0);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        Item item = Mc.f(l11).getMainHandStack().getItem();
                        long cfr_ignored_2 = 0x1575BF1357A66C26L ^ l10;
                        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
                        n14 = this.q(item, l12) ? 1 : 0;
                    }
                    try {
                        try {
                            try {
                                if (n10 == 0) break block21;
                                if (n14 == 0) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            MinecraftClient minecraftClient = Mc.H((short)n17, (short)n16, n15);
                            long cfr_ignored_3 = 0x63529E6A7F348D08L ^ l10;
                            Intrinsics.checkNotNull(minecraftClient, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MinecraftAccessor");
                            minecraftAccessor = (MinecraftAccessor)minecraftClient;
                            if (n10 == 0) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n14 = minecraftAccessor.getUseCooldown();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n14 <= this.e(n13, (short)n12, (char)n11)) break block22;
                    MinecraftClient minecraftClient = Mc.H((short)n17, (short)n16, n15);
                    long cfr_ignored_4 = 0x6CBB67D73625DF59L ^ l10;
                    Intrinsics.checkNotNull(minecraftClient, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MinecraftAccessor");
                    minecraftAccessor = (MinecraftAccessor)minecraftClient;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            minecraftAccessor.setUseCooldown(this.e(n13, (short)n12, (char)n11));
        }
        try {
            if (n10 == 0) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)1305063720262816167L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final boolean q(Item item, long l10) {
        boolean bl2;
        block24: {
            block29: {
                block25: {
                    Item item2;
                    Item item3;
                    CallSite callSite;
                    long l11;
                    int n10;
                    long l12;
                    block26: {
                        long l13;
                        block22: {
                            block23: {
                                long l14 = l10 = c ^ l10;
                                long l15 = l14 ^ 0x5693EC77EBD3L;
                                l13 = l14 ^ 0x5BDA19ACFF40L;
                                l12 = l14 ^ 0x3AEEE0C54B3L;
                                long l16 = l14 ^ 0x1BDD2A465B0FL;
                                n10 = (int)(l16 >>> 48);
                                l11 = l16 << 16 >>> 16;
                                callSite = ReflectionInterop.a("A", (long)-2249326979778294387L, (long)l10);
                                try {
                                    try {
                                        try {
                                            item3 = item;
                                            if (callSite == false) break block22;
                                            if (!(item3 instanceof BlockItem)) break block23;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = this.U(l15);
                                        if (callSite == false) break block24;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block25;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            item3 = item;
                        }
                        try {
                            block27: {
                                try {
                                    try {
                                        try {
                                            item2 = Items.END_CRYSTAL;
                                            if (l10 <= 0L || callSite == false) break block26;
                                            if (item3 != item2) break block27;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = this.h(l13);
                                        if (callSite == false) break block24;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block25;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            item3 = item;
                            item2 = Items.EXPERIENCE_BOTTLE;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            block28: {
                                try {
                                    try {
                                        if (item3 != item2) break block28;
                                        bl2 = this.R((short)n10, l11);
                                        if (callSite == false) break block24;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block25;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl2 = this.k(l12);
                            if (callSite == false) break block24;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block24;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        NoDelay.c = KeyCombiner.a(1231270467095413926L, 8999004337705015889L, MethodHandles.lookup().lookupClass()).a(122883999761126L);
                        EnumHolder135 = var20 = NoDelay.c ^ 113076861636608L;
                        var22Fixall = EnumHolder135 ^ 111275533269133L;
                        var24_2 = EnumHolder135 ^ 81609905523290L;
                        var26_3 = EnumHolder135 ^ 72897398994507L;
                        NoDelay.f = new HashMap<K, V>(13);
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
                        var18_6 = new String[24];
                        var16_7 = 0;
                        var15_8 = "c\u00cf\u00a4\u008a\u0081\u008a,\u00cb\u00e2\u0095\b\u00ef\u00c6\u00c3\u001b/\u0010eL\u00f9\u00e4b\u00cf\u009a\u00b8.=\r\u00fc:\u00c5;u\u0010 \u000b9\u00b60\u00a07\u0082\u00ca\u0081\u0089\u0016Wpl7\u0010\u00b9\u0082gM\u00b83\u0089\u00bb\u00f9\u009b\u000b\u00fa\u00ba \u0091!\u0018\u0010\u00fc?\u00a8\u00ed\u009aN\u00cd(\u0085\u0084\u00b4\n\u0089\u00f4L\u00e3\u00ef\u00a9Ag\u00df\u00dd\u00a5\u00106V|\"\u0012\u00da\u00c3kh(s\u00d5\u00aa\u0091|t\u0010J\u00f3\u001dn\u00cd\u00bd\"\u001eY\f!t~\u009c,\u0099 77\u00b1\u00a7\u00ae\u00a1\u00d2\u00cc\u00cb\u00a7\u00d8\u00f9\u00aeN\u0001Kiep\u00e0Z\u008dK\u00c6\fIr\u00f7\u0099\u00cd\u0097\u00e8\u0010\u00d7\u0015\u00ee6\u009e\tD\\z\u00ab\u008aEC\t{\u00a2 2i\u0081\u00a9\u008eo\u00e1\u00c4\u0090Y9\fZ\u0010\u00af\u0016\u0099nc\u00fd\u007f\u001e*\u00be\u009c\u0097\u00ecw\u0014EB0\u0018\u00ec\u00f2$\u00f2\u0089D}\u001b\u00d1\u00ea\u00ee\u0001\u00de\u001eY\u0093\u00aeUe\fTG\u00cc\f \u0010\u00df\u008c\u0084\u00b5\u00e2\u0010z\u00b5\b\u00f5I\u008e\u00e5g\u0094D\u00e3\"\u001b+\u00f6\u00e2\u00c5\u007f\u001d\u00ce<(\u0099\u000f\u0003\u0010\u00a3\u00b67\u008a\u0085\t\u009e4\u0003\u0005y\u00f7\u00a1m\u00f6b\u0010\u00b3\t\u0016\u0006\u008a\u0093\u00e5\u0015h\u0096\u00fcH\u00ff?Z\u0012\u0080\u00ac4\u00d1R\u009a\u0001H\u00be\u0090p\u00b3\u00b6!\u00d1E\u0098\u00e01\u00e5\u00bb\u00b2yi\u00da\u0094\OBFSTR\u00a9\u001e\u00d9\u00aa\u00a8\u0091\\\t\u00c4'\u001e\u009e6\"\u00a2\u0016\u00cc\u009e\u00dd\u00b3\u009f\u00f5\u00fc\u00e7Q\u00d7\u00ef`\u00e3d\u00f34\u00af'\u0089\u00b2\u0019\u00bc\u00da!\u00a2\u00d7\u00d5\u00c9\u00d8\u00b5\u0014N<chN\u00aaK\u00c4\u008a(\u0098\u00c1K\u00d73\u008a\u00c8\u0082\u00a9\u00a1)\u00a2\u00fcc{MV\u0084GZC>\u0098\u00ae\u00a2\u00bd<;\u0000&\u009c\u0010\u00caC7\u0093\u00f1\\ \u0016\u0015J\u0095\u00e6\u0018@\u00cd\u00fd\u00aaR\u0015\u0088\u0080\u008c(\u00c7\u00fe\u00d6\u00eb\u0007\u000f\u00fav7T\u00a2\u00ae\u0080\u00fd |\u00fe[c\u0098r\u00c1\u0005t#\u001bGK\u00e4\r_\u00a0\u0081\u00fd[\u008c\u00b78v+\u00da\u00da\u0006u\u00c9\u00c9\u00f4 I\u00cdU$\n\u00d1g\u00bb\u00aa\u0096\u0094\u0015\u00ab\u001e:\u0005H\u001f^\u00af\u0080\u00bf\u0014\u00acp\n\u0012 INW\u00cf\u0080\u007f\u00a5\u00f7H\u00b9/z\t\u00bf>\u0098\u00f8\u00e6\u0019Ej\u0011\u000e\u0014\u00b1\u00dbk\u00b9\u00ab\u0003N\u00e7\u00ac\u00de\u00a0\u00b8I\u0090\u001d\u00e4\u008dm\u0001\f\u0003\\\u00fe\u0012\u00f9\u00b9g\u00a7\n{>\u00af\u0002\u00b4\u0000\u00d4\u0004\u00eb\u00ed\u00f2#\f\u00b0,Y=F:t\u00ba\u00d5\u00d0B\u00e5T\u00fbSV\u0098\u00e3\u0019\u00f7\u00c6\u0086L\u0094\u00ab\u0015\u001a\u00cb0/\u000b\u0011>@*R3\u00d0\u00eb@\u0093H\u00a7M\u00b6i\u00f6\u00ce\u00d0\u008e\u008a\u00be\u00a25\u008a0;\u00cf\n\u001c\u0005f\u00b6\u00b2\u00adia P\u000ff\u001c\u0087\u00b1\u0001\u0014\u00ff\r|\u0010\u008d\u00cf\u0019\u00b1\u0083\u00dc=\u00a2S\n\u0088\u00e4\u00d4\u00d3\u0082\u00b2Ub\u0095\u00a8\u0010V\u000b.\u00f0D\u00a0\u00c2\u0010,\u00c5>\u001a\u00cc\u00cb\u00b8 \u0088\u00b5\u0089\u001e\u00a2\u00b71\u00f1\u00cd\u00ef\u001eY\u00db\u0003\u0086\u00a4\u00bb\u0003\u00c6\u00fa~5\u00f47zj\u00cc\u00f8r\u009cJ\u00f8\u0016\u00d3?\u00de\u00abB\u00f9\u00eeZG\u00e4h!`\u00d2\u007f'\u0082g\u00cf\u0094\u00deo\u00ed#LAHQ\u00f5t\u00ace\u00d2\u00a3\u0016&\n\u0098\u00df\u00c6\u00a3\u0001\u00e8\u0094SA\u00f5Z\u00f7g\u00f3s\u00ea:u`}\u0097_\r1\u0098G\u00c7\\\u00e1|K\u00f19\u0091\u00cf\u00b3\u00cfR6 L(:\u00ca\u00c3\r\u0012V\u00edj\u0084E\u0086)\u0091\u00f7\u00af\u009b\u00b7c\u00e9\u00e2\u007f+\u00cc\u00ad\u00f5";
                        var17_9 = "c\u00cf\u00a4\u008a\u0081\u008a,\u00cb\u00e2\u0095\b\u00ef\u00c6\u00c3\u001b/\u0010eL\u00f9\u00e4b\u00cf\u009a\u00b8.=\r\u00fc:\u00c5;u\u0010 \u000b9\u00b60\u00a07\u0082\u00ca\u0081\u0089\u0016Wpl7\u0010\u00b9\u0082gM\u00b83\u0089\u00bb\u00f9\u009b\u000b\u00fa\u00ba \u0091!\u0018\u0010\u00fc?\u00a8\u00ed\u009aN\u00cd(\u0085\u0084\u00b4\n\u0089\u00f4L\u00e3\u00ef\u00a9Ag\u00df\u00dd\u00a5\u00106V|\"\u0012\u00da\u00c3kh(s\u00d5\u00aa\u0091|t\u0010J\u00f3\u001dn\u00cd\u00bd\"\u001eY\f!t~\u009c,\u0099 77\u00b1\u00a7\u00ae\u00a1\u00d2\u00cc\u00cb\u00a7\u00d8\u00f9\u00aeN\u0001Kiep\u00e0Z\u008dK\u00c6\fIr\u00f7\u0099\u00cd\u0097\u00e8\u0010\u00d7\u0015\u00ee6\u009e\tD\\z\u00ab\u008aEC\t{\u00a2 2i\u0081\u00a9\u008eo\u00e1\u00c4\u0090Y9\fZ\u0010\u00af\u0016\u0099nc\u00fd\u007f\u001e*\u00be\u009c\u0097\u00ecw\u0014EB0\u0018\u00ec\u00f2$\u00f2\u0089D}\u001b\u00d1\u00ea\u00ee\u0001\u00de\u001eY\u0093\u00aeUe\fTG\u00cc\f \u0010\u00df\u008c\u0084\u00b5\u00e2\u0010z\u00b5\b\u00f5I\u008e\u00e5g\u0094D\u00e3\"\u001b+\u00f6\u00e2\u00c5\u007f\u001d\u00ce<(\u0099\u000f\u0003\u0010\u00a3\u00b67\u008a\u0085\t\u009e4\u0003\u0005y\u00f7\u00a1m\u00f6b\u0010\u00b3\t\u0016\u0006\u008a\u0093\u00e5\u0015h\u0096\u00fcH\u00ff?Z\u0012\u0080\u00ac4\u00d1R\u009a\u0001H\u00be\u0090p\u00b3\u00b6!\u00d1E\u0098\u00e01\u00e5\u00bb\u00b2yi\u00da\u0094\OBFSTR\u00a9\u001e\u00d9\u00aa\u00a8\u0091\\\t\u00c4'\u001e\u009e6\"\u00a2\u0016\u00cc\u009e\u00dd\u00b3\u009f\u00f5\u00fc\u00e7Q\u00d7\u00ef`\u00e3d\u00f34\u00af'\u0089\u00b2\u0019\u00bc\u00da!\u00a2\u00d7\u00d5\u00c9\u00d8\u00b5\u0014N<chN\u00aaK\u00c4\u008a(\u0098\u00c1K\u00d73\u008a\u00c8\u0082\u00a9\u00a1)\u00a2\u00fcc{MV\u0084GZC>\u0098\u00ae\u00a2\u00bd<;\u0000&\u009c\u0010\u00caC7\u0093\u00f1\\ \u0016\u0015J\u0095\u00e6\u0018@\u00cd\u00fd\u00aaR\u0015\u0088\u0080\u008c(\u00c7\u00fe\u00d6\u00eb\u0007\u000f\u00fav7T\u00a2\u00ae\u0080\u00fd |\u00fe[c\u0098r\u00c1\u0005t#\u001bGK\u00e4\r_\u00a0\u0081\u00fd[\u008c\u00b78v+\u00da\u00da\u0006u\u00c9\u00c9\u00f4 I\u00cdU$\n\u00d1g\u00bb\u00aa\u0096\u0094\u0015\u00ab\u001e:\u0005H\u001f^\u00af\u0080\u00bf\u0014\u00acp\n\u0012 INW\u00cf\u0080\u007f\u00a5\u00f7H\u00b9/z\t\u00bf>\u0098\u00f8\u00e6\u0019Ej\u0011\u000e\u0014\u00b1\u00dbk\u00b9\u00ab\u0003N\u00e7\u00ac\u00de\u00a0\u00b8I\u0090\u001d\u00e4\u008dm\u0001\f\u0003\\\u00fe\u0012\u00f9\u00b9g\u00a7\n{>\u00af\u0002\u00b4\u0000\u00d4\u0004\u00eb\u00ed\u00f2#\f\u00b0,Y=F:t\u00ba\u00d5\u00d0B\u00e5T\u00fbSV\u0098\u00e3\u0019\u00f7\u00c6\u0086L\u0094\u00ab\u0015\u001a\u00cb0/\u000b\u0011>@*R3\u00d0\u00eb@\u0093H\u00a7M\u00b6i\u00f6\u00ce\u00d0\u008e\u008a\u00be\u00a25\u008a0;\u00cf\n\u001c\u0005f\u00b6\u00b2\u00adia P\u000ff\u001c\u0087\u00b1\u0001\u0014\u00ff\r|\u0010\u008d\u00cf\u0019\u00b1\u0083\u00dc=\u00a2S\n\u0088\u00e4\u00d4\u00d3\u0082\u00b2Ub\u0095\u00a8\u0010V\u000b.\u00f0D\u00a0\u00c2\u0010,\u00c5>\u001a\u00cc\u00cb\u00b8 \u0088\u00b5\u0089\u001e\u00a2\u00b71\u00f1\u00cd\u00ef\u001eY\u00db\u0003\u0086\u00a4\u00bb\u0003\u00c6\u00fa~5\u00f47zj\u00cc\u00f8r\u009cJ\u00f8\u0016\u00d3?\u00de\u00abB\u00f9\u00eeZG\u00e4h!`\u00d2\u007f'\u0082g\u00cf\u0094\u00deo\u00ed#LAHQ\u00f5t\u00ace\u00d2\u00a3\u0016&\n\u0098\u00df\u00c6\u00a3\u0001\u00e8\u0094SA\u00f5Z\u00f7g\u00f3s\u00ea:u`}\u0097_\r1\u0098G\u00c7\\\u00e1|K\u00f19\u0091\u00cf\u00b3\u00cfR6 L(:\u00ca\u00c3\r\u0012V\u00edj\u0084E\u0086)\u0091\u00f7\u00af\u009b\u00b7c\u00e9\u00e2\u007f+\u00cc\u00ad\u00f5".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = NoDelay.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00c1\u0017\u00ae\u00b0\u00dd\u00a4\u00a6\u00fd\u00d4\u00bf\u0001~8[x\u00f0\u00e5\u00a6 F\u009e\u00cf\u000f`\u000e\u000f-\u00f1\"S^\u0016\u0088\u00a3\u00a7\u00ae\u0088\u00cfn=\u00d7\u00b2S2\r\n\u00f4\u00c0\u0012j\u00c9\u0019<\u00959\u00cd,\u0016l\u00e1\u0080\u00c6.\u0003\u00a0\u00198x~\u0092{sE\u00a3{\u0092\u008aN\u0089\u00db\u00a3x\u00b7l\u0093f\u00a8\u008b\u00d1\u008f\u00dd3\u00c9\u00f4Y\u00bd\u009d\u00db,\u0012\u001ax\u00fb\"\u0086*\u00f1/\u00c6\u0094\u00e8\u00ad\u00c1\u007f\u00d2\u0088Y\u00a1 W.\u00ddE\u008am\u00b82\u00cf\u00c6\u0088]\u00cdaS\u001eF\u00b5%\n\u009f\u00b2V\u00c1\u00a6)\u0087\u00d7\u00a7^\u00d2}m]>\u008f\u00c8\u00e0\t\t\u00c1v]\u00d1d\u00b1\u0094\u00006T";
                            var17_9 = "\u00c1\u0017\u00ae\u00b0\u00dd\u00a4\u00a6\u00fd\u00d4\u00bf\u0001~8[x\u00f0\u00e5\u00a6 F\u009e\u00cf\u000f`\u000e\u000f-\u00f1\"S^\u0016\u0088\u00a3\u00a7\u00ae\u0088\u00cfn=\u00d7\u00b2S2\r\n\u00f4\u00c0\u0012j\u00c9\u0019<\u00959\u00cd,\u0016l\u00e1\u0080\u00c6.\u0003\u00a0\u00198x~\u0092{sE\u00a3{\u0092\u008aN\u0089\u00db\u00a3x\u00b7l\u0093f\u00a8\u008b\u00d1\u008f\u00dd3\u00c9\u00f4Y\u00bd\u009d\u00db,\u0012\u001ax\u00fb\"\u0086*\u00f1/\u00c6\u0094\u00e8\u00ad\u00c1\u007f\u00d2\u0088Y\u00a1 W.\u00ddE\u008am\u00b82\u00cf\u00c6\u0088]\u00cdaS\u001eF\u00b5%\n\u009f\u00b2V\u00c1\u00a6)\u0087\u00d7\u00a7^\u00d2}m]>\u008f\u00c8\u00e0\t\t\u00c1v]\u00d1d\u00b1\u0094\u00006T".length();
                            var14_10 = 32;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = NoDelay.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                NoDelay.d = var18_6;
                NoDelay.e = new String[24];
                var1_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_14 = 1; var2_14 < 8; ++var2_14) {
                    v10 = v10;
                    v10[var2_14] = (byte)(var20 << var2_14 * 8 >>> 56);
                }
                var1_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_15 = new long[4];
                var4_16 = 0;
                var5_17 = "\u001c@j\u00bbeb\u00faYZr\u0085\u008d\u008d\b\u00df\u0099";
                var6_18 = "\u001c@j\u00bbeb\u00faYZr\u0085\u008d\u008d\b\u00df\u0099".length();
                var3_19 = 0;
                while (true) {
                    var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
                    v11 = var0_15;
                    v12 = var4_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var3_19 < var6_18) ** continue;
                    var5_17 = "p\u0019\u0017\u00885\u00d4~\u008f\u001b;\u00f6\u0093SNQ7";
                    var6_18 = "p\u0019\u0017\u00885\u00d4~\u008f\u001b;\u00f6\u0093SNQ7".length();
                    var3_19 = 0;
                    while (true) {
                        var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
                        v11 = var0_15;
                        v12 = var4_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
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
                    if (var3_19 < var6_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var1_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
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
        var28_23 = new KProperty[(int)var0_15[3]];
        7308079565382713490L ^ var20;
        5835757828310829650L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(NoDelay.class, "delay", "getDelay()I", 0));
        4625378454350096903L ^ var20;
        6669063184375745473L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoDelay.class, "jump", "getJump()Z", 0));
        1696486219622973911L ^ var20;
        6462426334689898941L ^ var20;
        var28_23[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoDelay.class, "blocks", "getBlocks()Z", 0));
        2689306336207147786L ^ var20;
        1318087513307302367L ^ var20;
        var28_23[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoDelay.class, "crystals", "getCrystals()Z", 0));
        1618392083250830505L ^ var20;
        968142184160717116L ^ var20;
        var28_23[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoDelay.class, "xp", "getXp()Z", 0));
        3666772047069884734L ^ var20;
        9028457938226250118L ^ var20;
        var28_23[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoDelay.class, "all", "getAll()Z", 0));
        NoDelay.S = var28_23;
        NoDelay.R = new NoDelay(var24_2);
        1166322990721005780L ^ var20;
        NoDelay.X = SettingFactory.o(NoDelay.R, "delay", 1, new IntRange(0, 4), var22Fixall, null, null, (int)var0_15[0], null);
        7667647843432373096L ^ var20;
        NoDelay.L = SettingFactory.R(NoDelay.R, "jump", false, null, null, (int)var0_15[WatermarkWidget], var26_3, null);
        6179997920511614135L ^ var20;
        NoDelay.o = SettingFactory.R(NoDelay.R, "blocks", false, null, null, (int)var0_15[1], var26_3, null);
        5121875857424921065L ^ var20;
        NoDelay.x = SettingFactory.R(NoDelay.R, "crystals", false, null, null, (int)var0_15[1], var26_3, null);
        4222416083769645616L ^ var20;
        NoDelay.t = SettingFactory.R(NoDelay.R, "x-p", false, null, null, (int)var0_15[1], var26_3, null);
        7054495960324110104L ^ var20;
        NoDelay.b = SettingFactory.R(NoDelay.R, "all", true, null, null, (int)var0_15[1], var26_3, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x154E;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/NoDelay", exception);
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
            NoDelay.e[n11] = NoDelay.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoDelay.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoDelay" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoDelay.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

