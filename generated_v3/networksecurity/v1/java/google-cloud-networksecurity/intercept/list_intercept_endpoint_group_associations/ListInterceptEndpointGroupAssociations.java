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

// [START networksecurity_v1_intercept_interceptendpointgroupassociations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptEndpointGroupAssociation;
import java.io.IOException;

public class ListInterceptEndpointGroupAssociations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listInterceptEndpointGroupAssociations(projectId, locationId);
  }

  public static void listInterceptEndpointGroupAssociations(String projectId, String locationId)
      throws Exception {
    try (InterceptClient client = InterceptClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (InterceptEndpointGroupAssociation association :
          client.listInterceptEndpointGroupAssociations(parent).iterateAll()) {
        System.out.println("Found association: " + association.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListInterceptEndpointGroupAssociations request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networksecurity_v1_intercept_interceptendpointgroupassociations_list]