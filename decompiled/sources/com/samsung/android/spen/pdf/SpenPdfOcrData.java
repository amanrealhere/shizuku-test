package com.samsung.android.spen.pdf;

import android.graphics.Rect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfOcrData;", "", "blockList", "", "Lcom/samsung/android/spen/pdf/SpenPdfBlockInfo;", "validRect", "Landroid/graphics/Rect;", "version", "", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;Ljava/lang/String;)V", "getBlockList", "()Ljava/util/List;", "getValidRect", "()Landroid/graphics/Rect;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpenPdfOcrData {
    private final List<SpenPdfBlockInfo> blockList;
    private final Rect validRect;
    private final String version;

    public SpenPdfOcrData(List<SpenPdfBlockInfo> blockList, Rect validRect, String version) {
        AbstractC6405j.m14278f(blockList, "blockList");
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(version, "version");
        this.blockList = blockList;
        this.validRect = validRect;
        this.version = version;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpenPdfOcrData copy$default(SpenPdfOcrData spenPdfOcrData, List list, Rect rect, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = spenPdfOcrData.blockList;
        }
        if ((i11 & 2) != 0) {
            rect = spenPdfOcrData.validRect;
        }
        if ((i11 & 4) != 0) {
            str = spenPdfOcrData.version;
        }
        return spenPdfOcrData.copy(list, rect, str);
    }

    public final List<SpenPdfBlockInfo> component1() {
        return this.blockList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Rect getValidRect() {
        return this.validRect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final SpenPdfOcrData copy(List<SpenPdfBlockInfo> blockList, Rect validRect, String version) {
        AbstractC6405j.m14278f(blockList, "blockList");
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(version, "version");
        return new SpenPdfOcrData(blockList, validRect, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpenPdfOcrData)) {
            return false;
        }
        SpenPdfOcrData spenPdfOcrData = (SpenPdfOcrData) other;
        return AbstractC6405j.m14274b(this.blockList, spenPdfOcrData.blockList) && AbstractC6405j.m14274b(this.validRect, spenPdfOcrData.validRect) && AbstractC6405j.m14274b(this.version, spenPdfOcrData.version);
    }

    public final List<SpenPdfBlockInfo> getBlockList() {
        return this.blockList;
    }

    public final Rect getValidRect() {
        return this.validRect;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + ((this.validRect.hashCode() + (this.blockList.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpenPdfOcrData(blockList=");
        sb2.append(this.blockList);
        sb2.append(", validRect=");
        sb2.append(this.validRect);
        sb2.append(", version=");
        return AbstractC8471a.m17550k(sb2, this.version, ')');
    }
}
