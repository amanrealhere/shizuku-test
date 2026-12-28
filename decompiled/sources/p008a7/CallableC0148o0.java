package p008a7;

import ai.C0261d;
import android.content.Context;
import androidx.fragment.app.C0436e0;
import cg.C1700b;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.sdk.scs.p071ai.text.bnlp.BasicNlpAnalyzer;
import com.samsung.android.sdk.scs.p071ai.text.event.EventCategoryClassifier;
import com.samsung.android.sdk.scs.p071ai.text.event.EventExtractor;
import com.samsung.android.sdk.scs.p071ai.text.language.LanguageDetector;
import com.samsung.android.sdk.scs.p071ai.text.reminder.ReminderEntityExtractor;
import com.samsung.android.sdk.scs.p071ai.text.unit.UnitConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AbstractC6405j;
import p187h7.C5334c;
import p187h7.C5346o;
import p187h7.C5349r;
import p187h7.C5354w;
import p474u9.AbstractC10319z;
import p498v7.AbstractC10709n;
import p606z6.AbstractC13064w;
import p606z6.C13038h;
import p606z6.C13062u;
import p606z6.C13063v;
import p606z6.C13066y;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: a7.o0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC0148o0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f409a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f410b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f411c;

    public /* synthetic */ CallableC0148o0(int i11, Object obj, Object obj2) {
        this.f409a = i11;
        this.f410b = obj;
        this.f411c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i11 = this.f409a;
        Object obj = this.f411c;
        Object obj2 = this.f410b;
        switch (i11) {
            case 0:
                AbstractC0146n0 abstractC0146n0 = (AbstractC0146n0) obj2;
                C0156s0 c0156s0 = (C0156s0) obj;
                C5349r c5349r = c0156s0.f440a;
                String str = c0156s0.f442c;
                C5354w c5354w = c0156s0.f449j;
                boolean z9 = true;
                boolean z11 = false;
                if (abstractC0146n0 instanceof C0142l0) {
                    AbstractC13064w abstractC13064w = ((C0142l0) abstractC0146n0).f400a;
                    EnumC13047l0 enumC13047l0M12827d = c5354w.m12827d(str);
                    C5346o c5346oMo2142g = c0156s0.f448i.mo2142g();
                    c5346oMo2142g.getClass();
                    AbstractC10319z.m19575c(c5346oMo2142g.f24747a, false, true, new C1700b(str, 23));
                    if (enumC13047l0M12827d == null) {
                        z9 = false;
                    } else if (enumC13047l0M12827d == EnumC13047l0.RUNNING) {
                        String str2 = c0156s0.f452m;
                        if (abstractC13064w instanceof C13063v) {
                            String str3 = AbstractC0160u0.f460a;
                            C13066y.m22547e().m22553f(str3, "Worker result SUCCESS for " + str2);
                            if (c5349r.m12822c()) {
                                c0156s0.m386c();
                            } else {
                                c5354w.m12833j(EnumC13047l0.SUCCEEDED, str);
                                C13038h c13038h = ((C13063v) abstractC13064w).f48225a;
                                AbstractC6405j.m14277e(c13038h, "getOutputData(...)");
                                AbstractC10319z.m19575c(c5354w.f24803a, false, true, new C0261d(20, c13038h, str));
                                c0156s0.f446g.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C5334c c5334c = c0156s0.f450k;
                                for (String str4 : c5334c.m12814a(str)) {
                                    if (c5354w.m12827d(str4) == EnumC13047l0.BLOCKED && ((Boolean) AbstractC10319z.m19575c(c5334c.f24721a, true, false, new C1700b(str4, 19))).booleanValue()) {
                                        C13066y.m22547e().m22553f(AbstractC0160u0.f460a, "Setting status to enqueued for ".concat(str4));
                                        c5354w.m12833j(EnumC13047l0.ENQUEUED, str4);
                                        c5354w.m12832i(jCurrentTimeMillis, str4);
                                    }
                                }
                            }
                        } else if (abstractC13064w instanceof C13062u) {
                            String str5 = AbstractC0160u0.f460a;
                            C13066y.m22547e().m22553f(str5, "Worker result RETRY for " + str2);
                            c0156s0.m385b(-256);
                        } else {
                            String str6 = AbstractC0160u0.f460a;
                            C13066y.m22547e().m22553f(str6, "Worker result FAILURE for " + str2);
                            if (c5349r.m12822c()) {
                                c0156s0.m386c();
                            } else {
                                c0156s0.m387d(abstractC13064w);
                            }
                        }
                        z9 = false;
                    } else if (enumC13047l0M12827d.m22538a()) {
                        z9 = false;
                    } else {
                        c0156s0.m385b(-512);
                    }
                    z11 = z9;
                } else if (abstractC0146n0 instanceof C0140k0) {
                    c0156s0.m387d(((C0140k0) abstractC0146n0).f398a);
                } else {
                    if (!(abstractC0146n0 instanceof C0144m0)) {
                        throw new C0436e0(7);
                    }
                    int i12 = ((C0144m0) abstractC0146n0).f402a;
                    if (AbstractC6405j.m14274b(c5349r.f24794y, Boolean.TRUE)) {
                        String str7 = AbstractC0160u0.f460a;
                        C13066y.m22547e().m22549a(str7, "Worker " + c5349r.f24772c + " was interrupted. Backing off.");
                        c0156s0.m385b(i12);
                    } else {
                        EnumC13047l0 enumC13047l0M12827d2 = c5354w.m12827d(str);
                        if (enumC13047l0M12827d2 == null || enumC13047l0M12827d2.m22538a()) {
                            String str8 = AbstractC0160u0.f460a;
                            C13066y.m22547e().m22549a(str8, "Status for " + str + " is " + enumC13047l0M12827d2 + " ; not doing any work");
                            z9 = false;
                        } else {
                            String str9 = AbstractC0160u0.f460a;
                            C13066y.m22547e().m22549a(str9, "Status for " + str + " is " + enumC13047l0M12827d2 + "; not doing any work and rescheduling for later execution");
                            c5354w.m12833j(EnumC13047l0.ENQUEUED, str);
                            c5354w.m12834k(i12, str);
                            c5354w.m12830g(-1L, str);
                        }
                    }
                    z11 = z9;
                }
                return Boolean.valueOf(z11);
            case 1:
                return ((UnitConverter) obj2).lambda$getBundleFromInput$0((String) obj);
            case 2:
                return ((BasicNlpAnalyzer) obj2).lambda$isSupportedLanguage$0((String) obj);
            case 3:
                return ((EventCategoryClassifier) obj2).lambda$classify$0((ArrayList) obj);
            case 4:
                return ((EventExtractor) obj2).lambda$isSupported$0((String) obj);
            case 5:
                return ((ReminderEntityExtractor) obj2).lambda$isSupported$0((String) obj);
            case 6:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                String str10 = (String) obj;
                if (!lottieAnimationView.f6756M) {
                    return AbstractC10709n.m20031b(lottieAnimationView.getContext(), str10, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = AbstractC10709n.f42725a;
                return AbstractC10709n.m20031b(context, str10, "asset_" + str10);
            default:
                return ((LanguageDetector) obj2).lambda$detect$0((String) obj);
        }
    }
}
