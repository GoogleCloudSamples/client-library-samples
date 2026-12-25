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

// [START networksecurity_v1_mirroring_mirroringendpointgroupassociations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.MirroringClient;
import com.google.cloud.networksecurity.v1.MirroringEndpointGroupAssociation;
import java.io.IOException;

public class ListMirroringEndpointGroupAssociations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listMirroringEndpointGroupAssociations(projectId, locationId);
  }

  public static void listMirroringEndpointGroupAssociations(String projectId, String locationId)
      throws Exception {
    try (MirroringClient client = MirroringClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (MirroringEndpointGroupAssociation association :
          client.listMirroringEndpointGroupAssociations(parent).iterateAll()) {
        System.out.println("Mirroring Endpoint Group Association: " + association.getName());
        System.out.println("Network: " + association.getNetwork());
        System.out.println("Mirroring Endpoint Group: " + association.getMirroringEndpointGroup());
        System.out.println("State: " + association.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListMirroringEndpointGroupAssociations request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create MirroringClient: " + e.getMessage());
    }
  }
}
// [END networksecurity_v1_mirroring_mirroringendpointgroupassociations_list]