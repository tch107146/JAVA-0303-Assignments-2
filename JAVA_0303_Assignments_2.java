import java.util.Scanner;

/**
 * Assignment 2: Preliminary Machine Learning - Adaptability and Memory
 * 此程式模擬智能體在不同學習率 (alpha) 下的記憶更新過程
 * Q(t+1) = (1 - alpha) * Q(t) + alpha * reward
 */
class LearningAgent {
    private double qValue;
    private double alpha;

    public LearningAgent(double alpha) {
        this.qValue = 0.0; // 初始記憶
        this.alpha = alpha;
    }

    public void update(double reward) {
        this.qValue = (1 - alpha) * qValue + alpha * reward;
    }

    public double getQValue() {
        return qValue;
    }
}

public class JAVA_0303_Assignments_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Agent Learning & Adaptability Simulation ===");
        System.out.print("Enter learning rate alpha (0.0 - 1.0, e.g., 0.1): ");
        double alpha = scanner.nextDouble();

        LearningAgent agent = new LearningAgent(alpha);
        
        int stage1Steps = 50; // 第一階段：環境獎勵 r=1
        int stage2Steps = 50; // 第二階段：環境改變 r=0
        
        System.out.printf("%-10s | %-10s | %-10s%n", "Step", "Reward", "Q-Value");
        System.out.println("---------------------------------------");

        // 第一階段：Positive Reinforcement
        double r1 = 1.0;
        for (int i = 1; i <= stage1Steps; i++) {
            agent.update(r1);
            System.out.printf("%-10d | %-10.1f | %-10.5f%n", i, r1, agent.getQValue());
        }

        System.out.println("--- Environment Changed: Reward becomes 0 ---");

        // 第二階段：Extinction/Adaptation
        double r2 = 0.0;
        int adaptTime = -1;
        for (int i = 1; i <= stage2Steps; i++) {
            agent.update(r2);
            double currentQ = agent.getQValue();
            System.out.printf("%-10d | %-10.1f | %-10.5f%n", (stage1Steps + i), r2, currentQ);
            
            // 計算適應時間：當 Q 值降至 0.5 以下
            if (adaptTime == -1 && currentQ < 0.5) {
                adaptTime = i;
            }
        }

        System.out.println("---------------------------------------");
        System.out.println("Simulation Results for alpha = " + alpha);
        System.out.println("Adapt Time (Steps to drop below 0.5): " + (adaptTime == -1 ? "N/A" : adaptTime));
        
        // 簡單計算固執分數與感恩分數
        double gratitude = alpha * 100; 
        double stubbornness = (1 - alpha) * 100;
        System.out.printf("Gratitude Score: %.2f%n", gratitude);
        System.out.printf("Stubborn Score: %.2f%n", stubbornness);

        scanner.close();
    }
}