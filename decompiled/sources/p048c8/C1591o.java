package p048c8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p031b8.C1078a;
import p031b8.C1079b;
import p031b8.C1082e;
import p031b8.InterfaceC1083f;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11644q;
import p543x7.C11645r;
import p543x7.C11649v;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1591o implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6494a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f6495b;

    /* JADX INFO: renamed from: c */
    public final C1079b f6496c;

    /* JADX INFO: renamed from: d */
    public final boolean f6497d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1083f f6498e;

    /* JADX INFO: renamed from: f */
    public final Object f6499f;

    public C1591o(String str, C1079b c1079b, C1079b c1079b2, C1082e c1082e, boolean z9) {
        this.f6495b = str;
        this.f6496c = c1079b;
        this.f6498e = c1079b2;
        this.f6499f = c1082e;
        this.f6497d = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        switch (this.f6494a) {
            case 0:
                return new C11644q(c10718w, abstractC3957c, this);
            case 1:
                return new C11645r(c10718w, abstractC3957c, this);
            default:
                return new C11649v(abstractC3957c, this);
        }
    }

    public String toString() {
        switch (this.f6494a) {
            case 0:
                return "RectangleShape{position=" + this.f6498e + ", size=" + ((InterfaceC1083f) this.f6499f) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.f6496c + ", end: " + ((C1079b) this.f6498e) + ", offset: " + ((C1079b) this.f6499f) + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
        }
    }

    public C1591o(String str, InterfaceC1083f interfaceC1083f, C1078a c1078a, C1079b c1079b, boolean z9) {
        this.f6495b = str;
        this.f6498e = interfaceC1083f;
        this.f6499f = c1078a;
        this.f6496c = c1079b;
        this.f6497d = z9;
    }

    public C1591o(String str, EnumC1601y enumC1601y, C1079b c1079b, C1079b c1079b2, C1079b c1079b3, boolean z9) {
        this.f6495b = enumC1601y;
        this.f6496c = c1079b;
        this.f6498e = c1079b2;
        this.f6499f = c1079b3;
        this.f6497d = z9;
    }
}
