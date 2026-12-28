package androidx.fragment.app;

import android.view.ViewGroup;
import kotlin.jvm.internal.AbstractC6405j;
import p039c.C1235a;

/* JADX INFO: renamed from: androidx.fragment.app.l2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0466l2 {

    /* JADX INFO: renamed from: a */
    public boolean f1974a;

    /* JADX INFO: renamed from: b */
    public boolean f1975b;

    /* JADX INFO: renamed from: a */
    public boolean mo1361a() {
        return this instanceof C0447h;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1272b(ViewGroup viewGroup);

    /* JADX INFO: renamed from: c */
    public abstract void mo1273c(ViewGroup viewGroup);

    /* JADX INFO: renamed from: d */
    public void mo1333d(C1235a backEvent, ViewGroup container) {
        AbstractC6405j.m14278f(backEvent, "backEvent");
        AbstractC6405j.m14278f(container, "container");
    }

    /* JADX INFO: renamed from: e */
    public void mo1334e(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
    }
}
