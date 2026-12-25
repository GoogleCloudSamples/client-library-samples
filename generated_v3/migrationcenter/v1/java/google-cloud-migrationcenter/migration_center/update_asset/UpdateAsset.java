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

// [START migrationcenter_v1_migrationcenter_asset_update]
import com.google.cloud.migrationcenter.v1.Asset;
import com.google.cloud.migrationcenter.v1.AssetName;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateAsset {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String assetId = "example-asset-id";
    updateAsset(projectId, locationId, assetId);
  }

  public static void updateAsset(String projectId, String locationId, String assetId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      Asset asset =
          Asset.newBuilder()
              .setName(AssetName.of(projectId, locationId, assetId).toString())
              .putLabels("env", "staging")
              .build();

      // Specify the fields to update to prevent unintentional field overwrites.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Asset response = client.updateAsset(asset, updateMask);
      System.out.println("Updated asset: " + response.getName());
    }
  }
}
// [END migrationcenter_v1_migrationcenter_asset_update]