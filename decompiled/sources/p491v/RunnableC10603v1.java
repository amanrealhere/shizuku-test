package p491v;

/* JADX INFO: renamed from: v.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10603v1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42350a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10618y1 f42351b;

    public /* synthetic */ RunnableC10603v1(C10618y1 c10618y1, int i11) {
        this.f42350a = i11;
        this.f42351b = c10618y1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42350a) {
            case 0:
                C10553l1 c10553l1 = this.f42351b.f42392c;
                if (c10553l1 != null) {
                    c10553l1.setListSelectionHidden(true);
                    c10553l1.requestLayout();
                }
                break;
            default:
                C10618y1 c10618y1 = this.f42351b;
                C10553l1 c10553l2 = c10618y1.f42392c;
                if (c10553l2 != null && c10553l2.isAttachedToWindow() && c10618y1.f42392c.getCount() > c10618y1.f42392c.getChildCount() && c10618y1.f42392c.getChildCount() <= c10618y1.f42388Y) {
                    c10618y1.f42406r2.setInputMethodMode(2);
                    c10618y1.show();
                    break;
                }
                break;
        }
    }
}
