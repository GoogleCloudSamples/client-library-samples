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

// [START networksecurity_v1_mirroring_mirroringendpointgroupassociation_delete]
import com.google.cloud.networksecurity.v1.MirroringClient;
import com.google.cloud.networksecurity.v1.MirroringEndpointGroupAssociationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteMirroringEndpointGroupAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String mirroringEndpointGroupAssociationId = "example-mirroring_endpoint_group_association_id";
    deleteMirroringEndpointGroupAssociation(
        projectId, locationId, mirroringEndpointGroupAssociationId);
  }

  public static void deleteMirroringEndpointGroupAssociation(
      String projectId, String locationId, String mirroringEndpointGroupAssociationId)
      throws Exception {
    try (MirroringClient client = MirroringClient.create()) {
      String name =
          MirroringEndpointGroupAssociationName.of(
                  projectId, locationId, mirroringEndpointGroupAssociationId)
              .toString();

      // Deletion is a long-running operation; block until completion.
      client.deleteMirroringEndpointGroupAssociationAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted mirroring endpoint group association: %s%n", name);
    }
  }
}
// [END networksecurity_v1_mirroring_mirroringendpointgroupassociation_delete]