package p305m7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import p236j7.C6115i;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.k */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC7222k implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    public static final String f30655b = C13066y.m22548g("ListenableWorkerImplSession");

    /* JADX INFO: renamed from: a */
    public final C6115i f30656a = new C6115i();

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C13066y.m22547e().m22554h(f30655b, "Binding died");
        this.f30656a.m13894h(new RuntimeException("Binding died"));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        C13066y.m22547e().m22551c(f30655b, "Unable to bind to service");
        this.f30656a.m13894h(new RuntimeException("Cannot bind to service " + componentName));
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
        InterfaceC7214c interfaceC7214c;
        C13066y.m22547e().m22549a(f30655b, "Service connected");
        int i11 = AbstractBinderC7213b.f30634g;
        if (iBinder == null) {
            interfaceC7214c = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC7214c.f30635c);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC7214c)) {
                C7212a c7212a = new C7212a();
                c7212a.f30633g = iBinder;
                interfaceC7214c = c7212a;
            } else {
                interfaceC7214c = (InterfaceC7214c) iInterfaceQueryLocalInterface;
            }
        }
        this.f30656a.m13893g(interfaceC7214c);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C13066y.m22547e().m22554h(f30655b, "Service disconnected");
        this.f30656a.m13894h(new RuntimeException("Service disconnected"));
    }
}
