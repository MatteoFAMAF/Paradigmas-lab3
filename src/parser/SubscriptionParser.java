package parser;

import java.io.FileReader;
import org.json.JSONTokener;
import org.json.JSONObject;
import org.json.JSONArray;

import subscription.*;

/*
 * Esta clase implementa el parser del  archivo de suscripcion (json)
 * Leer https://www.w3docs.com/snippets/java/how-to-parse-json-in-java.html
 * */
public class SubscriptionParser extends GeneralParser{

    private Subscription subscriptions;

    public Subscription getSubscriptions() {
            return subscriptions;
        }

    public void parse(String filepath, String subscriptionFilepath){

        // Creo el objeto de Subscription donde voy a poner las subscripciones individuales
        this.subscriptions = new Subscription(subscriptionFilepath);

        // leer el archivo .json
        try(FileReader reader = new FileReader(filepath)){

            // JSONTokener separa lo leido en tokens, y necesito usar JSONArray porque subscriptions.json tiene un array de jsons
            JSONArray jsonArray = new JSONArray(new JSONTokener(reader));

            // Exploro el array de jsons y agrego cada subscripcion a un objeto SingleSubscription
            for (int i = 0; i < jsonArray.length(); i++){
                
                // Obtengo el obj json del elemento actual del array de jsons del archivo subscriptions.json
                JSONObject obj = jsonArray.getJSONObject(i);

                // Obtengo del json lo que me interesa:
                // url
                String parsedUrl = obj.getString("url");
                // urlType
                String parsedUrlType = obj.getString("urlType");
                
                // Creo un objeto SingleSubscription donde pondre la subscripcion
                SingleSubscription sub = new SingleSubscription(parsedUrl, null, parsedUrlType);      // le pongo null porque no importa lo que ponga aca, el urlParams tengo que
                                                                                                                //  pasarle parametro por parametro usando setUrlParams()
                                                                                                                // POR LO QUE PARSEO Y AGREGO LOS PARAMS DESP DE CREAR EL "SingleSubscription"
                
                // urlParams    (este necesita mas trabajinho porque al parsear se me devuelve un JSONArray y no una List) 
                // agarro el array de params
                JSONArray paramsArray = obj.getJSONArray("urlParams");
                for (int j = 0; j < paramsArray.length(); j++) {
                    sub.setUlrParams(paramsArray.getString(j));
                }

                // Agrego la subscripcion individual parseada al objeto Subscription
                subscriptions.addSingleSubscription(sub);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
