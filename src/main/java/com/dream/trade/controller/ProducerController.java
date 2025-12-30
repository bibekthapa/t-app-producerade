package com.dream.trade.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.dream.trade.model.Price;
import com.dream.trade.service.ProducerService;

import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/kafka")
public class ProducerController {

    @Autowired
    private ProducerService producerService;

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@PathParam(value = "topic") String topic , @RequestBody Price price) {

        producerService.send(topic, price);
        return ResponseEntity.ok("Succesfully sent to kafka topic");

    }

    @GetMapping("/generate")
    public ResponseEntity<?> getMethodName() {
        producerService.randomFalseGenerator();
        return  ResponseEntity.ok("Succesfully generated data for kafka topic");
    }
    
    
    
    
}
