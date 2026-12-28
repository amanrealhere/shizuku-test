package com.samsung.android.aidrawing.imagen.vertex;

import as.C0770b;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.contentdto.ControlNetEditEventDto;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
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
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/vertex/ScribbleControlNetServiceImpl;", "", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScribbleControlNetServiceImpl {

    /* JADX INFO: renamed from: b */
    public static final Companion f9375b = new Companion(0);

    /* JADX INFO: renamed from: c */
    public static final LoggerBase f9376c;

    /* JADX INFO: renamed from: a */
    public final C13177c f9377a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/vertex/ScribbleControlNetServiceImpl$Companion;", "", "<init>", "()V", "Lcom/samsung/android/aidrawing/common/logging/Logger;", "log", "Lcom/samsung/android/aidrawing/common/logging/Logger;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Logger.f8663a.getClass();
        f9376c = Logger.Companion.m4849a("ScribbleControlNetServiceImpl");
    }

    public ScribbleControlNetServiceImpl(C13177c c13177c) {
        this.f9377a = c13177c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c8, code lost:
    
        if (r11 == r2) goto L30;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4992a(String str, ControlNetEditEventDto controlNetEditEventDto, AbstractC9529c abstractC9529c) {
        ScribbleControlNetServiceImpl$editImagesByControlNet$1 scribbleControlNetServiceImpl$editImagesByControlNet$1;
        int i11;
        if (abstractC9529c instanceof ScribbleControlNetServiceImpl$editImagesByControlNet$1) {
            scribbleControlNetServiceImpl$editImagesByControlNet$1 = (ScribbleControlNetServiceImpl$editImagesByControlNet$1) abstractC9529c;
            int i12 = scribbleControlNetServiceImpl$editImagesByControlNet$1.f9378H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                scribbleControlNetServiceImpl$editImagesByControlNet$1.f9378H = i12 - Integer.MIN_VALUE;
            } else {
                scribbleControlNetServiceImpl$editImagesByControlNet$1 = new ScribbleControlNetServiceImpl$editImagesByControlNet$1(this, abstractC9529c);
            }
        } else {
            scribbleControlNetServiceImpl$editImagesByControlNet$1 = new ScribbleControlNetServiceImpl$editImagesByControlNet$1(this, abstractC9529c);
        }
        Object objM15018b = scribbleControlNetServiceImpl$editImagesByControlNet$1.f9380f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = scribbleControlNetServiceImpl$editImagesByControlNet$1.f9378H;
        int i14 = 2;
        try {
            if (i13 != 0) {
                if (i13 == 1) {
                    i11 = scribbleControlNetServiceImpl$editImagesByControlNet$1.f9379e;
                    AbstractC11267qe.m20542b(objM15018b);
                } else {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM15018b);
                }
                if (objM15018b != null) {
                    return (GenerationImageDto) objM15018b;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto");
            }
            AbstractC11267qe.m20542b(objM15018b);
            C13177c c13177c = this.f9377a;
            C6431d c6431d = new C6431d();
            AbstractC11058fd.m20382a(c6431d, "/v1/projects/gen-lang-test1/locations/us-central1/publishers/google/models/imagen-2.0-edit-preview-0627:predict");
            AbstractC11077gd.m20389a(c6431d, str);
            AbstractC11941y.m21329c(c6431d, AbstractC7974c.f33859a);
            Continuation continuation = null;
            if (controlNetEditEventDto == null) {
                c6431d.f28189d = C9151c.f38010a;
                InterfaceC5857u interfaceC5857uM14285a = AbstractC6416u.m14285a(ControlNetEditEventDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a, AbstractC5841f0.m13401d(interfaceC5857uM14285a), AbstractC6416u.f28156a.mo14287b(ControlNetEditEventDto.class)));
            } else {
                c6431d.f28189d = controlNetEditEventDto;
                InterfaceC5857u interfaceC5857uM14285a2 = AbstractC6416u.m14285a(ControlNetEditEventDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a2, AbstractC5841f0.m13401d(interfaceC5857uM14285a2), AbstractC6416u.f28156a.mo14287b(ControlNetEditEventDto.class)));
            }
            C7997u c7997u = C7997u.f33903c;
            AbstractC6405j.m14278f(c7997u, "<set-?>");
            c6431d.f28187b = c7997u;
            C6842i c6842i = new C6842i(c6431d, c13177c);
            i11 = 0;
            scribbleControlNetServiceImpl$editImagesByControlNet$1.f9379e = 0;
            scribbleControlNetServiceImpl$editImagesByControlNet$1.f9378H = 1;
            objM15018b = c6842i.m15018b(new C6840g(i14, continuation, 0), scribbleControlNetServiceImpl$editImagesByControlNet$1);
            if (objM15018b == enumC9174a) {
            }
            return enumC9174a;
            C0770b c0770bMo2303b = ((AbstractC6835b) objM15018b).mo2303b();
            InterfaceC5857u interfaceC5857uM14285a3 = AbstractC6416u.m14285a(GenerationImageDto.class);
            C5470a c5470aM20578a = AbstractC11328u1.m20578a(interfaceC5857uM14285a3, AbstractC5841f0.m13401d(interfaceC5857uM14285a3), AbstractC6416u.f28156a.mo14287b(GenerationImageDto.class));
            scribbleControlNetServiceImpl$editImagesByControlNet$1.f9379e = i11;
            scribbleControlNetServiceImpl$editImagesByControlNet$1.f9378H = 2;
            objM15018b = c0770bMo2303b.m2295a(c5470aM20578a, scribbleControlNetServiceImpl$editImagesByControlNet$1);
        } catch (Throwable th2) {
            return AbstractC11267qe.m20541a(th2);
        }
    }
}
