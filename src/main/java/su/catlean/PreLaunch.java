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

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import kotlin.Metadata;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import org.apache.commons.lang3.SystemUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ExcludeCommon;
import su.catlean.LoadingPanel;
import su.catlean.KeyCombiner;

@ExcludeCommon
@Metadata(EnumHolder90={WatermarkWidget, WatermarkWidget, 0}, k=1, Comparator21=48, PlayerHolder={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0003R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\b\u0010\t\u00a8\u0006\n"}, JsonUtil13={"Lsu/catlean/PreLaunch;", "Lnet/fabricmc/loader/api/entrypoint/PreLaunchEntrypoint;", "PreLaunch", "()V", "", "H", "onPreLaunch", "Ljavax/swing/JFrame;", "s", "Ljavax/swing/JFrame;", "catlean"})
public final class PreLaunch
implements PreLaunchEntrypoint {
    @NotNull
    public static final PreLaunch INSTANCE;
    @Nullable
    private static JFrame s;
    private static final long a;
    private static final String b;
    private static final long c;

    private PreLaunch() {
    }

    public final void H() {
        try {
            JFrame jFrame = s;
            if (jFrame != null) {
                jFrame.setVisible(false);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw PreLaunch.a(numberFormatException);
        }
    }

    public void onPreLaunch() {
        try {
            if (!SystemUtils.IS_OS_WINDOWS) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw PreLaunch.a(numberFormatException);
        }
        SwingUtilities.invokeLater(PreLaunch::V);
    }

    private static final void A(ActionEvent actionEvent) {
        block11: {
            boolean bl2;
            block10: {
                block8: {
                    block9: {
                        try {
                            try {
                                JFrame jFrame = s;
                                if (jFrame == null) break block8;
                                if (!jFrame.isVisible()) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw PreLaunch.a(numberFormatException);
                            }
                            bl2 = true;
                            break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw PreLaunch.a(numberFormatException);
                        }
                    }
                    bl2 = false;
                    break block10;
                }
                bl2 = false;
            }
            try {
                JFrame jFrame;
                try {
                    if (!bl2 || (jFrame = s) == null) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw PreLaunch.a(numberFormatException);
                }
                jFrame.repaint();
            }
            catch (NumberFormatException numberFormatException) {
                throw PreLaunch.a(numberFormatException);
            }
        }
    }

    private static final void V() {
        Serializable serializable;
        long l10 = a ^ 0x4A8AE5E38248L;
        JFrame jFrame = serializable = new JFrame(b);
        boolean bl2 = false;
        jFrame.setDefaultCloseOperation(WatermarkWidget);
        jFrame.getContentPane().add(LoadingPanel.INSTANCE);
        jFrame.pack();
        jFrame.setVisible(true);
        jFrame.setResizable(false);
        jFrame.setLayout(new GridLayout());
        jFrame.setLocationRelativeTo(null);
        s = serializable;
        jFrame = serializable = new Timer((int)c, PreLaunch::A);
        bl2 = false;
        ((Timer)((Object)jFrame)).setRepeats(true);
        ((Timer)((Object)jFrame)).start();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(1651361048916452963L, 1437113692946711671L, MethodHandles.lookup().lookupClass()).a(1985726356079L);
        long l10 = a ^ 0x7E21517CDCF6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        byte[] byArray3 = cipher.doFinal("\u0092\u00b3 a\u00bc\u00bd\u00f4.".getBytes("ISO-8859-1"));
        b = PreLaunch.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -2308901106572952648L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                c = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                INSTANCE = new PreLaunch();
                return;
            }
            byArray5 = byArray5;
            byArray5[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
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
}

