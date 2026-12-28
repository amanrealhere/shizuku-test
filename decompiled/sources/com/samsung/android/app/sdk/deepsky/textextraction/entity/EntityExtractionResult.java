package com.samsung.android.app.sdk.deepsky.textextraction.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;", "", "", "id", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityItem;", "items", "languageTags", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getLanguageTags", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class EntityExtractionResult {
    private final String id;
    private final List<EntityItem> items;
    private final String languageTags;

    public EntityExtractionResult(String id2, List<EntityItem> items, String languageTags) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(items, "items");
        AbstractC6405j.m14278f(languageTags, "languageTags");
        this.id = id2;
        this.items = items;
        this.languageTags = languageTags;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityExtractionResult)) {
            return false;
        }
        EntityExtractionResult entityExtractionResult = (EntityExtractionResult) other;
        return AbstractC6405j.m14274b(this.id, entityExtractionResult.id) && AbstractC6405j.m14274b(this.items, entityExtractionResult.items) && AbstractC6405j.m14274b(this.languageTags, entityExtractionResult.languageTags);
    }

    public final List<EntityItem> getItems() {
        return this.items;
    }

    public final String getLanguageTags() {
        return this.languageTags;
    }

    public int hashCode() {
        return this.languageTags.hashCode() + AbstractC8471a.m17541b(this.id.hashCode() * 31, 31, this.items);
    }

    public String toString() {
        String str = this.id;
        List<EntityItem> list = this.items;
        String str2 = this.languageTags;
        StringBuilder sb2 = new StringBuilder("EntityExtractionResult(id=");
        sb2.append(str);
        sb2.append(", items=");
        sb2.append(list);
        sb2.append(", languageTags=");
        return AbstractC0073a.m167s(sb2, str2, ")");
    }
}
