package p038bx;

import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p406qv.C8723s;
import p406qv.EnumC8717m;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p490ux.AbstractC10488k;
import p528wm.AbstractC11459a;

/* JADX INFO: renamed from: bx.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1225d extends AbstractC10488k {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5138b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f5139c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5140d;

    public /* synthetic */ C1225d(Object obj, Serializable serializable, int i11) {
        this.f5138b = i11;
        this.f5140d = obj;
        this.f5139c = serializable;
    }

    @Override // p490ux.AbstractC10488k
    /* JADX INFO: renamed from: b */
    public void mo2937b(Object obj) {
        switch (this.f5138b) {
            case 0:
                InterfaceC9190d current = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(current, "current");
                C6415t c6415t = (C6415t) this.f5139c;
                if (c6415t.f28155a == null && ((Boolean) ((Function1) this.f5140d).invoke(current)).booleanValue()) {
                    c6415t.f28155a = current;
                    break;
                }
                break;
        }
    }

    @Override // p490ux.AbstractC10488k
    /* JADX INFO: renamed from: c */
    public final boolean mo2938c(Object obj) {
        switch (this.f5138b) {
            case 0:
                InterfaceC9190d current = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(current, "current");
                return ((C6415t) this.f5139c).f28155a == null;
            case 1:
                InterfaceC9196f javaClassDescriptor = (InterfaceC9196f) obj;
                C6415t c6415t = (C6415t) this.f5139c;
                AbstractC6405j.m14278f(javaClassDescriptor, "javaClassDescriptor");
                String strM20700c = AbstractC11459a.m20700c(javaClassDescriptor, (String) this.f5140d);
                if (C8723s.f36587b.contains(strM20700c)) {
                    c6415t.f28155a = EnumC8717m.HIDDEN;
                } else if (C8723s.f36589d.contains(strM20700c)) {
                    c6415t.f28155a = EnumC8717m.VISIBLE;
                } else if (C8723s.f36588c.contains(strM20700c)) {
                    c6415t.f28155a = EnumC8717m.DEPRECATED_LIST_METHODS;
                } else if (C8723s.f36586a.contains(strM20700c)) {
                    c6415t.f28155a = EnumC8717m.DROP;
                }
                return c6415t.f28155a == null;
            default:
                boolean[] zArr = (boolean[]) this.f5139c;
                if (((Boolean) ((Function1) this.f5140d).invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
        }
    }

    @Override // p490ux.AbstractC10488k
    /* JADX INFO: renamed from: j */
    public final Object mo2939j() {
        switch (this.f5138b) {
            case 0:
                return (InterfaceC9190d) ((C6415t) this.f5139c).f28155a;
            case 1:
                EnumC8717m enumC8717m = (EnumC8717m) ((C6415t) this.f5139c).f28155a;
                return enumC8717m == null ? EnumC8717m.NOT_CONSIDERED : enumC8717m;
            default:
                return Boolean.valueOf(((boolean[]) this.f5139c)[0]);
        }
    }

    public C1225d(C6415t c6415t, Function1 function1) {
        this.f5138b = 0;
        this.f5139c = c6415t;
        this.f5140d = function1;
    }
}
