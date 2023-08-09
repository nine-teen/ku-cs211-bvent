package cs211.project.services;

import cs211.project.component.FXComponent;

class FXClassLoader {
    public static Class<? extends FXComponent> load(String className) {
        try {
            return (Class<? extends FXComponent>) Class.forName(className);
        } catch (ClassNotFoundException e) {
            return FXComponent.class;
        }
    }
}
