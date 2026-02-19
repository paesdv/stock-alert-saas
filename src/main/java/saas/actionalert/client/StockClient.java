package saas.actionalert.client;


import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import saas.actionalert.client.dto.BrapiResponse;

import java.math.BigDecimal;

@Component
public class StockClient {

    private final String API_URL = "https://brapi.dev/api/quote/{symbol}?range=1d&token=4EWav774WHLLJ8i3RoMA3v";

    private final RestTemplate restTemplate = new RestTemplate();

    public BigDecimal getPrice(String symbol){
        try{
            String url = API_URL.replace("{symbol}", symbol);

            BrapiResponse response = restTemplate.getForObject(url, BrapiResponse.class);

            if(response != null && !response.results().isEmpty()){
                return response.results().get(0).regularMarketPrice();
            }
        }catch (Exception e){
            System.err.println("Erro ao buscar preço para " + symbol + ": " + e.getMessage());
        }
        return null;
    }

}
