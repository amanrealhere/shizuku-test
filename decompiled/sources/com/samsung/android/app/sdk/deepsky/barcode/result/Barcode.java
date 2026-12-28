package com.samsung.android.app.sdk.deepsky.barcode.result;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "", "rawData", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "uiResource", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/ActionUIResource;", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;Lcom/samsung/android/app/sdk/deepsky/barcode/result/ActionUIResource;)V", "getRawData", "()Ljava/lang/String;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getUiResource", "()Lcom/samsung/android/app/sdk/deepsky/barcode/result/ActionUIResource;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class Barcode {
    private final Point[] poly;
    private final String rawData;
    private final Rect rect;
    private final ActionUIResource uiResource;

    public Barcode(String rawData, Rect rect, Point[] poly, ActionUIResource uiResource) {
        AbstractC6405j.m14278f(rawData, "rawData");
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(uiResource, "uiResource");
        this.rawData = rawData;
        this.rect = rect;
        this.poly = poly;
        this.uiResource = uiResource;
    }

    public final Point[] getPoly() {
        return this.poly;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final ActionUIResource getUiResource() {
        return this.uiResource;
    }

    public /* synthetic */ Barcode(String str, Rect rect, Point[] pointArr, ActionUIResource actionUIResource, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? new Rect() : rect, (i11 & 4) != 0 ? new Point[0] : pointArr, (i11 & 8) != 0 ? new ActionUIResource(null, null, null, null, null, 31, null) : actionUIResource);
    }
}
