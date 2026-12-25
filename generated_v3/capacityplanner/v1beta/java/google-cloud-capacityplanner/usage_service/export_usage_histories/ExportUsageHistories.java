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

package com.google.cloud.capacityplanner.v1beta;

// [START capacityplanner_v1beta_usageservice_export_usage_histories]
import com.google.cloud.capacityplanner.v1beta.ExportUsageHistoriesRequest;
import com.google.cloud.capacityplanner.v1beta.ExportUsageHistoriesResponse;
import com.google.cloud.capacityplanner.v1beta.GcsDestination;
import com.google.cloud.capacityplanner.v1beta.OutputConfig;
import com.google.cloud.capacityplanner.v1beta.UsageServiceClient;
import com.google.cloud.capacityplanner.v1beta.UsageServiceSettings;
import java.util.concurrent.TimeUnit;

public class ExportUsageHistories {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    exportUsageHistories(projectId, locationId);
  }

  public static void exportUsageHistories(String projectId, String locationId) throws Exception {
    UsageServiceSettings settings = UsageServiceSettings.newHttpJsonBuilder().build();

    try (UsageServiceClient client = UsageServiceClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String resourceType = "gce-vcpus";
      String bucketName = String.format("%s-capacityplanner", projectId);

      GcsDestination gcsDestination =
          GcsDestination.newBuilder()
              .setBucket(bucketName)
              .setObject("usage_histories_export.json")
              .build();

      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(gcsDestination)
              .build();

      ExportUsageHistoriesRequest request =
          ExportUsageHistoriesRequest.newBuilder()
              .setParent(parent)
              .setResourceType(resourceType)
              .setOutputConfig(outputConfig)
              .build();

      // ExportUsageHistories is a long-running operation; wait for execution to complete.
      ExportUsageHistoriesResponse response =
          client.exportUsageHistoriesAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Export completed successfully: " + response);
    }
  }
}
// [END capacityplanner_v1beta_usageservice_export_usage_histories]