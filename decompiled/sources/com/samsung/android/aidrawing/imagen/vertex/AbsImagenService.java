package com.samsung.android.aidrawing.imagen.vertex;

import as.C0770b;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.contentdto.GenerateEventDto;
import com.samsung.android.aidrawing.imagen.data.contentdto.MaskingEditEventDto;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.token.GoogleAuthTokenGetter;
import ht.C5470a;
import kotlin.Metadata;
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
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/vertex/AbsImagenService;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AbsImagenService {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9332a;

    public AbsImagenService() {
        Logger.f8663a.getClass();
        this.f9332a = Logger.Companion.m4849a("AbsImagenService");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ef, code lost:
    
        if (r12 == r4) goto L31;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m4988a(ImagenService006 imagenService006, MaskingEditEventDto maskingEditEventDto, AbstractC9529c abstractC9529c) {
        AbsImagenService$editImagesByMask$1 absImagenService$editImagesByMask$1;
        int i11;
        String str = imagenService006.f9372d;
        if (abstractC9529c instanceof AbsImagenService$editImagesByMask$1) {
            absImagenService$editImagesByMask$1 = (AbsImagenService$editImagesByMask$1) abstractC9529c;
            int i12 = absImagenService$editImagesByMask$1.f9333H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                absImagenService$editImagesByMask$1.f9333H = i12 - Integer.MIN_VALUE;
            } else {
                absImagenService$editImagesByMask$1 = new AbsImagenService$editImagesByMask$1(imagenService006, abstractC9529c);
            }
        } else {
            absImagenService$editImagesByMask$1 = new AbsImagenService$editImagesByMask$1(imagenService006, abstractC9529c);
        }
        Object objM15018b = absImagenService$editImagesByMask$1.f9335f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = absImagenService$editImagesByMask$1.f9333H;
        try {
            if (i13 != 0) {
                if (i13 == 1) {
                    i11 = absImagenService$editImagesByMask$1.f9334e;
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
            imagenService006.f9332a.m4854f("editImagesByMask : " + imagenService006.f9373e + str, new Object[0]);
            C13177c c13177c = imagenService006.f9371c;
            C6431d c6431d = new C6431d();
            AbstractC11058fd.m20382a(c6431d, str);
            AbstractC11077gd.m20389a(c6431d, new GoogleAuthTokenGetter().m4973a(imagenService006.f9370b));
            AbstractC11941y.m21329c(c6431d, AbstractC7974c.f33859a);
            if (maskingEditEventDto == null) {
                c6431d.f28189d = C9151c.f38010a;
                InterfaceC5857u interfaceC5857uM14285a = AbstractC6416u.m14285a(MaskingEditEventDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a, AbstractC5841f0.m13401d(interfaceC5857uM14285a), AbstractC6416u.f28156a.mo14287b(MaskingEditEventDto.class)));
            } else {
                c6431d.f28189d = maskingEditEventDto;
                InterfaceC5857u interfaceC5857uM14285a2 = AbstractC6416u.m14285a(MaskingEditEventDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a2, AbstractC5841f0.m13401d(interfaceC5857uM14285a2), AbstractC6416u.f28156a.mo14287b(MaskingEditEventDto.class)));
            }
            C7997u c7997u = C7997u.f33903c;
            AbstractC6405j.m14278f(c7997u, "<set-?>");
            c6431d.f28187b = c7997u;
            C6842i c6842i = new C6842i(c6431d, c13177c);
            absImagenService$editImagesByMask$1.f9334e = 0;
            absImagenService$editImagesByMask$1.f9333H = 1;
            objM15018b = c6842i.m15018b(new C6840g(2, null, 0), absImagenService$editImagesByMask$1);
            if (objM15018b != enumC9174a) {
                i11 = 0;
            }
            return enumC9174a;
            C0770b c0770bMo2303b = ((AbstractC6835b) objM15018b).mo2303b();
            InterfaceC5857u interfaceC5857uM14285a3 = AbstractC6416u.m14285a(GenerationImageDto.class);
            C5470a c5470aM20578a = AbstractC11328u1.m20578a(interfaceC5857uM14285a3, AbstractC5841f0.m13401d(interfaceC5857uM14285a3), AbstractC6416u.f28156a.mo14287b(GenerationImageDto.class));
            absImagenService$editImagesByMask$1.f9334e = i11;
            absImagenService$editImagesByMask$1.f9333H = 2;
            objM15018b = c0770bMo2303b.m2295a(c5470aM20578a, absImagenService$editImagesByMask$1);
        } catch (Throwable th2) {
            return AbstractC11267qe.m20541a(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ef, code lost:
    
        if (r12 == r4) goto L31;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m4989b(ImagenService006 imagenService006, GenerateEventDto generateEventDto, AbstractC9529c abstractC9529c) {
        AbsImagenService$generateImages$1 absImagenService$generateImages$1;
        int i11;
        String str = imagenService006.f9372d;
        if (abstractC9529c instanceof AbsImagenService$generateImages$1) {
            absImagenService$generateImages$1 = (AbsImagenService$generateImages$1) abstractC9529c;
            int i12 = absImagenService$generateImages$1.f9337H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                absImagenService$generateImages$1.f9337H = i12 - Integer.MIN_VALUE;
            } else {
                absImagenService$generateImages$1 = new AbsImagenService$generateImages$1(imagenService006, abstractC9529c);
            }
        } else {
            absImagenService$generateImages$1 = new AbsImagenService$generateImages$1(imagenService006, abstractC9529c);
        }
        Object objM15018b = absImagenService$generateImages$1.f9339f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = absImagenService$generateImages$1.f9337H;
        try {
            if (i13 != 0) {
                if (i13 == 1) {
                    i11 = absImagenService$generateImages$1.f9338e;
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
            imagenService006.f9332a.m4854f("generateImages : " + imagenService006.f9373e + str, new Object[0]);
            C13177c c13177c = imagenService006.f9371c;
            C6431d c6431d = new C6431d();
            AbstractC11058fd.m20382a(c6431d, str);
            AbstractC11077gd.m20389a(c6431d, new GoogleAuthTokenGetter().m4973a(imagenService006.f9370b));
            AbstractC11941y.m21329c(c6431d, AbstractC7974c.f33859a);
            if (generateEventDto == null) {
                c6431d.f28189d = C9151c.f38010a;
                InterfaceC5857u interfaceC5857uM14285a = AbstractC6416u.m14285a(GenerateEventDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a, AbstractC5841f0.m13401d(interfaceC5857uM14285a), AbstractC6416u.f28156a.mo14287b(GenerateEventDto.class)));
            } else {
                c6431d.f28189d = generateEventDto;
                InterfaceC5857u interfaceC5857uM14285a2 = AbstractC6416u.m14285a(GenerateEventDto.class);
                c6431d.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a2, AbstractC5841f0.m13401d(interfaceC5857uM14285a2), AbstractC6416u.f28156a.mo14287b(GenerateEventDto.class)));
            }
            C7997u c7997u = C7997u.f33903c;
            AbstractC6405j.m14278f(c7997u, "<set-?>");
            c6431d.f28187b = c7997u;
            C6842i c6842i = new C6842i(c6431d, c13177c);
            absImagenService$generateImages$1.f9338e = 0;
            absImagenService$generateImages$1.f9337H = 1;
            objM15018b = c6842i.m15018b(new C6840g(2, null, 0), absImagenService$generateImages$1);
            if (objM15018b != enumC9174a) {
                i11 = 0;
            }
            return enumC9174a;
            C0770b c0770bMo2303b = ((AbstractC6835b) objM15018b).mo2303b();
            InterfaceC5857u interfaceC5857uM14285a3 = AbstractC6416u.m14285a(GenerationImageDto.class);
            C5470a c5470aM20578a = AbstractC11328u1.m20578a(interfaceC5857uM14285a3, AbstractC5841f0.m13401d(interfaceC5857uM14285a3), AbstractC6416u.f28156a.mo14287b(GenerationImageDto.class));
            absImagenService$generateImages$1.f9338e = i11;
            absImagenService$generateImages$1.f9337H = 2;
            objM15018b = c0770bMo2303b.m2295a(c5470aM20578a, absImagenService$generateImages$1);
        } catch (Throwable th2) {
            return AbstractC11267qe.m20541a(th2);
        }
    }
}
