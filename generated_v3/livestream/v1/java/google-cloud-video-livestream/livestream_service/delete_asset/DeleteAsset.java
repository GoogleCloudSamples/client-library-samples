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

package com.google.cloud.video.livestream.v1;

// [START livestream_v1_livestreamservice_asset_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.video.livestream.v1.AssetName;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteAsset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String assetId = "example-asset_id";
    deleteAsset(projectId, locationId, assetId);
  }

  public static void deleteAsset(String projectId, String locationId, String assetId)
      throws Exception {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String name = AssetName.of(projectId, locationId, assetId).toString();
      // DeleteAsset is a long-running operation; wait for completion.
      client.deleteAssetAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted asset: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteAsset request failed for asset "
              + assetId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          "Error: DeleteAsset operation failed for asset "
              + assetId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END livestream_v1_livestreamservice_asset_delete]