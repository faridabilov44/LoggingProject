public class RiskCheck  {
    private int score;
    private String risk;

    public RiskCheck(int score, String risk) {
        this.score = score;
        this.risk = risk;
    }

    @Override
    public String toString() {
        return "RiskCheck{" +
                "score=" + score +
                ", risk='" + risk + '\'' +
                '}';
    }

}
