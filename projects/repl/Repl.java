package projects.repl;

class Repl {

    private static final String[] classes = {"Foo", "Bar"};

    static void main() throws Exception {
        while (true) {
            if (IO.readln("Type exit to exit: ").equals("exit"))
                return;
            IO.println("Classes: ");
            for (var c : classes)
                IO.println(c);
            var clazz = Class.forName("projects.repl." + IO.readln("Class Name: "));
            IO.println("Methods: ");
            for (var m : clazz.getDeclaredMethods())
                IO.println(m.getName());
            var method = clazz.getMethod(IO.readln("Method Name: "));
            var args = IO.readln("Arguments: ").split("\\s+");
            // process args? 
            method.invoke(null, (Object[]) args);
        }
    }

}
