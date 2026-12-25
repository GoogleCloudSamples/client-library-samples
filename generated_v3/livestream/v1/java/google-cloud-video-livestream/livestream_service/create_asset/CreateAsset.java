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

package com.google.cloud.livestream.v1;

// [START livestream_v1_livestreamservice_asset_create]
import com.google.cloud.video.livestream.v1.Asset;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;

public class CreateAsset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String assetId = "example-asset-id";
    String imageUri = "gs://example-bucket/example-image.png";
    createAsset(projectId, locationId, assetId, imageUri);
  }

  public static void createAsset(
      String projectId, String locationId, String assetId, String imageUri) throws Exception {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Asset asset =
          Asset.newBuilder()
              .setImage(Asset.ImageAsset.newBuilder().setUri(imageUri).build())
              .build();

      Asset response = client.createAssetAsync(parent, asset, assetId).get();
      System.out.println("Created asset: " + response.getName());
    }
  }
}
// [END livestream_v1_livestreamservice_asset_create]