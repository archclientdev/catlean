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

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class CrystalYOffsetEvent
extends Event {
    @NotNull
    public static final CrystalYOffsetEvent INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    private static float offset;
    @NotNull
    private static final ReadWriteProperty age$delegate;

    private CrystalYOffsetEvent() {
    }

    public final float getOffset() {
        return offset;
    }

    public final void setOffset(float f10) {
        offset = f10;
    }

    public final float getAge() {
        return ((Number)age$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
    }

    public final void setAge(float f10) {
        age$delegate.setValue(this, $$delegatedProperties[0], Float.valueOf(f10));
    }

    public final boolean call(float age) {
        this.setAge(age);
        this.setCancelled(false);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalYOffsetEvent.class, "age", "getAge()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new CrystalYOffsetEvent();
        age$delegate = Delegates.INSTANCE.notNull();
    }
}

