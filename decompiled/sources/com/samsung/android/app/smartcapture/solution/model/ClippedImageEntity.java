package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/ClippedImageEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ClippedImageEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16664a;

    /* JADX INFO: renamed from: b */
    public final ObjectResult f16665b;

    /* JADX INFO: renamed from: c */
    public int f16666c;

    public ClippedImageEntity(Rect rect, ObjectResult objectResult) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f16664a = rect;
        this.f16665b = objectResult;
        this.f16666c = -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClippedImageEntity)) {
            return false;
        }
        ClippedImageEntity clippedImageEntity = (ClippedImageEntity) obj;
        return AbstractC6405j.m14274b(this.f16664a, clippedImageEntity.f16664a) && Float.compare(1.0f, 1.0f) == 0 && this.f16665b.equals(clippedImageEntity.f16665b) && this.f16666c == clippedImageEntity.f16666c;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16664a() {
        return this.f16664a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16666c) + ((this.f16665b.hashCode() + AbstractC0073a.m149a(1.0f, this.f16664a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        int i11 = this.f16666c;
        StringBuilder sb2 = new StringBuilder("ClippedImageEntity(rect=");
        sb2.append(this.f16664a);
        sb2.append(", confidence=1.0, objectResult=");
        sb2.append(this.f16665b);
        sb2.append(", index=");
        return AbstractC6317a.m14169m(sb2, i11, ")");
    }
}
