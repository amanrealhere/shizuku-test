package p305m7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import p236j7.C6115i;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.t */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC7231t implements ServiceConnection {

    /* JADX INFO: renamed from: c */
    public static final String f30678c = C13066y.m22548g("RemoteWMgr.Connection");

    /* JADX INFO: renamed from: a */
    public final C6115i f30679a = new C6115i();

    /* JADX INFO: renamed from: b */
    public final RemoteWorkManagerClient f30680b;

    public ServiceConnectionC7231t(RemoteWorkManagerClient remoteWorkManagerClient) {
        this.f30680b = remoteWorkManagerClient;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C13066y.m22547e().m22549a(f30678c, "Binding died");
        this.f30679a.m13894h(new RuntimeException("Binding died"));
        this.f30680b.m2149c();
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        C13066y.m22547e().m22551c(f30678c, "Unable to bind to service");
        this.f30679a.m13894h(new RuntimeException("Cannot bind to service " + componentName));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC7216e interfaceC7216e;
        C13066y.m22547e().m22549a(f30678c, "Service connected");
        int i11 = BinderC7234w.f30684h;
        if (iBinder == null) {
            interfaceC7216e = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC7216e.f30637d);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC7216e)) {
                C7215d c7215d = new C7215d();
                c7215d.f30636g = iBinder;
                interfaceC7216e = c7215d;
            } else {
                interfaceC7216e = (InterfaceC7216e) iInterfaceQueryLocalInterface;
            }
        }
        this.f30679a.m13893g(interfaceC7216e);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C13066y.m22547e().m22549a(f30678c, "Service disconnected");
        this.f30679a.m13894h(new RuntimeException("Service disconnected"));
        this.f30680b.m2149c();
    }
}
