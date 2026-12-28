package p522w9;

import aq.C0726b0;
import cz.C3604m;
import g10.C5031p;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p201hw.C5480a;
import p201hw.InterfaceC5484e;
import p432rv.InterfaceC9201h;
import p564xv.C12122o;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: w9.w1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11364w1 {
    /* JADX INFO: renamed from: a */
    public static C0726b0 m20611a(C0726b0 c0726b0, InterfaceC9201h interfaceC9201h, C12122o c12122o, int i11) {
        if ((i11 & 2) != 0) {
            c12122o = null;
        }
        AbstractC6405j.m14278f(c0726b0, "<this>");
        return new C0726b0((C5480a) c0726b0.f3519b, c12122o != null ? new C5031p(c0726b0, interfaceC9201h, c12122o, 0) : (InterfaceC5484e) c0726b0.f3520c, AbstractC11248pe.m20528a(EnumC6861j.NONE, new C3604m(2, c0726b0, interfaceC9201h, false)));
    }

    /* JADX INFO: renamed from: b */
    public static final C0726b0 m20612b(C0726b0 c0726b0, InterfaceC9542h additionalAnnotations) {
        AbstractC6405j.m14278f(c0726b0, "<this>");
        AbstractC6405j.m14278f(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? c0726b0 : new C0726b0((C5480a) c0726b0.f3519b, (InterfaceC5484e) c0726b0.f3520c, AbstractC11248pe.m20528a(EnumC6861j.NONE, new C3604m(3, c0726b0, additionalAnnotations, false)));
    }
}
