package extends1.access.child;

import extends1.access.parent.Parent;

public class Child extends Parent{

    public void call(){
        publicValue = 1;
        protectedValue = 1; // 다른 패키지라서 접근 불가거나, 상속관계라 접근이 ㅏㄱ능함
        //defaultValue = 1; // 다른 패키지라 접근 불가
        //privateValue = 1;

        publicMethod();
        protectedMethod();
        //defaultMethod();
        //privateMethod();

        printParent();

    }
}
