package zw;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p358ov.EnumC8042l;
import p432rv.InterfaceC9182a0;

/* JADX INFO: renamed from: zw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13193e extends AbstractC13205q {
    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        AbstractC6405j.m14278f(module, "module");
        AbstractC8039i abstractC8039iMo16225e = module.mo16225e();
        abstractC8039iMo16225e.getClass();
        return abstractC8039iMo16225e.m17097s(EnumC8042l.CHAR);
    }

    @Override // zw.AbstractC13195g
    public final String toString() {
        String strValueOf;
        Object obj = this.f48430a;
        Integer numValueOf = Integer.valueOf(((Character) obj).charValue());
        char cCharValue = ((Character) obj).charValue();
        switch (cCharValue) {
            case '\b':
                strValueOf = "\\b";
                break;
            case '\t':
                strValueOf = "\\t";
                break;
            case '\n':
                strValueOf = "\\n";
                break;
            case 11:
            default:
                byte type = (byte) Character.getType(cCharValue);
                strValueOf = (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) ? String.valueOf(cCharValue) : "?";
                break;
            case '\f':
                strValueOf = "\\f";
                break;
            case '\r':
                strValueOf = "\\r";
                break;
        }
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{numValueOf, strValueOf}, 2));
    }
}
