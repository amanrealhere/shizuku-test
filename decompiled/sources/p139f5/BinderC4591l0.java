package p139f5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import af.C0254l;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import co.AbstractC1708a;
import com.samsung.android.app.C2115b;
import com.samsung.android.livetranslation.task.LiveTranslationTask;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import p008a7.RunnableC0129f;
import p028b5.C1034m0;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p112e5.C4193a;
import p474u9.AbstractC10152i8;

/* JADX INFO: renamed from: f5.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC4591l0 extends Binder implements InterfaceC4578f {

    /* JADX INFO: renamed from: g */
    public final WeakReference f22576g;

    public BinderC4591l0(C4610v c4610v) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.f22576g = new WeakReference(c4610v);
    }

    /* JADX INFO: renamed from: H */
    public final void m12025H(int i11, Object obj) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C4610v c4610v = (C4610v) this.f22576g.get();
            if (c4610v == null) {
                return;
            }
            c4610v.f22695b.m3115i(i11, obj);
            c4610v.f22718y.m12057c(new RunnableC4570b0(i11, 0, c4610v));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m12026m(InterfaceC4589k0 interfaceC4589k0) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C4610v c4610v = (C4610v) this.f22576g.get();
            if (c4610v == null) {
                return;
            }
            AbstractC3933g.m11369d(c4610v.f22718y.f22676d, new RunnableC0129f(15, c4610v, interfaceC4589k0));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        final int i13 = 1;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaController");
        }
        if (i11 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaController");
            return true;
        }
        final C4593m0 c4593m0M12029a = null;
        if (i11 != 4001) {
            final int i14 = 0;
            if (i11 != 4002) {
                switch (i11) {
                    case 3001:
                        parcel.readInt();
                        Bundle bundle = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                        if (bundle != null) {
                            try {
                                m12026m(new C0254l(24, C4576e.m12010a(bundle)));
                            } catch (RuntimeException e2) {
                                AbstractC3927a.m11357h(e2, "MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.");
                                m12026m(new C4193a(6));
                            }
                        }
                        break;
                    case 3002:
                        int i15 = parcel.readInt();
                        Bundle bundle2 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                        if (bundle2 != null) {
                            try {
                                m12025H(i15, C4615x0.m12076a(bundle2));
                            } catch (RuntimeException e11) {
                                AbstractC3927a.m11357h(e11, "MediaControllerStub", "Ignoring malformed Bundle for SessionResult");
                            }
                        }
                        break;
                    case LiveTranslationTask.ERRORTYPE.ERR_INVALID_PARSING_DATA /* 3003 */:
                        int i16 = parcel.readInt();
                        Bundle bundle3 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                        if (bundle3 != null) {
                            try {
                                m12025H(i16, C4596o.m12044a(bundle3));
                            } catch (RuntimeException e12) {
                                AbstractC3927a.m11357h(e12, "MediaControllerStub", "Ignoring malformed Bundle for LibraryResult");
                            }
                        }
                        break;
                    case LiveTranslationTask.ERRORTYPE.ERR_SAME_LANGUAGE /* 3004 */:
                        int i17 = parcel.readInt();
                        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                        if (arrayListCreateTypedArrayList != null) {
                            try {
                                int iM12027w = m12027w();
                                if (iM12027w != -1) {
                                    C0216b c0216b = AbstractC0220f.f671b;
                                    AbstractC1708a.m3538b(4, "initialCapacity");
                                    Object[] objArrCopyOf = new Object[4];
                                    int i18 = 0;
                                    while (i14 < arrayListCreateTypedArrayList.size()) {
                                        Bundle bundle4 = (Bundle) arrayListCreateTypedArrayList.get(i14);
                                        bundle4.getClass();
                                        C4569b c4569bM12008a = C4569b.m12008a(iM12027w, bundle4);
                                        int i19 = i18 + 1;
                                        int iM512d = C0218d.m512d(objArrCopyOf.length, i19);
                                        if (iM512d > objArrCopyOf.length) {
                                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
                                        }
                                        objArrCopyOf[i18] = c4569bM12008a;
                                        i14++;
                                        i18 = i19;
                                    }
                                    m12026m(new C4583h0(i17, AbstractC0220f.m520q(i18, objArrCopyOf), 1));
                                }
                            } catch (RuntimeException e13) {
                                AbstractC3927a.m11357h(e13, "MediaControllerStub", "Ignoring malformed Bundle for CommandButton");
                            }
                        }
                        break;
                    case LiveTranslationTask.ERRORTYPE.ERR_NO_ERROR /* 3005 */:
                        final int i21 = parcel.readInt();
                        Parcelable.Creator creator = Bundle.CREATOR;
                        Bundle bundle5 = (Bundle) AbstractC10152i8.m19396a(parcel, creator);
                        final Bundle bundle6 = (Bundle) AbstractC10152i8.m19396a(parcel, creator);
                        if (bundle5 == null || bundle6 == null) {
                            AbstractC3927a.m11358i("MediaControllerStub", "Ignoring custom command with null args.");
                        } else {
                            try {
                                final C4607t0 c4607t0M12059a = C4607t0.m12059a(bundle5);
                                m12026m(new InterfaceC4589k0(i21, c4607t0M12059a, bundle6) { // from class: f5.j0

                                    /* JADX INFO: renamed from: a */
                                    public final /* synthetic */ int f22575a;

                                    @Override // p139f5.InterfaceC4589k0
                                    /* JADX INFO: renamed from: d */
                                    public final void mo573d(C4610v c4610v) {
                                        if (c4610v.mo12064a()) {
                                            C4604s c4604s = c4610v.f22718y;
                                            c4604s.getClass();
                                            AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
                                            c4604s.f22675c.getClass();
                                            c4610v.m12069j(this.f22575a, InterfaceC4600q.m12050a());
                                        }
                                    }
                                });
                            } catch (RuntimeException e14) {
                                AbstractC3927a.m11357h(e14, "MediaControllerStub", "Ignoring malformed Bundle for SessionCommand");
                            }
                        }
                        break;
                    case 3006:
                        parcel.readInt();
                        m12026m(new C4193a(6));
                        return true;
                    case 3007:
                        parcel.readInt();
                        Bundle bundle7 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                        boolean z9 = parcel.readInt() != 0;
                        Bundle bundle8 = new Bundle();
                        bundle8.putBoolean(C4595n0.f22587d, z9);
                        bundle8.putBoolean(C4595n0.f22588e, true);
                        m12028x(bundle7, bundle8);
                        return true;
                    case 3008:
                        parcel.readInt();
                        Bundle bundle9 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                        if (bundle9 != null) {
                            try {
                                m12026m(new C0254l(22, C4613w0.m12071a(bundle9)));
                            } catch (RuntimeException e15) {
                                AbstractC3927a.m11357h(e15, "MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo");
                            }
                        }
                        break;
                    case 3009:
                        parcel.readInt();
                        Bundle bundle10 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                        if (bundle10 != null) {
                            try {
                                m12026m(new C0254l(23, C1034m0.m2585a(bundle10)));
                            } catch (RuntimeException e16) {
                                AbstractC3927a.m11357h(e16, "MediaControllerStub", "Ignoring malformed Bundle for Commands");
                            }
                        }
                        break;
                    case 3010:
                        parcel.readInt();
                        Parcelable.Creator creator2 = Bundle.CREATOR;
                        Bundle bundle11 = (Bundle) AbstractC10152i8.m19396a(parcel, creator2);
                        Bundle bundle12 = (Bundle) AbstractC10152i8.m19396a(parcel, creator2);
                        if (bundle11 != null && bundle12 != null) {
                            try {
                                try {
                                    m12026m(new C2115b(3, C4609u0.m12060b(bundle11), C1034m0.m2585a(bundle12)));
                                } catch (RuntimeException e17) {
                                    AbstractC3927a.m11357h(e17, "MediaControllerStub", "Ignoring malformed Bundle for Commands");
                                }
                            } catch (RuntimeException e18) {
                                AbstractC3927a.m11357h(e18, "MediaControllerStub", "Ignoring malformed Bundle for SessionCommands");
                            }
                        }
                        break;
                    case 3011:
                        parcel.readInt();
                        m12026m(new C4193a(5));
                        return true;
                    case 3012:
                        parcel.readInt();
                        if (((Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR)) == null) {
                            AbstractC3927a.m11358i("MediaControllerStub", "Ignoring null Bundle for extras");
                            return true;
                        }
                        m12026m(new C4193a(8));
                        return true;
                    case 3013:
                        parcel.readInt();
                        Parcelable.Creator creator3 = Bundle.CREATOR;
                        m12028x((Bundle) AbstractC10152i8.m19396a(parcel, creator3), (Bundle) AbstractC10152i8.m19396a(parcel, creator3));
                        return true;
                    case 3014:
                        parcel.readInt();
                        if (((PendingIntent) AbstractC10152i8.m19396a(parcel, PendingIntent.CREATOR)) == null) {
                            AbstractC3927a.m11358i("MediaControllerStub", "Ignoring null session activity intent");
                            return true;
                        }
                        m12026m(new C4193a(7));
                        return true;
                    case 3015:
                        parcel.readInt();
                        try {
                            C4611v0.m12070a((Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR));
                            m12026m(new C4193a(4));
                        } catch (RuntimeException e19) {
                            AbstractC3927a.m11357h(e19, "MediaControllerStub", "Ignoring malformed Bundle for SessionError");
                        }
                        break;
                    case 3016:
                        int i22 = parcel.readInt();
                        ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Bundle.CREATOR);
                        if (arrayListCreateTypedArrayList2 != null) {
                            try {
                                int iM12027w2 = m12027w();
                                if (iM12027w2 != -1) {
                                    C0216b c0216b2 = AbstractC0220f.f671b;
                                    AbstractC1708a.m3538b(4, "initialCapacity");
                                    Object[] objArrCopyOf2 = new Object[4];
                                    int i23 = 0;
                                    int i24 = 0;
                                    while (i23 < arrayListCreateTypedArrayList2.size()) {
                                        Bundle bundle13 = (Bundle) arrayListCreateTypedArrayList2.get(i23);
                                        bundle13.getClass();
                                        C4569b c4569bM12008a2 = C4569b.m12008a(iM12027w2, bundle13);
                                        int i25 = i24 + 1;
                                        int iM512d2 = C0218d.m512d(objArrCopyOf2.length, i25);
                                        if (iM512d2 > objArrCopyOf2.length) {
                                            objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iM512d2);
                                        }
                                        objArrCopyOf2[i24] = c4569bM12008a2;
                                        i23++;
                                        i24 = i25;
                                    }
                                    m12026m(new C4583h0(i22, AbstractC0220f.m520q(i24, objArrCopyOf2), 0));
                                }
                            } catch (RuntimeException e21) {
                                AbstractC3927a.m11357h(e21, "MediaControllerStub", "Ignoring malformed Bundle for CommandButton");
                            }
                        }
                        break;
                    default:
                        return super.onTransact(i11, parcel, parcel2, i12);
                }
            } else {
                parcel.readInt();
                final String string = parcel.readString();
                final int i26 = parcel.readInt();
                Bundle bundle14 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
                if (TextUtils.isEmpty(string)) {
                    AbstractC3927a.m11358i("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
                } else if (i26 < 0) {
                    AbstractC3927a.m11358i("MediaControllerStub", "onSearchResultChanged(): Ignoring negative itemCount: " + i26);
                } else {
                    if (bundle14 != null) {
                        try {
                            c4593m0M12029a = C4593m0.m12029a(bundle14);
                        } catch (RuntimeException e22) {
                            AbstractC3927a.m11357h(e22, "MediaControllerStub", "Ignoring malformed Bundle for LibraryParams");
                        }
                    }
                    m12026m(new InterfaceC4589k0() { // from class: f5.i0
                        @Override // p139f5.InterfaceC4589k0
                        /* JADX INFO: renamed from: d */
                        public final void mo573d(C4610v c4610v) {
                            switch (i14) {
                                case 0:
                                    if (c4610v.mo12064a()) {
                                        C4604s c4604s = c4610v.f22718y;
                                        C4606t c4606t = new C4606t(c4610v, string, i26, c4593m0M12029a, 0);
                                        InterfaceC4600q interfaceC4600q = c4604s.f22675c;
                                        if (interfaceC4600q != null) {
                                            AbstractC3933g.m11369d(c4604s.f22676d, new RunnableC0129f(13, c4606t, interfaceC4600q));
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    if (c4610v.mo12064a()) {
                                        C4604s c4604s2 = c4610v.f22718y;
                                        C4606t c4606t2 = new C4606t(c4610v, string, i26, c4593m0M12029a, 1);
                                        InterfaceC4600q interfaceC4600q2 = c4604s2.f22675c;
                                        if (interfaceC4600q2 != null) {
                                            AbstractC3933g.m11369d(c4604s2.f22676d, new RunnableC0129f(13, c4606t2, interfaceC4600q2));
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        } else {
            parcel.readInt();
            final String string2 = parcel.readString();
            final int i27 = parcel.readInt();
            Bundle bundle15 = (Bundle) AbstractC10152i8.m19396a(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(string2)) {
                AbstractC3927a.m11358i("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            } else if (i27 < 0) {
                AbstractC3927a.m11358i("MediaControllerStub", "onChildrenChanged(): Ignoring negative itemCount: " + i27);
            } else {
                if (bundle15 != null) {
                    try {
                        c4593m0M12029a = C4593m0.m12029a(bundle15);
                    } catch (RuntimeException e23) {
                        AbstractC3927a.m11357h(e23, "MediaControllerStub", "Ignoring malformed Bundle for LibraryParams");
                    }
                }
                m12026m(new InterfaceC4589k0() { // from class: f5.i0
                    @Override // p139f5.InterfaceC4589k0
                    /* JADX INFO: renamed from: d */
                    public final void mo573d(C4610v c4610v) {
                        switch (i13) {
                            case 0:
                                if (c4610v.mo12064a()) {
                                    C4604s c4604s = c4610v.f22718y;
                                    C4606t c4606t = new C4606t(c4610v, string2, i27, c4593m0M12029a, 0);
                                    InterfaceC4600q interfaceC4600q = c4604s.f22675c;
                                    if (interfaceC4600q != null) {
                                        AbstractC3933g.m11369d(c4604s.f22676d, new RunnableC0129f(13, c4606t, interfaceC4600q));
                                    }
                                    break;
                                }
                                break;
                            default:
                                if (c4610v.mo12064a()) {
                                    C4604s c4604s2 = c4610v.f22718y;
                                    C4606t c4606t2 = new C4606t(c4610v, string2, i27, c4593m0M12029a, 1);
                                    InterfaceC4600q interfaceC4600q2 = c4604s2.f22675c;
                                    if (interfaceC4600q2 != null) {
                                        AbstractC3933g.m11369d(c4604s2.f22676d, new RunnableC0129f(13, c4606t2, interfaceC4600q2));
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final int m12027w() {
        C4619z0 c4619z0;
        C4610v c4610v = (C4610v) this.f22576g.get();
        if (c4610v == null || (c4619z0 = c4610v.f22704k) == null) {
            return -1;
        }
        return c4619z0.f22775a.mo12005f();
    }

    /* JADX INFO: renamed from: x */
    public final void m12028x(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int iM12027w = m12027w();
            if (iM12027w == -1) {
                return;
            }
            try {
                m12026m(new C2115b(2, C4599p0.m12047b(iM12027w, bundle), new C4595n0(bundle2.getBoolean(C4595n0.f22587d, false), bundle2.getBoolean(C4595n0.f22588e, false))));
            } catch (RuntimeException e2) {
                AbstractC3927a.m11357h(e2, "MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions");
            }
        } catch (RuntimeException e11) {
            AbstractC3927a.m11357h(e11, "MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo");
        }
    }
}
