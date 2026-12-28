package p144fa;

import android.view.View;
import java.util.Stack;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: fa.u */
/* JADX INFO: loaded from: classes.dex */
public final class C4714u extends Stack {
    @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof View) {
            return super.contains((View) obj);
        }
        return false;
    }

    @Override // java.util.Stack
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final View push(View item) {
        AbstractC6405j.m14278f(item, "item");
        if (!isEmpty()) {
            Object objPeek = peek();
            AbstractC6405j.m14275c(objPeek);
            ((View) objPeek).setVisibility(4);
        }
        Object objPush = super.push(item);
        AbstractC6405j.m14277e(objPush, "push(...)");
        return (View) objPush;
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof View) {
            return super.indexOf((View) obj);
        }
        return -1;
    }

    @Override // java.util.Vector, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof View) {
            return super.lastIndexOf((View) obj);
        }
        return -1;
    }

    @Override // java.util.Stack
    public final Object pop() {
        View view;
        synchronized (this) {
            try {
                view = (View) super.pop();
                if (!isEmpty()) {
                    ((View) peek()).setVisibility(0);
                }
                AbstractC6405j.m14275c(view);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return view;
    }

    @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof View) {
            return super.remove((View) obj);
        }
        return false;
    }
}
