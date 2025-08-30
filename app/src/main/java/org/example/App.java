package org.example;

import org.json.JSONArray;

public class App {

    public static void main(String[] args) {
        String jsonStr = "[{\"id\":\"ee530a37-0690-4de2-8764-60ac13e8b052\",\"fecha\":\"2025-08-30T14:59:08.708705\",\"cliente\":{\"nombre\":\"Sebastián\",\"apellido\":\"Tapia\",\"rut\":\"9.609.968-1\"},\"direccion\":{\"calle\":\"Bandera\",\"numero\":\"8821\",\"comuna\":\"Ñuñoa\",\"ciudad\":\"Región Metropolitana\"},\"items\":[{\"producto\":\"Lavadora Carga Frontal\",\"cantidad\":1,\"precioUnitario\":410780.00},{\"producto\":\"Smart TV 55'' 4K\",\"cantidad\":3,\"precioUnitario\":470552.00},{\"producto\":\"Tablet (10 pulgadas)\",\"cantidad\":1,\"precioUnitario\":223911.00},{\"producto\":\"Cafetera de Cápsulas\",\"cantidad\":3,\"precioUnitario\":65714.00}],\"montoTotal\":2243489.00,\"comisionMarketplace\":224348.90},{\"id\":\"1a723c54-c10f-4b4d-80a2-c04089e7f133\",\"fecha\":\"2025-08-30T14:59:08.708755\",\"cliente\":{\"nombre\":\"Sebastián\",\"apellido\":\"Salazar\",\"rut\":\"8.322.633-1\"},\"direccion\":{\"calle\":\"Apoquindo\",\"numero\":\"7792\",\"comuna\":\"Maipú\",\"ciudad\":\"Región Metropolitana\"},\"items\":[{\"producto\":\"Smart TV 55'' 4K\",\"cantidad\":1,\"precioUnitario\":541221.00}],\"montoTotal\":541221.00,\"comisionMarketplace\":54122.10}]";
        JSONArray jsonArr = new JSONArray(jsonStr);

        for(int i = 0; i < jsonArr.length(); i++) {
            //System.out.println(jsonArr.getJSONObject(i).getString("id"));
            System.out.println(jsonArr.getJSONObject(i).toString());
        }

    }

}
