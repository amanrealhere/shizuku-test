package p159fx;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p031b8.AbstractC1084g;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9184b;
import p488uv.AbstractC10449n;

/* JADX INFO: renamed from: fx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4906b extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final AbstractC10449n f23356c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4906b(InterfaceC9184b interfaceC9184b, AbstractC7022x abstractC7022x) {
        super(abstractC7022x);
        if (abstractC7022x == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.f23356c = (AbstractC10449n) interfaceC9184b;
    }

    @Override // p031b8.AbstractC1084g
    public final String toString() {
        return getType() + ": Ext {" + this.f23356c + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
