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

// [START networksecurity_v1_sserealmservice_sacrealms_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.SACRealm;
import com.google.cloud.networksecurity.v1.SSERealmServiceClient;
import java.io.IOException;

public class ListSacRealms {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listSacRealms(projectId, locationId);
  }

  public static void listSacRealms(String projectId, String locationId) throws Exception {
    try (SSERealmServiceClient client = SSERealmServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (SACRealm sacRealm : client.listSACRealms(parent).iterateAll()) {
        System.out.println("SAC Realm: " + sacRealm.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListSACRealms failed for location '%s' in project '%s': %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END networksecurity_v1_sserealmservice_sacrealms_list]