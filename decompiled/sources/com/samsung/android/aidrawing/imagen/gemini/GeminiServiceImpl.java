package com.samsung.android.aidrawing.imagen.gemini;

import as.C0770b;
import com.samsung.android.aidrawing.imagen.data.contentdto.ImageToTextDto;
import com.samsung.android.aidrawing.imagen.data.resultdto.GeminiResultDto;
import ht.C5470a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import ls.AbstractC6835b;
import ls.C6840g;
import ls.C6842i;
import p224iv.AbstractC5841f0;
import p224iv.InterfaceC5857u;
import p267ks.C6431d;
import p355os.AbstractC7974c;
import p355os.C7997u;
import p522w9.AbstractC11058fd;
import p522w9.AbstractC11077gd;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11328u1;
import p545x9.AbstractC11941y;
import p619zr.C13177c;
import rs.C9151c;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/gemini/GeminiServiceImpl;", "Lcom/samsung/android/aidrawing/imagen/gemini/GeminiService;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GeminiServiceImpl implements GeminiService {

    /* JADX INFO: renamed from: b */
    public final C13177c f9286b;

    public GeminiServiceImpl(C13177c c13177c) {
        this.f9286b = c13177c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c8, code lost:
    
        if (r11 == r2) goto L30;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4965a(String str, ImageToTextDto imageToTextDto, AbstractC9529c abstractC9529c) {
        GeminiServiceImpl$requestImageToText$1 geminiServiceImpl$requestImageToText$1;
        int i11;
        if (abstractC9529c instanceof GeminiServiceImpl$requestImageToText$1) {
            geminiServiceImpl$requestImageToText$1 = (GeminiServiceImpl$requestImageToText$1) abstractC9529c;
            int i12 = geminiServiceImpl$requestImageToText$1.f9287H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                geminiServiceImpl$requestImageToText$1.f9287H = i12 - Integer.MIN_VALUE;
            } else {
                geminiServiceImpl$requestImageToText$1 = new GeminiServiceImpl$requestImageToText$1(this, abstractC9529c);
            }
        } else {
            geminiServiceImpl$requestImageToText$1 = new GeminiServiceImpl$requestImageToText$1(this, abstractC9529c);
        }
        Object objM15018b = geminiServiceImpl$requestImageToText$1.f9289f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = geminiServiceImpl$requestImageToText$1.f9287H;
        int i14 = 2;
        try {
            if (i13 != 0) {
                if (i13 == 1) {
                    i11 = geminiServiceImpl$requestImageToText$1.f9288e;
                    AbstractC11267qe.m20542b(objM15018b);
                } else {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM15018b);
                }
                if (objM15018b != null) {
                    return (GeminiResultDto) objM15018b;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.samsung.android.aidrawing.imagen.data.resultdto.GeminiResultDto");
            }
            AbstractC11267qe.m20542b(objM15018b);
            C13177c c13177c = this.f9286b;
            C6431d c6431d = new C6431d();
            AbstractC11058fd.m20382a(c6431d, "/v1/projects/frameworkai-dev/locations/us-central1/publishers/google/models/gemini-1.5-flash-001:generateContent");
            AbstractC11077gd.m20389a(c6431d, str);
            AbstractC11941y.m21329c(c6431d, AbstractC7974c.f33859a);
            Continuation continuation = null;
            if (imageToTextDto == null) {
                c6431d.f28189d = C9151c.f38010a;
                InterfaceC5857u interfaceC5857uM14285a = AbstractC6416u.m14285a(ImageToTextDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a, AbstractC5841f0.m13401d(interfaceC5857uM14285a), AbstractC6416u.f28156a.mo14287b(ImageToTextDto.class)));
            } else {
                c6431d.f28189d = imageToTextDto;
                InterfaceC5857u interfaceC5857uM14285a2 = AbstractC6416u.m14285a(ImageToTextDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a2, AbstractC5841f0.m13401d(interfaceC5857uM14285a2), AbstractC6416u.f28156a.mo14287b(ImageToTextDto.class)));
            }
            C7997u c7997u = C7997u.f33903c;
            AbstractC6405j.m14278f(c7997u, "<set-?>");
            c6431d.f28187b = c7997u;
            C6842i c6842i = new C6842i(c6431d, c13177c);
            i11 = 0;
            geminiServiceImpl$requestImageToText$1.f9288e = 0;
            geminiServiceImpl$requestImageToText$1.f9287H = 1;
            objM15018b = c6842i.m15018b(new C6840g(i14, continuation, 0), geminiServiceImpl$requestImageToText$1);
            if (objM15018b == enumC9174a) {
            }
            return enumC9174a;
            C0770b c0770bMo2303b = ((AbstractC6835b) objM15018b).mo2303b();
            InterfaceC5857u interfaceC5857uM14285a3 = AbstractC6416u.m14285a(GeminiResultDto.class);
            C5470a c5470aM20578a = AbstractC11328u1.m20578a(interfaceC5857uM14285a3, AbstractC5841f0.m13401d(interfaceC5857uM14285a3), AbstractC6416u.f28156a.mo14287b(GeminiResultDto.class));
            geminiServiceImpl$requestImageToText$1.f9288e = i11;
            geminiServiceImpl$requestImageToText$1.f9287H = 2;
            objM15018b = c0770bMo2303b.m2295a(c5470aM20578a, geminiServiceImpl$requestImageToText$1);
        } catch (Throwable th2) {
            return AbstractC11267qe.m20541a(th2);
        }
    }
}
