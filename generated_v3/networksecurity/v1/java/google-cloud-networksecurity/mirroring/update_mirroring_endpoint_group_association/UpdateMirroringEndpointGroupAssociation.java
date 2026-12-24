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

// [START networksecurity_v1_mirroring_mirroringendpointgroupassociation_update]
import com.google.cloud.networksecurity.v1.MirroringClient;
import com.google.cloud.networksecurity.v1.MirroringEndpointGroupAssociation;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateMirroringEndpointGroupAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String mirroringEndpointGroupAssociationId = "example-mirroring_endpoint_group_association_id";
    updateMirroringEndpointGroupAssociation(projectId, locationId, mirroringEndpointGroupAssociationId);
  }

  public static void updateMirroringEndpointGroupAssociation(
      String projectId, String locationId, String mirroringEndpointGroupAssociationId)
      throws Exception {
    try (MirroringClient client = MirroringClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();
      MirroringEndpointGroupAssociation mirroringEndpointGroupAssociation =
          MirroringEndpointGroupAssociation.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/mirroringEndpointGroupAssociations/%s",
                      projectId, locationId, mirroringEndpointGroupAssociationId))
              .putLabels("updated", "true")
              .build();

      MirroringEndpointGroupAssociation response =
          client
              .updateMirroringEndpointGroupAssociationAsync(
                  mirroringEndpointGroupAssociation, updateMask)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Updated Mirroring Endpoint Group Association: " + response.getName());
    }
  }
}
// [END networksecurity_v1_mirroring_mirroringendpointgroupassociation_update]