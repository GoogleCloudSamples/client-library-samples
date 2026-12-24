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

// [START networksecurity_v1_intercept_interceptendpointgroupassociation_get]
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptEndpointGroupAssociation;
import java.io.IOException;

public class GetInterceptEndpointGroupAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String interceptEndpointGroupAssociationId = "example-association-id";
    getInterceptEndpointGroupAssociation(projectId, locationId, interceptEndpointGroupAssociationId);
  }

  /** Retrieves an Intercept Endpoint Group Association by resource name. */
  public static void getInterceptEndpointGroupAssociation(
      String projectId, String locationId, String interceptEndpointGroupAssociationId)
      throws Exception {
    // Initialize the client that will be used to send requests.
    // This client only needs to be created once, and can be reused for multiple requests.
    try (InterceptClient client = InterceptClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/interceptEndpointGroupAssociations/%s",
              projectId, locationId, interceptEndpointGroupAssociationId);

      InterceptEndpointGroupAssociation response =
          client.getInterceptEndpointGroupAssociation(name);

      System.out.println("Resource ID: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Intercept Endpoint Group: " + response.getInterceptEndpointGroup());
      System.out.println("Network: " + response.getNetwork());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END networksecurity_v1_intercept_interceptendpointgroupassociation_get]