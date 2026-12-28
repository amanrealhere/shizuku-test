package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TextEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TextEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16754a;

    /* JADX INFO: renamed from: b */
    public final OcrData f16755b;

    /* JADX INFO: renamed from: c */
    public final OcrData.BlockInfo f16756c;

    /* JADX INFO: renamed from: d */
    public final List f16757d;

    /* JADX INFO: renamed from: e */
    public final String f16758e;

    public TextEntity(Rect rect, OcrData ocrData, OcrData.BlockInfo blockInfo, List detectedLanguages, String str) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        AbstractC6405j.m14278f(blockInfo, "blockInfo");
        AbstractC6405j.m14278f(detectedLanguages, "detectedLanguages");
        this.f16754a = rect;
        this.f16755b = ocrData;
        this.f16756c = blockInfo;
        this.f16757d = detectedLanguages;
        this.f16758e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextEntity)) {
            return false;
        }
        TextEntity textEntity = (TextEntity) obj;
        return AbstractC6405j.m14274b(this.f16754a, textEntity.f16754a) && Float.compare(1.0f, 1.0f) == 0 && AbstractC6405j.m14274b(this.f16755b, textEntity.f16755b) && AbstractC6405j.m14274b(this.f16756c, textEntity.f16756c) && AbstractC6405j.m14274b(this.f16757d, textEntity.f16757d) && AbstractC6405j.m14274b(this.f16758e, textEntity.f16758e);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16700a() {
        return this.f16754a;
    }

    public final int hashCode() {
        return this.f16758e.hashCode() + AbstractC8471a.m17541b((this.f16756c.hashCode() + ((this.f16755b.hashCode() + AbstractC0073a.m149a(1.0f, this.f16754a.hashCode() * 31, 31)) * 31)) * 31, 31, this.f16757d);
    }

    public final String toString() {
        return "TextEntity(rect=" + this.f16754a + ", ocrData=" + this.f16755b.getBlockList().size() + " blocks, languages=" + this.f16757d + ", solution=" + this.f16758e + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextEntity(OcrData ocrData, OcrData.BlockInfo blockInfo) {
        this(ImageUtils.m6468e(null, blockInfo.getPoly()), ocrData, blockInfo, C7339v.f30921a, "");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        AbstractC6405j.m14278f(blockInfo, "blockInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextEntity(OcrData ocrData, OcrData.BlockInfo blockInfo, List detectedLanguages, String str) {
        this(ImageUtils.m6468e(null, blockInfo.getPoly()), ocrData, blockInfo, detectedLanguages, str);
        AbstractC6405j.m14278f(ocrData, "ocrData");
        AbstractC6405j.m14278f(blockInfo, "blockInfo");
        AbstractC6405j.m14278f(detectedLanguages, "detectedLanguages");
    }
}
