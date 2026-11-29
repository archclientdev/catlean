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
package su.catlean.api.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class SwingArmEvent
extends Event {
    @NotNull
    public static final SwingArmEvent INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ReadWriteProperty swingProgress$delegate;
    public static MatrixStack matrices;
    @NotNull
    private static final ReadWriteProperty armX$delegate;
    public static Arm arm;

    private SwingArmEvent() {
    }

    public final float getSwingProgress() {
        return ((Number)swingProgress$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
    }

    public final void setSwingProgress(float f10) {
        swingProgress$delegate.setValue(this, $$delegatedProperties[0], Float.valueOf(f10));
    }

    @NotNull
    public final MatrixStack getMatrices() {
        MatrixStack matrixStack = matrices;
        if (matrixStack != null) {
            return matrixStack;
        }
        Intrinsics.throwUninitializedPropertyAccessException("matrices");
        return null;
    }

    public final void setMatrices(@NotNull MatrixStack matrixStack) {
        Intrinsics.checkNotNullParameter(matrixStack, "<set-?>");
        matrices = matrixStack;
    }

    private final int getArmX() {
        return ((Number)armX$delegate.getValue(this, $$delegatedProperties[1])).intValue();
    }

    private final void setArmX(int n10) {
        armX$delegate.setValue(this, $$delegatedProperties[1], n10);
    }

    @NotNull
    public final Arm getArm() {
        Arm arm = SwingArmEvent.arm;
        if (arm != null) {
            return arm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("arm");
        return null;
    }

    public final void setArm(@NotNull Arm arm) {
        Intrinsics.checkNotNullParameter(arm, "<set-?>");
        SwingArmEvent.arm = arm;
    }

    public final boolean call(float swingProgress, @NotNull MatrixStack matrices, int armX, @NotNull Arm arm) {
        Intrinsics.checkNotNullParameter(matrices, "matrices");
        Intrinsics.checkNotNullParameter(arm, "arm");
        this.setCancelled(false);
        this.setSwingProgress(swingProgress);
        this.setMatrices(matrices);
        this.setArm(arm);
        this.setArmX(armX);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(SwingArmEvent.class, "swingProgress", "getSwingProgress()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SwingArmEvent.class, "armX", "getArmX()I", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new SwingArmEvent();
        swingProgress$delegate = Delegates.INSTANCE.notNull();
        armX$delegate = Delegates.INSTANCE.notNull();
    }
}

