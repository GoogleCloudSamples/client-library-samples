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

package com.google.cloud.storageinsights.v1;

// [START storageinsights_v1_storageinsights_datasetconfig_update]
import com.google.cloud.storageinsights.v1.DatasetConfig;
import com.google.cloud.storageinsights.v1.StorageInsightsClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateDatasetConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String datasetConfigId = "example-dataset_config_id";
    updateDatasetConfig(projectId, locationId, datasetConfigId);
  }

  public static void updateDatasetConfig(
      String projectId, String locationId, String datasetConfigId) throws Exception {
    try (StorageInsightsClient client = StorageInsightsClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      String datasetConfigName =
          String.format(
              "projects/%s/locations/%s/datasetConfigs/%s",
              projectId, locationId, datasetConfigId);
      DatasetConfig datasetConfig =
          DatasetConfig.newBuilder()
              .setName(datasetConfigName)
              .setDescription("Updated dataset config description")
              .build();

      DatasetConfig response =
          client.updateDatasetConfigAsync(datasetConfig, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated dataset configuration: " + response.getName());
    }
  }
}
// [END storageinsights_v1_storageinsights_datasetconfig_update]