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

package com.google.cloud.iap.v1;

// [START iap_v1_identityawareproxyadminservice_tunneldestgroup_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.iap.v1.IdentityAwareProxyAdminServiceClient;
import java.io.IOException;

public class DeleteTunnelDestGroup {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    String destGroupId = "example-dest_group_id";
    deleteTunnelDestGroup(locationId, projectId, destGroupId);
  }

  public static void deleteTunnelDestGroup(
      String locationId, String projectId, String destGroupId) throws Exception {
    try (IdentityAwareProxyAdminServiceClient client =
        IdentityAwareProxyAdminServiceClient.create()) {
      // Format: projects/<project_id>/iap_tunnel/locations/<location_id>/destGroups/<dest_group_id>
      String name =
          String.format(
              "projects/%s/iap_tunnel/locations/%s/destGroups/%s",
              projectId, locationId, destGroupId);

      client.deleteTunnelDestGroup(name);
      System.out.println("Deleted tunnel destination group: " + destGroupId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the destination group exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteTunnelDestGroup request failed for destination group "
              + destGroupId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END iap_v1_identityawareproxyadminservice_tunneldestgroup_delete]