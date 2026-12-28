package lt;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import mt.C7308b;
import p247jt.AbstractC6191b;
import p247jt.C6190a;
import p326nt.AbstractC7648e;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: lt.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6849g extends AbstractC7648e {

    /* JADX INFO: renamed from: f */
    public final int f29812f;

    /* JADX INFO: renamed from: s */
    public final C6190a f29813s;

    public C6849g() {
        super(1000);
        this.f29812f = SpenSettingSelectionInfo.FIND_TYPE_WEB;
        this.f29813s = C6190a.f27532a;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: d */
    public final Object mo15039d(Object obj) {
        C7308b c7308b = (C7308b) obj;
        c7308b.m15629n();
        c7308b.m15627l();
        return c7308b;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: e */
    public final void mo13351e(Object obj) {
        C7308b instance = (C7308b) obj;
        AbstractC6405j.m14278f(instance, "instance");
        ByteBuffer instance2 = instance.f29794a;
        this.f29813s.getClass();
        AbstractC6405j.m14278f(instance2, "instance");
        if (!C7308b.f30889j.compareAndSet(instance, 0, -1)) {
            throw new IllegalStateException("Unable to unlink: buffer is in use.");
        }
        instance.m15622g();
        instance.f30893h = null;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: h */
    public final Object mo13352h() {
        this.f29813s.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f29812f);
        AbstractC6405j.m14277e(byteBufferAllocate, "allocate(size)");
        ByteBuffer byteBuffer = AbstractC6191b.f27533a;
        return new C7308b(byteBufferAllocate, null, this);
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: l */
    public final void mo15040l(Object obj) {
        C7308b instance = (C7308b) obj;
        AbstractC6405j.m14278f(instance, "instance");
        ByteBuffer byteBuffer = instance.f29794a;
        long jLimit = byteBuffer.limit();
        int i11 = this.f29812f;
        if (jLimit != i11) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Buffer size mismatch. Expected: ", ", actual: ");
            sbM19444j.append(byteBuffer.limit());
            throw new IllegalStateException(sbM19444j.toString().toString());
        }
        C7308b c7308b = C7308b.f30891l;
        if (instance == c7308b) {
            throw new IllegalStateException("ChunkBuffer.Empty couldn't be recycled");
        }
        if (instance == c7308b) {
            throw new IllegalStateException("Empty instance couldn't be recycled");
        }
        if (instance.m15625j() != 0) {
            throw new IllegalStateException("Unable to clear buffer: it is still in use.");
        }
        if (instance.m15624i() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a part of a chain.");
        }
        if (instance.f30893h != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a view or another buffer.");
        }
    }
}
