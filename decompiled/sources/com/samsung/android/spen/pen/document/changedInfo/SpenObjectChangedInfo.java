package com.samsung.android.spen.pen.document.changedInfo;

import android.graphics.RectF;
import com.samsung.android.spen.pen.document.ISpenObjectBase;
import com.samsung.android.spen.pen.document.ISpenObjectChangedInfo;
import com.samsung.android.spen.pen.document.SpenObjectBase;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R!\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0019j\b\u0012\u0004\u0012\u00020\u000f`\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/changedInfo/SpenObjectChangedInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenObjectChangedInfo;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenObjectChangedInfo;)V", "getCoreImpl", "()Lcom/samsung/android/spen/pen/document/ISpenObjectChangedInfo;", "type", "", "getType", "()I", "property", "getProperty", "objectBase", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "getObjectBase", "()Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "beforeRect", "Landroid/graphics/RectF;", "getBeforeRect", "()Landroid/graphics/RectF;", "afterRect", "getAfterRect", "objectList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getObjectList", "()Ljava/util/ArrayList;", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenObjectChangedInfo {
    public static final int CHANGED_BASE = 0;
    public static final int CHANGED_MAX = 5;
    public static final int CHANGED_OBJECT_LIST = 4;
    public static final int CHANGED_TEXT = 1;
    public static final int PROPERTY_FOCUS = 15;
    public static final int PROPERTY_MAX = 16;
    public static final int PROPERTY_RECT = 8;
    public static final int PROPERTY_UNDEFINED = 0;
    private final ISpenObjectChangedInfo coreImpl;

    public SpenObjectChangedInfo(ISpenObjectChangedInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final RectF getAfterRect() {
        RectF afterRect = this.coreImpl.getAfterRect();
        if (afterRect != null) {
            return new RectF(afterRect);
        }
        return null;
    }

    public final RectF getBeforeRect() {
        RectF beforeRect = this.coreImpl.getBeforeRect();
        if (beforeRect != null) {
            return new RectF(beforeRect);
        }
        return null;
    }

    public final ISpenObjectChangedInfo getCoreImpl() {
        return this.coreImpl;
    }

    public final SpenObjectBase getObjectBase() {
        ISpenObjectBase objectBase = this.coreImpl.getObjectBase();
        if (objectBase != null) {
            return SpenPageDoc.INSTANCE.wrap(objectBase);
        }
        return null;
    }

    public final ArrayList<SpenObjectBase> getObjectList() {
        List<ISpenObjectBase> objectList = this.coreImpl.getObjectList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
        Iterator<T> it = objectList.iterator();
        while (it.hasNext()) {
            arrayList.add(SpenPageDoc.INSTANCE.wrap((ISpenObjectBase) it.next()));
        }
        return new ArrayList<>(arrayList);
    }

    public final int getProperty() {
        return this.coreImpl.getProperty();
    }

    public final int getType() {
        return this.coreImpl.getType();
    }
}
