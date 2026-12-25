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

package com.google.appengine.v1;

// [START appengine_v1_domainmappings_domainmappings_list]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.DomainMapping;
import com.google.appengine.v1.DomainMappingsClient;
import com.google.appengine.v1.ListDomainMappingsRequest;
import java.io.IOException;

public class ListDomainMappings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listDomainMappings(projectId);
  }

  public static void listDomainMappings(String projectId) throws Exception {
    try (DomainMappingsClient client = DomainMappingsClient.create()) {
      // Format the parent application resource name as 'apps/<project_id>'
      String parent = "apps/" + projectId;
      ListDomainMappingsRequest request =
          ListDomainMappingsRequest.newBuilder().setParent(parent).build();

      for (DomainMapping domainMapping : client.listDomainMappings(request).iterateAll()) {
        System.out.println("Domain mapping ID: " + domainMapping.getId());
        System.out.println("Domain mapping name: " + domainMapping.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListDomainMappings request failed for application "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_domainmappings_domainmappings_list]