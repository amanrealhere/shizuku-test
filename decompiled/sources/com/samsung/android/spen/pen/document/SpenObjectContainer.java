package com.samsung.android.spen.pen.document;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\tB%\b\u0016\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f¢\u0006\u0004\b\u0004\u0010\rB-\b\u0016\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0001J\"\u0010\u001f\u001a\u00020 2\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\fJ\u000e\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0001J\"\u0010\"\u001a\u00020 2\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\fJ\u0010\u0010#\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u000bj\b\u0012\u0004\u0012\u00020\u0001`\f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenObjectContainer;", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "coreContainer", "Lcom/samsung/android/spen/pen/document/ISpenObjectContainer;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenObjectContainer;)V", "()V", "isTemplateObject", "", "(Z)V", "objectList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "(Ljava/util/ArrayList;Z)V", "getCoreContainer", "()Lcom/samsung/android/spen/pen/document/ISpenObjectContainer;", "getObjectList", "()Ljava/util/ArrayList;", "value", "ungroupEnabled", "getUngroupEnabled", "()Z", "setUngroupEnabled", "invisibleChildResizeEnabled", "getInvisibleChildResizeEnabled", "setInvisibleChildResizeEnabled", "enable", "createObject", "type", "", "appendObject", "", "obj", "removeObject", "getObject", "index", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenObjectContainer extends SpenObjectBase {
    private final ISpenObjectContainer coreContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenObjectContainer(ISpenObjectContainer coreContainer) {
        super(coreContainer);
        AbstractC6405j.m14278f(coreContainer, "coreContainer");
        this.coreContainer = coreContainer;
    }

    public final void appendObject(SpenObjectBase obj) {
        AbstractC6405j.m14278f(obj, "obj");
        this.coreContainer.appendObject(obj.getCoreImpl());
    }

    public final SpenObjectBase createObject(int type) {
        ISpenObjectBase iSpenObjectBaseCreateObject = this.coreContainer.createObject(type);
        if (iSpenObjectBaseCreateObject != null) {
            return SpenPageDoc.INSTANCE.wrap(iSpenObjectBaseCreateObject);
        }
        return null;
    }

    public final ISpenObjectContainer getCoreContainer() {
        return this.coreContainer;
    }

    public final boolean getInvisibleChildResizeEnabled() {
        return this.coreContainer.getInvisibleChildResizeEnabled();
    }

    public final SpenObjectBase getObject(int index) {
        ISpenObjectBase object = this.coreContainer.getObject(index);
        if (object != null) {
            return SpenPageDoc.INSTANCE.wrap(object);
        }
        return null;
    }

    public final ArrayList<SpenObjectBase> getObjectList() {
        List<ISpenObjectBase> objectList = this.coreContainer.getObjectList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
        Iterator<T> it = objectList.iterator();
        while (it.hasNext()) {
            arrayList.add(SpenPageDoc.INSTANCE.wrap((ISpenObjectBase) it.next()));
        }
        return new ArrayList<>(arrayList);
    }

    public final boolean getUngroupEnabled() {
        return this.coreContainer.getUngroupEnabled();
    }

    public final void removeObject(SpenObjectBase obj) {
        AbstractC6405j.m14278f(obj, "obj");
        this.coreContainer.removeObject(obj.getCoreImpl());
    }

    public final boolean setInvisibleChildResizeEnabled(boolean enable) {
        return this.coreContainer.setInvisibleChildResizeEnabled(enable);
    }

    public final void setUngroupEnabled(boolean z9) {
        this.coreContainer.setUngroupEnabled(z9);
    }

    public final void appendObject(ArrayList<SpenObjectBase> objectList) {
        this.coreContainer.appendObject(SpenObjectContainerKt.toCoreObjectList(objectList));
    }

    public final void removeObject(ArrayList<SpenObjectBase> objectList) {
        this.coreContainer.removeObject(SpenObjectContainerKt.toCoreObjectList(objectList));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectContainer() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectContainer iSpenObjectContainerCreateSpenObjectContainer = SpenLoader.INSTANCE.createSpenObjectContainer();
        AbstractC6405j.m14275c(iSpenObjectContainerCreateSpenObjectContainer);
        this(iSpenObjectContainerCreateSpenObjectContainer);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectContainer(boolean z9) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectContainer iSpenObjectContainerCreateSpenObjectContainer = SpenLoader.INSTANCE.createSpenObjectContainer(z9);
        AbstractC6405j.m14275c(iSpenObjectContainerCreateSpenObjectContainer);
        this(iSpenObjectContainerCreateSpenObjectContainer);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectContainer(ArrayList<SpenObjectBase> arrayList) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectContainer iSpenObjectContainerCreateSpenObjectContainer = SpenLoader.INSTANCE.createSpenObjectContainer(SpenObjectContainerKt.toCoreObjectList(arrayList));
        AbstractC6405j.m14275c(iSpenObjectContainerCreateSpenObjectContainer);
        this(iSpenObjectContainerCreateSpenObjectContainer);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectContainer(ArrayList<SpenObjectBase> arrayList, boolean z9) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectContainer iSpenObjectContainerCreateSpenObjectContainer = SpenLoader.INSTANCE.createSpenObjectContainer(SpenObjectContainerKt.toCoreObjectList(arrayList), z9);
        AbstractC6405j.m14275c(iSpenObjectContainerCreateSpenObjectContainer);
        this(iSpenObjectContainerCreateSpenObjectContainer);
    }
}
