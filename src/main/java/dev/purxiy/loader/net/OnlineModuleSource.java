// Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
// java.lang.RuntimeException: java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprentsDeep(org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph$ExprentIterator)" because the return value of "org.jetbrains.java.decompiler.main.rels.MethodWrapper.getOrBuildGraph()" is null
//   at org.jetbrains.java.decompiler.main.ClassesProcessor.processClass(ClassesProcessor.java:439)
//   at org.jetbrains.java.decompiler.main.Fernflower.processClass(Fernflower.java:183)
//   at org.jetbrains.java.decompiler.struct.ContextUnit.lambda$save$2(ContextUnit.java:164)
// Caused by: java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprentsDeep(org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph$ExprentIterator)" because the return value of "org.jetbrains.java.decompiler.main.rels.MethodWrapper.getOrBuildGraph()" is null
//   at org.jetbrains.java.decompiler.main.rels.NestedClassProcessor.setLambdaVars(NestedClassProcessor.java:245)
//   at org.jetbrains.java.decompiler.main.rels.NestedClassProcessor.processClass(NestedClassProcessor.java:91)
//   at org.jetbrains.java.decompiler.main.ClassesProcessor.processClass(ClassesProcessor.java:431)
//   at org.jetbrains.java.decompiler.main.Fernflower.processClass(Fernflower.java:183)
//   at org.jetbrains.java.decompiler.struct.ContextUnit.lambda$save$2(ContextUnit.java:164)
