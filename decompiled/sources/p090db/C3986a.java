package p090db;

import android.graphics.Rect;
import bv.InterfaceC1207c;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0190b;
import p012ab.C0191c;
import p012ab.InterfaceC0188a;
import p012ab.InterfaceC0189a0;
import p495v3.AbstractC10659a;

/* JADX INFO: renamed from: db.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3986a implements List, InterfaceC0189a0, InterfaceC0188a, InterfaceC1207c {

    /* JADX INFO: renamed from: a */
    public final ArrayList f20749a;

    public C3986a(ArrayList arrayList) {
        this.f20749a = arrayList;
    }

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        InterfaceC0189a0 element = (InterfaceC0189a0) obj;
        AbstractC6405j.m14278f(element, "element");
        this.f20749a.add(i11, element);
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f20749a.addAll(i11, elements);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f20749a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof InterfaceC0189a0)) {
            return false;
        }
        return this.f20749a.contains((InterfaceC0189a0) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f20749a.containsAll(elements);
    }

    @Override // p012ab.InterfaceC0189a0
    /* JADX INFO: renamed from: e */
    public final void mo457e(int i11, int i12) {
        AbstractC10659a.m20000a(this, "callback onFloatingMoved " + i11 + ArcCommonLog.TAG_COMMA + i12);
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).mo457e(i11, i12);
        }
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return (InterfaceC0189a0) this.f20749a.get(i11);
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return "FloatingPaneCallbackNotifier";
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof InterfaceC0189a0)) {
            return -1;
        }
        return this.f20749a.indexOf((InterfaceC0189a0) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f20749a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f20749a.iterator();
    }

    @Override // p012ab.InterfaceC0189a0
    /* JADX INFO: renamed from: j */
    public final void mo460j(Rect rect) {
        AbstractC10659a.m20000a(this, "callback OnInsert=" + rect);
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).mo460j(rect);
        }
    }

    @Override // p012ab.InterfaceC0189a0
    /* JADX INFO: renamed from: k */
    public final void mo461k(int i11, int i12, int i13, int i14) {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("callback onLayoutChanged left=", ", top=", ", right=", i11, i12);
        sbM8502s.append(i13);
        sbM8502s.append(", bottom=");
        sbM8502s.append(i14);
        AbstractC10659a.m20000a(this, sbM8502s.toString());
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).mo461k(i11, i12, i13, i14);
        }
    }

    @Override // p012ab.InterfaceC0189a0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void mo458f(int i11, boolean z9) {
        AbstractC10659a.m20000a(this, "callback onMinimizedChanged mode=" + ((Object) C0190b.m462a(i11)) + ", isMinimized=" + z9);
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).mo458f(i11, z9);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof InterfaceC0189a0)) {
            return -1;
        }
        return this.f20749a.lastIndexOf((InterfaceC0189a0) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f20749a.listIterator();
    }

    @Override // p012ab.InterfaceC0189a0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void onModeChanged(int i11) {
        AbstractC10659a.m20000a(this, "callback OnModeChanged=" + ((Object) C0190b.m462a(i11)));
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).onModeChanged(i11);
        }
    }

    @Override // p012ab.InterfaceC0189a0
    public final void onPreInsert(Rect rect) {
        AbstractC10659a.m20000a(this, "callback OnPreInsert=" + rect);
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).onPreInsert(rect);
        }
    }

    @Override // p012ab.InterfaceC0189a0
    public final void onResizeAnimate(Rect from, Rect to, long j11) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        AbstractC10659a.m20000a(this, "callback onResizeAnimate from=" + from + " -> to=" + to + ", duration=" + j11);
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).onResizeAnimate(from, to, j11);
        }
    }

    @Override // p012ab.InterfaceC0189a0
    public final void onVisibilityChanged(int i11) {
        AbstractC10659a.m20000a(this, "callback OnVisibilityChanged=" + i11);
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).onVisibilityChanged(i11);
        }
    }

    @Override // p012ab.InterfaceC0189a0
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void mo459h(int i11) {
        AbstractC10659a.m20000a(this, "callback onStateChanged state=" + ((Object) C0191c.m463a(i11)));
        Iterator it = this.f20749a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189a0) it.next()).mo459h(i11);
        }
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        return (InterfaceC0189a0) this.f20749a.remove(i11);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f20749a.removeAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f20749a.retainAll(elements);
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        InterfaceC0189a0 element = (InterfaceC0189a0) obj;
        AbstractC6405j.m14278f(element, "element");
        return (InterfaceC0189a0) this.f20749a.set(i11, element);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f20749a.size();
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        return this.f20749a.subList(i11, i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return this.f20749a.addAll(elements);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        return this.f20749a.listIterator(i11);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof InterfaceC0189a0)) {
            return false;
        }
        return this.f20749a.remove((InterfaceC0189a0) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        return AbstractC6404i.m14272b(this, array);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        InterfaceC0189a0 element = (InterfaceC0189a0) obj;
        AbstractC6405j.m14278f(element, "element");
        return this.f20749a.add(element);
    }
}
