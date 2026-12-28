package p336o4;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.InterfaceC0529e;
import androidx.lifecycle.LifecycleOwner;
import p037bu.RunnableC1203a;

/* JADX INFO: renamed from: o4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7802i implements InterfaceC0529e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0557q f32603a;

    public C7802i(EmojiCompatInitializer emojiCompatInitializer, AbstractC0557q abstractC0557q) {
        this.f32603a = abstractC0557q;
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onResume(LifecycleOwner lifecycleOwner) {
        AbstractC7795b.m16527a(Looper.getMainLooper()).postDelayed(new RunnableC1203a(4), 500L);
        this.f32603a.mo1513b(this);
    }
}
