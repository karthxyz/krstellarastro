package com.google.android.material.search;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4256c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4257d;

    public /* synthetic */ m(Object obj, int i2) {
        this.f4256c = i2;
        this.f4257d = obj;
    }

    public final void run() {
        switch (this.f4256c) {
            case 0:
                ((SearchViewAnimationHelper) this.f4257d).lambda$startShowAnimationExpand$0();
                return;
            case 1:
                ((SearchViewAnimationHelper) this.f4257d).lambda$startShowAnimationTranslate$1();
                return;
            default:
                ((SearchBar) this.f4257d).lambda$startOnLoadAnimation$1();
                return;
        }
    }
}
