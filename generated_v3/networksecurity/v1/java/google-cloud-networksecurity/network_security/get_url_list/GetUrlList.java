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

// [START networksecurity_v1_networksecurity_urllist_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.UrlList;
import java.io.IOException;

public class GetUrlList {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String urlListId = "example-url-list-id";
    getUrlList(projectId, locationId, urlListId);
  }

  public static void getUrlList(String projectId, String locationId, String urlListId)
      throws Exception {
    // Initialize client that will be closed when the block exits.
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name = String.format(
          "projects/%s/locations/%s/urlLists/%s", projectId, locationId, urlListId);

      UrlList response = client.getUrlList(name);

      System.out.println("Retrieved URL list: " + response.getName());
      System.out.println("Description: " + response.getDescription());
      System.out.println("URL values: " + response.getValuesList());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetUrlList request failed for URL list "
              + urlListId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networksecurity_v1_networksecurity_urllist_get]