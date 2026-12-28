package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/ObjectEntity;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ObjectEntity implements CategorizableScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16700a;

    /* JADX INFO: renamed from: b */
    public final float f16701b;

    /* JADX INFO: renamed from: c */
    public final ObjectCategory f16702c;

    public ObjectEntity(Rect rect, float f11, ObjectCategory category, int i11) {
        f11 = (i11 & 2) != 0 ? 1.0f : f11;
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(category, "category");
        this.f16700a = rect;
        this.f16701b = f11;
        this.f16702c = category;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity
    /* JADX INFO: renamed from: b */
    public final String mo7868b() {
        ObjectCategory.INSTANCE.getClass();
        ObjectCategory category = this.f16702c;
        AbstractC6405j.m14278f(category, "category");
        int i11 = ObjectCategory.Companion.WhenMappings.f16699a[category.ordinal()];
        if (i11 == 1) {
            return "fashion goods";
        }
        if (i11 == 2) {
            return "home goods";
        }
        if (i11 != 3) {
            return i11 != 4 ? "others" : "place";
        }
        return "food";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectEntity)) {
            return false;
        }
        ObjectEntity objectEntity = (ObjectEntity) obj;
        return AbstractC6405j.m14274b(this.f16700a, objectEntity.f16700a) && Float.compare(this.f16701b, objectEntity.f16701b) == 0 && this.f16702c == objectEntity.f16702c;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16759a() {
        return this.f16700a;
    }

    public final int hashCode() {
        return (this.f16702c.hashCode() + AbstractC0073a.m149a(this.f16701b, this.f16700a.hashCode() * 31, 31)) * 31;
    }

    public final String toString() {
        return "ObjectEntity(rect=" + this.f16700a + ", confidence=" + this.f16701b + ", category=" + this.f16702c + ", action=null)";
    }
}
