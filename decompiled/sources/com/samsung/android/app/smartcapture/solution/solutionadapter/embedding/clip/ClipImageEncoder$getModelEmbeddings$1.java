package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder$getModelEmbeddings$1", m18691f = "ClipImageEncoder.kt", m18692l = {217}, m18693m = "invokeSuspend", m18694v = 1)
final class ClipImageEncoder$getModelEmbeddings$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f17039H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f17040L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ClipImageEncoder f17041M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Bitmap f17042Q;

    /* JADX INFO: renamed from: e */
    public C7414b f17043e;

    /* JADX INFO: renamed from: f */
    public ClipImageEncoder f17044f;

    /* JADX INFO: renamed from: s */
    public Bitmap f17045s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipImageEncoder$getModelEmbeddings$1(ClipImageEncoder clipImageEncoder, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17041M = clipImageEncoder;
        this.f17042Q = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ClipImageEncoder$getModelEmbeddings$1 clipImageEncoder$getModelEmbeddings$1 = new ClipImageEncoder$getModelEmbeddings$1(this.f17041M, this.f17042Q, continuation);
        clipImageEncoder$getModelEmbeddings$1.f17040L = obj;
        return clipImageEncoder$getModelEmbeddings$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClipImageEncoder$getModelEmbeddings$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C7414b c7414b;
        ClipImageEncoder clipImageEncoder;
        Bitmap bitmap;
        Object objM20541a;
        Pair pair;
        CoroutineScope coroutineScope = (CoroutineScope) this.f17040L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17039H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7414b c7414b2 = ClipImageEncoder.f17020l;
            this.f17040L = coroutineScope;
            this.f17043e = c7414b2;
            ClipImageEncoder clipImageEncoder2 = this.f17041M;
            this.f17044f = clipImageEncoder2;
            Bitmap bitmap2 = this.f17042Q;
            this.f17045s = bitmap2;
            this.f17039H = 1;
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
            bitmap = this.f17045s;
            clipImageEncoder = this.f17044f;
            c7414b = this.f17043e;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            boolean zM8087a = ClipImageEncoder.m8087a(clipImageEncoder);
            int i12 = clipImageEncoder.f17027g;
            int i13 = clipImageEncoder.f17025e;
            int i14 = clipImageEncoder.f17026f;
            if (zM8087a) {
                float[][] fArr = new float[i13][];
                for (int i15 = 0; i15 < i13; i15++) {
                    fArr[i15] = new float[i14];
                }
                float[][][] fArr2 = {fArr};
                float[][] fArr3 = {new float[i12]};
                HashMap map = new HashMap();
                map.put(new Integer(0), fArr2);
                map.put(new Integer(1), fArr3);
                C7831m c7831mM8088b = ClipImageEncoder.m8088b(clipImageEncoder, bitmap);
                ByteBuffer[] byteBufferArr = {c7831mM8088b != null ? c7831mM8088b.m16562a().f36095a : null};
                try {
                    Interpreter interpreter = ClipImageEncoder.f17019k;
                    if (interpreter != null) {
                        interpreter.m17012h(byteBufferArr, map);
                        float[] fArr4 = new float[i13 * i14];
                        int i16 = 0;
                        for (int i17 = 0; i17 < i13; i17++) {
                            for (int i18 = 0; i18 < i14; i18++) {
                                fArr4[i16] = fArr2[0][i17][i18];
                                i16++;
                            }
                        }
                        float[] fArr5 = new float[i12];
                        int i19 = 0;
                        for (int i21 = 0; i21 < i12; i21++) {
                            fArr5[i19] = fArr3[0][i21];
                            i19++;
                        }
                        objM20541a = new Pair(fArr4, fArr5);
                    } else {
                        objM20541a = null;
                    }
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    clipImageEncoder.f17022b.mo6510b("Error running image inference: " + thM14262a.getMessage(), new Object[0]);
                }
                if (objM20541a instanceof C6864m) {
                    objM20541a = null;
                }
                pair = (Pair) objM20541a;
            } else {
                pair = null;
            }
            c7414b.mo14315d(null);
            return pair;
        } catch (Throwable th3) {
            c7414b.mo14315d(null);
            throw th3;
        }
    }
}
