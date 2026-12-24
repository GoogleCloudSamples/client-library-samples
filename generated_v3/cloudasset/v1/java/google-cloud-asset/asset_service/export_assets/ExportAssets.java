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

package com.google.cloud.cloudasset.v1;

// [START cloudasset_v1_assetservice_export_assets]
import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.ExportAssetsRequest;
import com.google.cloud.asset.v1.ExportAssetsResponse;
import com.google.cloud.asset.v1.GcsDestination;
import com.google.cloud.asset.v1.OutputConfig;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExportAssets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String bucketName = "example-bucket";
    exportAssets(projectId, bucketName);
  }

  /**
   * Exports assets for a Google Cloud project to a Cloud Storage object.
   */
  public static void exportAssets(String projectId, String bucketName) throws Exception {
    // Initialize client with Application Default Credentials (ADC)
    try (AssetServiceClient client = AssetServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);
      String destinationUri = String.format("gs://%s/export.json", bucketName);
      GcsDestination gcsDestination =
          GcsDestination.newBuilder()
              .setUri(destinationUri)
              .build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(gcsDestination)
              .build();

      ExportAssetsRequest request =
          ExportAssetsRequest.newBuilder()
              .setParent(parent)
              .setOutputConfig(outputConfig)
              .build();

      // ExportAssets starts a long-running operation; wait for completion
      ExportAssetsResponse response = client.exportAssetsAsync(request).get();
      System.out.println("Export assets completed successfully: " + response);
    }
  }
}
// [END cloudasset_v1_assetservice_export_assets]