package p305m7;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import androidx.fragment.app.C0459k;
import androidx.room.ExecutorC0625a1;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import androidx.work.multiprocess.RemoteWorkManagerService;
import aq.C0726b0;
import bo.AbstractC1160i;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p008a7.C0130f0;
import p008a7.C0155s;
import p008a7.C0165z;
import p015ak.C0270e;
import p195hi.C5422b;
import p213i7.C5647a;
import p213i7.C5660n;
import p213i7.C5661o;
import p318n7.C7499e;
import p318n7.C7504j;
import p318n7.C7505k;
import p318n7.C7506l;
import p318n7.C7509o;
import p318n7.C7510p;
import p318n7.C7511q;
import p474u9.C10205n6;
import p522w9.AbstractC11061fg;
import p578y9.AbstractC12383ef;
import p578y9.AbstractC12419gf;
import p602z2.C12975k;
import p606z6.C13042j;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: m7.w */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7234w extends Binder implements InterfaceC7216e {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f30684h = 0;

    /* JADX INFO: renamed from: i */
    public static final byte[] f30685i = new byte[0];

    /* JADX INFO: renamed from: g */
    public final C0120a0 f30686g;

    public BinderC7234w(RemoteWorkManagerService remoteWorkManagerService) {
        attachInterface(this, InterfaceC7216e.f30637d);
        this.f30686g = C0120a0.m341d(remoteWorkManagerService);
    }

    @Override // p305m7.InterfaceC7216e
    /* JADX INFO: renamed from: B */
    public final void mo15526B(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        try {
            C7506l c7506l = (C7506l) AbstractC11061fg.m20386b(bArr, C7506l.CREATOR);
            C0120a0 c0120a0 = this.f30686g;
            C7505k c7505k = c7506l.f31367a;
            c7505k.getClass();
            new C7233v((ExecutorC0625a1) this.f30686g.f316d.f3519b, interfaceC7218g, (C12975k) new C0155s(c0120a0, c7505k.f31362a, c7505k.f31363b, c7505k.f31364c, C7505k.m16045a(c0120a0, c7505k.f31365d)).m383a().f48176a, 2).m3343c();
        } catch (Throwable th2) {
            RunnableC7219h.m15530a(interfaceC7218g, th2);
        }
    }

    @Override // p305m7.InterfaceC7216e
    /* JADX INFO: renamed from: G */
    public final void mo15527G(String str, byte[] bArr, InterfaceC7218g interfaceC7218g) {
        C0120a0 c0120a0 = this.f30686g;
        try {
            new C7233v((ExecutorC0625a1) c0120a0.f316d.f3519b, interfaceC7218g, (C12975k) AbstractC1160i.m2828a(c0120a0, str, ((C7510p) AbstractC11061fg.m20386b(bArr, C7510p.CREATOR)).f31372a).f48176a, 0).m3343c();
        } catch (Throwable th2) {
            RunnableC7219h.m15530a(interfaceC7218g, th2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        String str = InterfaceC7216e.f30637d;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        switch (i11) {
            case 1:
                byte[] bArrCreateByteArray = parcel.createByteArray();
                InterfaceC7218g interfaceC7218gM15536m = BinderC7227p.m15536m(parcel.readStrongBinder());
                C0120a0 c0120a0 = this.f30686g;
                try {
                    ArrayList arrayList = ((C7511q) AbstractC11061fg.m20386b(bArrCreateByteArray, C7511q.CREATOR)).f31373a;
                    c0120a0.getClass();
                    if (arrayList.isEmpty()) {
                        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
                    }
                    new C7233v((ExecutorC0625a1) c0120a0.f316d.f3519b, interfaceC7218gM15536m, (C12975k) new C0155s(c0120a0, null, EnumC13048m.KEEP, arrayList, null).m383a().f48176a, 1).m3343c();
                    return true;
                } catch (Throwable th2) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m, th2);
                }
                break;
            case 2:
                mo15527G(parcel.readString(), parcel.createByteArray(), BinderC7227p.m15536m(parcel.readStrongBinder()));
                return true;
            case 3:
                mo15526B(BinderC7227p.m15536m(parcel.readStrongBinder()), parcel.createByteArray());
                return true;
            case 4:
                String string = parcel.readString();
                InterfaceC7218g interfaceC7218gM15536m2 = BinderC7227p.m15536m(parcel.readStrongBinder());
                C0120a0 c0120a1 = this.f30686g;
                try {
                    new C7233v((ExecutorC0625a1) c0120a1.f316d.f3519b, interfaceC7218gM15536m2, (C12975k) c0120a1.m344c(UUID.fromString(string)).f48176a, 3).m3343c();
                    break;
                } catch (Throwable th3) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m2, th3);
                }
                return true;
            case 5:
                String tag = parcel.readString();
                InterfaceC7218g interfaceC7218gM15536m3 = BinderC7227p.m15536m(parcel.readStrongBinder());
                C0120a0 c0120a2 = this.f30686g;
                try {
                    c0120a2.getClass();
                    C0726b0 c0726b0 = c0120a2.f316d;
                    AbstractC6405j.m14278f(tag, "tag");
                    C13042j c13042j = c0120a2.f314b.f3439s;
                    String strConcat = "CancelWorkByTag_".concat(tag);
                    ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) c0726b0.f3519b;
                    AbstractC6405j.m14277e(executorC0625a1, "getSerialTaskExecutor(...)");
                    new C7233v((ExecutorC0625a1) c0726b0.f3519b, interfaceC7218gM15536m3, (C12975k) AbstractC12419gf.m21939a(c13042j, strConcat, executorC0625a1, new C5647a(c0120a2, tag)).f48176a, 4).m3343c();
                    break;
                } catch (Throwable th4) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m3, th4);
                }
                return true;
            case 6:
                String string2 = parcel.readString();
                InterfaceC7218g interfaceC7218gM15536m4 = BinderC7227p.m15536m(parcel.readStrongBinder());
                C0120a0 c0120a3 = this.f30686g;
                try {
                    new C7233v((ExecutorC0625a1) c0120a3.f316d.f3519b, interfaceC7218gM15536m4, (C12975k) c0120a3.m343b(string2).f48176a, 5).m3343c();
                    break;
                } catch (Throwable th5) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m4, th5);
                }
                return true;
            case 7:
                InterfaceC7218g interfaceC7218gM15536m5 = BinderC7227p.m15536m(parcel.readStrongBinder());
                C0120a0 c0120a4 = this.f30686g;
                try {
                    Configuration configuration = c0120a4.f314b;
                    C0726b0 c0726b1 = c0120a4.f316d;
                    C13042j c13042j2 = configuration.f3439s;
                    ExecutorC0625a1 executorC0625a2 = (ExecutorC0625a1) c0726b1.f3519b;
                    AbstractC6405j.m14277e(executorC0625a2, "getSerialTaskExecutor(...)");
                    new C7233v((ExecutorC0625a1) c0726b1.f3519b, interfaceC7218gM15536m5, (C12975k) AbstractC12419gf.m21939a(c13042j2, "CancelAllWork", executorC0625a2, new C0165z(c0120a4, 1)).f48176a, 6).m3343c();
                    break;
                } catch (Throwable th6) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m5, th6);
                }
                return true;
            case 8:
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                InterfaceC7218g interfaceC7218gM15536m6 = BinderC7227p.m15536m(parcel.readStrongBinder());
                try {
                    C7509o c7509o = (C7509o) AbstractC11061fg.m20386b(bArrCreateByteArray2, C7509o.CREATOR);
                    C0120a0 c0120a5 = this.f30686g;
                    C0726b0 c0726b2 = c0120a5.f316d;
                    ExecutorC0625a1 executorC0625a3 = (ExecutorC0625a1) c0726b2.f3519b;
                    C10205n6 querySpec = c7509o.f31371a;
                    WorkDatabase workDatabase = c0120a5.f315c;
                    AbstractC6405j.m14278f(workDatabase, "<this>");
                    AbstractC6405j.m14278f(querySpec, "querySpec");
                    C5422b c5422b = new C5422b(3, querySpec);
                    ExecutorC0625a1 executorC0625a4 = (ExecutorC0625a1) c0726b2.f3519b;
                    AbstractC6405j.m14277e(executorC0625a4, "getSerialTaskExecutor(...)");
                    new C7233v(executorC0625a3, interfaceC7218gM15536m6, AbstractC12383ef.m21905a(executorC0625a4, "loadStatusFuture", new C0270e(12, c5422b, workDatabase)), 7).m3343c();
                    break;
                } catch (Throwable th7) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m6, th7);
                }
                return true;
            case 9:
                byte[] bArrCreateByteArray3 = parcel.createByteArray();
                InterfaceC7218g interfaceC7218gM15536m7 = BinderC7227p.m15536m(parcel.readStrongBinder());
                try {
                    C7504j c7504j = (C7504j) AbstractC11061fg.m20386b(bArrCreateByteArray3, C7504j.CREATOR);
                    C0120a0 c0120a6 = this.f30686g;
                    Context context = c0120a6.f313a;
                    C0726b0 c0726b3 = c0120a6.f316d;
                    new C7233v((ExecutorC0625a1) c0726b3.f3519b, interfaceC7218gM15536m7, AbstractC12383ef.m21905a((ExecutorC0625a1) c0726b3.f3519b, "updateProgress", new C0130f0(new C5661o(c0120a6.f315c, c0726b3), UUID.fromString(c7504j.f31360a), c7504j.f31361b.f31350a, 3)), 8).m3343c();
                    break;
                } catch (Throwable th8) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m7, th8);
                }
                return true;
            case 10:
                byte[] bArrCreateByteArray4 = parcel.createByteArray();
                InterfaceC7218g interfaceC7218gM15536m8 = BinderC7227p.m15536m(parcel.readStrongBinder());
                C0120a0 c0120a7 = this.f30686g;
                try {
                    C7499e c7499e = (C7499e) AbstractC11061fg.m20386b(bArrCreateByteArray4, C7499e.CREATOR);
                    C0726b0 c0726b4 = c0120a7.f316d;
                    ExecutorC0625a1 executorC0625a5 = (ExecutorC0625a1) c0726b4.f3519b;
                    C5660n c5660n = new C5660n(c0120a7.f315c, c0120a7.f318f, c0726b4);
                    Context context2 = c0120a7.f313a;
                    new C7233v(executorC0625a5, interfaceC7218gM15536m8, AbstractC12383ef.m21905a((ExecutorC0625a1) c0726b4.f3519b, "setForegroundAsync", new C0459k(c5660n, UUID.fromString(c7499e.f31352a), c7499e.f31353b, context2, 4)), 9).m3343c();
                    break;
                } catch (Throwable th9) {
                    RunnableC7219h.m15530a(interfaceC7218gM15536m8, th9);
                }
                return true;
            default:
                return super.onTransact(i11, parcel, parcel2, i12);
        }
    }
}
