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

// [START netapp_v1_netapp_activedirectories_list]
import com.google.cloud.netapp.v1.ActiveDirectory;
import com.google.cloud.netapp.v1.ListActiveDirectoriesRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import java.io.IOException;

public class ListActiveDirectories {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listActiveDirectories(projectId, locationId);
  }

  public static void listActiveDirectories(String projectId, String locationId) throws Exception {
    // Initialize the NetApp client using Application Default Credentials (ADC)
    try (NetAppClient client = NetAppClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListActiveDirectoriesRequest request =
          ListActiveDirectoriesRequest.newBuilder().setParent(parent).build();

      // Retrieve and print Active Directory configurations in the specified location
      for (ActiveDirectory activeDirectory : client.listActiveDirectories(request).iterateAll()) {
        System.out.println("Active Directory: " + activeDirectory.getName());
        System.out.println("Domain: " + activeDirectory.getDomain());
        System.out.println("State: " + activeDirectory.getState());
      }
    }
  }
}
// [END netapp_v1_netapp_activedirectories_list]