
package com.tss.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import com.google.gson.Gson;

import com.tss.repositories.PatientRepository;
import com.tss.config.WebSocketConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
/**
 *
 * @author pawel
 */
@Service
public class SchedulerService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    private final Random random = new Random();
    
    @Scheduled(fixedRate = 4000)
    public void generateLiveClinicStats(){
        long totalPatients = patientRepository.count();
        
        Map<String, Object> statsMap = new HashMap<>();
        statsMap.put("total", totalPatients);
        statsMap.put("room101", random.nextInt(6) + 1);
        statsMap.put("room102", random.nextInt(4) + 1);
        statsMap.put("room103", random.nextInt(5) + 1);
        statsMap.put("room104", random.nextInt(5) + 1);
        statsMap.put("room105", random.nextInt(4) + 1);
        statsMap.put("room106", random.nextInt(6) + 1);
        
        String jsonPayload = new Gson().toJson(statsMap);
        
        WebSocketConfig.broadcast(jsonPayload);
    }
}
