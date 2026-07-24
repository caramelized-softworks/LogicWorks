package net.caramelized.logicworks;

// This class is part of the common project meaning it is shared between all supported loaders. Code written here can only
// import and access the vanilla codebase, libraries used by vanilla, and optionally third party libraries that provide
// common compatible binaries. This means common code can not directly use loader specific concepts such as NeoForge events
// however it will be compatible with all supported mod loaders.
public class LogicGate {

    // The loader specific projects are able to import and use any code from the common project. This allows you to
    // write the majority of your code here and load it from your loader specific projects. This example has some
    // code that gets invoked by the entry point of the loader specific projects.


    public static boolean and(boolean inputA, boolean inputB) {
        return inputA && inputB;
    }

    public static boolean or(boolean inputA, boolean inputB) {
        return inputA || inputB;
    }

    public static boolean nAnd(boolean inputA, boolean inputB) {
        return !(inputA && inputB);
    }

    public static boolean nOr(boolean inputA, boolean inputB) {
        return !(inputA || inputB);
    }

    public static boolean xOr(boolean inputA, boolean inputB) {
        return !(inputA == inputB);
    }

    public static boolean xNOr(boolean inputA, boolean inputB) {
        return inputA == inputB;
    }

    public static boolean imply(boolean inputA, boolean inputB) {
        return !inputA || inputB;
    }

    public static boolean nImply(boolean inputA, boolean inputB) {
        return !(!inputA || inputB);
    }
}