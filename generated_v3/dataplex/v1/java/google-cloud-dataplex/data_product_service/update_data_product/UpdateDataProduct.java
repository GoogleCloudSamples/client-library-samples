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

// [START dataplex_v1_dataproductservice_dataproduct_update]
import com.google.cloud.dataplex.v1.DataProduct;
import com.google.cloud.dataplex.v1.DataProductName;
import com.google.cloud.dataplex.v1.DataProductServiceClient;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateDataProduct {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataProductId = "example-data-product-id";
    updateDataProduct(projectId, locationId, dataProductId);
  }

  public static void updateDataProduct(String projectId, String locationId, String dataProductId)
      throws Exception {
    // Initialize client that will be closed at the end of the try-with-resources block.
    try (DataProductServiceClient client = DataProductServiceClient.create()) {
      String dataProductName = DataProductName.of(projectId, locationId, dataProductId).toString();

      DataProduct dataProduct =
          DataProduct.newBuilder()
              .setName(dataProductName)
              .setDescription("Updated data product description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Initiate the update long-running operation and wait for completion.
      DataProduct response =
          client.updateDataProductAsync(dataProduct, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Successfully updated data product: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END dataplex_v1_dataproductservice_dataproduct_update]