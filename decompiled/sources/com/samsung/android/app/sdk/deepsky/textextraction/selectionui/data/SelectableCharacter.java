package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data;

import android.graphics.Path;
import android.graphics.Point;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "", "", "data", "", "Landroid/graphics/Point;", "poly", "", "isVertical", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "originalCharInfo", "<init>", "(Ljava/lang/String;[Landroid/graphics/Point;ZLcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;)V", "Ljava/lang/String;", "getData", "()Ljava/lang/String;", "Z", "()Z", "setVertical", "(Z)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "getOriginalCharInfo", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "value", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "setPoly", "([Landroid/graphics/Point;)V", "isSelected", "setSelected", "Landroid/graphics/Path;", "path", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", "setPath", "(Landroid/graphics/Path;)V", "", "index", "I", "getIndex", "()I", "setIndex", "(I)V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SelectableCharacter {
    private final String data;
    private int index;
    private boolean isSelected;
    private boolean isVertical;
    private final OcrData.CharInfo originalCharInfo;
    private Path path;
    private Point[] poly;

    public SelectableCharacter(String data, Point[] poly, boolean z9, OcrData.CharInfo charInfo) {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(poly, "poly");
        this.data = data;
        this.isVertical = z9;
        this.originalCharInfo = charInfo;
        this.poly = poly;
        this.path = PointUtil.INSTANCE.createPathFromPoly(poly);
        this.index = -1;
    }

    public final String getData() {
        return this.data;
    }

    public final int getIndex() {
        return this.index;
    }

    public final OcrData.CharInfo getOriginalCharInfo() {
        return this.originalCharInfo;
    }

    public final Path getPath() {
        return this.path;
    }

    public final Point[] getPoly() {
        return this.poly;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: isVertical, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    public final void setIndex(int i11) {
        this.index = i11;
    }

    public final void setPoly(Point[] value) {
        AbstractC6405j.m14278f(value, "value");
        this.poly = value;
        this.path = PointUtil.INSTANCE.createPathFromPoly(value);
    }

    public final void setSelected(boolean z9) {
        this.isSelected = z9;
    }
}
