package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/IconEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class IconEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16682a;

    /* JADX INFO: renamed from: b */
    public final float f16683b;

    /* JADX INFO: renamed from: c */
    public final IconLabel f16684c;

    public IconEntity(Rect rect, float f11, IconLabel label) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(label, "label");
        this.f16682a = rect;
        this.f16683b = f11;
        this.f16684c = label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconEntity)) {
            return false;
        }
        IconEntity iconEntity = (IconEntity) obj;
        return AbstractC6405j.m14274b(this.f16682a, iconEntity.f16682a) && Float.compare(this.f16683b, iconEntity.f16683b) == 0 && this.f16684c == iconEntity.f16684c;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16759a() {
        return this.f16682a;
    }

    public final int hashCode() {
        return this.f16684c.hashCode() + AbstractC0073a.m149a(this.f16683b, this.f16682a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "IconEntity(rect=" + this.f16682a + ", confidence=" + this.f16683b + ", label=" + this.f16684c + ")";
    }
}
