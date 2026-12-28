package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import p224iv.EnumC5862z;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5838e;
import p224iv.InterfaceC5850n;
import p224iv.InterfaceC5857u;
import p224iv.InterfaceC5858v;

/* JADX INFO: renamed from: kotlin.jvm.internal.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6398c implements InterfaceC5834c, Serializable {
    public static final Object NO_RECEIVER = C6397b.f28145a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC5834c reflected;
    private final String signature;

    public AbstractC6398c(Object obj, Class cls, String str, String str2, boolean z9) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z9;
    }

    @Override // p224iv.InterfaceC5834c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p224iv.InterfaceC5834c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC5834c compute() {
        InterfaceC5834c interfaceC5834c = this.reflected;
        if (interfaceC5834c != null) {
            return interfaceC5834c;
        }
        InterfaceC5834c interfaceC5834cComputeReflected = computeReflected();
        this.reflected = interfaceC5834cComputeReflected;
        return interfaceC5834cComputeReflected;
    }

    public abstract InterfaceC5834c computeReflected();

    @Override // p224iv.InterfaceC5832b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p224iv.InterfaceC5834c
    public String getName() {
        return this.name;
    }

    public InterfaceC5838e getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? AbstractC6416u.f28156a.mo14288c(cls) : AbstractC6416u.f28156a.mo14287b(cls);
    }

    @Override // p224iv.InterfaceC5834c
    public List<InterfaceC5850n> getParameters() {
        return getReflected().getParameters();
    }

    public abstract InterfaceC5834c getReflected();

    @Override // p224iv.InterfaceC5834c
    public InterfaceC5857u getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p224iv.InterfaceC5834c
    public List<InterfaceC5858v> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p224iv.InterfaceC5834c
    public EnumC5862z getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p224iv.InterfaceC5834c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p224iv.InterfaceC5834c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p224iv.InterfaceC5834c
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
