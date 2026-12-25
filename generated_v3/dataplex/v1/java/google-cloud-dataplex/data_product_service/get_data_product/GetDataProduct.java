// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_dataproductservice_dataproduct_get]
import com.google.cloud.dataplex.v1.DataProduct;
import com.google.cloud.dataplex.v1.DataProductServiceClient;
import com.google.cloud.dataplex.v1.DataProductServiceSettings;
import com.google.cloud.dataplex.v1.GetDataProductRequest;

public class GetDataProduct {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataProductId = "example-data_product_id";
    String projectId = "example-project_id";
    getDataProduct(locationId, dataProductId, projectId);
  }

  public static void getDataProduct(String locationId, String dataProductId, String projectId)
      throws Exception {
    try (DataProductServiceClient client =
        DataProductServiceClient.create(
            DataProductServiceSettings.newHttpJsonBuilder().build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataProducts/%s", projectId, locationId, dataProductId);

      GetDataProductRequest request = GetDataProductRequest.newBuilder().setName(name).build();
      DataProduct response = client.getDataProduct(request);

      System.out.println("Data product name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END dataplex_v1_dataproductservice_dataproduct_get]