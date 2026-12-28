package lb;

import android.view.View;

/* JADX INFO: renamed from: lb.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC6668a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29111a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6680m f29112b;

    public /* synthetic */ ViewOnFocusChangeListenerC6668a(AbstractC6680m abstractC6680m, int i11) {
        this.f29111a = i11;
        this.f29112b = abstractC6680m;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z9) {
        int i11 = this.f29111a;
        AbstractC6680m abstractC6680m = this.f29112b;
        switch (i11) {
            case 0:
                C6671d c6671d = (C6671d) abstractC6680m;
                c6671d.m14773s(c6671d.m14774t());
                break;
            default:
                C6676i c6676i = (C6676i) abstractC6680m;
                c6676i.f29138l = z9;
                c6676i.m14799p();
                if (!z9) {
                    c6676i.m14781s(false);
                    c6676i.f29139m = false;
                }
                break;
        }
    }
}
