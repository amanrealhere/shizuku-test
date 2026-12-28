package sb;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import p088d9.C3977g;
import p193hd.C5412a;
import p193hd.EnumC5413b;
import p421rb.AbstractC8942c;
import p421rb.EnumC8946g;
import p610zc.EnumC13122z;

/* JADX INFO: renamed from: sb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9433d extends AbstractC8942c {

    /* JADX INFO: renamed from: c */
    public final C5412a f38828c;

    /* JADX INFO: renamed from: d */
    public final C3977g f38829d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f38830e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public EnumC8946g f38831f;

    /* JADX INFO: renamed from: s */
    public String f38832s;

    public C9433d(C3977g c3977g, C5412a c5412a) {
        this.f38829d = c3977g;
        this.f38828c = c5412a;
        c5412a.m12942j0(EnumC13122z.LEGACY_STRICT);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f38828c.close();
    }

    @Override // p421rb.AbstractC8942c
    /* JADX INFO: renamed from: d */
    public final EnumC8946g mo18241d() throws IOException {
        EnumC5413b enumC5413bMo3509g0;
        EnumC8946g enumC8946g = this.f38831f;
        ArrayList arrayList = this.f38830e;
        C5412a c5412a = this.f38828c;
        if (enumC8946g != null) {
            int i11 = AbstractC9432c.f38826a[enumC8946g.ordinal()];
            if (i11 == 1) {
                c5412a.mo3506a();
                arrayList.add(null);
            } else if (i11 == 2) {
                c5412a.mo3508d();
                arrayList.add(null);
            }
        }
        try {
            enumC5413bMo3509g0 = c5412a.mo3509g0();
        } catch (EOFException unused) {
            enumC5413bMo3509g0 = EnumC5413b.END_DOCUMENT;
        }
        switch (AbstractC9432c.f38827b[enumC5413bMo3509g0.ordinal()]) {
            case 1:
                this.f38832s = "[";
                this.f38831f = EnumC8946g.START_ARRAY;
                break;
            case 2:
                this.f38832s = "]";
                this.f38831f = EnumC8946g.END_ARRAY;
                arrayList.remove(arrayList.size() - 1);
                c5412a.mo3510j();
                break;
            case 3:
                this.f38832s = "{";
                this.f38831f = EnumC8946g.START_OBJECT;
                break;
            case 4:
                this.f38832s = ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
                this.f38831f = EnumC8946g.END_OBJECT;
                arrayList.remove(arrayList.size() - 1);
                c5412a.mo3511l();
                break;
            case 5:
                if (!c5412a.mo3500J()) {
                    this.f38832s = "false";
                    this.f38831f = EnumC8946g.VALUE_FALSE;
                } else {
                    this.f38832s = "true";
                    this.f38831f = EnumC8946g.VALUE_TRUE;
                }
                break;
            case 6:
                this.f38832s = "null";
                this.f38831f = EnumC8946g.VALUE_NULL;
                c5412a.mo3505W();
                break;
            case 7:
                this.f38832s = c5412a.mo3507a0();
                this.f38831f = EnumC8946g.VALUE_STRING;
                break;
            case 8:
                String strMo3507a0 = c5412a.mo3507a0();
                this.f38832s = strMo3507a0;
                this.f38831f = strMo3507a0.indexOf(46) == -1 ? EnumC8946g.VALUE_NUMBER_INT : EnumC8946g.VALUE_NUMBER_FLOAT;
                break;
            case 9:
                this.f38832s = c5412a.mo3504T();
                this.f38831f = EnumC8946g.FIELD_NAME;
                arrayList.set(arrayList.size() - 1, this.f38832s);
                break;
            default:
                this.f38832s = null;
                this.f38831f = null;
                break;
        }
        return this.f38831f;
    }

    @Override // p421rb.AbstractC8942c
    /* JADX INFO: renamed from: r */
    public final C9433d mo18246r() throws IOException {
        EnumC8946g enumC8946g = this.f38831f;
        if (enumC8946g != null) {
            int i11 = AbstractC9432c.f38826a[enumC8946g.ordinal()];
            C5412a c5412a = this.f38828c;
            if (i11 == 1) {
                c5412a.mo3512n0();
                this.f38832s = "]";
                this.f38831f = EnumC8946g.END_ARRAY;
            } else if (i11 == 2) {
                c5412a.mo3512n0();
                this.f38832s = ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
                this.f38831f = EnumC8946g.END_OBJECT;
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final void m18593x() {
        EnumC8946g enumC8946g = this.f38831f;
        if (enumC8946g != EnumC8946g.VALUE_NUMBER_INT && enumC8946g != EnumC8946g.VALUE_NUMBER_FLOAT) {
            throw new IOException("Token is not a number");
        }
    }
}
