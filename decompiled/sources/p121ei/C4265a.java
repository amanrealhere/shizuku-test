package p121ei;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveGestureRouter;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$view$1;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$liveScrollCallback$1;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: ei.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4265a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21509a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ContextualTranslationActivity f21510b;

    public /* synthetic */ C4265a(int i11, ContextualTranslationActivity contextualTranslationActivity) {
        this.f21509a = i11;
        this.f21510b = contextualTranslationActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f21509a;
        final ContextualTranslationActivity contextualTranslationActivity = this.f21510b;
        switch (i11) {
            case 0:
                ContextualTranslationActivity.Companion companion = ContextualTranslationActivity.f12351W2;
                ContextualTranslationActivity contextualTranslationActivity2 = this.f21510b;
                ScrollInjector scrollInjector = contextualTranslationActivity2.f12360H2;
                if (scrollInjector == null) {
                    scrollInjector = new ScrollInjector(contextualTranslationActivity2, new C4265a(4, contextualTranslationActivity2));
                    contextualTranslationActivity2.f12360H2 = scrollInjector;
                }
                ScrollInjector scrollInjector2 = scrollInjector;
                C4265a c4265a = new C4265a(3, contextualTranslationActivity2);
                ContextualTranslationActivity$liveScrollCallback$1 contextualTranslationActivity$liveScrollCallback$1 = contextualTranslationActivity2.f12371S2;
                Rune.f13043a.getClass();
                return new LiveGestureRouter(AbstractC7333p.m15779i(new ScrollGestureHandler(contextualTranslationActivity2, 1, scrollInjector2, c4265a, contextualTranslationActivity$liveScrollCallback$1, true, ((Boolean) Rune.f13072l0.getValue()).booleanValue())));
            case 1:
                ContextualTranslationActivity.Companion companion2 = ContextualTranslationActivity.f12351W2;
                return new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$broadcastReceiver$2$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        String action;
                        if (intent != null && (action = intent.getAction()) != null && action.hashCode() == -2128145023 && action.equals("android.intent.action.SCREEN_OFF")) {
                            ContextualTranslationActivity contextualTranslationActivity3 = contextualTranslationActivity;
                            contextualTranslationActivity3.f12376t2.mo6511c("screen off, finish live translate", new Object[0]);
                            contextualTranslationActivity3.finish();
                        }
                    }
                };
            case 2:
                ContextualTranslationActivity.Companion companion3 = ContextualTranslationActivity.f12351W2;
                contextualTranslationActivity.finish();
                return Unit.f28134a;
            case 3:
                LiveScrollWindow liveScrollWindow = contextualTranslationActivity.f12362J2;
                if (liveScrollWindow != null) {
                    LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = liveScrollWindow.f11436g;
                    IBinder windowToken = liveScrollWindow$attach$view$1 != null ? liveScrollWindow$attach$view$1.getWindowToken() : null;
                    if (windowToken != null) {
                        return windowToken;
                    }
                }
                return contextualTranslationActivity.getWindow().getDecorView().getWindowToken();
            default:
                LiveScrollWindow liveScrollWindow2 = contextualTranslationActivity.f12362J2;
                return Boolean.valueOf(liveScrollWindow2 != null ? liveScrollWindow2.m5834c() : false);
        }
    }
}
