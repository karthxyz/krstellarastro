package androidx.transition;

import a.C0073a;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.appcompat.widget.C0094d;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p.C0379f;
import p.C0381h;
import p.C0384k;

/* renamed from: androidx.transition.y  reason: case insensitive filesystem */
public abstract class C0284y implements Cloneable {
    static final boolean DBG = false;
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final Animator[] EMPTY_ANIMATOR_ARRAY = new Animator[0];
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private static final C0275o STRAIGHT_PATH_MOTION = new Object();
    private static ThreadLocal<C0379f> sRunningAnimators = new ThreadLocal<>();
    private Animator[] mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
    ArrayList<Animator> mAnimators = new ArrayList<>();
    boolean mCanRemoveViews = false;
    /* access modifiers changed from: private */
    public C0284y mCloneParent = null;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    long mDuration = -1;
    private K mEndValues = new K();
    private ArrayList<J> mEndValuesList;
    boolean mEnded = false;
    private C0279t mEpicenterCallback;
    private TimeInterpolator mInterpolator = null;
    private ArrayList<C0282w> mListeners = null;
    private C0282w[] mListenersCache;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    private String mName = getClass().getName();
    private C0379f mNameOverrides;
    int mNumInstances = 0;
    G mParent = null;
    private C0275o mPathMotion = STRAIGHT_PATH_MOTION;
    private boolean mPaused = false;
    D mPropagation;
    C0281v mSeekController;
    long mSeekOffsetInParent;
    private long mStartDelay = -1;
    private K mStartValues = new K();
    private ArrayList<J> mStartValuesList;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    ArrayList<Integer> mTargetIds = new ArrayList<>();
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    ArrayList<View> mTargets = new ArrayList<>();
    long mTotalDuration;

    public static void b(K k2, View view, J j2) {
        k2.f3798a.put(view, j2);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = k2.f3799b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, (Object) null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = C0144b0.f2916a;
        String k3 = O.k(view);
        if (k3 != null) {
            C0379f fVar = k2.f3801d;
            if (fVar.containsKey(k3)) {
                fVar.put(k3, (Object) null);
            } else {
                fVar.put(k3, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C0381h hVar = k2.f3800c;
                if (hVar.t(itemIdAtPosition) >= 0) {
                    View view2 = (View) hVar.r(itemIdAtPosition);
                    if (view2 != null) {
                        view2.setHasTransientState(false);
                        hVar.v(itemIdAtPosition, (Object) null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                hVar.v(itemIdAtPosition, view);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [p.f, java.lang.Object, p.k] */
    public static C0379f r() {
        C0379f fVar = sRunningAnimators.get();
        if (fVar != null) {
            return fVar;
        }
        ? kVar = new C0384k();
        sRunningAnimators.set(kVar);
        return kVar;
    }

    public static boolean s(J j2, J j3, String str) {
        Object obj = j2.f3795a.get(str);
        Object obj2 = j3.f3795a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public C0284y addListener(C0282w wVar) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(wVar);
        return this;
    }

    public C0284y addTarget(int i2) {
        if (i2 != 0) {
            this.mTargetIds.add(Integer.valueOf(i2));
        }
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(animator.getStartDelay() + getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new C0094d((Object) this, 2));
        animator.start();
    }

    public void cancel() {
        int size = this.mCurrentAnimators.size();
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.cancel();
        }
        this.mAnimatorCache = animatorArr;
        notifyListeners(C0283x.f3866e, false);
    }

    public abstract void captureEndValues(J j2);

    public void capturePropagationValues(J j2) {
    }

    public abstract void captureStartValues(J j2);

    public void captureValues(ViewGroup viewGroup, boolean z2) {
        C0379f fVar;
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        K k2;
        K k3;
        clearValues(z2);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i2 = 0; i2 < this.mTargetIds.size(); i2++) {
                View findViewById = viewGroup.findViewById(this.mTargetIds.get(i2).intValue());
                if (findViewById != null) {
                    J j2 = new J(findViewById);
                    if (z2) {
                        captureStartValues(j2);
                    } else {
                        captureEndValues(j2);
                    }
                    j2.f3797c.add(this);
                    capturePropagationValues(j2);
                    if (z2) {
                        k3 = this.mStartValues;
                    } else {
                        k3 = this.mEndValues;
                    }
                    b(k3, findViewById, j2);
                }
            }
            for (int i3 = 0; i3 < this.mTargets.size(); i3++) {
                View view = this.mTargets.get(i3);
                J j3 = new J(view);
                if (z2) {
                    captureStartValues(j3);
                } else {
                    captureEndValues(j3);
                }
                j3.f3797c.add(this);
                capturePropagationValues(j3);
                if (z2) {
                    k2 = this.mStartValues;
                } else {
                    k2 = this.mEndValues;
                }
                b(k2, view, j3);
            }
        } else {
            h(viewGroup, z2);
        }
        if (!z2 && (fVar = this.mNameOverrides) != null) {
            int i4 = fVar.f5282f;
            ArrayList arrayList3 = new ArrayList(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                arrayList3.add((View) this.mStartValues.f3801d.remove((String) this.mNameOverrides.f(i5)));
            }
            for (int i6 = 0; i6 < i4; i6++) {
                View view2 = (View) arrayList3.get(i6);
                if (view2 != null) {
                    this.mStartValues.f3801d.put((String) this.mNameOverrides.i(i6), view2);
                }
            }
        }
    }

    public void clearValues(boolean z2) {
        K k2;
        if (z2) {
            this.mStartValues.f3798a.clear();
            this.mStartValues.f3799b.clear();
            k2 = this.mStartValues;
        } else {
            this.mEndValues.f3798a.clear();
            this.mEndValues.f3799b.clear();
            k2 = this.mEndValues;
        }
        k2.f3800c.clear();
    }

    public C0284y clone() {
        try {
            C0284y yVar = (C0284y) super.clone();
            yVar.mAnimators = new ArrayList<>();
            yVar.mStartValues = new K();
            yVar.mEndValues = new K();
            yVar.mStartValuesList = null;
            yVar.mEndValuesList = null;
            yVar.mSeekController = null;
            yVar.mCloneParent = this;
            yVar.mListeners = null;
            return yVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, J j2, J j3) {
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: android.animation.AnimatorSet} */
    /* JADX WARNING: type inference failed for: r3v11, types: [androidx.transition.s, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void createAnimators(android.view.ViewGroup r18, androidx.transition.K r19, androidx.transition.K r20, java.util.ArrayList<androidx.transition.J> r21, java.util.ArrayList<androidx.transition.J> r22) {
        /*
            r17 = this;
            r0 = r17
            p.f r1 = r()
            android.util.SparseIntArray r2 = new android.util.SparseIntArray
            r2.<init>()
            int r3 = r21.size()
            androidx.transition.y r4 = r17.getRootTransition()
            androidx.transition.v r4 = r4.mSeekController
            if (r4 == 0) goto L_0x0019
            r4 = 1
            goto L_0x001a
        L_0x0019:
            r4 = 0
        L_0x001a:
            r6 = 0
        L_0x001b:
            if (r6 >= r3) goto L_0x0111
            r7 = r21
            java.lang.Object r8 = r7.get(r6)
            androidx.transition.J r8 = (androidx.transition.J) r8
            r9 = r22
            java.lang.Object r10 = r9.get(r6)
            androidx.transition.J r10 = (androidx.transition.J) r10
            if (r8 == 0) goto L_0x0038
            java.util.ArrayList r12 = r8.f3797c
            boolean r12 = r12.contains(r0)
            if (r12 != 0) goto L_0x0038
            r8 = 0
        L_0x0038:
            if (r10 == 0) goto L_0x0043
            java.util.ArrayList r12 = r10.f3797c
            boolean r12 = r12.contains(r0)
            if (r12 != 0) goto L_0x0043
            r10 = 0
        L_0x0043:
            if (r8 != 0) goto L_0x004f
            if (r10 != 0) goto L_0x004f
        L_0x0047:
            r12 = r18
        L_0x0049:
            r15 = r20
            r16 = r3
            goto L_0x010b
        L_0x004f:
            if (r8 == 0) goto L_0x0059
            if (r10 == 0) goto L_0x0059
            boolean r12 = r0.isTransitionRequired(r8, r10)
            if (r12 == 0) goto L_0x0047
        L_0x0059:
            r12 = r18
            android.animation.Animator r13 = r0.createAnimator(r12, r8, r10)
            if (r13 == 0) goto L_0x0049
            if (r10 == 0) goto L_0x00d6
            android.view.View r8 = r10.f3796b
            java.lang.String[] r10 = r17.getTransitionProperties()
            if (r10 == 0) goto L_0x00cd
            int r14 = r10.length
            if (r14 <= 0) goto L_0x00cd
            androidx.transition.J r14 = new androidx.transition.J
            r14.<init>(r8)
            r15 = r20
            p.f r5 = r15.f3798a
            java.lang.Object r5 = r5.get(r8)
            androidx.transition.J r5 = (androidx.transition.J) r5
            r16 = r3
            if (r5 == 0) goto L_0x0099
            r11 = 0
        L_0x0082:
            int r3 = r10.length
            if (r11 >= r3) goto L_0x0099
            java.util.HashMap r3 = r14.f3795a
            r7 = r10[r11]
            java.util.HashMap r9 = r5.f3795a
            java.lang.Object r9 = r9.get(r7)
            r3.put(r7, r9)
            int r11 = r11 + 1
            r7 = r21
            r9 = r22
            goto L_0x0082
        L_0x0099:
            int r3 = r1.f5282f
            r5 = 0
        L_0x009c:
            if (r5 >= r3) goto L_0x00cb
            java.lang.Object r7 = r1.f(r5)
            android.animation.Animator r7 = (android.animation.Animator) r7
            java.lang.Object r7 = r1.get(r7)
            androidx.transition.s r7 = (androidx.transition.C0278s) r7
            androidx.transition.J r9 = r7.f3858c
            if (r9 == 0) goto L_0x00c8
            android.view.View r9 = r7.f3856a
            if (r9 != r8) goto L_0x00c8
            java.lang.String r9 = r7.f3857b
            java.lang.String r10 = r17.getName()
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x00c8
            androidx.transition.J r7 = r7.f3858c
            boolean r7 = r7.equals(r14)
            if (r7 == 0) goto L_0x00c8
            r11 = 0
            goto L_0x00d3
        L_0x00c8:
            int r5 = r5 + 1
            goto L_0x009c
        L_0x00cb:
            r11 = r13
            goto L_0x00d3
        L_0x00cd:
            r15 = r20
            r16 = r3
            r11 = r13
            r14 = 0
        L_0x00d3:
            r13 = r11
            r11 = r14
            goto L_0x00dd
        L_0x00d6:
            r15 = r20
            r16 = r3
            android.view.View r8 = r8.f3796b
            r11 = 0
        L_0x00dd:
            if (r13 == 0) goto L_0x010b
            androidx.transition.s r3 = new androidx.transition.s
            java.lang.String r5 = r17.getName()
            android.view.WindowId r7 = r18.getWindowId()
            r3.<init>()
            r3.f3856a = r8
            r3.f3857b = r5
            r3.f3858c = r11
            r3.f3859d = r7
            r3.f3860e = r0
            r3.f3861f = r13
            if (r4 == 0) goto L_0x0103
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            r5.play(r13)
            r13 = r5
        L_0x0103:
            r1.put(r13, r3)
            java.util.ArrayList<android.animation.Animator> r3 = r0.mAnimators
            r3.add(r13)
        L_0x010b:
            int r6 = r6 + 1
            r3 = r16
            goto L_0x001b
        L_0x0111:
            int r3 = r2.size()
            if (r3 == 0) goto L_0x014a
            r5 = 0
        L_0x0118:
            int r3 = r2.size()
            if (r5 >= r3) goto L_0x014a
            int r3 = r2.keyAt(r5)
            java.util.ArrayList<android.animation.Animator> r4 = r0.mAnimators
            java.lang.Object r3 = r4.get(r3)
            android.animation.Animator r3 = (android.animation.Animator) r3
            java.lang.Object r3 = r1.get(r3)
            androidx.transition.s r3 = (androidx.transition.C0278s) r3
            int r4 = r2.valueAt(r5)
            long r6 = (long) r4
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r6 = r6 - r8
            android.animation.Animator r4 = r3.f3861f
            long r8 = r4.getStartDelay()
            long r8 = r8 + r6
            android.animation.Animator r3 = r3.f3861f
            r3.setStartDelay(r8)
            int r5 = r5 + 1
            goto L_0x0118
        L_0x014a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.C0284y.createAnimators(android.view.ViewGroup, androidx.transition.K, androidx.transition.K, java.util.ArrayList, java.util.ArrayList):void");
    }

    public E createSeekController() {
        C0281v vVar = new C0281v(this);
        this.mSeekController = vVar;
        addListener(vVar);
        return this.mSeekController;
    }

    public void end() {
        int i2 = this.mNumInstances - 1;
        this.mNumInstances = i2;
        if (i2 == 0) {
            notifyListeners(C0283x.f3865b, false);
            for (int i3 = 0; i3 < this.mStartValues.f3800c.x(); i3++) {
                View view = (View) this.mStartValues.f3800c.y(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < this.mEndValues.f3800c.x(); i4++) {
                View view2 = (View) this.mEndValues.f3800c.y(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.mEnded = true;
        }
    }

    public C0284y excludeChildren(int i2, boolean z2) {
        ArrayList<Integer> arrayList = this.mTargetIdChildExcludes;
        if (i2 > 0) {
            Integer valueOf = Integer.valueOf(i2);
            arrayList = z2 ? C0073a.a(valueOf, arrayList) : C0073a.w(valueOf, arrayList);
        }
        this.mTargetIdChildExcludes = arrayList;
        return this;
    }

    public C0284y excludeTarget(int i2, boolean z2) {
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (i2 > 0) {
            Integer valueOf = Integer.valueOf(i2);
            arrayList = z2 ? C0073a.a(valueOf, arrayList) : C0073a.w(valueOf, arrayList);
        }
        this.mTargetIdExcludes = arrayList;
        return this;
    }

    public void forceToEnd(ViewGroup viewGroup) {
        C0379f r2 = r();
        int i2 = r2.f5282f;
        if (viewGroup != null && i2 != 0) {
            WindowId windowId = viewGroup.getWindowId();
            C0379f fVar = new C0379f(r2);
            r2.clear();
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                C0278s sVar = (C0278s) fVar.i(i3);
                if (sVar.f3856a != null && windowId.equals(sVar.f3859d)) {
                    ((Animator) fVar.f(i3)).end();
                }
            }
        }
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        C0279t tVar = this.mEpicenterCallback;
        if (tVar == null) {
            return null;
        }
        return tVar.a();
    }

    public C0279t getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public J getMatchedTransitionValues(View view, boolean z2) {
        G g = this.mParent;
        if (g != null) {
            return g.getMatchedTransitionValues(view, z2);
        }
        ArrayList<J> arrayList = z2 ? this.mStartValuesList : this.mEndValuesList;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            J j2 = arrayList.get(i2);
            if (j2 == null) {
                return null;
            }
            if (j2.f3796b == view) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        return (z2 ? this.mEndValuesList : this.mStartValuesList).get(i2);
    }

    public String getName() {
        return this.mName;
    }

    public C0275o getPathMotion() {
        return this.mPathMotion;
    }

    public D getPropagation() {
        return null;
    }

    public final C0284y getRootTransition() {
        G g = this.mParent;
        return g != null ? g.getRootTransition() : this;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public final long getTotalDurationMillis() {
        return this.mTotalDuration;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public J getTransitionValues(View view, boolean z2) {
        G g = this.mParent;
        if (g != null) {
            return g.getTransitionValues(view, z2);
        }
        return (J) (z2 ? this.mStartValues : this.mEndValues).f3798a.get(view);
    }

    public final void h(View view, boolean z2) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.mTargetIdExcludes;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.mTargetExcludes;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            if (!this.mTargetTypeExcludes.get(i2).isInstance(view)) {
                                i2++;
                            } else {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        J j2 = new J(view);
                        if (z2) {
                            captureStartValues(j2);
                        } else {
                            captureEndValues(j2);
                        }
                        j2.f3797c.add(this);
                        capturePropagationValues(j2);
                        b(z2 ? this.mStartValues : this.mEndValues, view, j2);
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        if (!this.mTargetTypeChildExcludes.get(i3).isInstance(view)) {
                                            i3++;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                                    h(viewGroup.getChildAt(i4), z2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean hasAnimators() {
        return !this.mCurrentAnimators.isEmpty();
    }

    public boolean isSeekingSupported() {
        return false;
    }

    public boolean isTransitionRequired(J j2, J j3) {
        if (j2 == null || j3 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties != null) {
            int length = transitionProperties.length;
            int i2 = 0;
            while (i2 < length) {
                if (!s(j2, j3, transitionProperties[i2])) {
                    i2++;
                }
            }
            return false;
        }
        for (String s2 : j2.f3795a.keySet()) {
            if (s(j2, j3, s2)) {
            }
        }
        return false;
        return true;
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.mTargetTypeExcludes.get(i2).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            if (O.k(view) != null && this.mTargetNameExcludes.contains(O.k(view))) {
                return false;
            }
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null) {
            WeakHashMap weakHashMap2 = C0144b0.f2916a;
            if (arrayList6.contains(O.k(view))) {
                return true;
            }
        }
        if (this.mTargetTypes != null) {
            for (int i3 = 0; i3 < this.mTargetTypes.size(); i3++) {
                if (this.mTargetTypes.get(i3).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void notifyListeners(C0283x xVar, boolean z2) {
        t(this, xVar, z2);
    }

    public void pause(View view) {
        if (!this.mEnded) {
            int size = this.mCurrentAnimators.size();
            Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
            this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
            for (int i2 = size - 1; i2 >= 0; i2--) {
                Animator animator = animatorArr[i2];
                animatorArr[i2] = null;
                animator.pause();
            }
            this.mAnimatorCache = animatorArr;
            notifyListeners(C0283x.f3867h, false);
            this.mPaused = true;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: androidx.transition.J} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void playTransition(android.view.ViewGroup r17) {
        /*
            r16 = this;
            r6 = r16
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mStartValuesList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mEndValuesList = r0
            androidx.transition.K r0 = r6.mStartValues
            androidx.transition.K r1 = r6.mEndValues
            p.f r2 = new p.f
            p.f r3 = r0.f3798a
            r2.<init>(r3)
            p.f r3 = new p.f
            p.f r4 = r1.f3798a
            r3.<init>(r4)
            r4 = 0
            r5 = r4
        L_0x0024:
            int[] r7 = r6.mMatchOrder
            int r8 = r7.length
            r9 = 1
            if (r5 >= r8) goto L_0x015b
            r7 = r7[r5]
            if (r7 == r9) goto L_0x0121
            r8 = 2
            if (r7 == r8) goto L_0x00d5
            r8 = 3
            if (r7 == r8) goto L_0x0087
            r8 = 4
            if (r7 == r8) goto L_0x0039
            goto L_0x0157
        L_0x0039:
            p.h r7 = r0.f3800c
            int r8 = r7.x()
            r9 = r4
        L_0x0040:
            if (r9 >= r8) goto L_0x0157
            java.lang.Object r10 = r7.y(r9)
            android.view.View r10 = (android.view.View) r10
            if (r10 == 0) goto L_0x0084
            boolean r11 = r6.isValidTarget(r10)
            if (r11 == 0) goto L_0x0084
            long r11 = r7.u(r9)
            p.h r13 = r1.f3800c
            java.lang.Object r11 = r13.r(r11)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x0084
            boolean r12 = r6.isValidTarget(r11)
            if (r12 == 0) goto L_0x0084
            java.lang.Object r12 = r2.get(r10)
            androidx.transition.J r12 = (androidx.transition.J) r12
            java.lang.Object r13 = r3.get(r11)
            androidx.transition.J r13 = (androidx.transition.J) r13
            if (r12 == 0) goto L_0x0084
            if (r13 == 0) goto L_0x0084
            java.util.ArrayList<androidx.transition.J> r14 = r6.mStartValuesList
            r14.add(r12)
            java.util.ArrayList<androidx.transition.J> r12 = r6.mEndValuesList
            r12.add(r13)
            r2.remove(r10)
            r3.remove(r11)
        L_0x0084:
            int r9 = r9 + 1
            goto L_0x0040
        L_0x0087:
            android.util.SparseArray r7 = r0.f3799b
            android.util.SparseArray r8 = r1.f3799b
            int r9 = r7.size()
            r10 = r4
        L_0x0090:
            if (r10 >= r9) goto L_0x0157
            java.lang.Object r11 = r7.valueAt(r10)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x00d2
            boolean r12 = r6.isValidTarget(r11)
            if (r12 == 0) goto L_0x00d2
            int r12 = r7.keyAt(r10)
            java.lang.Object r12 = r8.get(r12)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x00d2
            boolean r13 = r6.isValidTarget(r12)
            if (r13 == 0) goto L_0x00d2
            java.lang.Object r13 = r2.get(r11)
            androidx.transition.J r13 = (androidx.transition.J) r13
            java.lang.Object r14 = r3.get(r12)
            androidx.transition.J r14 = (androidx.transition.J) r14
            if (r13 == 0) goto L_0x00d2
            if (r14 == 0) goto L_0x00d2
            java.util.ArrayList<androidx.transition.J> r15 = r6.mStartValuesList
            r15.add(r13)
            java.util.ArrayList<androidx.transition.J> r13 = r6.mEndValuesList
            r13.add(r14)
            r2.remove(r11)
            r3.remove(r12)
        L_0x00d2:
            int r10 = r10 + 1
            goto L_0x0090
        L_0x00d5:
            p.f r7 = r0.f3801d
            int r8 = r7.f5282f
            r9 = r4
        L_0x00da:
            if (r9 >= r8) goto L_0x0157
            java.lang.Object r10 = r7.i(r9)
            android.view.View r10 = (android.view.View) r10
            if (r10 == 0) goto L_0x011e
            boolean r11 = r6.isValidTarget(r10)
            if (r11 == 0) goto L_0x011e
            java.lang.Object r11 = r7.f(r9)
            p.f r12 = r1.f3801d
            java.lang.Object r11 = r12.get(r11)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x011e
            boolean r12 = r6.isValidTarget(r11)
            if (r12 == 0) goto L_0x011e
            java.lang.Object r12 = r2.get(r10)
            androidx.transition.J r12 = (androidx.transition.J) r12
            java.lang.Object r13 = r3.get(r11)
            androidx.transition.J r13 = (androidx.transition.J) r13
            if (r12 == 0) goto L_0x011e
            if (r13 == 0) goto L_0x011e
            java.util.ArrayList<androidx.transition.J> r14 = r6.mStartValuesList
            r14.add(r12)
            java.util.ArrayList<androidx.transition.J> r12 = r6.mEndValuesList
            r12.add(r13)
            r2.remove(r10)
            r3.remove(r11)
        L_0x011e:
            int r9 = r9 + 1
            goto L_0x00da
        L_0x0121:
            int r7 = r2.f5282f
            int r7 = r7 - r9
        L_0x0124:
            if (r7 < 0) goto L_0x0157
            java.lang.Object r8 = r2.f(r7)
            android.view.View r8 = (android.view.View) r8
            if (r8 == 0) goto L_0x0154
            boolean r9 = r6.isValidTarget(r8)
            if (r9 == 0) goto L_0x0154
            java.lang.Object r8 = r3.remove(r8)
            androidx.transition.J r8 = (androidx.transition.J) r8
            if (r8 == 0) goto L_0x0154
            android.view.View r9 = r8.f3796b
            boolean r9 = r6.isValidTarget(r9)
            if (r9 == 0) goto L_0x0154
            java.lang.Object r9 = r2.g(r7)
            androidx.transition.J r9 = (androidx.transition.J) r9
            java.util.ArrayList<androidx.transition.J> r10 = r6.mStartValuesList
            r10.add(r9)
            java.util.ArrayList<androidx.transition.J> r9 = r6.mEndValuesList
            r9.add(r8)
        L_0x0154:
            int r7 = r7 + -1
            goto L_0x0124
        L_0x0157:
            int r5 = r5 + 1
            goto L_0x0024
        L_0x015b:
            r0 = r4
        L_0x015c:
            int r1 = r2.f5282f
            r5 = 0
            if (r0 >= r1) goto L_0x017c
            java.lang.Object r1 = r2.i(r0)
            androidx.transition.J r1 = (androidx.transition.J) r1
            android.view.View r7 = r1.f3796b
            boolean r7 = r6.isValidTarget(r7)
            if (r7 == 0) goto L_0x0179
            java.util.ArrayList<androidx.transition.J> r7 = r6.mStartValuesList
            r7.add(r1)
            java.util.ArrayList<androidx.transition.J> r1 = r6.mEndValuesList
            r1.add(r5)
        L_0x0179:
            int r0 = r0 + 1
            goto L_0x015c
        L_0x017c:
            r0 = r4
        L_0x017d:
            int r1 = r3.f5282f
            if (r0 >= r1) goto L_0x019c
            java.lang.Object r1 = r3.i(r0)
            androidx.transition.J r1 = (androidx.transition.J) r1
            android.view.View r2 = r1.f3796b
            boolean r2 = r6.isValidTarget(r2)
            if (r2 == 0) goto L_0x0199
            java.util.ArrayList<androidx.transition.J> r2 = r6.mEndValuesList
            r2.add(r1)
            java.util.ArrayList<androidx.transition.J> r1 = r6.mStartValuesList
            r1.add(r5)
        L_0x0199:
            int r0 = r0 + 1
            goto L_0x017d
        L_0x019c:
            p.f r0 = r()
            int r1 = r0.f5282f
            android.view.WindowId r2 = r17.getWindowId()
            int r1 = r1 - r9
        L_0x01a7:
            if (r1 < 0) goto L_0x022e
            java.lang.Object r3 = r0.f(r1)
            android.animation.Animator r3 = (android.animation.Animator) r3
            if (r3 == 0) goto L_0x022a
            java.lang.Object r5 = r0.get(r3)
            androidx.transition.s r5 = (androidx.transition.C0278s) r5
            if (r5 == 0) goto L_0x022a
            android.view.View r7 = r5.f3856a
            if (r7 == 0) goto L_0x022a
            android.view.WindowId r8 = r5.f3859d
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L_0x022a
            androidx.transition.J r8 = r6.getTransitionValues(r7, r9)
            androidx.transition.J r10 = r6.getMatchedTransitionValues(r7, r9)
            if (r8 != 0) goto L_0x01dc
            if (r10 != 0) goto L_0x01dc
            androidx.transition.K r10 = r6.mEndValues
            p.f r10 = r10.f3798a
            java.lang.Object r7 = r10.get(r7)
            r10 = r7
            androidx.transition.J r10 = (androidx.transition.J) r10
        L_0x01dc:
            if (r8 != 0) goto L_0x01e0
            if (r10 == 0) goto L_0x022a
        L_0x01e0:
            androidx.transition.y r7 = r5.f3860e
            androidx.transition.J r5 = r5.f3858c
            boolean r5 = r7.isTransitionRequired(r5, r10)
            if (r5 == 0) goto L_0x022a
            androidx.transition.y r5 = r7.getRootTransition()
            androidx.transition.v r5 = r5.mSeekController
            if (r5 == 0) goto L_0x0216
            r3.cancel()
            java.util.ArrayList<android.animation.Animator> r5 = r7.mCurrentAnimators
            r5.remove(r3)
            r0.remove(r3)
            java.util.ArrayList<android.animation.Animator> r3 = r7.mCurrentAnimators
            int r3 = r3.size()
            if (r3 != 0) goto L_0x022a
            H0.a r3 = androidx.transition.C0283x.f3866e
            r7.notifyListeners(r3, r4)
            boolean r3 = r7.mEnded
            if (r3 != 0) goto L_0x022a
            r7.mEnded = r9
            H0.a r3 = androidx.transition.C0283x.f3865b
            r7.notifyListeners(r3, r4)
            goto L_0x022a
        L_0x0216:
            boolean r5 = r3.isRunning()
            if (r5 != 0) goto L_0x0227
            boolean r5 = r3.isStarted()
            if (r5 == 0) goto L_0x0223
            goto L_0x0227
        L_0x0223:
            r0.remove(r3)
            goto L_0x022a
        L_0x0227:
            r3.cancel()
        L_0x022a:
            int r1 = r1 + -1
            goto L_0x01a7
        L_0x022e:
            androidx.transition.K r2 = r6.mStartValues
            androidx.transition.K r3 = r6.mEndValues
            java.util.ArrayList<androidx.transition.J> r4 = r6.mStartValuesList
            java.util.ArrayList<androidx.transition.J> r5 = r6.mEndValuesList
            r0 = r16
            r1 = r17
            r0.createAnimators(r1, r2, r3, r4, r5)
            androidx.transition.v r0 = r6.mSeekController
            if (r0 != 0) goto L_0x0245
            r16.runAnimators()
            goto L_0x026a
        L_0x0245:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L_0x026a
            r16.prepareAnimatorsForSeeking()
            androidx.transition.v r0 = r6.mSeekController
            androidx.transition.y r1 = r0.f3863b
            long r2 = r1.getTotalDurationMillis()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x025e
            r4 = 1
        L_0x025e:
            long r2 = r0.f3862a
            r1.setCurrentPlayTimeMillis(r4, r2)
            r0.f3862a = r4
            androidx.transition.v r0 = r6.mSeekController
            r0.getClass()
        L_0x026a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.C0284y.playTransition(android.view.ViewGroup):void");
    }

    public void prepareAnimatorsForSeeking() {
        C0379f r2 = r();
        this.mTotalDuration = 0;
        for (int i2 = 0; i2 < this.mAnimators.size(); i2++) {
            Animator animator = this.mAnimators.get(i2);
            C0278s sVar = (C0278s) r2.get(animator);
            if (!(animator == null || sVar == null)) {
                int i3 = (getDuration() > 0 ? 1 : (getDuration() == 0 ? 0 : -1));
                Animator animator2 = sVar.f3861f;
                if (i3 >= 0) {
                    animator2.setDuration(getDuration());
                }
                if (getStartDelay() >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + getStartDelay());
                }
                if (getInterpolator() != null) {
                    animator2.setInterpolator(getInterpolator());
                }
                this.mCurrentAnimators.add(animator);
                this.mTotalDuration = Math.max(this.mTotalDuration, C0280u.a(animator));
            }
        }
        this.mAnimators.clear();
    }

    public C0284y removeListener(C0282w wVar) {
        C0284y yVar;
        ArrayList<C0282w> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(wVar) && (yVar = this.mCloneParent) != null) {
            yVar.removeListener(wVar);
        }
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public C0284y removeTarget(int i2) {
        if (i2 != 0) {
            this.mTargetIds.remove(Integer.valueOf(i2));
        }
        return this;
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                int size = this.mCurrentAnimators.size();
                Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
                this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    Animator animator = animatorArr[i2];
                    animatorArr[i2] = null;
                    animator.resume();
                }
                this.mAnimatorCache = animatorArr;
                notifyListeners(C0283x.f3868k, false);
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        C0379f r2 = r();
        Iterator<Animator> it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (r2.containsKey(next)) {
                start();
                if (next != null) {
                    next.addListener(new r(this, r2));
                    animate(next);
                }
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z2) {
        this.mCanRemoveViews = z2;
    }

    public void setCurrentPlayTimeMillis(long j2, long j3) {
        long j4 = j2;
        long totalDurationMillis = getTotalDurationMillis();
        int i2 = 0;
        boolean z2 = j4 < j3;
        int i3 = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
        if ((i3 < 0 && j4 >= 0) || (j3 > totalDurationMillis && j4 <= totalDurationMillis)) {
            this.mEnded = false;
            notifyListeners(C0283x.f3864a, z2);
        }
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int size = this.mCurrentAnimators.size(); i2 < size; size = size) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            C0280u.b(animator, Math.min(Math.max(0, j4), C0280u.a(animator)));
            i2++;
            i3 = i3;
        }
        int i4 = i3;
        this.mAnimatorCache = animatorArr;
        int i5 = (j4 > totalDurationMillis ? 1 : (j4 == totalDurationMillis ? 0 : -1));
        if ((i5 > 0 && j3 <= totalDurationMillis) || (j4 < 0 && i4 >= 0)) {
            if (i5 > 0) {
                this.mEnded = true;
            }
            notifyListeners(C0283x.f3865b, z2);
        }
    }

    public C0284y setDuration(long j2) {
        this.mDuration = j2;
        return this;
    }

    public void setEpicenterCallback(C0279t tVar) {
        this.mEpicenterCallback = tVar;
    }

    public C0284y setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 < 1 || i3 > 4) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            int i4 = 0;
            while (i4 < i2) {
                if (iArr[i4] != i3) {
                    i4++;
                } else {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(C0275o oVar) {
        if (oVar == null) {
            oVar = STRAIGHT_PATH_MOTION;
        }
        this.mPathMotion = oVar;
    }

    public void setPropagation(D d2) {
    }

    public C0284y setStartDelay(long j2) {
        this.mStartDelay = j2;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            notifyListeners(C0283x.f3864a, false);
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public final void t(C0284y yVar, C0283x xVar, boolean z2) {
        C0284y yVar2 = this.mCloneParent;
        if (yVar2 != null) {
            yVar2.t(yVar, xVar, z2);
        }
        ArrayList<C0282w> arrayList = this.mListeners;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.mListeners.size();
            C0282w[] wVarArr = this.mListenersCache;
            if (wVarArr == null) {
                wVarArr = new C0282w[size];
            }
            this.mListenersCache = null;
            C0282w[] wVarArr2 = (C0282w[]) this.mListeners.toArray(wVarArr);
            for (int i2 = 0; i2 < size; i2++) {
                xVar.a(wVarArr2[i2], yVar, z2);
                wVarArr2[i2] = null;
            }
            this.mListenersCache = wVarArr2;
        }
    }

    public String toString() {
        return toString("");
    }

    public C0284y addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public C0284y removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public String toString(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.mDuration != -1) {
            sb.append("dur(");
            sb.append(this.mDuration);
            sb.append(") ");
        }
        if (this.mStartDelay != -1) {
            sb.append("dly(");
            sb.append(this.mStartDelay);
            sb.append(") ");
        }
        if (this.mInterpolator != null) {
            sb.append("interp(");
            sb.append(this.mInterpolator);
            sb.append(") ");
        }
        if (this.mTargetIds.size() > 0 || this.mTargets.size() > 0) {
            sb.append("tgts(");
            if (this.mTargetIds.size() > 0) {
                for (int i2 = 0; i2 < this.mTargetIds.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.mTargetIds.get(i2));
                }
            }
            if (this.mTargets.size() > 0) {
                for (int i3 = 0; i3 < this.mTargets.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.mTargets.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public C0284y addTarget(Class<?> cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }

    public C0284y excludeChildren(View view, boolean z2) {
        ArrayList<View> arrayList = this.mTargetChildExcludes;
        if (view != null) {
            arrayList = z2 ? C0073a.a(view, arrayList) : C0073a.w(view, arrayList);
        }
        this.mTargetChildExcludes = arrayList;
        return this;
    }

    public C0284y excludeTarget(View view, boolean z2) {
        ArrayList<View> arrayList = this.mTargetExcludes;
        if (view != null) {
            arrayList = z2 ? C0073a.a(view, arrayList) : C0073a.w(view, arrayList);
        }
        this.mTargetExcludes = arrayList;
        return this;
    }

    public C0284y removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public C0284y addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public C0284y removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public C0284y excludeChildren(Class<?> cls, boolean z2) {
        ArrayList<Class<?>> arrayList = this.mTargetTypeChildExcludes;
        if (cls != null) {
            arrayList = z2 ? C0073a.a(cls, arrayList) : C0073a.w(cls, arrayList);
        }
        this.mTargetTypeChildExcludes = arrayList;
        return this;
    }

    public C0284y excludeTarget(Class<?> cls, boolean z2) {
        ArrayList<Class<?>> arrayList = this.mTargetTypeExcludes;
        if (cls != null) {
            arrayList = z2 ? C0073a.a(cls, arrayList) : C0073a.w(cls, arrayList);
        }
        this.mTargetTypeExcludes = arrayList;
        return this;
    }

    public C0284y excludeTarget(String str, boolean z2) {
        ArrayList<String> arrayList = this.mTargetNameExcludes;
        if (str != null) {
            arrayList = z2 ? C0073a.a(str, arrayList) : C0073a.w(str, arrayList);
        }
        this.mTargetNameExcludes = arrayList;
        return this;
    }
}
