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
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.CloseSoundManagerEvent;
import su.catlean.api.event.events.client.PostTickEvent;
import su.catlean.FileUtil;
import su.catlean.SoundEntry;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.mixins.accessors.SoundEngineAccessor;
import su.catlean.mixins.accessors.SoundManagerAccessor;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Assistant;
import su.catlean.IClientService;

public final class ReflectionUtil22
implements IClientService {
    @NotNull
    public static final ReflectionUtil22 x;
    private static boolean r;
    @NotNull
    private static final SoundEntry L;
    @NotNull
    private static final SoundEntry z;
    @NotNull
    private static final SoundEntry I;
    @NotNull
    private static final SoundEntry A;
    @NotNull
    private static final SoundEntry V;
    @NotNull
    private static final SoundEntry d;
    @NotNull
    private static final SoundEntry J;
    @NotNull
    private static final SoundEntry S;
    @NotNull
    private static final SoundEntry M;
    @NotNull
    private static final SoundEntry h;
    @NotNull
    private static final SoundEntry Q;
    @NotNull
    private static final SoundEntry n;
    @NotNull
    private static final SoundEntry y;
    @NotNull
    private static final SoundEntry Y;
    @NotNull
    private static final SoundEntry b;
    @NotNull
    private static final SoundEntry F;
    @NotNull
    private static final SoundEntry P;
    @NotNull
    private static final SoundEntry t;
    @NotNull
    private static final SoundEntry D;
    @NotNull
    private static final SoundEntry Z;
    @NotNull
    private static final SoundEntry j;
    @NotNull
    private static final SoundEntry m;
    @NotNull
    private static final SoundEntry B;
    @NotNull
    private static final ReflectionUtil84 X;
    private static int[] E;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long g;
    private static final long i;

    private ReflectionUtil22() {
    }

    @NotNull
    public final SoundEntry S() {
        return A;
    }

    @NotNull
    public final SoundEntry b() {
        return V;
    }

    @NotNull
    public final SoundEntry G() {
        return d;
    }

    @NotNull
    public final SoundEntry H() {
        return J;
    }

    @NotNull
    public final SoundEntry a() {
        return S;
    }

    @NotNull
    public final SoundEntry d() {
        return M;
    }

    @NotNull
    public final SoundEntry t() {
        return h;
    }

    @NotNull
    public final SoundEntry k() {
        return Q;
    }

    @NotNull
    public final SoundEntry O() {
        return n;
    }

    @NotNull
    public final SoundEntry K() {
        return y;
    }

    @NotNull
    public final SoundEntry A() {
        return Y;
    }

    @NotNull
    public final SoundEntry J() {
        return b;
    }

    @NotNull
    public final SoundEntry m() {
        return F;
    }

    @NotNull
    public final SoundEntry C() {
        return P;
    }

    @NotNull
    public final SoundEntry V() {
        return t;
    }

    @NotNull
    public final SoundEntry f() {
        return D;
    }

    @NotNull
    public final SoundEntry W() {
        return m;
    }

    @NotNull
    public final SoundEntry z() {
        return B;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void E(long a, boolean crystal) {
        block22: {
            block23: {
                block20: {
                    block18: {
                        block19: {
                            block17: {
                                block16: {
                                    EnumHolder135 = a = ReflectionUtil22.a ^ a;
                                    var4_3 = EnumHolder135 ^ 114245907920121L;
                                    var6_4 = EnumHolder135 ^ 927879572552L;
                                    var8_5 = EnumHolder135 ^ 107612628320198L;
                                    var10_6 = ReflectionInterop.a("A", (long)5271860592546556425L, (long)a);
                                    try {
                                        try {
                                            Proxy = Assistant.K.Z(var4_3);
                                            if (var10_6 == null) break block16;
                                            if (!Proxy) break block17;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)5317157717671075297L, (long)a);
                                        }
                                        Proxy = ReflectionUtil22.X.C((int)ReflectionUtil22.g, var8_5);
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw ReflectionInterop.a("A", (Object)Internal36, (long)5317157717671075297L, (long)a);
                                    }
                                }
                                try {
                                    ReflectionUtil156 = var10_6;
                                    if (a >= 0L) {
                                        if (ReflectionUtil156 == null) break block18;
                                        if (Proxy) break block19;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)5317157717671075297L, (long)a);
                                }
                            }
                            return;
                        }
                        Proxy = crystal;
                    }
                    try {
                        try {
                            if (a <= 0L) break block20;
                            ReflectionUtil156 = var10_6;
lbl38:
                            // WatermarkWidget sources

                            if (ReflectionUtil156 == null) break block20;
                            if (Proxy) {
                            }
                            ** GOTO lbl58
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)5317157717671075297L, (long)a);
                        }
                        Proxy = Random.Default.nextBoolean();
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)5317157717671075297L, (long)a);
                    }
                }
                try {
                    block21: {
                        try {
                            if (!Proxy) break block21;
                            ReflectionUtil22.j.S(var6_4);
                            if (a <= 0L) break block22;
                            if (var10_6 != null) break block23;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5317157717671075297L, (long)a);
                        }
                    }
                    ReflectionUtil22.Z.S(var6_4);
                }
                catch (NumberFormatException ItemUtil10) {
                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5317157717671075297L, (long)a);
                }
            }
            ReflectionUtil22.X.a();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void S(PostTickEvent var1Fixall) {
        block17: {
            block19: {
                block18: {
                    block16: {
                        EnumHolder135 = var2_2 = ReflectionUtil22.a ^ 109560970711018L;
                        var4_3 = EnumHolder135 ^ 85659138963528L;
                        Proxy = EnumHolder135 ^ 103475800525031L;
                        var6_4 = (int)(Proxy >>> 48);
                        var7_5 = (int)(Proxy << 16 >>> 48);
                        var8_6 = (int)(Proxy << 32 >>> 32);
                        var9_7 = EnumHolder135 ^ 126981075623512L;
                        ShaderManager = ReflectionInterop.a("A", (long)4267471680279369753L, (long)var2_2);
                        Internal36 = Mc.H((short)var6_4, (short)var7_5, var8_6).getSoundManager();
                        Intrinsics.checkNotNull(Internal36, (String)ReflectionUtil22.a("c", (int)13638, (long)(4972889611731247539L ^ var2_2)));
                        ReflectionUtil156 = ((SoundManagerAccessor)Internal36).getSoundEngine();
                        Intrinsics.checkNotNull(ReflectionUtil156, (String)ReflectionUtil22.a("c", (int)12286, (long)(2401914304032750350L ^ var2_2)));
                        var12_8 = (SoundEngineAccessor)ReflectionUtil156;
                        var11_9 = ShaderManager;
                        try {
                            try {
                                EnumHolder136 = ReflectionUtil22.r;
                                if (var11_9 == null) break block16;
                                if (EnumHolder136) break block17;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)4312800690839465969L, (long)var2_2);
                            }
                            EnumHolder136 = var12_8.isLoaded();
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)4312800690839465969L, (long)var2_2);
                        }
                    }
                    try {
                        try {
                            try {
                                if (var11_9 == null) break block18;
                                if (!EnumHolder136) break block17;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)4312800690839465969L, (long)var2_2);
                            }
                            ReflectionUtil22.r = true;
                            if (var11_9 == null) break block19;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)4312800690839465969L, (long)var2_2);
                        }
                        EnumHolder136 = FileUtil.S.O().A(var4_3).k();
                    }
                    catch (NumberFormatException v10) {
                        throw ReflectionInterop.a("A", (Object)v10, (long)4312800690839465969L, (long)var2_2);
                    }
                }
                try {
                    if (!EnumHolder136) {
                        ReflectionUtil22.I.S(var9_7);
                    }
                    ** GOTO lbl58
                }
                catch (NumberFormatException v11) {
                    throw ReflectionInterop.a("A", (Object)v11, (long)4312800690839465969L, (long)var2_2);
                }
            }
            try {
                if (var11_9 != null) break block17;
lbl58:
                // WatermarkWidget sources

                ReflectionUtil22.L.S(var9_7);
            }
            catch (NumberFormatException v12) {
                throw ReflectionInterop.a("A", (Object)v12, (long)4312800690839465969L, (long)var2_2);
            }
        }
    }

    @Flow
    private final void L(CloseSoundManagerEvent closeSoundManagerEvent) {
        long l10 = a ^ 0x361E3D793048L;
        long l11 = l10 ^ 0x26C60E2361FAL;
        z.S(l11);
        Thread.sleep(i);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        ReflectionUtil22.a = KeyCombiner.a(376084154386661732L, 3585729396890838227L, MethodHandles.lookup().lookupClass()).a(217115078254889L);
                        var19 = ReflectionUtil22.a ^ 72487869281943L;
                        var21Fixall = var19 ^ 73565211762469L;
                        ReflectionUtil22.f = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)4812496728404177768L, (long)var19);
                        var10_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var19 >>> 56);
                        for (var11_3 = 1; var11_3 < 8; ++var11_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var11_3] = (byte)(var19 << var11_3 * 8 >>> 56);
                        }
                        var10_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var17_4 = new String[25];
                        var15_5 = 0;
                        var14_6 = "\u0000&\u00c8\u0014\u00ae\u00c1n\u008fE\u00b5\u0005\u00fc\u001cP\u00b1D\u0010\u000ba\u0014B\u00eeK\u00bf\u001f\u0086#z*\u001cp\u0004\u0096\u0018?\u0003\u001a\u008a\u0012\u00d4UO\u0002j\u00e2\u00f0\u00a5\u00f8\u00ae\u00f5)\\S\u00ac\u001a\u00d2Bq\u0010\u00fc\u0091\u00c9pP\u00d1v\u00d8k\u001f {H\u0093\u000e\u0005 \u00d5\u00d0B\u00b0\u00d9\u0017\u008dhn\u00c2\u009c[\u00c9.i\u0097\u00e9\u008e]{\u009c6\u000e\u00b2\b\u00abM\u00a0E$\u008a\u008b\u0018\u00c2\\hB$_\u0083x\u00af\u000fW%r-\u0098D`\u00b6\u00cd0\u009f\u00fe\u001fF \u00a0\u00cd\u00f0\u00e2p\u00e2[\u0096\u00a3\n%6\u0091+c\u000eI\u001d\u00ed\u00fb;b\u0018\u00f5\u00c6~\f\u00f6\fC\u00b1\u00a6 'rr9\u001a\u00f6?\u0090Mu\u009b\u00a8\u00e8\u0097\u00d5M1\u00c2\u0015\u00d7\u00acc\\\u00dc\u00db\u00d5\u00da\u0006\u0001\u009a\u00f0O\u0018d]xK\u0092?\u0093\u000eP\u009e\u00a8\u00f0b\u00065{?\u00cf\u00ed\u00dc\u00ee\u00c3\u00db\u00e1\u0088q\u009d\u00e2f\u00fa#\u00d0\u0019\u00cd|\u00da\u00d4\u0092h\u00ee|\u00f0\u00cd\u0082\u00aa<B\u001c\u00cd\u00b5?\u00ae\u001eAh\u00a9\u00de\u0000\u00e6uTECYLe\u009e+\u0083<8\u0083}\u00a6\u0002\u00f2\u009a\u001aM\u00f3hBjF\u00d8\u00c8\u001cF\u0004A\"aT\u00adS\u00ee\u00f9\u00ee\u00f0\u00d9\u009e\u00f2\u00ab\u00f3\u00e4\u00d1\u00c9i\u008f\"\u0089\u00aa\u00e1\u0002\u00cd\u00a7\u008f\u00a3I\u00d5\u00dc\u00c3RO\u00b5\u0087s\u00b9\u000f\u00cf\u001e\u00c3c\u0012\u009b\u00da\u0094Wps\u008cV\u00cbn\u0097\u0005\u0010\u00e3\u0019\u0014\u00b1\u0089@x\u0019\u0002\u00d1\u0084\u00edh#\u0010\u0091\u00da\u00f4?-\u00e8\u00ca\u00fe\u00f0\u009c\u00eb\u00fa\u00c0\u00f0\u0019w \u00d8\u0003\b\u00f8\u00d0\u00c00\u00f3W~?t\u0088\u0099\u00f5\u00fe\u00ac\u00a5d\u00f8Z\u0007\u00cfc\u00c5\u001bI\u001bRxe\u00bb\u0090\u00eb\u00b7\OBFSTR\u00a5\u00fb\u001fz\"\u0093]\u0007\u00c3X\u00e00\f\u0080g9rn\u008e\u00bd\u0014\u00b3~\u0015\u00f7\u00ef\u00cb9U\u00e5\u00e9o\u00b2\u00d9\u00f9v\u00cc/\u000et\u00d6\u00cb\u0006\u00a7c\u00be\u009d8\u00a3\\\u00f6\u00b1Sq\u00efe\u00d2\u00df>q'\u00ba\u0012,x\u00c7\u00c1\u00bbZ\u00c9s\u00d5\u0006f\u00e3\u0083&\u009d\u00bd\u00ff@\u00c3?\u0010r\u0081\u00d9 F\u009c\u00dd\u00bd\u0089\u00be\u00e5SU\u00a1\u00cf%\u00a2\u00c0\u00fa\u00c504p\u00d0\u0094\u00b1M~\u0015\u0080\u0015v\u00a6\u00ed\f\u00f0\u00adC\u0017]\u00f8\u0096\u00cc,\u0081\u00e7\u00dd\u00b8\u00ab}e>q\u0001\u00b9A\u00184\u00fcJ\u0080\u00cf.CZ\u00c5\u00b4\u00b7q\u0095\u00ad\"K\u00b6=\u0006~\u00120\u00ce+ W\u00f0\u00f5\u0001(\u00c6\u00ddL\u0088\u001d.\u00cc\u009a\u00c1\u0099\u0091\u00d8\u007f2~\u00b4\u0086R\u0091!`\u00ba\u00b1\u00da\u0015E\u00d2\u0018\u00ab\u008a\u00barg\u001c\u00b5_\u0007(\"\u00bc\u00c5B\u00a4\u00b7\u0011}\u00b4\u00f0s\u0092M; \u0010r^\u00c4\u00afN\u0019\nF!\u00c9\u00dbR\u008a\u00b1\u00d7\u00122\u0093F\u008er\u008a\u00b9\u0015\u00c2\u00fdu\u0013\u00ea\u0097\u00b3 \u00e4G\u00d2\u00b0iD\u00dc\u00fbH\u00a1\u00c8\u001eh\u0099(\u00b1\u00ce\u00b2\u00f2\u00ed43\u0091\u00fd\u00b5\u00b0:\u00b3\u00d1\u00b46\u0012 !~\u0098?\u001d\u0099\u00c7\u00e5\u008e)D;\u0004/{\u0013\u0015\u0011\u00f9\u00ecrB\u00a9^E3\u00e77\u0013\u00b7g\u00a1\u00188\u00ff\u00d0\u00db\u00f8;_l(\u00ff\u0095\u00d8?N\u0015\u00ae\u0010\u00f3\u008c\u0092lQ\u00c3\u00fe\u0010!\u0013\u009d\u0085\u0012\u00cf\u00a3 v\u00c4q\u00e1\u00f6\u009a\u0015\u00f3\u0018a\u009e\u00b4\u00f3\u00f2K\u00b1!Z\u0091\u0092\u00df9%\u000bGZ;\u008c\u0098\u00a5\u00f4a$\u0018\u00a5H\u00b1#\u00b4a\u001f+?\u00b2\u00f0\u001f\u00c0k\u00fd\u00fb\u001f\u00b7]\u00e9l/\u00fbj";
                        var16_7 = "\u0000&\u00c8\u0014\u00ae\u00c1n\u008fE\u00b5\u0005\u00fc\u001cP\u00b1D\u0010\u000ba\u0014B\u00eeK\u00bf\u001f\u0086#z*\u001cp\u0004\u0096\u0018?\u0003\u001a\u008a\u0012\u00d4UO\u0002j\u00e2\u00f0\u00a5\u00f8\u00ae\u00f5)\\S\u00ac\u001a\u00d2Bq\u0010\u00fc\u0091\u00c9pP\u00d1v\u00d8k\u001f {H\u0093\u000e\u0005 \u00d5\u00d0B\u00b0\u00d9\u0017\u008dhn\u00c2\u009c[\u00c9.i\u0097\u00e9\u008e]{\u009c6\u000e\u00b2\b\u00abM\u00a0E$\u008a\u008b\u0018\u00c2\\hB$_\u0083x\u00af\u000fW%r-\u0098D`\u00b6\u00cd0\u009f\u00fe\u001fF \u00a0\u00cd\u00f0\u00e2p\u00e2[\u0096\u00a3\n%6\u0091+c\u000eI\u001d\u00ed\u00fb;b\u0018\u00f5\u00c6~\f\u00f6\fC\u00b1\u00a6 'rr9\u001a\u00f6?\u0090Mu\u009b\u00a8\u00e8\u0097\u00d5M1\u00c2\u0015\u00d7\u00acc\\\u00dc\u00db\u00d5\u00da\u0006\u0001\u009a\u00f0O\u0018d]xK\u0092?\u0093\u000eP\u009e\u00a8\u00f0b\u00065{?\u00cf\u00ed\u00dc\u00ee\u00c3\u00db\u00e1\u0088q\u009d\u00e2f\u00fa#\u00d0\u0019\u00cd|\u00da\u00d4\u0092h\u00ee|\u00f0\u00cd\u0082\u00aa<B\u001c\u00cd\u00b5?\u00ae\u001eAh\u00a9\u00de\u0000\u00e6uTECYLe\u009e+\u0083<8\u0083}\u00a6\u0002\u00f2\u009a\u001aM\u00f3hBjF\u00d8\u00c8\u001cF\u0004A\"aT\u00adS\u00ee\u00f9\u00ee\u00f0\u00d9\u009e\u00f2\u00ab\u00f3\u00e4\u00d1\u00c9i\u008f\"\u0089\u00aa\u00e1\u0002\u00cd\u00a7\u008f\u00a3I\u00d5\u00dc\u00c3RO\u00b5\u0087s\u00b9\u000f\u00cf\u001e\u00c3c\u0012\u009b\u00da\u0094Wps\u008cV\u00cbn\u0097\u0005\u0010\u00e3\u0019\u0014\u00b1\u0089@x\u0019\u0002\u00d1\u0084\u00edh#\u0010\u0091\u00da\u00f4?-\u00e8\u00ca\u00fe\u00f0\u009c\u00eb\u00fa\u00c0\u00f0\u0019w \u00d8\u0003\b\u00f8\u00d0\u00c00\u00f3W~?t\u0088\u0099\u00f5\u00fe\u00ac\u00a5d\u00f8Z\u0007\u00cfc\u00c5\u001bI\u001bRxe\u00bb\u0090\u00eb\u00b7\OBFSTR\u00a5\u00fb\u001fz\"\u0093]\u0007\u00c3X\u00e00\f\u0080g9rn\u008e\u00bd\u0014\u00b3~\u0015\u00f7\u00ef\u00cb9U\u00e5\u00e9o\u00b2\u00d9\u00f9v\u00cc/\u000et\u00d6\u00cb\u0006\u00a7c\u00be\u009d8\u00a3\\\u00f6\u00b1Sq\u00efe\u00d2\u00df>q'\u00ba\u0012,x\u00c7\u00c1\u00bbZ\u00c9s\u00d5\u0006f\u00e3\u0083&\u009d\u00bd\u00ff@\u00c3?\u0010r\u0081\u00d9 F\u009c\u00dd\u00bd\u0089\u00be\u00e5SU\u00a1\u00cf%\u00a2\u00c0\u00fa\u00c504p\u00d0\u0094\u00b1M~\u0015\u0080\u0015v\u00a6\u00ed\f\u00f0\u00adC\u0017]\u00f8\u0096\u00cc,\u0081\u00e7\u00dd\u00b8\u00ab}e>q\u0001\u00b9A\u00184\u00fcJ\u0080\u00cf.CZ\u00c5\u00b4\u00b7q\u0095\u00ad\"K\u00b6=\u0006~\u00120\u00ce+ W\u00f0\u00f5\u0001(\u00c6\u00ddL\u0088\u001d.\u00cc\u009a\u00c1\u0099\u0091\u00d8\u007f2~\u00b4\u0086R\u0091!`\u00ba\u00b1\u00da\u0015E\u00d2\u0018\u00ab\u008a\u00barg\u001c\u00b5_\u0007(\"\u00bc\u00c5B\u00a4\u00b7\u0011}\u00b4\u00f0s\u0092M; \u0010r^\u00c4\u00afN\u0019\nF!\u00c9\u00dbR\u008a\u00b1\u00d7\u00122\u0093F\u008er\u008a\u00b9\u0015\u00c2\u00fdu\u0013\u00ea\u0097\u00b3 \u00e4G\u00d2\u00b0iD\u00dc\u00fbH\u00a1\u00c8\u001eh\u0099(\u00b1\u00ce\u00b2\u00f2\u00ed43\u0091\u00fd\u00b5\u00b0:\u00b3\u00d1\u00b46\u0012 !~\u0098?\u001d\u0099\u00c7\u00e5\u008e)D;\u0004/{\u0013\u0015\u0011\u00f9\u00ecrB\u00a9^E3\u00e77\u0013\u00b7g\u00a1\u00188\u00ff\u00d0\u00db\u00f8;_l(\u00ff\u0095\u00d8?N\u0015\u00ae\u0010\u00f3\u008c\u0092lQ\u00c3\u00fe\u0010!\u0013\u009d\u0085\u0012\u00cf\u00a3 v\u00c4q\u00e1\u00f6\u009a\u0015\u00f3\u0018a\u009e\u00b4\u00f3\u00f2K\u00b1!Z\u0091\u0092\u00df9%\u000bGZ;\u008c\u0098\u00a5\u00f4a$\u0018\u00a5H\u00b1#\u00b4a\u001f+?\u00b2\u00f0\u001f\u00c0k\u00fd\u00fb\u001f\u00b7]\u00e9l/\u00fbj".length();
                        var13_8 = 16;
                        var12_9 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var12_9;
                            ReflectionUtil156 = var14_6.substring(Internal36, Internal36 + var13_8);
                            EnumHolder136 = -1;
                            break block14;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var17_4[var15_5++] = ReflectionUtil22.a(var18_10).intern();
                            if ((var12_9 += var13_8) < var16_7) {
                                var13_8 = var14_6.charAt(var12_9);
                                ** continue;
                            }
                            var14_6 = "\u00e8J\u00829\u00d1LFu\u00b0M\u00cb\u008a!!\u00d7\u00b0a\u0088\u009e\u00a2\u0098\u0083\u00d7\u00d4R\b\u00d1\u0007\u00bcV\u00b38 >\u00f4 \u00c5\u00dd\u00d3\u0096\u00f1\u00b6{\u00de\u008c\u0094fd\u0005\u00b9\u008ec\u0010.\u0018W\u0019Y\u00b5\u00ba\u0016\u009c\u000b\u00e1Z";
                            var16_7 = "\u00e8J\u00829\u00d1LFu\u00b0M\u00cb\u008a!!\u00d7\u00b0a\u0088\u009e\u00a2\u0098\u0083\u00d7\u00d4R\b\u00d1\u0007\u00bcV\u00b38 >\u00f4 \u00c5\u00dd\u00d3\u0096\u00f1\u00b6{\u00de\u008c\u0094fd\u0005\u00b9\u008ec\u0010.\u0018W\u0019Y\u00b5\u00ba\u0016\u009c\u000b\u00e1Z".length();
                            var13_8 = 32;
                            var12_9 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var12_9;
                                ReflectionUtil156 = var14_6.substring(EnumHolder137, EnumHolder137 + var13_8);
                                EnumHolder136 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var17_4[var15_5++] = ReflectionUtil22.a(var18_10).intern();
                            if ((var12_9 += var13_8) < var16_7) {
                                var13_8 = var14_6.charAt(var12_9);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var18_10 = var10_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                ReflectionUtil22.c = var17_4;
                ReflectionUtil22.e = new String[25];
                var5_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var19 >>> 56);
                for (var6_12 = 1; var6_12 < 8; ++var6_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var6_12] = (byte)(var19 << var6_12 * 8 >>> 56);
                }
                break block16;
lbl68:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var5_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
            var7_13 = -5374845833647338726L;
            var9_14 = var5_11.doFinal(new byte[]{(byte)(var7_13 >>> 56), (byte)(var7_13 >>> 48), (byte)(var7_13 >>> 40), (byte)(var7_13 >>> 32), (byte)(var7_13 >>> 24), (byte)(var7_13 >>> 16), (byte)(var7_13 >>> 8), (byte)var7_13});
            ** while (true)
            ReflectionUtil22.g = ((long)var9_14[0] & 255L) << 56 | ((long)var9_14[1] & 255L) << 48 | ((long)var9_14[WatermarkWidget] & 255L) << 40 | ((long)var9_14[3] & 255L) << 32 | ((long)var9_14[4] & 255L) << 24 | ((long)var9_14[5] & 255L) << 16 | ((long)var9_14[6] & 255L) << 8 | (long)var9_14[7] & 255L;
            var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var19 >>> 56);
            for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                v12 = v12;
                v12[var1_16] = (byte)(var19 << var1_16 * 8 >>> 56);
            }
            break block17;
lbl89:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_15.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var2_17 = -271310042880258005L;
        var4_18 = var0_15.doFinal(new byte[]{(byte)(var2_17 >>> 56), (byte)(var2_17 >>> 48), (byte)(var2_17 >>> 40), (byte)(var2_17 >>> 32), (byte)(var2_17 >>> 24), (byte)(var2_17 >>> 16), (byte)(var2_17 >>> 8), (byte)var2_17});
        ** while (true)
        ReflectionUtil22.i = ((long)var4_18[0] & 255L) << 56 | ((long)var4_18[1] & 255L) << 48 | ((long)var4_18[WatermarkWidget] & 255L) << 40 | ((long)var4_18[3] & 255L) << 32 | ((long)var4_18[4] & 255L) << 24 | ((long)var4_18[5] & 255L) << 16 | ((long)var4_18[6] & 255L) << 8 | (long)var4_18[7] & 255L;
        ReflectionUtil22.x = new ReflectionUtil22();
        ReflectionUtil22.L = new SoundEntry((String)ReflectionUtil22.a("c", (int)16899, (long)(6911201239246647175L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.z = new SoundEntry((String)ReflectionUtil22.a("c", (int)24391, (long)(6960370868346958534L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.I = new SoundEntry((String)ReflectionUtil22.a("c", (int)4852, (long)(7150780794303872884L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.A = new SoundEntry((String)ReflectionUtil22.a("c", (int)2348, (long)(8035743963459806384L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.V = new SoundEntry((String)ReflectionUtil22.a("c", (int)9500, (long)(3369583722993109151L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.d = new SoundEntry((String)ReflectionUtil22.a("c", (int)492, (long)(6201126628483525758L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.J = new SoundEntry((String)ReflectionUtil22.a("c", (int)27613, (long)(2150157798894765644L ^ var19)), var21Fixall, 0.7f);
        ReflectionUtil22.S = new SoundEntry((String)ReflectionUtil22.a("c", (int)7059, (long)(7334729944135988761L ^ var19)), var21Fixall, 0.7f);
        ReflectionUtil22.M = new SoundEntry((String)ReflectionUtil22.a("c", (int)30245, (long)(625067867368987573L ^ var19)), var21Fixall, 0.7f);
        ReflectionUtil22.h = new SoundEntry((String)ReflectionUtil22.a("c", (int)29134, (long)(1761489365234162763L ^ var19)), var21Fixall, 0.7f);
        ReflectionUtil22.Q = new SoundEntry((String)ReflectionUtil22.a("c", (int)27401, (long)(2208094907665155723L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.n = new SoundEntry((String)ReflectionUtil22.a("c", (int)13975, (long)(6824836608912349968L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.y = new SoundEntry((String)ReflectionUtil22.a("c", (int)16915, (long)(202756081746882432L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.Y = new SoundEntry((String)ReflectionUtil22.a("c", (int)19601, (long)(7181805940766482711L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.b = new SoundEntry((String)ReflectionUtil22.a("c", (int)27385, (long)(6652569036388566902L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.F = new SoundEntry((String)ReflectionUtil22.a("c", (int)2505, (long)(3463109496322188383L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.P = new SoundEntry((String)ReflectionUtil22.a("c", (int)13143, (long)(54034027140505310L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.t = new SoundEntry((String)ReflectionUtil22.a("c", (int)17732, (long)(4902187566265051343L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.D = new SoundEntry((String)ReflectionUtil22.a("c", (int)7117, (long)(12314059412600410L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.Z = new SoundEntry((String)ReflectionUtil22.a("c", (int)31759, (long)(4959779306611609985L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.j = new SoundEntry((String)ReflectionUtil22.a("c", (int)25914, (long)(8303906012327413935L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.m = new SoundEntry((String)ReflectionUtil22.a("c", (int)7910, (long)(3426507072584151922L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.B = new SoundEntry((String)ReflectionUtil22.a("c", (int)20615, (long)(5487962598193052939L ^ var19)), var21Fixall, 1.0f);
        ReflectionUtil22.X = new ReflectionUtil84();
    }

    public static void h(int[] nArray) {
        E = nArray;
    }

    public static int[] i() {
        return E;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2EC7;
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
                throw new RuntimeException("su/catlean/ReflectionUtil22", exception);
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
            ReflectionUtil22.e[n11] = ReflectionUtil22.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil22.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil22.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

