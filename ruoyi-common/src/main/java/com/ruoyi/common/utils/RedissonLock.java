package com.ruoyi.common.utils;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * <p>Description: </p>
 * @date 2024/6/29
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Component
public class RedissonLock {

    private static final Logger log = LoggerFactory.getLogger(RedissonLock.class);

    @Autowired
    private RedissonClient redissonClient;


    /**
     * 加锁
     * @param key
     * @param expireTime(秒)
     * @return
     */
    public boolean lock(String key, long expireTime) {
        RLock lock = redissonClient.getLock(key);
        try {
            // 获取锁, 等待2秒
            return lock.tryLock(0, expireTime,TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("分布式锁释放获取失败: {}", key, e);
            return false;
        }catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }

    /**
     * 释放锁
     * @param key
     */
    public void unlock(String key) {
        RLock lock = redissonClient.getLock(key);
        try {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }catch (Exception e) {
            log.error("分布式锁释放失败: {}", key, e);
        }
    }

}
