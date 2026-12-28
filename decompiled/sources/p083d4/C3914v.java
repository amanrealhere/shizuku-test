package p083d4;

import android.app.Activity;
import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;
import p044c4.InterfaceC1530a;
import p499v8.C10725d;
import p542x6.C11625i;

/* JADX INFO: renamed from: d4.v */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3914v implements InterfaceC1530a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20493a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20494b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20495c;

    public /* synthetic */ C3914v(int i11, Object obj, Object obj2) {
        this.f20493a = i11;
        this.f20494b = obj;
        this.f20495c = obj2;
    }

    @Override // p044c4.InterfaceC1530a
    public final void accept(Object obj) {
        switch (this.f20493a) {
            case 0:
                ((C3922z) obj).m11349a((View) this.f20494b, (C3918x) this.f20495c);
                break;
            default:
                C11625i this$0 = (C11625i) this.f20494b;
                Activity activity = (Activity) this.f20495c;
                AbstractC6405j.m14278f(this$0, "this$0");
                AbstractC6405j.m14278f(activity, "$activity");
                C10725d c10725d = this$0.f45006e;
                if (c10725d != null) {
                    c10725d.m20064f(activity, this$0.m20927a(activity));
                }
                break;
        }
    }
}
