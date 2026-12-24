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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_networksecurity_urllist_update]
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.UrlList;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateUrlList {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String urlListId = "example-url-list-id";
    updateUrlList(projectId, locationId, urlListId);
  }

  public static void updateUrlList(String projectId, String locationId, String urlListId)
      throws Exception {
    // Initialize client that will be automatically closed after use.
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      UrlList urlList =
          UrlList.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/urlLists/%s", projectId, locationId, urlListId))
              .setDescription("Updated description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Submit the update operation and wait for completion.
      UrlList response = client.updateUrlListAsync(urlList, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated URL list: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_urllist_update]