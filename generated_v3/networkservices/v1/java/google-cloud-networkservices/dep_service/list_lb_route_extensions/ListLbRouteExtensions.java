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

// [START networkservices_v1_depservice_lbrouteextensions_list]
import com.google.cloud.networkservices.v1.DepServiceClient;
import com.google.cloud.networkservices.v1.LbRouteExtension;
import com.google.cloud.networkservices.v1.ListLbRouteExtensionsRequest;

public class ListLbRouteExtensions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listLbRouteExtensions(projectId, locationId);
  }

  public static void listLbRouteExtensions(String projectId, String locationId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListLbRouteExtensionsRequest request =
          ListLbRouteExtensionsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (LbRouteExtension extension : client.listLbRouteExtensions(request).iterateAll()) {
        System.out.println("Route extension name: " + extension.getName());
      }
    }
  }
}
// [END networkservices_v1_depservice_lbrouteextensions_list]