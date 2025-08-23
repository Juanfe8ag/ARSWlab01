package edu.eci.arsw.blacklistvalidator;

import edu.eci.arsw.spamkeywordsdatasource.HostBlacklistsDataSourceFacade;

import java.util.ArrayList;
import java.util.List;

public class BlackListThread extends Thread{
    private int startList;
    private int endList;
    private String address;
    private HostBlacklistsDataSourceFacade skds;
    private ArrayList<Integer> blackListsFound;
    private int occurrences;

    public BlackListThread(int start, int end, String address, HostBlacklistsDataSourceFacade skds) {
        this.startList = start;
        this.endList = end;
        this.address = address;
        this.skds = skds;
        this.blackListsFound = new ArrayList<Integer>();
        this.occurrences = 0;
    }

    @Override
    public void run() {
        for (int i = startList; i < endList; i++) {
            if (skds.isInBlackListServer(i, address)) {
                occurrences++;
                blackListsFound.add(i);
            }
        }
    }

    public int getOccurrences() {
        return occurrences;
    }

    public ArrayList<Integer> getBlackListsFound() {
        return blackListsFound;
    }
}
