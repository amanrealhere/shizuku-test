package p613zg;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Rect;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.C2283b;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.C2285d;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.TableCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextClassificationWrapper;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p013ah.C0257b;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: zg.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13137e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48351a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48352b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48353c;

    public /* synthetic */ C13137e(int i11, Object obj, Object obj2) {
        this.f48351a = i11;
        this.f48352b = obj;
        this.f48353c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        int i11 = this.f48351a;
        Unit unit = Unit.f28134a;
        Object obj = this.f48353c;
        Object obj2 = this.f48352b;
        switch (i11) {
            case 0:
                BasicCapsuleCreator basicCapsuleCreator = (BasicCapsuleCreator) obj2;
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                TextClassification textClassificationM8270b = TextClassificationWrapper.m8270b(new TextClassificationWrapper(basicCapsuleCreator.f10905a), (String) obj, null, null, 14);
                List<RemoteAction> actions = textClassificationM8270b.getActions();
                AbstractC6405j.m14277e(actions, "getActions(...)");
                RemoteAction remoteAction = (RemoteAction) AbstractC7332o.m15722J(actions);
                if (remoteAction != null) {
                    String actionId = TextClassifierExtraUtils.getActionId(textClassificationM8270b, remoteAction);
                    AbstractC6405j.m14277e(actionId, "getActionId(...)");
                    basicCapsuleCreator.f10919j.mo6511c("callClassifyText, onClick, actionId: ".concat(actionId), new Object[0]);
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                    remoteAction.getActionIntent().send(activityOptionsMakeBasic.toBundle());
                    basicCapsuleCreator.f10909e.invoke(Boolean.TRUE);
                }
                break;
            case 1:
                BasicCapsuleCreator basicCapsuleCreator2 = (BasicCapsuleCreator) obj2;
                LocalTime localTime2 = BasicCapsuleCreator.f10918l;
                LockScreenHelper.m6095a(LockScreenHelper.f12442a, basicCapsuleCreator2.f10905a, new C2283b((C13137e) obj, basicCapsuleCreator2, 2));
                break;
            case 2:
                TableCapsuleCommand tableCapsuleCommand = new TableCapsuleCommand((ArrayList) obj, ((BasicCapsuleCreator) obj2).f10920k);
                Rect rectM19436b = AbstractC10177l0.m19436b(tableCapsuleCommand.m5749b());
                C0257b c0257b = new C0257b(0, rectM19436b);
                ArrayList arrayList = tableCapsuleCommand.f11020i;
                String string = AbstractC12165o.m21669X(AbstractC7332o.m15727O(arrayList, "\n\n", null, null, c0257b, 30)).toString();
                String string2 = AbstractC12165o.m21669X(AbstractC7332o.m15727O(arrayList, "\n\n", null, null, new C0257b(1, rectM19436b), 30)).toString();
                try {
                    Object systemService = tableCapsuleCommand.m5750c().getSystemService("clipboard");
                    AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newHtmlText(null, string, string2));
                } catch (Throwable th2) {
                    tableCapsuleCommand.f11021j.mo6510b(AbstractC0073a.m163o("Failed to copy table: ", th2), new Object[0]);
                }
                tableCapsuleCommand.m5748a().invoke(Boolean.FALSE);
                break;
            default:
                EntityCapsuleConverter.Companion companion = EntityCapsuleConverter.f10948g;
                ((C2285d) obj2).invoke((RemoteAction) obj);
                break;
        }
        return unit;
    }

    public /* synthetic */ C13137e(ArrayList arrayList, BasicCapsuleCreator basicCapsuleCreator) {
        this.f48351a = 2;
        this.f48353c = arrayList;
        this.f48352b = basicCapsuleCreator;
    }
}
