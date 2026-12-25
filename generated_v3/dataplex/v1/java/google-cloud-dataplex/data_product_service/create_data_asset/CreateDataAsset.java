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

// [START dataplex_v1_dataproductservice_dataasset_create]
import com.google.cloud.dataplex.v1.CreateDataAssetRequest;
import com.google.cloud.dataplex.v1.DataAsset;
import com.google.cloud.dataplex.v1.DataProductServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateDataAsset {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String locationId = "example-location_id";
    String dataProductId = "example-data_product_id";
    String dataAssetId = "example-data_asset_id";
    String projectId = "example-project_id";
    createDataAsset(locationId, dataProductId, dataAssetId, projectId);
  }

  public static void createDataAsset(
      String locationId, String dataProductId, String dataAssetId, String projectId)
      throws IOException, ExecutionException, InterruptedException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataProductServiceClient client = DataProductServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataProducts/%s", projectId, locationId, dataProductId);

      // Define the data asset referencing an existing BigQuery dataset.
      DataAsset dataAsset =
          DataAsset.newBuilder()
              .setResource(
                  String.format(
                      "//bigquery.googleapis.com/projects/%s/datasets/example_dataset",
                      projectId))
              .build();

      // Initialize the long-running operation to create the data asset and wait for completion.
      CreateDataAssetRequest.Builder requestBuilder =
          CreateDataAssetRequest.newBuilder().setParent(parent).setDataAsset(dataAsset);
      if (dataAssetId != null && !dataAssetId.isEmpty()) {
        requestBuilder.setDataAssetId(dataAssetId);
      }
      DataAsset response = client.createDataAssetAsync(requestBuilder.build()).get();
      System.out.println("Created data asset: " + response.getName());
    }
  }
}
// [END dataplex_v1_dataproductservice_dataasset_create]