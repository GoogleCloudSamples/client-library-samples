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

// [START netapp_v1_netapp_hostgroup_delete]
import com.google.cloud.netapp.v1.HostGroupName;
import com.google.cloud.netapp.v1.NetAppClient;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteHostGroup {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String hostGroupId = "example-host_group_id";
    String projectId = "example-project_id";
    deleteHostGroup(locationId, hostGroupId, projectId);
  }

  public static void deleteHostGroup(String locationId, String hostGroupId, String projectId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name = HostGroupName.of(projectId, locationId, hostGroupId).toString();
      // Wait for the long-running operation to complete.
      client.deleteHostGroupAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Host group deleted: %s%n", name);
    }
  }
}
// [END netapp_v1_netapp_hostgroup_delete]