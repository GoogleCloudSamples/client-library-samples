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

// [START networksecurity_v1_intercept_interceptendpointgroupassociation_delete]
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptEndpointGroupAssociationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteInterceptEndpointGroupAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String interceptEndpointGroupAssociationId = "example-intercept-endpoint-group-association-id";
    deleteInterceptEndpointGroupAssociation(
        projectId, locationId, interceptEndpointGroupAssociationId);
  }

  public static void deleteInterceptEndpointGroupAssociation(
      String projectId, String locationId, String interceptEndpointGroupAssociationId)
      throws Exception {
    try (InterceptClient client = InterceptClient.create()) {
      String name =
          InterceptEndpointGroupAssociationName.of(
                  projectId, locationId, interceptEndpointGroupAssociationId)
              .toString();

      // DeleteInterceptEndpointGroupAssociation is a long-running operation.
      client.deleteInterceptEndpointGroupAssociationAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted Intercept Endpoint Group Association: %s%n", name);
    }
  }
}
// [END networksecurity_v1_intercept_interceptendpointgroupassociation_delete]