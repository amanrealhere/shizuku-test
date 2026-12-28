package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/HeroEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class HeroEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16677a;

    /* JADX INFO: renamed from: b */
    public final float f16678b;

    /* JADX INFO: renamed from: c */
    public final OnScreenEntity f16679c;

    /* JADX INFO: renamed from: d */
    public final SemanticText f16680d;

    /* JADX INFO: renamed from: e */
    public final SemanticImage f16681e;

    public /* synthetic */ HeroEntity(Rect rect, float f11, OnScreenEntity onScreenEntity) {
        this(rect, f11, onScreenEntity, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeroEntity)) {
            return false;
        }
        HeroEntity heroEntity = (HeroEntity) obj;
        return AbstractC6405j.m14274b(this.f16677a, heroEntity.f16677a) && Float.compare(this.f16678b, heroEntity.f16678b) == 0 && AbstractC6405j.m14274b(this.f16679c, heroEntity.f16679c) && AbstractC6405j.m14274b(this.f16680d, heroEntity.f16680d) && AbstractC6405j.m14274b(this.f16681e, heroEntity.f16681e);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16759a() {
        return this.f16677a;
    }

    public final int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.f16678b, this.f16677a.hashCode() * 31, 31);
        OnScreenEntity onScreenEntity = this.f16679c;
        int iHashCode = (iM149a + (onScreenEntity == null ? 0 : onScreenEntity.hashCode())) * 31;
        SemanticText semanticText = this.f16680d;
        int iHashCode2 = (iHashCode + (semanticText == null ? 0 : semanticText.hashCode())) * 31;
        SemanticImage semanticImage = this.f16681e;
        return iHashCode2 + (semanticImage != null ? semanticImage.hashCode() : 0);
    }

    public final String toString() {
        return "HeroEntity(rect=" + this.f16677a + ", confidence=" + this.f16678b + ", entity=" + this.f16679c + ", semanticText=" + this.f16680d + ", semanticImage=" + this.f16681e + ")";
    }

    public HeroEntity(Rect rect, float f11, OnScreenEntity onScreenEntity, SemanticText semanticText, SemanticImage semanticImage) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f16677a = rect;
        this.f16678b = f11;
        this.f16679c = onScreenEntity;
        this.f16680d = semanticText;
        this.f16681e = semanticImage;
    }
}
