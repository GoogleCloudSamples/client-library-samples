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

// [START dataplex_v1_dataproductservice_dataasset_delete]
import com.google.cloud.dataplex.v1.DataProductServiceClient;
import com.google.cloud.dataplex.v1.DataProductServiceSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteDataAsset {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataProductId = "example-data_product_id";
    String dataAssetId = "example-data_asset_id";
    String projectId = "example-project_id";
    deleteDataAsset(locationId, dataProductId, dataAssetId, projectId);
  }

  public static void deleteDataAsset(
      String locationId, String dataProductId, String dataAssetId, String projectId)
      throws Exception {
    try (DataProductServiceClient client =
        DataProductServiceClient.create(DataProductServiceSettings.newHttpJsonBuilder().build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataProducts/%s/dataAssets/%s",
              projectId, locationId, dataProductId, dataAssetId);

      // Wait for the long-running operation to complete.
      client.deleteDataAssetAsync(name).get();
      System.out.println("Deleted data asset: " + name);
    }
  }
}
// [END dataplex_v1_dataproductservice_dataasset_delete]