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

// [START livestream_v1_livestreamservice_assets_list]
import com.google.cloud.video.livestream.v1.Asset;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import com.google.cloud.video.livestream.v1.LocationName;
import java.io.IOException;

public class ListAssets {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listAssets(projectId, locationId);
  }

  public static void listAssets(String projectId, String locationId) throws IOException {
    // Initialize client for LivestreamService requests.
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (Asset asset : client.listAssets(parent).iterateAll()) {
        System.out.println("Asset: " + asset.getName());
      }
    }
  }
}
// [END livestream_v1_livestreamservice_assets_list]