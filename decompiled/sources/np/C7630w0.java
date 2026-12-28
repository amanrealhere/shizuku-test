package np;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.C3298b;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: np.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7630w0 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ TufMetadataBundle f31999H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ boolean f32000L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C7608l1 f32001M;

    /* JADX INFO: renamed from: e */
    public int f32002e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ String f32003f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ byte[] f32004s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7630w0(TufMetadataBundle tufMetadataBundle, boolean z9, C7608l1 c7608l1, Continuation continuation) {
        super(3, continuation);
        this.f31999H = tufMetadataBundle;
        this.f32000L = z9;
        this.f32001M = c7608l1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z9 = this.f32000L;
        C7608l1 c7608l1 = this.f32001M;
        C7630w0 c7630w0 = new C7630w0(this.f31999H, z9, c7608l1, (Continuation) obj3);
        c7630w0.f32003f = (String) obj;
        c7630w0.f32004s = (byte[]) obj2;
        return c7630w0.invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r9 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r9 == r0) goto L25;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Map hashes;
        String str;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f32002e;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
                return (String) obj;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return (String) obj;
        }
        AbstractC11267qe.m20542b(obj);
        String str2 = this.f32003f;
        byte[] bArr = this.f32004s;
        TufTargetInfo tufTargetInfo = (TufTargetInfo) this.f31999H.getTargets().getTargets().get(str2);
        if (tufTargetInfo == null || (hashes = tufTargetInfo.getHashes()) == null || (str = (String) hashes.get("sha256")) == null) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Missing sha256 for target ", str2));
        }
        boolean z9 = this.f32000L;
        C7608l1 c7608l1 = this.f32001M;
        if (z9) {
            C3298b c3298b = c7608l1.f31863c;
            this.f32003f = null;
            this.f32002e = 1;
            obj = c3298b.m10064p(str2, str, bArr, this);
        } else {
            C3298b c3298b2 = c7608l1.f31863c;
            this.f32003f = null;
            this.f32002e = 2;
            obj = c3298b2.m10058g(str2, str, bArr, this);
        }
        return enumC9174a;
    }
}
