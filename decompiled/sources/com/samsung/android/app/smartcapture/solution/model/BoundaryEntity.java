package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/BoundaryEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class BoundaryEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16660a;

    /* JADX INFO: renamed from: b */
    public final float f16661b;

    /* JADX INFO: renamed from: c */
    public final BoundaryType f16662c;

    public BoundaryEntity(Rect rect, BoundaryType type) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(type, "type");
        this.f16660a = rect;
        this.f16661b = 1.0f;
        this.f16662c = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoundaryEntity)) {
            return false;
        }
        BoundaryEntity boundaryEntity = (BoundaryEntity) obj;
        return AbstractC6405j.m14274b(this.f16660a, boundaryEntity.f16660a) && Float.compare(this.f16661b, boundaryEntity.f16661b) == 0 && this.f16662c == boundaryEntity.f16662c;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16660a() {
        return this.f16660a;
    }

    public final int hashCode() {
        return this.f16662c.hashCode() + AbstractC0073a.m149a(this.f16661b, this.f16660a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BoundaryEntity(rect=" + this.f16660a + ", confidence=" + this.f16661b + ", type=" + this.f16662c + ")";
    }

    public /* synthetic */ BoundaryEntity(Rect rect) {
        this(rect, BoundaryType.UNKNOWN);
    }
}
