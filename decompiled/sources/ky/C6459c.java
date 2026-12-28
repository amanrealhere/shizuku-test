package ky;

import ec.C4223b;
import kotlin.jvm.functions.Function3;
import p021ay.InterfaceC0905m0;
import p203hy.AbstractC5532q;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ky.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6459c {

    /* JADX INFO: renamed from: a */
    public final Object f28246a;

    /* JADX INFO: renamed from: b */
    public final Function3 f28247b;

    /* JADX INFO: renamed from: c */
    public final Function3 f28248c;

    /* JADX INFO: renamed from: d */
    public final Object f28249d;

    /* JADX INFO: renamed from: e */
    public final AbstractC9534h f28250e;

    /* JADX INFO: renamed from: f */
    public final Function3 f28251f;

    /* JADX INFO: renamed from: g */
    public Object f28252g;

    /* JADX INFO: renamed from: h */
    public int f28253h = -1;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C6461e f28254i;

    public C6459c(C6461e c6461e, Object obj, Function3 function3, Function3 function4, C4223b c4223b, AbstractC9534h abstractC9534h, Function3 function5) {
        this.f28254i = c6461e;
        this.f28246a = obj;
        this.f28247b = function3;
        this.f28248c = function4;
        this.f28249d = c4223b;
        this.f28250e = abstractC9534h;
        this.f28251f = function5;
    }

    /* JADX INFO: renamed from: a */
    public final void m14367a() {
        Object obj = this.f28252g;
        if (obj instanceof AbstractC5532q) {
            ((AbstractC5532q) obj).mo11512h(this.f28253h, this.f28254i.f28260a);
            return;
        }
        InterfaceC0905m0 interfaceC0905m0 = obj instanceof InterfaceC0905m0 ? (InterfaceC0905m0) obj : null;
        if (interfaceC0905m0 != null) {
            interfaceC0905m0.dispose();
        }
    }
}
