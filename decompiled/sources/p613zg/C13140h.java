package p613zg;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import java.util.function.Consumer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: zg.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13140h implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48362a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateCapsule f48363b;

    public /* synthetic */ C13140h(TranslateCapsule translateCapsule, int i11) {
        this.f48362a = i11;
        this.f48363b = translateCapsule;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f48362a;
        TranslateCapsule translateCapsule = this.f48363b;
        Boolean isSuccess = (Boolean) obj;
        switch (i11) {
            case 0:
                TranslateCapsuleCreator translateCapsuleCreator = TranslateCapsuleCreator.f10973a;
                AbstractC6405j.m14278f(isSuccess, "isSuccess");
                translateCapsule.f12074n.getClass();
                break;
            default:
                TranslateCapsuleCreator translateCapsuleCreator2 = TranslateCapsuleCreator.f10973a;
                AbstractC6405j.m14278f(isSuccess, "isSuccess");
                translateCapsule.f12074n.getClass();
                break;
        }
    }
}
