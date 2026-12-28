package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p005a4.ExecutorC0103o;
import p271kx.C6455o;
import p367p5.C8161t;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0586c {

    /* JADX INFO: renamed from: h */
    public static final ExecutorC0103o f2915h = new ExecutorC0103o(2);

    /* JADX INFO: renamed from: a */
    public final C0584b f2916a;

    /* JADX INFO: renamed from: b */
    public final C6455o f2917b;

    /* JADX INFO: renamed from: e */
    public List f2920e;

    /* JADX INFO: renamed from: g */
    public int f2922g;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList f2919d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public List f2921f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c */
    public final ExecutorC0103o f2918c = f2915h;

    public C0586c(C0584b c0584b, C6455o c6455o) {
        this.f2916a = c0584b;
        this.f2917b = c6455o;
    }

    /* JADX INFO: renamed from: a */
    public final void m1935a() {
        Iterator it = this.f2919d.iterator();
        while (it.hasNext()) {
            AbstractC0616t abstractC0616t = ((C8161t) it.next()).f34516a;
        }
    }
}
