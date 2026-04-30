package projects.repl;

class Repl {

    private static final Class[] classes = {Foo.class, Bar.class};

    static void main(String... argus) throws Exception {
        while (true) {
            if (IO.readln("Type exit to exit: ").equals("exit"))
                return;
            IO.println("Classes: ");
            for (var c : classes)
                IO.println(c.getName());
            var clazz = Class.forName(IO.readln("Class Name: "));
            IO.println("Methods: ");
            for (var m : clazz.getMethods())
                IO.println(m.getName());
            var method = clazz.getMethod(IO.readln("Method Name: "));
            var args = IO.readln("Arguments: ").split("\\s+");
            method.invoke(args);
        }
    }

}
