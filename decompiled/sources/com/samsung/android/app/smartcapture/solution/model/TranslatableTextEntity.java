package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TranslatableTextEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TranslatableTextEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16759a;

    /* JADX INFO: renamed from: b */
    public final TranslationConfig f16760b;

    /* JADX INFO: renamed from: c */
    public final boolean f16761c;

    public TranslatableTextEntity(Rect rect, TranslationConfig translationConfig, boolean z9) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(translationConfig, "translationConfig");
        this.f16759a = rect;
        this.f16760b = translationConfig;
        this.f16761c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslatableTextEntity)) {
            return false;
        }
        TranslatableTextEntity translatableTextEntity = (TranslatableTextEntity) obj;
        return AbstractC6405j.m14274b(this.f16759a, translatableTextEntity.f16759a) && Float.compare(1.0f, 1.0f) == 0 && AbstractC6405j.m14274b(this.f16760b, translatableTextEntity.f16760b) && this.f16761c == translatableTextEntity.f16761c;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16759a() {
        return this.f16759a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f16761c) + ((this.f16760b.hashCode() + AbstractC0073a.m149a(1.0f, this.f16759a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "TranslatableTextEntity(rect=" + this.f16759a + ", confidence=1.0, translationConfig=" + this.f16760b + ", isTranslatable=" + this.f16761c + ")";
    }
}
