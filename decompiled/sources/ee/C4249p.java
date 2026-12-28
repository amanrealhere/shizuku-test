package ee;

import java.util.HashMap;

/* JADX INFO: renamed from: ee.p */
/* JADX INFO: loaded from: classes.dex */
public final class C4249p extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21467b;

    /* JADX INFO: renamed from: c */
    public final String f21468c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4249p(String str, HashMap map) {
        super(EnumC4252s.PASSKEY);
        this.f21467b = 1;
        this.f21468c = str;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        switch (this.f21467b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f21468c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4249p(String str, int i11) {
        super(EnumC4252s.ISBN);
        this.f21467b = i11;
        switch (i11) {
            case 2:
                super(EnumC4252s.PRODUCT);
                this.f21468c = str;
                break;
            case 3:
                super(EnumC4252s.TEXT);
                this.f21468c = str;
                break;
            default:
                this.f21468c = str;
                break;
        }
    }
}
