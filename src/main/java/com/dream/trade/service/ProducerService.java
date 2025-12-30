package com.dream.trade.service;

import java.sql.Time;
import java.util.Random;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.Price;
import com.example.Trade;

@Service
public class ProducerService {

    //needs KafkaTemplate and need to send message
    
    private KafkaTemplate<String,Object> kafkaTemplate;

    public ProducerService(KafkaTemplate<String,Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String topic , Object message){
        kafkaTemplate.send(topic,message);
    }


    
   @Scheduled(fixedRate = 10000)
    public void randomGenerator(){
        Random rand = new Random();

        Trade trade = new Trade();
        String[] arrtT = new String[]{"APPL", "BALL" , "META"};
        String[] tradeT = new String[]{"OPTION","NORMAL"};

      
            
            double current = rand.nextDouble(100);
            double open = rand.nextDouble(100);
            double high = rand.nextDouble(100);
            double low = rand.nextDouble(100);
            double volume = rand.nextDouble(10000);
            double close = rand.nextDouble(100);

            Price price = new Price(current,open , high, low , volume, close);
            trade.setTradeId(arrtT[rand.nextInt(0, 2)]);
            trade.setTradeType(tradeT[rand.nextInt(0, 1)]);
            trade.setPrice(price);
            kafkaTemplate.send("randomprice" , trade);
        
    }

    public void randomFalseGenerator(){
        Random rand = new Random();

    
        Trade trade = new Trade();
        String[] arrtT = new String[]{"APPL", "BALL" , "META"};
        String[] tradeT = new String[]{"OPTION","NORMAL"};

      
            
            double current = rand.nextDouble(0,1);
            double open = rand.nextDouble(0,1);
            double high = rand.nextDouble(0,1);
            double low = rand.nextDouble(0,1);
            double volume = rand.nextDouble(0,1);
            double close = rand.nextDouble(0,1);

            Price price = new Price(current,open , high, low , volume, close);
            trade.setTradeId(arrtT[rand.nextInt(0, 2)]);
            trade.setTradeType(tradeT[rand.nextInt(0, 1)]);
            trade.setPrice(price);
            kafkaTemplate.send("randomprice" , trade);
        
    }

   
    

}
