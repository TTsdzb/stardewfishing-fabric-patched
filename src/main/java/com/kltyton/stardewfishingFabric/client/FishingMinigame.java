package com.kltyton.stardewfishingFabric.client;

import com.kltyton.stardewfishingFabric.StardewfishingFabric;
import com.kltyton.stardewfishingFabric.common.FishBehavior;
import net.minecraft.util.Mth;

import java.util.Random;

public class FishingMinigame {
    // 完成小游戏所需的分数
    public static final int POINTS_TO_FINISH = 120;

    // 小游戏物理参数
    private static final float UP_ACCELERATION = 0.7F;
    private static final float GRAVITY = -0.7F;
    private static final int MAX_BOBBER_HEIGHT = 106;
    private static final int MAX_FISH_HEIGHT = FishBehavior.MAX_HEIGHT;

    // 随机数生成器，用于小游戏逻辑
    private final Random random = new Random();
    // 钓鱼屏幕对象
    private final FishingScreen screen;
    // 鱼类行为对象
    private final FishBehavior behavior;

    // 浮标位置和速度
    private double bobberPos = 0;
    private double bobberVelocity = 0;

    // 鱼的位置和速度
    private double fishPos = 0;
    private double fishVelocity = 0;
    // 鱼的目标位置
    private int fishTarget = -1;
    // 鱼是否空闲
    private boolean fishIsIdle = false;
    // 鱼空闲的刻数
    private int fishIdleTicks = 0;

    // 浮标是否在鱼上
    private boolean bobberOnFish = true;
    // 当前分数
    private int points = POINTS_TO_FINISH / 5;
    // 成功刻数
    private int successTicks = 0;
    // 总刻数
    private int totalTicks = 0;

    // 构造函数，初始化小游戏
    public FishingMinigame(FishingScreen screen, FishBehavior behavior) {
        this.screen = screen;
        this.behavior = behavior;
    }

    // 每帧更新小游戏状态
    public void tick(boolean mouseDown) {
        screen.setResult(true, 1.0);
    }

    // 获取浮标位置
    public float getBobberPos() {
        return (float) bobberPos;
    }

    // 获取鱼的位置
    public float getFishPos() {
        return (float) fishPos;
    }

    // 检查浮标是否在鱼上
    public boolean isBobberOnFish() {
        return bobberOnFish;
    }

    // 获取进度
    public float getProgress() {
        return (float) points / POINTS_TO_FINISH;
    }
}