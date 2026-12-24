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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_depservice_authzextensions_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.AuthzExtension;
import com.google.cloud.networkservices.v1.DepServiceClient;
import java.io.IOException;

public class ListAuthzExtensions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listAuthzExtensions(projectId, locationId);
  }

  public static void listAuthzExtensions(String projectId, String locationId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (AuthzExtension authzExtension : client.listAuthzExtensions(parent).iterateAll()) {
        System.out.println("AuthzExtension: " + authzExtension.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAuthzExtensions request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DepServiceClient for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1_depservice_authzextensions_list]