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

// [START dataplex_v1_catalogservice_metadatafeeds_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataplex.v1.CatalogServiceClient;
import com.google.cloud.dataplex.v1.MetadataFeed;

public class ListMetadataFeeds {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    listMetadataFeeds(locationId, projectId);
  }

  public static void listMetadataFeeds(String locationId, String projectId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (MetadataFeed feed : client.listMetadataFeeds(parent).iterateAll()) {
        System.out.println("Metadata feed: " + feed.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListMetadataFeeds request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_catalogservice_metadatafeeds_list]