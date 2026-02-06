package org.example;


public class RecordExample {

    public static class Demo {
        public Demo(int id, String name) {
            this.id = id;
            this.name = name;
        }

        private final int id;
        private final String name;

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * record 类：
     *  不可变性：Record类的字段默认是final的，因此 Record 类是不可变的。
     *  简洁性：Record类自动提供了构造函数、equals()、hashCode()和toString()方法，无需手动编写。
     *  组件访问：Record类的字段可以通过recordName.fieldName的方式直接访问。
     *  模式匹配：Record类支持模式匹配（Pattern Matching），可以与instanceof和switch表达式结合使用。
     * @param id
     * @param name
     */
    public static record RecordDemo(int id, String name) {
    }

    public static void main(String[] args) {
        Demo demo = new Demo(1, "张三");

        System.out.println(demo.getId() + '-' + demo.getName());

        // recode 可以直接访问属性
        RecordDemo recordDemo = new RecordDemo(2, "李四");
        System.out.println(recordDemo.id + "-" + recordDemo.name);
        System.out.println(recordDemo.id() + "-" + recordDemo.name());
    }
}
