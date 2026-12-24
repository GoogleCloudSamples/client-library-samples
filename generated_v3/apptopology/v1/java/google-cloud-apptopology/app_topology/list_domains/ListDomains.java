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

package com.google.cloud.apptopology.v1;

// [START apptopology_v1_apptopology_domains_list]
import com.google.cloud.apptopology.v1.AppTopologyClient;
import com.google.cloud.apptopology.v1.Domain;
import java.io.IOException;

public class ListDomains {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    // App Topology only supports the 'global' location.
    String locationId = "global";
    listDomains(projectId, locationId);
  }

  public static void listDomains(String projectId, String locationId) throws IOException {
    // Initialize the client with Application Default Credentials.
    try (AppTopologyClient client = AppTopologyClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Domain domain : client.listDomains(parent).iterateAll()) {
        System.out.println("Domain name: " + domain.getName());
      }
    }
  }
}
// [END apptopology_v1_apptopology_domains_list]