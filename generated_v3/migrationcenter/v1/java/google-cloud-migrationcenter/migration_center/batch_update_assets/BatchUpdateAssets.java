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

package com.google.cloud.migrationcenter.v1;

// [START migrationcenter_v1_migrationcenter_assets_batchupdate]
import com.google.cloud.migrationcenter.v1.Asset;
import com.google.cloud.migrationcenter.v1.BatchUpdateAssetsResponse;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.cloud.migrationcenter.v1.UpdateAssetRequest;
import com.google.protobuf.FieldMask;
import java.util.Collections;
import java.util.List;

public class BatchUpdateAssets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String assetId = "example-asset-id";
    batchUpdateAssets(projectId, locationId, assetId);
  }

  public static void batchUpdateAssets(String projectId, String locationId, String assetId)
      throws Exception {
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String assetName =
          String.format("projects/%s/locations/%s/assets/%s", projectId, locationId, assetId);

      Asset asset =
          Asset.newBuilder()
              .setName(assetName)
              .putLabels("env", "staging")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      UpdateAssetRequest updateAssetRequest =
          UpdateAssetRequest.newBuilder()
              .setAsset(asset)
              .setUpdateMask(updateMask)
              .build();

      List<UpdateAssetRequest> requests = Collections.singletonList(updateAssetRequest);

      BatchUpdateAssetsResponse response = client.batchUpdateAssets(parent, requests);
      System.out.printf("Updated %d asset(s):%n", response.getAssetsCount());
      for (Asset updatedAsset : response.getAssetsList()) {
        System.out.println(updatedAsset.getName());
      }
    }
  }
}
// [END migrationcenter_v1_migrationcenter_assets_batchupdate]