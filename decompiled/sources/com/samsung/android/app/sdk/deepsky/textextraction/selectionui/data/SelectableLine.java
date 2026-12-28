package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;", "", "data", "", "poly", "", "Landroid/graphics/Point;", "isVertical", "", "<init>", "(Ljava/lang/String;[Landroid/graphics/Point;Z)V", "getData", "()Ljava/lang/String;", "getPoly", "()[Landroid/graphics/Point;", "setPoly", "([Landroid/graphics/Point;)V", "[Landroid/graphics/Point;", "()Z", "setVertical", "(Z)V", "selectableWords", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "getSelectableWords", "()Ljava/util/List;", "getSelectableCharacters", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SelectableLine {
    private final String data;
    private boolean isVertical;
    private Point[] poly;
    private final List<SelectableWord> selectableWords;

    public SelectableLine(String data, Point[] poly, boolean z9) {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(poly, "poly");
        this.data = data;
        this.poly = poly;
        this.isVertical = z9;
        this.selectableWords = new ArrayList();
    }

    public final String getData() {
        return this.data;
    }

    public final Point[] getPoly() {
        return this.poly;
    }

    public final List<SelectableCharacter> getSelectableCharacters() {
        ArrayList arrayList = new ArrayList();
        Iterator<SelectableWord> it = this.selectableWords.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getSelectableCharacters());
        }
        return arrayList;
    }

    public final List<SelectableWord> getSelectableWords() {
        return this.selectableWords;
    }

    /* JADX INFO: renamed from: isVertical, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    public final void setPoly(Point[] pointArr) {
        AbstractC6405j.m14278f(pointArr, "<set-?>");
        this.poly = pointArr;
    }

    public final void setVertical(boolean z9) {
        this.isVertical = z9;
    }
}
