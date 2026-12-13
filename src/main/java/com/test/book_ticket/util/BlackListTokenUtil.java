package com.test.book_ticket.util;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BlackListTokenUtil {

    private final Map<String, Date>  blackList = new ConcurrentHashMap<>();


        public boolean isBlackList(String tokenId ) {
                   return  blackList.containsKey(tokenId);
        }

        public  void addToBlacklist(String tokenId , Date expiry) {
                  blackList.put(tokenId, expiry);
        }

        @Scheduled(fixedRate = 3600000)
        public void cleanBlacklist() {
              Date now = new Date();
            blackList.values().removeIf(expiry ->expiry.before(now));
        }
}
