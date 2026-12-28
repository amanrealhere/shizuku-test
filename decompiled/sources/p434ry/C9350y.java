package p434ry;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7329l;
import p015ak.C0270e;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p522w9.AbstractC11248pe;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C9350y implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public final Enum[] f38370a;

    /* JADX INFO: renamed from: b */
    public final C6866o f38371b;

    public C9350y(String str, Enum[] values) {
        AbstractC6405j.m14278f(values, "values");
        this.f38370a = values;
        this.f38371b = AbstractC11248pe.m20529b(new C0270e(22, this, str));
    }

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        int iMo17912i = interfaceC8733c.mo17912i(getDescriptor());
        Enum[] enumArr = this.f38370a;
        if (iMo17912i >= 0 && iMo17912i < enumArr.length) {
            return enumArr[iMo17912i];
        }
        throw new C7703h(iMo17912i + " is not among valid " + getDescriptor().mo17473g() + " enum values, values size is " + enumArr.length);
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return (InterfaceC8354g) this.f38371b.getValue();
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Enum value = (Enum) obj;
        AbstractC6405j.m14278f(value, "value");
        Enum[] enumArr = this.f38370a;
        int iM15667A = AbstractC7329l.m15667A(value, enumArr);
        if (iM15667A != -1) {
            interfaceC8734d.mo17929i(getDescriptor(), iM15667A);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().mo17473g());
        sb2.append(", must be one of ");
        String string = Arrays.toString(enumArr);
        AbstractC6405j.m14277e(string, "toString(...)");
        sb2.append(string);
        throw new C7703h(sb2.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo17473g() + '>';
    }
}
