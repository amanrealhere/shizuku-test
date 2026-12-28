package p271kx;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kx.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6445e extends C6450j {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f28227d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6445e(C6452l c6452l, ConcurrentHashMap concurrentHashMap, Function1 function1, int i11) {
        super(c6452l, concurrentHashMap, function1);
        this.f28227d = i11;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14330a(int i11) {
        String str = i11 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 3 ? 3 : 2];
        if (i11 == 1) {
            objArr[0] = "map";
        } else if (i11 == 2) {
            objArr[0] = "computation";
        } else if (i11 != 3) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
        }
        if (i11 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
        } else {
            objArr[1] = "computeIfAbsent";
        }
        if (i11 == 2) {
            objArr[2] = "computeIfAbsent";
        } else if (i11 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 3) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p271kx.C6450j, kotlin.jvm.functions.Function1
    public Object invoke(Object obj) throws Throwable {
        switch (this.f28227d) {
            case 1:
                Object objInvoke = super.invoke(obj);
                if (objInvoke != null) {
                    return objInvoke;
                }
                throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull", "invoke"));
            default:
                return super.invoke(obj);
        }
    }
}
