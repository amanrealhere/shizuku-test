package com.samsung.android.spen.pen.document;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0003*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0003H\u0002¨\u0006\u0005"}, m14256d2 = {"toCoreObjectList", "Ljava/util/ArrayList;", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "Lkotlin/collections/ArrayList;", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "SPenApi_release"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenObjectContainerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList<ISpenObjectBase> toCoreObjectList(ArrayList<SpenObjectBase> arrayList) {
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SpenObjectBase) it.next()).getCoreImpl());
        }
        return new ArrayList<>(arrayList2);
    }
}
