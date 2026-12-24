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

// [START dataplex_v1_dataproductservice_dataasset_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataplex.v1.DataAsset;
import com.google.cloud.dataplex.v1.DataProductServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateDataAsset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataProductId = "example-data_product_id";
    String dataAssetId = "example-data_asset_id";
    updateDataAsset(projectId, locationId, dataProductId, dataAssetId);
  }

  public static void updateDataAsset(
      String projectId, String locationId, String dataProductId, String dataAssetId)
      throws Exception {
    try (DataProductServiceClient client = DataProductServiceClient.create()) {
      DataAsset dataAsset =
          DataAsset.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/dataProducts/%s/dataAssets/%s",
                      projectId, locationId, dataProductId, dataAssetId))
              .putLabels("env", "prod")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      // UpdateDataAsset is a long-running operation. Calling get() waits for it to complete.
      DataAsset response = client.updateDataAssetAsync(dataAsset, updateMask).get();
      System.out.println("Updated data asset: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateDataAsset failed for data asset "
              + dataAssetId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateDataAsset operation failed for data asset "
              + dataAssetId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_dataproductservice_dataasset_update]