package dj;

import ai.C0261d;
import android.view.View;
import androidx.room.C0624a0;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectBase;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.util.function.Consumer;

/* JADX INFO: renamed from: dj.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4001e implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20770a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20771b;

    public /* synthetic */ C4001e(int i11, Object obj) {
        this.f20770a = i11;
        this.f20771b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Exception {
        int i11 = this.f20770a;
        Object obj2 = this.f20771b;
        switch (i11) {
            case 0:
                ((C3233d) obj2).invoke(obj);
                break;
            case 1:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 2:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 3:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 4:
                ((C3341b0) obj2).invoke(obj);
                break;
            case 5:
                ((C0624a0) obj2).invoke(obj);
                break;
            case 6:
                ((C0261d) obj2).invoke(obj);
                break;
            default:
                VibeEffectBase.destroy$lambda$15((VibeEffectBase) obj2, (View) obj);
                break;
        }
    }
}
