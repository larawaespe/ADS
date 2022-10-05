package ch.zhaw.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RankingListServer implements CommandExecutor {
    List<Competitor> rankingList = new ArrayList<>();

    public List<Competitor> createList(String rankingText) {
        String[] competitors = rankingText.split("\n");
        for (String comp : competitors){
            Competitor competitor = new Competitor(0, comp.split(";")[0], comp.split(";")[1]);
            rankingList.add(competitor);
        }
        return rankingList;
    }

    public String createSortedText(List<Competitor> competitorList) {
        Collections.sort(competitorList);
        int rank = 1;
        StringBuilder list = new StringBuilder();
        for (Competitor competitor : competitorList){
            competitor.setRank(rank);
            rank++;
            list.append(competitor.toString()).append("\n");
        }
        return list.toString();
    }

    public String createNameList(List<Competitor> competitorList) {
        AlphaComparatorCompetitor alphaComparatorCompetitor = new AlphaComparatorCompetitor();

        Collections.sort(competitorList, alphaComparatorCompetitor);
        StringBuilder list = new StringBuilder();
        for (Competitor competitor : competitorList){
            list.append(competitor.toString()).append("\n");
        }
        return list.toString();
    }

    public String execute(String rankingList) {
        List<Competitor> competitorList = createList(rankingList);
        return "Rangliste\n" + createSortedText(competitorList);
    }
}
