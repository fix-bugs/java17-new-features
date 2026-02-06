package org.example.sealedexample;

/**
 * 使用 sealed 标注该类为：密封类
 * 密封类，必须使用 permits 关键字列出该密封类允许继承的子类。这些子类必须直接或间接地继承自密封类。
 * 密封类子类限制：
 *  sealed：继续延续密封类特性，可以继续指定继承的类，并传递密封定义给子类
 *  non-sealed：声明这个类为非密封类，可以被任意继承
 *  final：不允许继承
 */
public sealed class Level_0 permits Level0_0, Level0_1, Level0_2 {

}
