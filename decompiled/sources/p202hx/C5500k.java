package p202hx;

import aq.C0726b0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import mx.C7402j;
import mx.InterfaceC7403k;
import p010a9.C0178c;
import p143f9.C4679l;
import p251jx.InterfaceC6218k;
import p263kd.C6359a;
import p271kx.C6452l;
import p295lx.C6998l;
import p403qr.C8642l;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9204i0;
import p489uw.C10469b;
import p511vw.C10823g;
import p622zv.C13186b;
import rw.AbstractC9239a;
import rw.C9249k;
import rw.InterfaceC9244f;
import tv.InterfaceC9889b;
import tv.InterfaceC9891d;

/* JADX INFO: renamed from: hx.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5500k {

    /* JADX INFO: renamed from: a */
    public final C6452l f25281a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9182a0 f25282b;

    /* JADX INFO: renamed from: c */
    public final C5501l f25283c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC5496g f25284d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5489c f25285e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9204i0 f25286f;

    /* JADX INFO: renamed from: g */
    public final C5501l f25287g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC5504o f25288h;

    /* JADX INFO: renamed from: i */
    public final C13186b f25289i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC5505p f25290j;

    /* JADX INFO: renamed from: k */
    public final Iterable f25291k;

    /* JADX INFO: renamed from: l */
    public final C0726b0 f25292l;

    /* JADX INFO: renamed from: m */
    public final C5501l f25293m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC9889b f25294n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC9891d f25295o;

    /* JADX INFO: renamed from: p */
    public final C10823g f25296p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC7403k f25297q;

    /* JADX INFO: renamed from: r */
    public final List f25298r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC5503n f25299s;

    /* JADX INFO: renamed from: t */
    public final C5498i f25300t;

    public C5500k(C6452l c6452l, InterfaceC9182a0 moduleDescriptor, InterfaceC5496g interfaceC5496g, InterfaceC5489c interfaceC5489c, InterfaceC9204i0 interfaceC9204i0, InterfaceC5504o interfaceC5504o, InterfaceC5505p interfaceC5505p, Iterable iterable, C0726b0 c0726b0, InterfaceC9889b interfaceC9889b, InterfaceC9891d interfaceC9891d, C10823g extensionRegistryLite, InterfaceC7403k kotlinTypeChecker, C6359a c6359a, List list, InterfaceC5503n enumEntriesDeserializationSupport) {
        C5501l c5501l = C5501l.f25301b;
        C5501l c5501l2 = C5501l.f25305f;
        AbstractC6405j.m14278f(moduleDescriptor, "moduleDescriptor");
        AbstractC6405j.m14278f(extensionRegistryLite, "extensionRegistryLite");
        AbstractC6405j.m14278f(kotlinTypeChecker, "kotlinTypeChecker");
        AbstractC6405j.m14278f(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f25281a = c6452l;
        this.f25282b = moduleDescriptor;
        this.f25283c = c5501l;
        this.f25284d = interfaceC5496g;
        this.f25285e = interfaceC5489c;
        this.f25286f = interfaceC9204i0;
        this.f25287g = c5501l2;
        this.f25288h = interfaceC5504o;
        this.f25289i = C13186b.f48424a;
        this.f25290j = interfaceC5505p;
        this.f25291k = iterable;
        this.f25292l = c0726b0;
        this.f25293m = C5499j.f25280a;
        this.f25294n = interfaceC9889b;
        this.f25295o = interfaceC9891d;
        this.f25296p = extensionRegistryLite;
        this.f25297q = kotlinTypeChecker;
        this.f25298r = list;
        this.f25299s = enumEntriesDeserializationSupport;
        this.f25300t = new C5498i(this);
    }

    /* JADX INFO: renamed from: a */
    public final C5502m m13025a(InterfaceC9197f0 interfaceC9197f0, InterfaceC9244f nameResolver, C0178c c0178c, C9249k c9249k, AbstractC9239a metadataVersion, InterfaceC6218k interfaceC6218k) {
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        return new C5502m(this, nameResolver, interfaceC9197f0, c0178c, c9249k, metadataVersion, interfaceC6218k, null, C7339v.f30921a);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC9196f m13026b(C10469b classId) {
        AbstractC6405j.m14278f(classId, "classId");
        Set set = C5498i.f25277c;
        return this.f25300t.m13024a(classId, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5500k(C6452l c6452l, InterfaceC9182a0 interfaceC9182a0, C8642l c8642l, C4679l c4679l, InterfaceC9204i0 interfaceC9204i0, Iterable iterable, C0726b0 c0726b0, InterfaceC9889b interfaceC9889b, InterfaceC9891d interfaceC9891d, C10823g c10823g, InterfaceC7403k interfaceC7403k, C6359a c6359a, int i11) {
        InterfaceC7403k interfaceC7403k2;
        C5501l c5501l = C5501l.f25303d;
        C5501l c5501l2 = C5501l.f25304e;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0) {
            InterfaceC7403k.f31033b.getClass();
            interfaceC7403k2 = C7402j.f31032b;
        } else {
            interfaceC7403k2 = interfaceC7403k;
        }
        this(c6452l, interfaceC9182a0, c8642l, c4679l, interfaceC9204i0, InterfaceC5504o.f25317w0, c5501l, iterable, c0726b0, interfaceC9889b, interfaceC9891d, c10823g, interfaceC7403k2, c6359a, AbstractC7333p.m15779i(C6998l.f30083a), (i11 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? C5501l.f25302c : c5501l2);
    }
}
