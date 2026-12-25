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

// [START appengine_v1_authorizeddomains_authorizeddomains_list]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.AuthorizedDomain;
import com.google.appengine.v1.AuthorizedDomainsClient;
import com.google.appengine.v1.ListAuthorizedDomainsRequest;
import java.io.IOException;

public class ListAuthorizedDomains {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listAuthorizedDomains(projectId);
  }

  public static void listAuthorizedDomains(String projectId) throws Exception {
    try (AuthorizedDomainsClient client = AuthorizedDomainsClient.create()) {
      String parent = "apps/" + projectId;
      ListAuthorizedDomainsRequest request =
          ListAuthorizedDomainsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (AuthorizedDomain domain : client.listAuthorizedDomains(request).iterateAll()) {
        System.out.println("Domain ID: " + domain.getId());
        System.out.println("Domain name: " + domain.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAuthorizedDomains request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_authorizeddomains_authorizeddomains_list]