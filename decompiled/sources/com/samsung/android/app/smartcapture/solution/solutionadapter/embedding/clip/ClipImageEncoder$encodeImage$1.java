package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import lu.C6864m;
import my.C7414b;
import o50.C7831m;
import org.tensorflow.lite.Interpreter;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0014\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder$encodeImage$1", m18691f = "ClipImageEncoder.kt", m18692l = {217}, m18693m = "invokeSuspend", m18694v = 1)
final class ClipImageEncoder$encodeImage$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f17032H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f17033L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ClipImageEncoder f17034M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Bitmap f17035Q;

    /* JADX INFO: renamed from: e */
    public C7414b f17036e;

    /* JADX INFO: renamed from: f */
    public ClipImageEncoder f17037f;

    /* JADX INFO: renamed from: s */
    public Bitmap f17038s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipImageEncoder$encodeImage$1(ClipImageEncoder clipImageEncoder, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17034M = clipImageEncoder;
        this.f17035Q = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ClipImageEncoder$encodeImage$1 clipImageEncoder$encodeImage$1 = new ClipImageEncoder$encodeImage$1(this.f17034M, this.f17035Q, continuation);
        clipImageEncoder$encodeImage$1.f17033L = obj;
        return clipImageEncoder$encodeImage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClipImageEncoder$encodeImage$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [lu.m] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [float[]] */
    /* JADX WARN: Type inference failed for: r0v23 */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C7414b c7414b;
        ClipImageEncoder clipImageEncoder;
        Bitmap bitmap;
        ?? M20541a;
        float[] fArr;
        CoroutineScope coroutineScope = (CoroutineScope) this.f17033L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17032H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7414b c7414b2 = ClipImageEncoder.f17020l;
            this.f17033L = coroutineScope;
            this.f17036e = c7414b2;
            ClipImageEncoder clipImageEncoder2 = this.f17034M;
            this.f17037f = clipImageEncoder2;
            Bitmap bitmap2 = this.f17035Q;
            this.f17038s = bitmap2;
            this.f17032H = 1;
            if (c7414b2.mo14314a(this) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
            clipImageEncoder = clipImageEncoder2;
            bitmap = bitmap2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = this.f17038s;
            clipImageEncoder = this.f17037f;
            c7414b = this.f17036e;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            boolean zM8087a = ClipImageEncoder.m8087a(clipImageEncoder);
            int i12 = clipImageEncoder.f17027g;
            if (zM8087a) {
                int i13 = clipImageEncoder.f17025e;
                float[][] fArr2 = new float[i13][];
                for (int i14 = 0; i14 < i13; i14++) {
                    fArr2[i14] = new float[clipImageEncoder.f17026f];
                }
                float[][][] fArr3 = {fArr2};
                float[][] fArr4 = {new float[i12]};
                HashMap map = new HashMap();
                map.put(new Integer(0), fArr3);
                map.put(new Integer(1), fArr4);
                C7831m c7831mM8088b = ClipImageEncoder.m8088b(clipImageEncoder, bitmap);
                ByteBuffer[] byteBufferArr = {c7831mM8088b != null ? c7831mM8088b.m16562a().f36095a : null};
                try {
                    Interpreter interpreter = ClipImageEncoder.f17019k;
                    if (interpreter != null) {
                        interpreter.m17012h(byteBufferArr, map);
                        M20541a = new float[i12];
                        int i15 = 0;
                        for (int i16 = 0; i16 < i12; i16++) {
                            M20541a[i15] = fArr4[0][i16];
                            i15++;
                        }
                    } else {
                        M20541a = 0;
                    }
                } catch (Throwable th2) {
                    M20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(M20541a);
                if (thM14262a != null) {
                    clipImageEncoder.f17022b.mo6510b("Error running image inference: " + thM14262a.getMessage(), new Object[0]);
                }
                boolean z9 = M20541a instanceof C6864m;
                ?? r1 = M20541a;
                if (z9) {
                    r1 = 0;
                }
                fArr = (float[]) r1;
            } else {
                fArr = null;
            }
            c7414b.mo14315d(null);
            return fArr;
        } catch (Throwable th3) {
            c7414b.mo14315d(null);
            throw th3;
        }
    }
}
