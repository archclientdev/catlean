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
import net.minecraft.util.Arm;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class EquipArmEvent
extends Event {
    @NotNull
    public static final EquipArmEvent INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ReadWriteProperty progress$delegate;
    public static Arm arm;

    private EquipArmEvent() {
    }

    public final float getProgress() {
        return ((Number)progress$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
    }

    public final void setProgress(float f10) {
        progress$delegate.setValue(this, $$delegatedProperties[0], Float.valueOf(f10));
    }

    @NotNull
    public final Arm getArm() {
        Arm arm = EquipArmEvent.arm;
        if (arm != null) {
            return arm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("arm");
        return null;
    }

    public final void setArm(@NotNull Arm arm) {
        Intrinsics.checkNotNullParameter(arm, "<set-?>");
        EquipArmEvent.arm = arm;
    }

    public final boolean call(float swingProgress, @NotNull Arm arm) {
        Intrinsics.checkNotNullParameter(arm, "arm");
        this.setCancelled(false);
        this.setProgress(swingProgress);
        this.setArm(arm);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(EquipArmEvent.class, "progress", "getProgress()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new EquipArmEvent();
        progress$delegate = Delegates.INSTANCE.notNull();
    }
}

