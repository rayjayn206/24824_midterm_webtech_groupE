package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.SubscriptionPlan;
import com.example.__midterm_webtech.repository.SubscriptionPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    public SubscriptionPlan saveSubscriptionPlan(SubscriptionPlan plan) {
        return subscriptionPlanRepository.save(plan);
    }

    public List<SubscriptionPlan> getAllSubscriptionPlans() {
        return subscriptionPlanRepository.findAll();
    }

    public SubscriptionPlan getSubscriptionPlanById(Long id) {
        return subscriptionPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SubscriptionPlan not found with id: " + id));
    }
}
