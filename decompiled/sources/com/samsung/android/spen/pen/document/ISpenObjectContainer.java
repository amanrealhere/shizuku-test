package com.samsung.android.spen.pen.document;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H&J$\u0010\u0013\u001a\u00020\u00142\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H&J$\u0010\u0018\u001a\u00020\u00142\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017H&J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001a\u001a\u00020\u0012H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenObjectContainer;", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "objectList", "", "getObjectList", "()Ljava/util/List;", "ungroupEnabled", "", "getUngroupEnabled", "()Z", "setUngroupEnabled", "(Z)V", "invisibleChildResizeEnabled", "getInvisibleChildResizeEnabled", "setInvisibleChildResizeEnabled", "enable", "createObject", "type", "", "appendObject", "", "obj", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "removeObject", "getObject", "index", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenObjectContainer extends ISpenObjectBase {
    void appendObject(ISpenObjectBase obj);

    void appendObject(ArrayList<ISpenObjectBase> objectList);

    ISpenObjectBase createObject(int type);

    boolean getInvisibleChildResizeEnabled();

    ISpenObjectBase getObject(int index);

    List<ISpenObjectBase> getObjectList();

    boolean getUngroupEnabled();

    void removeObject(ISpenObjectBase obj);

    void removeObject(ArrayList<ISpenObjectBase> objectList);

    boolean setInvisibleChildResizeEnabled(boolean enable);

    void setUngroupEnabled(boolean z9);
}
