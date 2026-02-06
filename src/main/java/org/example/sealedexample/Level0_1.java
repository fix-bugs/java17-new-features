package org.example.sealedexample;

/**
 * sealed：继续延续密封类特性，可以继续指定继承的类，并传递密封定义给子类
 * 必须加 permits，限制哪些子类可以继承
 */
public sealed class Level0_1 extends Level_0 permits Level0_1_0 {
}
