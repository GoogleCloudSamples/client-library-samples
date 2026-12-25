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

// [START livestream_v1_livestreamservice_asset_get]
import com.google.cloud.video.livestream.v1.Asset;
import com.google.cloud.video.livestream.v1.AssetName;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.io.IOException;

public class GetAsset {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String assetId = "example-asset-id";
    getAsset(projectId, locationId, assetId);
  }

  /** Retrieves a Livestream asset. */
  public static void getAsset(String projectId, String locationId, String assetId)
      throws IOException {
    // Initialize the client that sends requests.
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String name = AssetName.of(projectId, locationId, assetId).toString();

      Asset response = client.getAsset(name);

      System.out.println("Asset retrieved: " + response.getName());
      System.out.println("Asset state: " + response.getState());
    }
  }
}
// [END livestream_v1_livestreamservice_asset_get]