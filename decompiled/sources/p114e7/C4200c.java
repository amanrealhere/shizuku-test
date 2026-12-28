package p114e7;

import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3947e;
import p141f7.AbstractC4628f;
import p141f7.C4623a;
import p187h7.C5349r;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: e7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4200c extends AbstractC4199b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21313b;

    /* JADX INFO: renamed from: c */
    public final int f21314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4200c(AbstractC4628f tracker, int i11) {
        super(tracker);
        this.f21313b = i11;
        switch (i11) {
            case 2:
                AbstractC6405j.m14278f(tracker, "tracker");
                super(tracker);
                this.f21314c = 7;
                break;
            case 3:
                AbstractC6405j.m14278f(tracker, "tracker");
                super(tracker);
                this.f21314c = 7;
                break;
            case 4:
                AbstractC6405j.m14278f(tracker, "tracker");
                super(tracker);
                this.f21314c = 9;
                break;
            default:
                AbstractC6405j.m14278f(tracker, "tracker");
                this.f21314c = 6;
                break;
        }
    }

    @Override // p114e7.InterfaceC4201d
    /* JADX INFO: renamed from: b */
    public final boolean mo11378b(C5349r workSpec) {
        switch (this.f21313b) {
            case 0:
                AbstractC6405j.m14278f(workSpec, "workSpec");
                return workSpec.f24779j.f48165c;
            case 1:
                AbstractC6405j.m14278f(workSpec, "workSpec");
                return workSpec.f24779j.f48167e;
            case 2:
                AbstractC6405j.m14278f(workSpec, "workSpec");
                return workSpec.f24779j.f48163a == EnumC13067z.CONNECTED;
            case 3:
                AbstractC6405j.m14278f(workSpec, "workSpec");
                EnumC13067z enumC13067z = workSpec.f24779j.f48163a;
                return enumC13067z == EnumC13067z.UNMETERED || enumC13067z == EnumC13067z.TEMPORARILY_UNMETERED;
            default:
                AbstractC6405j.m14278f(workSpec, "workSpec");
                return workSpec.f24779j.f48168f;
        }
    }

    @Override // p114e7.AbstractC4199b
    /* JADX INFO: renamed from: c */
    public final int mo11591c() {
        switch (this.f21313b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.f21314c;
    }

    @Override // p114e7.AbstractC4199b
    /* JADX INFO: renamed from: d */
    public final boolean mo11592d(Object obj) {
        boolean zBooleanValue;
        switch (this.f21313b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                C3947e value = (C3947e) obj;
                AbstractC6405j.m14278f(value, "value");
                return (value.f20556a && value.f20557b) ? false : true;
            case 3:
                C3947e value2 = (C3947e) obj;
                AbstractC6405j.m14278f(value2, "value");
                return !value2.f20556a || value2.f20558c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4200c(C4623a tracker) {
        super(tracker);
        this.f21313b = 1;
        AbstractC6405j.m14278f(tracker, "tracker");
        this.f21314c = 5;
    }
}
