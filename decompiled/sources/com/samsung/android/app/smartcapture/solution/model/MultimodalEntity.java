package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/CategorizableScreenEntity;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class MultimodalEntity implements CategorizableScreenEntity {

    /* JADX INFO: renamed from: j */
    public static final Set f16685j;

    /* JADX INFO: renamed from: a */
    public final Rect f16686a;

    /* JADX INFO: renamed from: b */
    public float f16687b;

    /* JADX INFO: renamed from: c */
    public final Classification f16688c;

    /* JADX INFO: renamed from: d */
    public boolean f16689d;

    /* JADX INFO: renamed from: e */
    public final C13113q f16690e;

    /* JADX INFO: renamed from: f */
    public Uri f16691f;

    /* JADX INFO: renamed from: g */
    public final StructuredData f16692g;

    /* JADX INFO: renamed from: h */
    public List f16693h;

    /* JADX INFO: renamed from: i */
    public String f16694i;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity$Companion;", "", "<init>", "()V", "ALLOWED_CLASSIFICATION_CHN", "", "Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f16685j = AbstractC7329l.m15683Q(new Classification[]{Classification.BOARDING_PASS, Classification.EVENT, Classification.TRANSPORT, Classification.RESERVATION});
    }

    public MultimodalEntity(Rect rect, float f11, Classification category, boolean z9, C13113q jsonObject, Uri uri, StructuredData structuredData, List list, String str) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(category, "category");
        AbstractC6405j.m14278f(jsonObject, "jsonObject");
        this.f16686a = rect;
        this.f16687b = f11;
        this.f16688c = category;
        this.f16689d = z9;
        this.f16690e = jsonObject;
        this.f16691f = uri;
        this.f16692g = structuredData;
        this.f16693h = list;
        this.f16694i = str;
    }

    /* JADX INFO: renamed from: d */
    public static MultimodalEntity m7887d(MultimodalEntity multimodalEntity, Rect rect, StructuredData structuredData, int i11) {
        if ((i11 & 1) != 0) {
            rect = multimodalEntity.f16686a;
        }
        Rect rect2 = rect;
        float f11 = multimodalEntity.f16687b;
        Classification category = multimodalEntity.f16688c;
        boolean z9 = multimodalEntity.f16689d;
        C13113q jsonObject = multimodalEntity.f16690e;
        Uri imageUri = multimodalEntity.f16691f;
        if ((i11 & 64) != 0) {
            structuredData = multimodalEntity.f16692g;
        }
        List languages = multimodalEntity.f16693h;
        String solution = multimodalEntity.f16694i;
        multimodalEntity.getClass();
        AbstractC6405j.m14278f(rect2, "rect");
        AbstractC6405j.m14278f(category, "category");
        AbstractC6405j.m14278f(jsonObject, "jsonObject");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(languages, "languages");
        AbstractC6405j.m14278f(solution, "solution");
        return new MultimodalEntity(rect2, f11, category, z9, jsonObject, imageUri, structuredData, languages, solution);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: a */
    public final boolean mo7867a() {
        HashMap map = DeviceUtils.f12964a;
        if (FeatureUtils.m6379c()) {
            return f16685j.contains(this.f16688c);
        }
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity
    /* JADX INFO: renamed from: b */
    public final String mo7868b() {
        Classification.INSTANCE.getClass();
        Classification category = this.f16688c;
        AbstractC6405j.m14278f(category, "category");
        int i11 = Classification.Companion.WhenMappings.f16663a[category.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? "others" : "place";
        }
        return "music";
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: c */
    public final boolean mo7877c() {
        return this.f16692g != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultimodalEntity)) {
            return false;
        }
        MultimodalEntity multimodalEntity = (MultimodalEntity) obj;
        return AbstractC6405j.m14274b(this.f16686a, multimodalEntity.f16686a) && Float.compare(this.f16687b, multimodalEntity.f16687b) == 0 && this.f16688c == multimodalEntity.f16688c && this.f16689d == multimodalEntity.f16689d && AbstractC6405j.m14274b(this.f16690e, multimodalEntity.f16690e) && AbstractC6405j.m14274b(this.f16691f, multimodalEntity.f16691f) && AbstractC6405j.m14274b(this.f16692g, multimodalEntity.f16692g) && AbstractC6405j.m14274b(this.f16693h, multimodalEntity.f16693h) && AbstractC6405j.m14274b(this.f16694i, multimodalEntity.f16694i);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16686a() {
        return this.f16686a;
    }

    public final int hashCode() {
        int iHashCode = (this.f16691f.hashCode() + ((this.f16690e.f48318a.hashCode() + AbstractC0073a.m151c((this.f16688c.hashCode() + AbstractC0073a.m149a(this.f16687b, this.f16686a.hashCode() * 31, 31)) * 31, 31, this.f16689d)) * 31)) * 31;
        StructuredData structuredData = this.f16692g;
        return this.f16694i.hashCode() + AbstractC8471a.m17541b((iHashCode + (structuredData == null ? 0 : structuredData.hashCode())) * 31, 31, this.f16693h);
    }

    public final String toString() {
        return "Category: " + this.f16688c + ", rect: " + this.f16686a + ", hasStructuredData: " + (this.f16692g != null) + ", languages: " + this.f16693h + ", solution: " + this.f16694i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultimodalEntity(Rect rect, float f11, Classification classification, boolean z9, C13113q c13113q, StructuredData structuredData, int i11) {
        float f12 = (i11 & 2) != 0 ? 1.0f : f11;
        boolean z11 = (i11 & 8) != 0 ? false : z9;
        C13113q c13113q2 = (i11 & 16) != 0 ? new C13113q() : c13113q;
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        this(rect, f12, classification, z11, c13113q2, EMPTY, structuredData, C7339v.f30921a, "");
    }
}
