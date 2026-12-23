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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_hostgroup_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.netapp.v1.HostGroup;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.OsType;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateHostGroup {

  public static void main(String[] args) throws Exception {
    String hostGroupId = "example-host_group_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    createHostGroup(hostGroupId, projectId, locationId);
  }

  public static void createHostGroup(String hostGroupId, String projectId, String locationId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      HostGroup hostGroup =
          HostGroup.newBuilder()
              .setType(HostGroup.Type.ISCSI_INITIATOR)
              .setOsType(OsType.LINUX)
              .addHosts("iqn.1998-01.com.example:host1")
              .build();

      HostGroup response = client.createHostGroupAsync(parent, hostGroup, hostGroupId).get();
      System.out.println("Host group created: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateHostGroup request failed for host group "
              + hostGroupId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          "Error: CreateHostGroup operation failed for host group "
              + hostGroupId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }
    }
  }
}
// [END netapp_v1_netapp_hostgroup_create]