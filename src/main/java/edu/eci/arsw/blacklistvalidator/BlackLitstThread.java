package edu.eci.arsw.blacklistvalidator;

import edu.eci.arsw.spamkeywordsdatasource.HostBlacklistsDataSourceFacade;
public class BlackLitstThread extends Thread{
    @Override
    public void run() {

    }

    public void isTrustworthy(int n){
        HostBlacklistsDataSourceFacade skds = new HostBlacklistsDataSourceFacade();
    }
}
