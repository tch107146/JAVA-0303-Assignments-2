📌 Project Overview | 專案概述

This project is part of the Java Programming Fundamentals course. It simulates an agent's learning behavior and environmental adaptability using a simplified reinforcement learning update rule. The simulation demonstrates how the learning rate ($\alpha$) influences memory persistence and the speed of adaptation.

本專案為「Java程式設計(一)」課程作業二。透過簡化的強化學習更新規則，模擬智能體（Agent）的學習行為與環境適應性。本實驗旨在展示「學習率 ($\alpha$)」如何影響智能體的記憶持久度以及面對環境變動時的反應速度。

🎯 Academic Objectives | 學習目標

Reinforcement Learning Basics: Implement the Q-value update formula: $Q_{t+1} = (1 - \alpha) Q_t + \alpha r_t$.

Parameter Analysis: Compare behavior between different $\alpha$ values (Focusing on $\alpha=0.8$).

Quantitative Evaluation: Calculate Adapt Time, Gratitude Score, and Stubborn Score.

強化學習基礎：實作 Q 值更新公式：$Q_{t+1} = (1 - \alpha) Q_t + \alpha r_t$。

參數分析：比較不同 $\alpha$ 值的行為差異（本次重點為 $\alpha=0.8$）。

定量評估：計算適應時間、感恩分數與固執分數。

🧮 Mathematical Model | 數學模型

The simulation utilizes the Exponential Moving Average rule:


$$Q_{t+1} = (1 - \alpha) Q_t + \alpha r_t$$

Parameters:

$Q_t$: The agent's current memory or internal evaluation.

$\alpha$: Learning rate ($0 \le \alpha \le 1$).

$r_t$: External reward from the environment.

Experimental Phases:

Phase 1 (Learning): Reward $r=1.0$ for 50 steps.

Phase 2 (Adaptation): Reward $r=0.0$ for 50 steps to observe the extinction of the Q-value.

💻 Implementation Details | 實作細節

Language: Java 11+

Core Class: LearningAgent handles internal states and formula computation.

Logic: Two-stage simulation with console logging for each step.

Metrics:

Adapt Time: Steps taken for $Q$ to drop below 0.5 after the reward change.

Gratitude Score: $\alpha \times 100$ (Rate of learning).

Stubborn Score: $(1 - \alpha) \times 100$ (Resistance to change).

🚀 Usage | 執行方式

Clone the repository:

git clone [https://github.com/tch107146/JAVA-0303-Assignments-2.git](https://github.com/tch107146/JAVA-0303-Assignments-2.git)


Compile the source code:

javac JAVA_0303_Assignments_2.java


Run the simulation:

java JAVA_0303_Assignments_2


Enter 0.8 when prompted for the learning rate.

📄 Deliverables Checklist | 作業繳交清單

[x] Source Code: JAVA_0303_Assignments_2.java

[x] README: Structured project documentation.

[x] Screenshot: Terminal output for $\alpha=0.8$ (screenshot.png).

[x] IEEE Paper: Formal report in LaTeX format.