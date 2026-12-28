package p147fd;

import cd.AbstractC1644g;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: renamed from: fd.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4732e extends AbstractC1644g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23073c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4732e(int i11, Class cls) {
        super(cls);
        this.f23073c = i11;
    }

    @Override // cd.AbstractC1644g
    /* JADX INFO: renamed from: a */
    public final Date mo3485a(Date date) {
        switch (this.f23073c) {
            case 0:
                return new java.sql.Date(date.getTime());
            default:
                return new Timestamp(date.getTime());
        }
    }
}
