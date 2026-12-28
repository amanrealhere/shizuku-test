package p613zg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Window;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.GifCapsuleCommand;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.time.LocalTime;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p083d4.C3899n1;
import p191hb.C5374f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: zg.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13136d implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48349a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasicCapsuleCreator f48350b;

    public /* synthetic */ C13136d(BasicCapsuleCreator basicCapsuleCreator, int i11) {
        this.f48349a = i11;
        this.f48350b = basicCapsuleCreator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Window window;
        int i11 = this.f48349a;
        Unit unit = Unit.f28134a;
        BasicCapsuleCreator basicCapsuleCreator = this.f48350b;
        switch (i11) {
            case 0:
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                basicCapsuleCreator.f10909e.invoke(Boolean.FALSE);
                break;
            default:
                GifCapsuleCommand gifCapsuleCommand = new GifCapsuleCommand(basicCapsuleCreator.f10920k);
                Context contextM5750c = gifCapsuleCommand.m5750c();
                HashMap map = DeviceUtils.f12964a;
                if ((contextM5750c instanceof Activity) && (window = ((Activity) contextM5750c).getWindow()) != null) {
                    new C3899n1(window, new C5374f(window.getDecorView())).f20465a.hide(1 & (-9));
                }
                RectF rectFM5749b = gifCapsuleCommand.m5749b();
                Intent intent = new Intent();
                intent.setClassName("com.samsung.android.app.smartcapture", "com.samsung.android.app.smartcapture.smartselect.SmartClipMainService");
                intent.addFlags(268697600);
                Bundle bundle = new Bundle();
                bundle.putString("select_mode", "GIF");
                bundle.putParcelable(ImageConst.KEY_BOUNDARY_RECT, rectFM5749b);
                bundle.putBoolean("isPreviewVisible", false);
                bundle.putBoolean("isKeyguardLocked", DeviceUtils.m6301Z(gifCapsuleCommand.m5750c().getApplicationContext()));
                bundle.putBoolean("startFromEdge", true);
                bundle.putInt("displayId", gifCapsuleCommand.m5750c().getDisplay().getDisplayId());
                intent.putExtras(bundle);
                Context contextM5750c2 = gifCapsuleCommand.m5750c();
                int iM6330o = DeviceUtils.m6330o(gifCapsuleCommand.m5750c());
                gifCapsuleCommand.f11018i.mo6511c(AbstractC8471a.m17545f(iM6330o, "focusedUserId : "), new Object[0]);
                SepWrapper.Context.m6648b(contextM5750c2, intent, SepWrapper.UserHandle.m6673b(iM6330o));
                break;
        }
        return unit;
    }
}
