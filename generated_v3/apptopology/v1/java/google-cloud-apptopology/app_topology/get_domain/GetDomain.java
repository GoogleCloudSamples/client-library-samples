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

// [START apptopology_v1_apptopology_domain_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.apptopology.v1.AppTopologyClient;
import com.google.cloud.apptopology.v1.Domain;
import com.google.cloud.apptopology.v1.GetDomainRequest;
import java.io.IOException;

public class GetDomain {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // AppTopology service only supports the 'global' location.
    String locationId = "global";
    String domainId = "example-domain-id";
    getDomain(projectId, locationId, domainId);
  }

  public static void getDomain(String projectId, String locationId, String domainId)
      throws Exception {
    try (AppTopologyClient client = AppTopologyClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/domains/%s", projectId, locationId, domainId);
      GetDomainRequest request = GetDomainRequest.newBuilder().setName(name).build();

      Domain response = client.getDomain(request);
      System.out.println("Retrieved domain: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDomain request failed for domain %s in project %s, location %s: %s",
              domainId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END apptopology_v1_apptopology_domain_get]