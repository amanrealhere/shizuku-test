package p434ry;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlin.reflect.KClass;
import p191hb.C5374f;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p545x9.AbstractC11749i;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9277b implements InterfaceC7696a {
    /* JADX INFO: renamed from: a */
    public InterfaceC7696a mo16256a(InterfaceC8731a interfaceC8731a, String str) {
        C5374f c5374fMo17880a = interfaceC8731a.mo17880a();
        KClass baseClass = mo16255c();
        c5374fMo17880a.getClass();
        AbstractC6405j.m14278f(baseClass, "baseClass");
        AbstractC6419x.m14302g(1, null);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC7696a mo16257b(InterfaceC8734d interfaceC8734d, Object value) {
        AbstractC6405j.m14278f(value, "value");
        C5374f c5374fMo17923a = interfaceC8734d.mo17923a();
        KClass baseClass = mo16255c();
        c5374fMo17923a.getClass();
        AbstractC6405j.m14278f(baseClass, "baseClass");
        if (!baseClass.mo14270n(value)) {
            return null;
        }
        AbstractC6419x.m14302g(1, null);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract KClass mo16255c();

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC8731a interfaceC8731aMo17909b = interfaceC8733c.mo17909b(descriptor);
        Object objMo17887l = null;
        String strMo17883e = null;
        while (true) {
            int iMo17878B = interfaceC8731aMo17909b.mo17878B(getDescriptor());
            if (iMo17878B == -1) {
                if (objMo17887l == null) {
                    throw new IllegalArgumentException(AbstractC2834b.m8492i("Polymorphic value has not been read for class ", strMo17883e).toString());
                }
                interfaceC8731aMo17909b.mo17881c(descriptor);
                return objMo17887l;
            }
            if (iMo17878B == 0) {
                strMo17883e = interfaceC8731aMo17909b.mo17883e(getDescriptor(), iMo17878B);
            } else {
                if (iMo17878B != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strMo17883e == null) {
                        strMo17883e = "unknown class";
                    }
                    sb2.append(strMo17883e);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(iMo17878B);
                    throw new C7703h(sb2.toString());
                }
                if (strMo17883e == null) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                objMo17887l = interfaceC8731aMo17909b.mo17887l(getDescriptor(), iMo17878B, AbstractC11749i.m21057a(this, interfaceC8731aMo17909b, strMo17883e), null);
            }
        }
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object value) {
        AbstractC6405j.m14278f(value, "value");
        InterfaceC7696a interfaceC7696aM21058b = AbstractC11749i.m21058b(this, interfaceC8734d, value);
        InterfaceC8354g descriptor = getDescriptor();
        InterfaceC8732b interfaceC8732bMo17924b = interfaceC8734d.mo17924b(descriptor);
        interfaceC8732bMo17924b.mo17893B(getDescriptor(), 0, interfaceC7696aM21058b.getDescriptor().mo17473g());
        interfaceC8732bMo17924b.mo17899r(getDescriptor(), 1, interfaceC7696aM21058b, value);
        interfaceC8732bMo17924b.mo17895c(descriptor);
    }
}
