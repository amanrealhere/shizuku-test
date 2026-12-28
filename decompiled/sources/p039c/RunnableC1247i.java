package p039c;

import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.util.concurrent.C1740o;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.ActivityContextualTranslationBinding;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationOutlineWindow;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.screenshot.CueAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p084d5.AbstractC3927a;
import p133f.C4448e;
import p133f.InterfaceC4445b;
import p139f5.BinderC4591l0;
import p139f5.C4580g;
import p139f5.C4610v;
import p139f5.C4615x0;
import p139f5.InterfaceC4584i;
import p139f5.RunnableC4570b0;
import p162g.C4938a;
import p242jj.RunnableC6149a;
import p305m7.BinderC7221j;
import p305m7.InterfaceC7218g;
import p305m7.RunnableC7219h;
import p316n5.C7480a;
import p316n5.InterfaceC7484e;
import p474u9.AbstractC10163j8;
import p606z6.AbstractC13065x;

/* JADX INFO: renamed from: c.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1247i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5190a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5191b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f5192c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5193d;

    public /* synthetic */ RunnableC1247i(Object obj, int i11, Object obj2, int i12) {
        this.f5190a = i12;
        this.f5191b = obj;
        this.f5192c = i11;
        this.f5193d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4615x0 c4615x0;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderM1800R;
        switch (this.f5190a) {
            case 0:
                C1248j c1248j = (C1248j) this.f5191b;
                int i11 = this.f5192c;
                Object obj = ((C4938a) this.f5193d).f23426a;
                String str = (String) c1248j.f5194a.get(Integer.valueOf(i11));
                if (str == null) {
                    return;
                }
                C4448e c4448e = (C4448e) c1248j.f5198e.get(str);
                if ((c4448e != null ? c4448e.f21970a : null) == null) {
                    c1248j.f5200g.remove(str);
                    c1248j.f5199f.put(str, obj);
                    return;
                }
                InterfaceC4445b interfaceC4445b = c4448e.f21970a;
                AbstractC6405j.m14276d(interfaceC4445b, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                if (c1248j.f5197d.remove(str)) {
                    interfaceC4445b.mo572c(obj);
                    return;
                }
                return;
            case 1:
                ((C1248j) this.f5191b).m2971a(this.f5192c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f5193d));
                return;
            case 2:
                ContextualTranslationActivity contextualTranslationActivity = (ContextualTranslationActivity) this.f5191b;
                int i12 = this.f5192c;
                Bitmap bitmap = (Bitmap) this.f5193d;
                ContextualTranslationActivity.Companion companion = ContextualTranslationActivity.f12351W2;
                if (contextualTranslationActivity.isFinishing() || contextualTranslationActivity.isDestroyed() || i12 != contextualTranslationActivity.f12363K2) {
                    return;
                }
                ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity.f12377u2;
                if (activityContextualTranslationBinding == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                activityContextualTranslationBinding.f11937a.setVisibility(0);
                ActivityContextualTranslationBinding activityContextualTranslationBinding2 = contextualTranslationActivity.f12377u2;
                if (activityContextualTranslationBinding2 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                activityContextualTranslationBinding2.f11938b.setVisibility(0);
                if (bitmap != null) {
                    ActivityContextualTranslationBinding activityContextualTranslationBinding3 = contextualTranslationActivity.f12377u2;
                    if (activityContextualTranslationBinding3 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    FrameLayout frameLayout = activityContextualTranslationBinding3.f11937a;
                    Resources resources = contextualTranslationActivity.getResources();
                    AbstractC6405j.m14277e(resources, "getResources(...)");
                    frameLayout.setBackground(new BitmapDrawable(resources, bitmap));
                    LiveScrollWindow liveScrollWindow = contextualTranslationActivity.f12362J2;
                    if (liveScrollWindow != null) {
                        liveScrollWindow.m5849s();
                    }
                    ActivityContextualTranslationBinding activityContextualTranslationBinding4 = contextualTranslationActivity.f12377u2;
                    if (activityContextualTranslationBinding4 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    AbstractC6405j.m14277e(activityContextualTranslationBinding4.f11937a, "getRoot(...)");
                    contextualTranslationActivity.getClass();
                    ContextualTranslationOutlineWindow contextualTranslationOutlineWindow = contextualTranslationActivity.f12356D2;
                    TranslateOutlineView translateOutlineView = contextualTranslationOutlineWindow.f12400d;
                    if (translateOutlineView == null) {
                        contextualTranslationOutlineWindow.f12402f = true;
                        return;
                    } else {
                        translateOutlineView.m6180a();
                        return;
                    }
                }
                return;
            case 3:
                C4610v c4610v = (C4610v) this.f5191b;
                C1740o c1740o = (C1740o) this.f5193d;
                int i13 = this.f5192c;
                try {
                    c4615x0 = (C4615x0) c1740o.f7369a;
                    AbstractC3927a.m11353d(c4615x0, "SessionResult must not be null");
                } catch (InterruptedException | ExecutionException e2) {
                    AbstractC3927a.m11357h(e2, "MCImplBase", "Session operation failed");
                    c4615x0 = new C4615x0(-1);
                } catch (CancellationException e11) {
                    AbstractC3927a.m11357h(e11, "MCImplBase", "Session operation cancelled");
                    c4615x0 = new C4615x0(1);
                }
                InterfaceC4584i interfaceC4584i = c4610v.f22715v;
                if (interfaceC4584i == null) {
                    return;
                }
                try {
                    BinderC4591l0 binderC4591l0 = c4610v.f22696c;
                    Bundle bundleM12077b = c4615x0.m12077b();
                    C4580g c4580g = (C4580g) interfaceC4584i;
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                        parcelObtain.writeStrongInterface(binderC4591l0);
                        parcelObtain.writeInt(i13);
                        AbstractC10163j8.m19415a(parcelObtain, bundleM12077b);
                        c4580g.f22557g.transact(3014, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException unused) {
                    AbstractC3927a.m11358i("MCImplBase", "Error in sending");
                    return;
                }
                break;
            case 4:
                AbstractC13065x abstractC13065x = (AbstractC13065x) this.f5191b;
                int i14 = this.f5192c;
                InterfaceC7218g interfaceC7218g = (InterfaceC7218g) this.f5193d;
                abstractC13065x.m22546d(i14);
                RunnableC7219h.m15531b(interfaceC7218g, BinderC7221j.f30647o);
                return;
            case 5:
                ((InterfaceC7484e) ((C7480a) this.f5191b).f31298e).mo14227k(this.f5192c, this.f5193d);
                return;
            case 6:
                SelectableCropView.m7792b((SelectableCropView) this.f5191b, this.f5192c, (View) this.f5193d);
                return;
            case 7:
                SettingsFragment settingsFragment = (SettingsFragment) this.f5191b;
                String str2 = (String) this.f5193d;
                int i15 = this.f5192c;
                if (!settingsFragment.isAdded() || (recyclerView = settingsFragment.f30531c) == null || recyclerView.getAdapter() == null || settingsFragment.m15513f(str2) == null || (viewHolderM1800R = settingsFragment.f30531c.m1800R(i15)) == null) {
                    return;
                }
                View view = viewHolderM1800R.f2861a;
                if (view.getBackground() != null) {
                    view.getBackground().setHotspot(view.getWidth() / 2, view.getHeight() / 2);
                }
                view.setPressed(true);
                settingsFragment.f10019L2.postDelayed(new RunnableC6149a(view, 1), 4000L);
                return;
            case 8:
                CueAnimationLayout cueAnimationLayout = (CueAnimationLayout) this.f5191b;
                int i16 = this.f5192c;
                View view2 = (View) this.f5193d;
                PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                cueAnimationLayout.post(new RunnableC4570b0(i16, 9, cueAnimationLayout));
                view2.animate().setInterpolator(ScrollCaptureUiAnimation.f14824b).alpha(1.0f).setStartDelay(450L).setDuration(566L).start();
                return;
            default:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.f5191b;
                int i17 = this.f5192c;
                C6415t c6415t = (C6415t) this.f5193d;
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                if (aiAssistSmartSelectActivity.isFinishing() || aiAssistSmartSelectActivity.isDestroyed() || i17 != aiAssistSmartSelectActivity.f10349P2) {
                    return;
                }
                aiAssistSmartSelectActivity.m5607Y(false);
                if (c6415t.f28155a == null) {
                    if (aiAssistSmartSelectActivity.f10383g3 != null) {
                        aiAssistSmartSelectActivity.f10412x2.mo6509a("recapture failed, restoring the previous capture", new Object[0]);
                        aiAssistSmartSelectActivity.m5606X();
                        return;
                    } else {
                        LiveScrollWindow liveScrollWindow2 = aiAssistSmartSelectActivity.f10335I2;
                        if (liveScrollWindow2 != null) {
                            liveScrollWindow2.m5849s();
                            return;
                        }
                        return;
                    }
                }
                ((ScreenCaptureViewModel) aiAssistSmartSelectActivity.f10325D2.getValue()).m5648g((Bitmap) c6415t.f28155a);
                Rune.f13043a.getClass();
                if (((Boolean) Rune.f13078o0.getValue()).booleanValue()) {
                    TextExtractionViewModel textExtractionViewModelM5603U = aiAssistSmartSelectActivity.m5603U();
                    Object obj2 = c6415t.f28155a;
                    Bitmap bitmap2 = (Bitmap) obj2;
                    textExtractionViewModelM5603U.f11879V1 = bitmap2;
                    TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModelM5603U.f11878Q;
                    if (textExtractionViewHelper != null) {
                        textExtractionViewHelper.f11853o = bitmap2;
                    }
                    ContextualActionController contextualActionController = aiAssistSmartSelectActivity.f10368Y3;
                    if (contextualActionController == null) {
                        AbstractC6405j.m14283k("contextualActionController");
                        throw null;
                    }
                    Bitmap bitmap3 = (Bitmap) obj2;
                    AbstractC6405j.m14278f(bitmap3, "bitmap");
                    contextualActionController.f10229g = bitmap3;
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding.f11951r2.m6171s();
                }
                aiAssistSmartSelectActivity.m5600R().m5644s(aiAssistSmartSelectActivity.getApplicationContext(), (Bitmap) c6415t.f28155a);
                return;
        }
    }

    public /* synthetic */ RunnableC1247i(Object obj, Object obj2, int i11, int i12) {
        this.f5190a = i12;
        this.f5191b = obj;
        this.f5193d = obj2;
        this.f5192c = i11;
    }
}
