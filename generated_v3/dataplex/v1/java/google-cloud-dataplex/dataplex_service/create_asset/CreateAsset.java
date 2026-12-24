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

// [START dataplex_v1_dataplexservice_asset_create]
import com.google.cloud.dataplex.v1.Asset;
import com.google.cloud.dataplex.v1.DataplexServiceClient;
import com.google.cloud.dataplex.v1.ZoneName;

public class CreateAsset {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String lakeId = "example-lake-id";
    String zoneId = "example-zone-id";
    String assetId = "example-asset-id";
    String projectId = "example-project-id";
    createAsset(locationId, lakeId, zoneId, assetId, projectId);
  }

  public static void createAsset(
      String locationId, String lakeId, String zoneId, String assetId, String projectId)
      throws Exception {
    try (DataplexServiceClient client = DataplexServiceClient.create()) {
      String parent = ZoneName.of(projectId, locationId, lakeId, zoneId).toString();

      Asset.ResourceSpec resourceSpec =
          Asset.ResourceSpec.newBuilder()
              .setType(Asset.ResourceSpec.Type.STORAGE_BUCKET)
              .setName(String.format("projects/%s/buckets/%s", projectId, assetId))
              .build();

      Asset asset = Asset.newBuilder().setResourceSpec(resourceSpec).build();

      Asset response = client.createAssetAsync(parent, asset, assetId).get();
      System.out.println("Asset created: " + response.getName());
    }
  }
}
// [END dataplex_v1_dataplexservice_asset_create]