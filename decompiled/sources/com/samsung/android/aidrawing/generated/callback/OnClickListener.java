package com.samsung.android.aidrawing.generated.callback;

import android.view.View;
import p210i4.AbstractC5638l;

/* JADX INFO: loaded from: classes.dex */
public final class OnClickListener implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final AbstractC5638l f8938a;

    /* JADX INFO: renamed from: b */
    public final int f8939b;

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo4927a(View view, int i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnClickListener(Listener listener, int i11) {
        this.f8938a = (AbstractC5638l) listener;
        this.f8939b = i11;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.samsung.android.aidrawing.generated.callback.OnClickListener$Listener, i4.l] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f8938a.mo4927a(view, this.f8939b);
    }
}
