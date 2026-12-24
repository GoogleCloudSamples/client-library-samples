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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihubcollect_collect_api_data]
import com.google.cloud.apihub.v1.Api;
import com.google.cloud.apihub.v1.ApiData;
import com.google.cloud.apihub.v1.ApiHubCollectClient;
import com.google.cloud.apihub.v1.APIMetadata;
import com.google.cloud.apihub.v1.ApiMetadataList;
import com.google.cloud.apihub.v1.CollectApiDataRequest;
import com.google.cloud.apihub.v1.CollectApiDataResponse;
import com.google.cloud.apihub.v1.CollectionType;
import com.google.protobuf.Timestamp;
import java.time.Instant;

public class CollectApiData {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String actionId = "example-action-id";
    String pluginId = "example-plugin-id";
    String instanceId = "example-instance-id";
    collectApiData(projectId, locationId, actionId, pluginId, instanceId);
  }

  public static void collectApiData(
      String projectId,
      String locationId,
      String actionId,
      String pluginId,
      String instanceId)
      throws Exception {
    try (ApiHubCollectClient client = ApiHubCollectClient.create()) {
      String location = String.format("projects/%s/locations/%s", projectId, locationId);
      String pluginInstance =
          String.format(
              "projects/%s/locations/%s/plugins/%s/instances/%s",
              projectId, locationId, pluginId, instanceId);

      Instant now = Instant.now();
      Timestamp originalUpdateTime =
          Timestamp.newBuilder()
              .setSeconds(now.getEpochSecond())
              .setNanos(now.getNano())
              .build();

      Api api = Api.newBuilder().setDisplayName("example-display-name").build();
      APIMetadata apiMetadata =
          APIMetadata.newBuilder()
              .setApi(api)
              .setOriginalUpdateTime(originalUpdateTime)
              .build();
      ApiMetadataList apiMetadataList =
          ApiMetadataList.newBuilder().addApiMetadata(apiMetadata).build();
      ApiData apiData = ApiData.newBuilder().setApiMetadataList(apiMetadataList).build();

      CollectionType collectionType = CollectionType.COLLECTION_TYPE_UPSERT;

      CollectApiDataRequest request =
          CollectApiDataRequest.newBuilder()
              .setLocation(location)
              .setPluginInstance(pluginInstance)
              .setActionId(actionId)
              .setApiData(apiData)
              .setCollectionType(collectionType)
              .build();

      // Start the long-running operation and wait for completion.
      CollectApiDataResponse response = client.collectApiDataAsync(request).get();

      System.out.println("API data collected successfully.");
    }
  }
}
// [END apihub_v1_apihubcollect_collect_api_data]