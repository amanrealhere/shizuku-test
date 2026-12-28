package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/BarcodeEntity;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class BarcodeEntity implements CategorizableScreenEntity {

    /* JADX INFO: renamed from: a */
    public Rect f16647a;

    /* JADX INFO: renamed from: b */
    public final float f16648b;

    /* JADX INFO: renamed from: c */
    public final List f16649c;

    /* JADX INFO: renamed from: d */
    public String f16650d;

    /* JADX INFO: renamed from: e */
    public BarcodeType f16651e;

    /* JADX INFO: renamed from: f */
    public C13113q f16652f;

    /* JADX INFO: renamed from: g */
    public Uri f16653g;

    /* JADX INFO: renamed from: h */
    public final BarcodeUiResource f16654h;

    public BarcodeEntity(Rect rect, List list, String rawData, BarcodeType barcodeType, BarcodeUiResource barcodeUiResource, int i11) {
        C13113q c13113q = new C13113q();
        Uri EMPTY = Uri.EMPTY;
        AbstractC6405j.m14277e(EMPTY, "EMPTY");
        barcodeUiResource = (i11 & 128) != 0 ? new BarcodeUiResource("", "", "", C7339v.f30921a, "") : barcodeUiResource;
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(rawData, "rawData");
        AbstractC6405j.m14278f(barcodeType, "barcodeType");
        this.f16647a = rect;
        this.f16648b = 1.0f;
        this.f16649c = list;
        this.f16650d = rawData;
        this.f16651e = barcodeType;
        this.f16652f = c13113q;
        this.f16653g = EMPTY;
        this.f16654h = barcodeUiResource;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: a */
    public final boolean mo7867a() {
        return !this.f16654h.f16655a.isEmpty();
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity
    /* JADX INFO: renamed from: b */
    public final String mo7868b() {
        return "Barcode";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeEntity)) {
            return false;
        }
        BarcodeEntity barcodeEntity = (BarcodeEntity) obj;
        return AbstractC6405j.m14274b(this.f16647a, barcodeEntity.f16647a) && Float.compare(this.f16648b, barcodeEntity.f16648b) == 0 && AbstractC6405j.m14274b(this.f16649c, barcodeEntity.f16649c) && AbstractC6405j.m14274b(this.f16650d, barcodeEntity.f16650d) && this.f16651e == barcodeEntity.f16651e && AbstractC6405j.m14274b(this.f16652f, barcodeEntity.f16652f) && AbstractC6405j.m14274b(this.f16653g, barcodeEntity.f16653g) && AbstractC6405j.m14274b(this.f16654h, barcodeEntity.f16654h);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16759a() {
        return this.f16647a;
    }

    public final int hashCode() {
        return this.f16654h.hashCode() + ((this.f16653g.hashCode() + ((this.f16652f.f48318a.hashCode() + ((this.f16651e.hashCode() + AbstractC6317a.m14159c(AbstractC8471a.m17541b(AbstractC0073a.m149a(this.f16648b, this.f16647a.hashCode() * 31, 31), 31, this.f16649c), 31, this.f16650d)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Rect rect = this.f16647a;
        BarcodeType barcodeType = this.f16651e;
        int length = this.f16650d.length();
        List list = this.f16654h.f16655a;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BarcodeAction) it.next()).f16644c);
        }
        return "BarcodeEntity(rect=" + rect + ", confidence=" + this.f16648b + ", barcodeType=" + barcodeType + ", rawData=" + length + " chars, actions=" + arrayList + ")";
    }
}
